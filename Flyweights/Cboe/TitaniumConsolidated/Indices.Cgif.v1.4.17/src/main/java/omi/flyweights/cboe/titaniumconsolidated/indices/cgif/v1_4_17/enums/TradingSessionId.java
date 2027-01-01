package omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.enums;

/**
 * Trading session in which the value was produced. R = Regular, E = Extended.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingSessionId {

    /**
     * Regular
     */
    REGULAR('R'),

    /**
     * Extended
     */
    EXTENDED('E');

    private static final TradingSessionId[] BY_WIRE = new TradingSessionId[256];

    static {
        for (TradingSessionId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingSessionId(char wire) {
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
    public static TradingSessionId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
