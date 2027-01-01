package omi.euronext.optiq.streampro.sbe.v6_69.enums;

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
    FULL_ORDER_BOOK_ORDER_UPDATE_MESSAGE((short) 1, "Full_Order_Book_Order_Update_message"),

    /**
     * Full_Order_Book_Market_Update_message
     */
    FULL_ORDER_BOOK_MARKET_UPDATE_MESSAGE((short) 2, "Full_Order_Book_Market_Update_message"),

    /**
     * Indices_and_referential_channel
     */
    INDICES_AND_REFERENTIAL_CHANNEL((short) 3, "Indices_and_referential_channel"),

    /**
     * Trades_and_referential_channel
     */
    TRADES_AND_REFERENTIAL_CHANNEL((short) 4, "Trades_and_referential_channel"),

    /**
     * Best_Bid_and_Best_Offer_channel
     */
    BEST_BID_AND_BEST_OFFER_CHANNEL((short) 5, "Best_Bid_and_Best_Offer_channel"),

    /**
     * APA_SI_Quotes_channel
     */
    APA_SI_QUOTES_CHANNEL((short) 6, "APA_SI_Quotes_channel"),

    /**
     * APA_Trade_Publication_channel
     */
    APA_TRADE_PUBLICATION_CHANNEL((short) 7, "APA_Trade_Publication_channel"),

    /**
     * Synapse_Trades_channel
     */
    SYNAPSE_TRADES_CHANNEL((short) 8, "Synapse_Trades_channel"),

    /**
     * Block_channel
     */
    BLOCK_CHANNEL((short) 9, "Block_channel"),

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
            case 1 -> Optional.of(FULL_ORDER_BOOK_ORDER_UPDATE_MESSAGE);
            case 2 -> Optional.of(FULL_ORDER_BOOK_MARKET_UPDATE_MESSAGE);
            case 3 -> Optional.of(INDICES_AND_REFERENTIAL_CHANNEL);
            case 4 -> Optional.of(TRADES_AND_REFERENTIAL_CHANNEL);
            case 5 -> Optional.of(BEST_BID_AND_BEST_OFFER_CHANNEL);
            case 6 -> Optional.of(APA_SI_QUOTES_CHANNEL);
            case 7 -> Optional.of(APA_TRADE_PUBLICATION_CHANNEL);
            case 8 -> Optional.of(SYNAPSE_TRADES_CHANNEL);
            case 9 -> Optional.of(BLOCK_CHANNEL);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
