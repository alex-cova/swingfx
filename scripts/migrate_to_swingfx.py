#!/usr/bin/env python3
"""
SwingFx Import Migration Script
===============================
This script automates the migration of legacy Swing/AWT Java code to SwingFx.

It replaces standard Swing and AWT imports:
  - javax.swing.*          -> swingfx.swing.*
  - java.awt.*             -> swingfx.awt.*
  - javax.accessibility.*  -> swingfx.accessibility.*

Features:
  - Supports single files or entire directory trees recursively.
  - Handles regular imports, static imports, and optional full FQCN references.
  - Dry-run mode (--dry-run) to inspect changes before writing.
  - Backup creation (--backup) for safety.
  - Detailed summary of transformed files and replacement counts.

Usage:
  python3 scripts/migrate_to_swingfx.py /path/to/project
  python3 scripts/migrate_to_swingfx.py --dry-run /path/to/project
  python3 scripts/migrate_to_swingfx.py --include-fqcn /path/to/project
"""

import argparse
import fnmatch
import os
import re
import sys
from pathlib import Path
from typing import Dict, List, Tuple

# Mapping of standard package prefixes to SwingFx equivalents
IMPORT_REPLACEMENTS = [
    # Swing packages
    (r"\bjavax\.swing\.event\.", "swingfx.swing.event."),
    (r"\bjavax\.swing\.table\.", "swingfx.swing.table."),
    (r"\bjavax\.swing\.tree\.", "swingfx.swing.tree."),
    (r"\bjavax\.swing\.text\.html\.", "swingfx.swing.text.html."),
    (r"\bjavax\.swing\.text\.", "swingfx.swing.text."),
    (r"\bjavax\.swing\.border\.", "swingfx.swing.border."),
    (r"\bjavax\.swing\.filechooser\.", "swingfx.swing.filechooser."),
    (r"\bjavax\.swing\.plaf\.synth\.", "swingfx.swing.plaf.synth."),
    (r"\bjavax\.swing\.plaf\.basic\.", "swingfx.swing.plaf.basic."),
    (r"\bjavax\.swing\.plaf\.", "swingfx.swing.plaf."),
    (r"\bjavax\.swing\.", "swingfx.swing."),

    # AWT packages
    (r"\bjava\.awt\.datatransfer\.", "swingfx.awt.datatransfer."),
    (r"\bjava\.awt\.dnd\.", "swingfx.awt.dnd."),
    (r"\bjava\.awt\.event\.", "swingfx.awt.event."),
    (r"\bjava\.awt\.geom\.", "swingfx.awt.geom."),
    (r"\bjava\.awt\.image\.", "swingfx.awt.image."),
    (r"\bjava\.awt\.font\.", "swingfx.awt.font."),
    (r"\bjava\.awt\.print\.", "swingfx.awt.print."),
    (r"\bjava\.awt\.", "swingfx.awt."),

    # Accessibility
    (r"\bjavax\.accessibility\.", "swingfx.accessibility."),
]

DEFAULT_EXCLUDED_DIRS = {
    ".git", ".gradle", ".idea", ".vscode", "build", "target", "out", "bin", "node_modules"
}


def process_file_content(content: str, include_fqcn: bool) -> Tuple[str, int, Dict[str, int]]:
    """
    Transforms file content from standard Swing/AWT to SwingFx.
    Returns: (new_content, total_replacements, per_category_counts)
    """
    total_replacements = 0
    counts: Dict[str, int] = {}
    lines = content.splitlines(keepends=True)
    new_lines = []

    for line in lines:
        line_stripped = line.strip()
        is_import_line = line_stripped.startswith("import ")
        
        # If not replacing full FQCNs in code, only touch import lines
        if not include_fqcn and not is_import_line:
            new_lines.append(line)
            continue

        modified_line = line
        for pattern, replacement in IMPORT_REPLACEMENTS:
            matches = len(re.findall(pattern, modified_line))
            if matches > 0:
                modified_line = re.sub(pattern, replacement, modified_line)
                total_replacements += matches
                counts[replacement] = counts.get(replacement, 0) + matches

        new_lines.append(modified_line)

    return "".join(new_lines), total_replacements, counts


