package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Trade situation
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Designation {

    /**
     * Trade During Open Market
     */
    TRADE_DURING_OPEN_MARKET('1'),

    /**
     * Trade During Opening Auction
     */
    TRADE_DURING_OPENING_AUCTION('2'),

    /**
     * Trade During Closing Auction
     */
    TRADE_DURING_CLOSING_AUCTION('3'),

    /**
     * Trade During Volatility Auction
     */
    TRADE_DURING_VOLATILITY_AUCTION('4'),

    /**
     * Trade During Manual Auction
     */
    TRADE_DURING_MANUAL_AUCTION('5'),

    /**
     * Trade During Opening Auction Extension
     */
    TRADE_DURING_OPENING_AUCTION_EXTENSION('6'),

    /**
     * Trade During Closing Auction Extension
     */
    TRADE_DURING_CLOSING_AUCTION_EXTENSION('7'),

    /**
     * Trade During Tal Period
     */
    TRADE_DURING_TAL_PERIOD('8'),

    /**
     * Trade In Spain At Mid Dark Book
     */
    TRADE_IN_SPAIN_AT_MID_DARK_BOOK('C');

    private static final Designation[] BY_WIRE = new Designation[256];

    static {
        for (Designation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Designation(char wire) {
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
    public static Designation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
