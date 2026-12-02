package omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.enums;

/**
 * Indicates whether the trade is a matched Trade Report.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeReport {

    /**
     * Matched Trade Report
     */
    MATCHED_TRADE_REPORT('Y'),

    /**
     * Standard Trade
     */
    STANDARD_TRADE('N');

    private static final TradeReport[] BY_WIRE = new TradeReport[256];

    static {
        for (TradeReport value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeReport(char wire) {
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
    public static TradeReport get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
