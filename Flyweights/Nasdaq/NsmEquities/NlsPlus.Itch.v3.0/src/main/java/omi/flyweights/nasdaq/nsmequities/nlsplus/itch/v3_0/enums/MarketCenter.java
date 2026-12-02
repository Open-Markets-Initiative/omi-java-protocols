package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums;

/**
 * Denotes the Nasdaq market system that generated the original trade report message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenter {

    /**
     * Nasdaq execution system
     */
    NASDAQ('Q'),

    /**
     * Nasdaq/FINRA Trade Reporting Facility (TRF)
     */
    TRF_CARTERET('L'),

    /**
     * Nasdaq/FINRA Trade Reporting Facility (TRF) Chicago
     */
    TRF_CHICAGO('2');

    private static final MarketCenter[] BY_WIRE = new MarketCenter[256];

    static {
        for (MarketCenter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCenter(char wire) {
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
    public static MarketCenter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
