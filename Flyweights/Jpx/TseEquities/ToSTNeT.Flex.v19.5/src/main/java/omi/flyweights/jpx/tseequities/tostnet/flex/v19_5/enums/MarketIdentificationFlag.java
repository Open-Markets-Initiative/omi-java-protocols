package omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.enums;

/**
 * Indicates the flag for identifying ToSTNeT market.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketIdentificationFlag {

    /**
     * Single Issue Transaction
     */
    SINGLE_ISSUE_TRANSACTION('1'),

    /**
     * Basket Transaction
     */
    BASKET_TRANSACTION('2'),

    /**
     * Closing Price Transaction
     */
    CLOSING_PRICE_TRANSACTION('3');

    private static final MarketIdentificationFlag[] BY_WIRE = new MarketIdentificationFlag[256];

    static {
        for (MarketIdentificationFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketIdentificationFlag(char wire) {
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
    public static MarketIdentificationFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
