package omi.euronext.optiq.streamproregulatory.sbe.v6_67.enums;

import java.util.Optional;

/**
 * channelType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ChannelType {

    /**
     * Full_Order_Book_Order_Update_message
     */
    FULL_ORDER_BOOK_ORDER_UPDATEMESSAGE((short) 1, "Full_Order_Book_Order_Update_message"),

    /**
     * Full_Order_Book_Market_Update_message
     */
    FULL_ORDER_BOOK_MARKET_UPDATEMESSAGE((short) 2, "Full_Order_Book_Market_Update_message"),

    /**
     * Indices_and_referential_channel
     */
    INDICESANDREFERENTIALCHANNEL((short) 3, "Indices_and_referential_channel"),

    /**
     * Trades_and_referential_channel
     */
    TRADESANDREFERENTIALCHANNEL((short) 4, "Trades_and_referential_channel"),

    /**
     * Best_Bid_and_Best_Offer_channel
     */
    BEST_BIDAND_BEST_OFFERCHANNEL((short) 5, "Best_Bid_and_Best_Offer_channel"),

    /**
     * APA_SI_Quotes_channel
     */
    APASI_QUOTESCHANNEL((short) 6, "APA_SI_Quotes_channel"),

    /**
     * APA_Trade_Publication_channel
     */
    APA_TRADE_PUBLICATIONCHANNEL((short) 7, "APA_Trade_Publication_channel"),

    /**
     * Synapse_Trades_channel
     */
    SYNAPSE_TRADESCHANNEL((short) 8, "Synapse_Trades_channel"),

    /**
     * Block_channel
     */
    BLOCKCHANNEL((short) 9, "Block_channel"),

    /**
     * channelType
     */
    NO_VALUE((short) 255, "channelType");

    private final short wire;

    private final String description;

    ChannelType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ChannelType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(FULL_ORDER_BOOK_ORDER_UPDATEMESSAGE);
            case 2 -> Optional.of(FULL_ORDER_BOOK_MARKET_UPDATEMESSAGE);
            case 3 -> Optional.of(INDICESANDREFERENTIALCHANNEL);
            case 4 -> Optional.of(TRADESANDREFERENTIALCHANNEL);
            case 5 -> Optional.of(BEST_BIDAND_BEST_OFFERCHANNEL);
            case 6 -> Optional.of(APASI_QUOTESCHANNEL);
            case 7 -> Optional.of(APA_TRADE_PUBLICATIONCHANNEL);
            case 8 -> Optional.of(SYNAPSE_TRADESCHANNEL);
            case 9 -> Optional.of(BLOCKCHANNEL);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
