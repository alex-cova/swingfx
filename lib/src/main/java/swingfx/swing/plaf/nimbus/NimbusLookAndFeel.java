package swingfx.swing.plaf.nimbus;

import swingfx.swing.plaf.synth.SynthLookAndFeel;

/**
 * The NimbusLookAndFeel class implements the Nimbus Look and Feel.
 */
public class NimbusLookAndFeel extends SynthLookAndFeel {

    public NimbusLookAndFeel() {
        super();
    }

    @Override
    public String getName() {
        return "Nimbus";
    }

    @Override
    public String getID() {
        return "Nimbus";
    }

    @Override
    public String getDescription() {
        return "Nimbus Look and Feel";
    }
}
