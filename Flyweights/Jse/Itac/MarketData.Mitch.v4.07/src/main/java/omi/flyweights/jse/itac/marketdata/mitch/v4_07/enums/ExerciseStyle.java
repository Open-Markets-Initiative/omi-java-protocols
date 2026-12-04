package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * Exercise style of an options instrument. Contains a space if the instrument is not an option. Derivative market data groups only.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExerciseStyle {

    /**
     * Not An Option
     */
    NOT_AN_OPTION(' '),

    /**
     * American
     */
    AMERICAN('A'),

    /**
     * European
     */
    EUROPEAN('E');

    private static final ExerciseStyle[] BY_WIRE = new ExerciseStyle[256];

    static {
        for (ExerciseStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExerciseStyle(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ExerciseStyle get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
