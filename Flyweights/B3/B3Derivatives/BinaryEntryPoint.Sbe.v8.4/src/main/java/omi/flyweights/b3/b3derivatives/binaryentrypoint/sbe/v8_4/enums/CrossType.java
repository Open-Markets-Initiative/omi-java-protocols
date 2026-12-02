package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * crossType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CrossType {

    /**
     * ALL_OR_NONE_CROSS
     */
    ALL_OR_NONE_CROSS((short) 1),

    /**
     * CROSS_EXECUTED_AGAINST_BOOK_FROM_CLIENT
     */
    CROSS_EXECUTED_AGAINST_BOOK_FROM_CLIENT((short) 4),

    /**
     * VWAP_CROSS
     */
    VWAP_CROSS((short) 7),

    /**
     * CLOSING_PRICE_CROSS
     */
    CLOSING_PRICE_CROSS((short) 8),

    /**
     * crossType
     */
    NO_VALUE((short) 0);

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CrossType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CrossType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
