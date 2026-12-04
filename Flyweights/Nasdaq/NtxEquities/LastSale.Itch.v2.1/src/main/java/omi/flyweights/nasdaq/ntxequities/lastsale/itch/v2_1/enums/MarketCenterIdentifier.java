package omi.flyweights.nasdaq.ntxequities.lastsale.itch.v2_1.enums;

/**
 * Denotes the BX market system that generated the trade report message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenterIdentifier {

    /**
     * BX execution system
     */
    BX_EXECUTION_SYSTEM('B'),

    /**
     * Over the Counter Trade Reporting Facility (ORF); Nasdaq/FINRA Trade Reporting Facility (TRF) in the NextShares messages
     */
    TRADE_REPORTING_FACILITY('L');

    private static final MarketCenterIdentifier[] BY_WIRE = new MarketCenterIdentifier[256];

    static {
        for (MarketCenterIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCenterIdentifier(char wire) {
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
    public static MarketCenterIdentifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
