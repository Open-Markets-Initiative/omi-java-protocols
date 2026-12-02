package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.enums;

/**
 * Used to identify the type of quantity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PosType {

    /**
     * TRANSACTION_QUANTITY
     */
    TRANSACTION_QUANTITY('T'),

    /**
     * START_OF_DAY_QTY
     */
    START_OF_DAY_QTY('S'),

    /**
     * OPTION_EXERCISE_QTY
     */
    OPTION_EXERCISE_QTY('E'),

    /**
     * BLOCKED_QTY
     */
    BLOCKED_QTY('B'),

    /**
     * UNCOVERED_QTY
     */
    UNCOVERED_QTY('U'),

    /**
     * COVERED_QTY
     */
    COVERED_QTY('C');

    private static final PosType[] BY_WIRE = new PosType[256];

    static {
        for (PosType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PosType(char wire) {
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
    public static PosType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
