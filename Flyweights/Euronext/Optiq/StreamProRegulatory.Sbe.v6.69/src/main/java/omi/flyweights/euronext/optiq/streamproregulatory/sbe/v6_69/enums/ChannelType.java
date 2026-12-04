package omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_69.enums;

/**
 * channelType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ChannelType {

    /**
     * Full_Order_Book_Order_Update_message
     */
    FULL_ORDER_BOOK_ORDER_UPDATEMESSAGE((short) 1),

    /**
     * Full_Order_Book_Market_Update_message
     */
    FULL_ORDER_BOOK_MARKET_UPDATEMESSAGE((short) 2),

    /**
     * Indices_and_referential_channel
     */
    INDICESANDREFERENTIALCHANNEL((short) 3),

    /**
     * Trades_and_referential_channel
     */
    TRADESANDREFERENTIALCHANNEL((short) 4),

    /**
     * Best_Bid_and_Best_Offer_channel
     */
    BEST_BIDAND_BEST_OFFERCHANNEL((short) 5),

    /**
     * APA_SI_Quotes_channel
     */
    APASI_QUOTESCHANNEL((short) 6),

    /**
     * APA_Trade_Publication_channel
     */
    APA_TRADE_PUBLICATIONCHANNEL((short) 7),

    /**
     * Synapse_Trades_channel
     */
    SYNAPSE_TRADESCHANNEL((short) 8),

    /**
     * Block_channel
     */
    BLOCKCHANNEL((short) 9),

    /**
     * channelType
     */
    NO_VALUE((short) 255);

    private static final ChannelType[] BY_WIRE = new ChannelType[256];

    static {
        for (ChannelType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ChannelType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ChannelType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
