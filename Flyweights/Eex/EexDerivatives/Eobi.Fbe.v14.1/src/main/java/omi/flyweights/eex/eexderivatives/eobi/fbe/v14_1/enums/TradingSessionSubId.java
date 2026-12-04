package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the TradingSessionSubId values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionSubId {

    /**
     * Pre Trading
     */
    PRE_TRADING((short) 1),

    /**
     * Continuous
     */
    CONTINUOUS((short) 3),

    /**
     * Closing
     */
    CLOSING((short) 4),

    /**
     * Post Trading
     */
    POST_TRADING((short) 5),

    /**
     * Quiescent
     */
    QUIESCENT((short) 7),

    /**
     * Out Of Main Session Trading
     */
    OUT_OF_MAIN_SESSION_TRADING((short) 10),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TradingSessionSubId[] BY_WIRE = new TradingSessionSubId[256];

    static {
        for (TradingSessionSubId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionSubId(short wire) {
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
    public static TradingSessionSubId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
