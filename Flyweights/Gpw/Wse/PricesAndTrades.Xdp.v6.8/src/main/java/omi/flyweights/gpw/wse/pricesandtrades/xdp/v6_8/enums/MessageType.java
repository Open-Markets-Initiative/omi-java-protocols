package omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Trade full information message is sent each time a trade or a cancellation of a trade has occurred
     */
    TRADE_FULL_INFORMATION_MESSAGE(240),

    /**
     * The Price update message contains a bid price or an ask price in case of alternative indicative price (AIP), or the modification of the last reference price on a given instrument
     */
    PRICE_UPDATE_MESSAGE(241),

    /**
     * A trade publication message is sent by the reporting system whenever a trade is reported
     */
    TRADE_PUBLICATION_MESSAGE(243),

    /**
     * An Auction Summary message summarizes an instrument's opening or auction trades
     */
    AUCTION_SUMMARY_MESSAGE(245),

    /**
     * This message contains the Volume-Weighted Average Price for an instrument, along with few statistical information related to the cumulated traded value and volume
     */
    VWAP_CLOSING_PRICE_MESSAGE(247);

    private static final MessageType[] VALUES = values();

    private final int wire;

    MessageType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(int wire) {
        for (MessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
