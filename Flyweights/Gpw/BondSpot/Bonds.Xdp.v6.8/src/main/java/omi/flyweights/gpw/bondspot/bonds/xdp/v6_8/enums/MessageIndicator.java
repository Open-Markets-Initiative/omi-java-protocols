package omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums;

/**
 * Indicates the value of the fields 'Price' and 'YTM'
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageIndicator {

    /**
     * Fixing
     */
    FIXING('F'),

    /**
     * Trade
     */
    TRADE('T'),

    /**
     * Bid The Indicative Buy Price Or The Best Buy Quote Price Depending On The Field Level Of The Message
     */
    BID_THE_INDICATIVE_BUY_PRICE_OR_THE_BEST_BUY_QUOTE_PRICE_DEPENDING_ON_THE_FIELD_LEVEL_OF_THE_MESSAGE('K'),

    /**
     * Ask The Indicative Sell Price Or The Best Sell Quote Price Depending On The Field Level Of The Message
     */
    ASK_THE_INDICATIVE_SELL_PRICE_OR_THE_BEST_SELL_QUOTE_PRICE_DEPENDING_ON_THE_FIELD_LEVEL_OF_THE_MESSAGE('S');

    private static final MessageIndicator[] BY_WIRE = new MessageIndicator[256];

    static {
        for (MessageIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageIndicator(char wire) {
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
    public static MessageIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
