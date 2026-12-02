package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v4_0_2026.enums;

/**
 * Denotes the Nasdaq market system that generated the trade report message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginatingMarketCenterIdentifier {

    /**
     * Nasdaq execution system
     */
    NASDAQ('Q'),

    /**
     * Nasdaq/FINRA Trade Reporting Facility (TRF) Carteret
     */
    TRF_CARTERET('L'),

    /**
     * Nasdaq/FINRA Trade Reporting Facility (TRF) Chicago
     */
    TRF_CHICAGO('2'),

    /**
     * Nasdaq Texas
     */
    NASDAQ_TEXAS('B'),

    /**
     * Nasdaq PSX
     */
    PSX('X');

    private static final OriginatingMarketCenterIdentifier[] BY_WIRE = new OriginatingMarketCenterIdentifier[256];

    static {
        for (OriginatingMarketCenterIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginatingMarketCenterIdentifier(char wire) {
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
    public static OriginatingMarketCenterIdentifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