def migrate_file(file_path: Path, dry_run: bool, backup: bool, include_fqcn: bool) -> Tuple[bool, int, Dict[str, int]]:
    """
    Processes a single Java file.
    """
    try:
        with open(file_path, "r", encoding="utf-8", errors="replace") as f:
            original_content = f.read()
    except Exception as e:
        print(f"  [ERROR] Could not read {file_path}: {e}", file=sys.stderr)
        return False, 0, {}

    new_content, count, details = process_file_content(original_content, include_fqcn)

    if count > 0:
        if not dry_run:
            if backup:
                backup_path = file_path.with_suffix(file_path.suffix + ".bak")
                with open(backup_path, "w", encoding="utf-8") as bf:
                    bf.write(original_content)

            with open(file_path, "w", encoding="utf-8") as f:
                f.write(new_content)

        return True, count, details

    return False, 0, {}


def find_java_files(root_path: Path, pattern: str, excluded_dirs: set) -> List[Path]:
    """
    Discovers all matching Java files in the target directory tree.
    """
    if root_path.is_file():
        return [root_path] if fnmatch.fnmatch(root_path.name, pattern) else []

    java_files = []
    for root, dirs, files in os.walk(root_path):
        dirs[:] = [d for d in dirs if d not in excluded_dirs]
        for f in files:
            if fnmatch.fnmatch(f, pattern):
                java_files.append(Path(root) / f)

    return sorted(java_files)


def main():
    parser = argparse.ArgumentParser(
        description="Migrate Java Swing/AWT imports to SwingFx.",
        formatter_class=argparse.RawDescriptionHelpFormatter,
        epilog="""\
Examples:
  # Dry-run migration on a project
  python3 scripts/migrate_to_swingfx.py --dry-run /path/to/MySwingApp

  # In-place migration with backup files
  python3 scripts/migrate_to_swingfx.py --backup /path/to/MySwingApp

  # Migrate both imports and inline fully qualified names
  python3 scripts/migrate_to_swingfx.py --include-fqcn /path/to/MySwingApp
"""
    )
    parser.add_argument("path", nargs="?", default=".", help="Root directory or file to migrate (default: current dir)")
    parser.add_argument("--dry-run", "-n", action="store_true", help="Perform a trial run without modifying files")
    parser.add_argument("--backup", "-b", action="store_true", help="Create .bak backup files before modifying")
    parser.add_argument("--include-fqcn", action="store_true", help="Replace fully qualified class names everywhere in code, not just in import statements")
    parser.add_argument("--pattern", default="*.java", help="Glob pattern for Java files (default: *.java)")

    args = parser.parse_args()

    target_path = Path(args.path).resolve()
    if not target_path.exists():
        print(f"Error: Target path does not exist: {target_path}", file=sys.stderr)
        sys.exit(1)

    print("=" * 70)
    print("              SwingFx Migration Tool")
    print("=" * 70)
    print(f"Target:       {target_path}")
    print(f"Dry run:      {'YES (no files will be changed)' if args.dry_run else 'NO (files will be updated in-place)'}")
    print(f"Backups:      {'YES' if args.backup else 'NO'}")
    print(f"Include FQCN: {'YES' if args.include_fqcn else 'NO (imports only)'}")
    print("-" * 70)

    files = find_java_files(target_path, args.pattern, DEFAULT_EXCLUDED_DIRS)
    print(f"Found {len(files)} matching file(s). Processing...\n")

    modified_files = 0
    total_replacements = 0
    aggregate_counts: Dict[str, int] = {}

    for file_path in files:
        modified, count, details = migrate_file(file_path, args.dry_run, args.backup, args.include_fqcn)
        if modified:
            modified_files += 1
            total_replacements += count
            for pkg, cnt in details.items():
                aggregate_counts[pkg] = aggregate_counts.get(pkg, 0) + cnt
            try:
                rel_path = file_path.relative_to(target_path)
            except ValueError:
                rel_path = file_path
            print(f"  [MODIFIED] {rel_path} ({count} replacement{'s' if count != 1 else ''})")

    print("\n" + "=" * 70)
    print("                      Migration Summary")
    print("=" * 70)
    print(f"Files Scanned:       {len(files)}")
    print(f"Files Modified:      {modified_files}")
    print(f"Total Replacements:  {total_replacements}")

    if aggregate_counts:
        print("\nReplacements by Target Package:")
        for pkg, cnt in sorted(aggregate_counts.items(), key=lambda x: -x[1]):
            print(f"  - {pkg:<32} : {cnt:>4} occurrences")

    if args.dry_run and modified_files > 0:
        print("\n[NOTE] This was a dry run. Re-run without --dry-run to apply changes.")
    elif modified_files > 0:
        print("\n[SUCCESS] Migration completed successfully!")
    else:
        print("\n[INFO] No Swing/AWT imports needed migration.")
    print("=" * 70)


if __name__ == "__main__":
    main()
