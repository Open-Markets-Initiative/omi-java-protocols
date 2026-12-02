package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v2_0_2013.enums;

/**
 * Denotes the NASDAQ market system that generated the trade report message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenterIdentifier {

    /**
     * NASDAQ execution system
     */
    NASDAQ('Q'),

    /**
     * NASDAQ/FINRA Trade Reporting Facility (TRF)
     */
    TRF('L');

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
