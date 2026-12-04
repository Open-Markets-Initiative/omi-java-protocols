package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums;

/**
 * Identifies the data set the firm is requesting a refresh of.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RefreshMessageType {

    /**
     * Simple Series Update Refresh
     */
    SIMPLE_SERIES_UPDATE_REFRESH('P'),

    /**
     * Complex Strategy Update Refresh
     */
    COMPLEX_STRATEGY_UPDATE_REFRESH('C'),

    /**
     * Top Of Strategy Market Refresh
     */
    TOP_OF_STRATEGY_MARKET_REFRESH('T'),

    /**
     * Underlying Trading Status Refresh
     */
    UNDERLYING_TRADING_STATUS_REFRESH('U'),

    /**
     * System State Refresh
     */
    SYSTEM_STATE_REFRESH('S');

    private static final RefreshMessageType[] BY_WIRE = new RefreshMessageType[256];

    static {
        for (RefreshMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RefreshMessageType(char wire) {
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
    public static RefreshMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
