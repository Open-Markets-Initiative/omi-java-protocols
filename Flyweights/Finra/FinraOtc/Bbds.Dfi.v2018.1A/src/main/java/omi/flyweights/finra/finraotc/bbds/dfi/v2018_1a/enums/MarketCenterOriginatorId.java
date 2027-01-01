package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * This field indicates the market center or system that originated the message that follows
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenterOriginatorId {

    /**
     * Market Center Independent
     */
    MARKET_CENTER_INDEPENDENT('E'),

    /**
     * OTC Bulletin Board
     */
    OTC_BULLETIN_BOARD('U'),

    /**
     * Used for specific Market System Events only
     */
    NASDAQ_OMX_MARKET_SYSTEM('Q');

    private static final MarketCenterOriginatorId[] BY_WIRE = new MarketCenterOriginatorId[256];

    static {
        for (MarketCenterOriginatorId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCenterOriginatorId(char wire) {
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
    public static MarketCenterOriginatorId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
