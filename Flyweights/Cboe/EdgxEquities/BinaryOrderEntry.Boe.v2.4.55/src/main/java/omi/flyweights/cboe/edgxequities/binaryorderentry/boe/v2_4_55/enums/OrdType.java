package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.enums;

/**
 * Defines the OrdType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdType {

    /**
     * Market
     */
    MARKET('1'),

    /**
     * Limit Default
     */
    LIMIT_DEFAULT('2'),

    /**
     * Stop
     */
    STOP('3'),

    /**
     * Stop Limit
     */
    STOP_LIMIT('4'),

    /**
     * Pegged
     */
    PEGGED('P');

    private static final OrdType[] BY_WIRE = new OrdType[256];

    static {
        for (OrdType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrdType(char wire) {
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
    public static OrdType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
