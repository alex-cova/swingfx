package swingfx.accessibility;

public interface AccessibleEditableText extends AccessibleText {
    void setTextContents(String s);
    void insertTextAtIndex(int index, String s);
    String getTextRange(int startIndex, int endIndex);
    void delete(int startIndex, int endIndex);
    void cut(int startIndex, int endIndex);
    void paste(int startIndex);
    void replaceText(int startIndex, int endIndex, String s);
    void selectText(int startIndex, int endIndex);
}
