package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_49.enums;

/**
 * Source ID for this alert message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Source {

    /**
     * Market Alerts sent through the Trading System
     */
    TRADING_SYSTEM('H'),

    /**
     * Other Market Alerts
     */
    OTHER_MARKET_ALERTS('M');

    private static final Source[] BY_WIRE = new Source[256];

    static {
        for (Source value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Source(char wire) {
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
    public static Source get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
