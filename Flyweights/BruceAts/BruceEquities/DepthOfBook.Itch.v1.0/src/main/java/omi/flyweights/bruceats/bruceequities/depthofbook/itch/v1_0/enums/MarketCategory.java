package omi.flyweights.bruceats.bruceequities.depthofbook.itch.v1_0.enums;

/**
 * Indicates Listing market or listing market tier for the issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCategory {

    /**
     * NYSE American
     */
    NYSE_AMERICAN('A'),

    /**
     * NYSE
     */
    NYSE('N'),

    /**
     * NYSE ARCA
     */
    NYSE_ARCA('P'),

    /**
     * NASDAQ
     */
    NASDAQ('Q'),

    /**
     * Investors’ Exchange LLC
     */
    INVESTORS_EXCHANGE_LLC('V'),

    /**
     * CBOE BZX Exchange
     */
    CBOE_BZX_EXCHANGE('Z'),

    /**
     * Not available
     */
    NOT_AVAILABLE(' ');

    private static final MarketCategory[] BY_WIRE = new MarketCategory[256];

    static {
        for (MarketCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCategory(char wire) {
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
    public static MarketCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
