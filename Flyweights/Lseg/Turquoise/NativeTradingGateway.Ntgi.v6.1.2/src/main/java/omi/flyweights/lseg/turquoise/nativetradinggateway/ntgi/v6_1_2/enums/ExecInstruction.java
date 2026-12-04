package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

/**
 * Indicates if the order should participate only in Turquoise Dark Uncross events, or in continuous trading as well.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ExecInstruction {

    /**
     * Apply User Level Default
     */
    APPLY_USER_LEVEL_DEFAULT((byte) 0),

    /**
     * Turquoise Dark Uncross Only
     */
    TURQUOISE_DARK_UNCROSS_ONLY((byte) 1),

    /**
     * Continuous Only
     */
    CONTINUOUS_ONLY((byte) 2),

    /**
     * Continuous And Turquoise Dark Uncross
     */
    CONTINUOUS_AND_TURQUOISE_DARK_UNCROSS((byte) 5),

    /**
     * Turquoise Dark Uncross Then Continuous
     */
    TURQUOISE_DARK_UNCROSS_THEN_CONTINUOUS((byte) 6);

    private static final ExecInstruction[] BY_WIRE = new ExecInstruction[256];

    static {
        for (ExecInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ExecInstruction(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ExecInstruction get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
