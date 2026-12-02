package omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_14.messages.application;

import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_14.enums.AuctionType;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_14.enums.ImbalanceSideIndicator;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_14.enums.OrderBookType;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_14.types.Codec;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_14.types.Flyweight;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_14.types.Message;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_14.types.TextView;

/**
 * Represents the AuctionUpdateMessage message from the MulticastFullDepth protocol.
 *
 * <p>
 * Disseminates price and size information and Composite Market bid and offer prices during Opening Call, Closing Call, and reopening call (halt). Auction Update messages are sent during an auction period, unless in a delayed closing.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 9;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 23;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #imbalanceQuantity()} starts, from the message's start.
     */
    public static final int IMBALANCE_QUANTITY_OFFSET = 32;

    /**
     * Where {@link #imbalanceSideIndicator()} starts, from the message's start.
     */
    public static final int IMBALANCE_SIDE_INDICATOR_OFFSET = 36;

    /**
     * Where {@link #matchedShares()} starts, from the message's start.
     */
    public static final int MATCHED_SHARES_OFFSET = 37;

    /**
     * Where {@link #indicativePrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #indicativePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #auctionOnlyPrice()} starts, from the message's start.
     */
    public static final int AUCTION_ONLY_PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #auctionOnlyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_ONLY_PRICE_DECIMALS = 4;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionUpdateMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Order book to which the trading status applies.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Order book to which the trading status applies.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Symbol (right padded with spaces).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Type of auction.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Type of auction.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Midpoint of the BBO, or NLSP if entering a delayed closing (trading status 'M'). Not used ($0.00) for Opening Call and reopening call.
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * The size of the auction unmatched shares at the Reference Price (for the Closing Call). The size of the auction unmatched shares at the Indicative Price (for the Opening Call and reopening call).
     *
     * @return the value
     */
    public long imbalanceQuantity() {
        return Codec.getIntLE(buffer, offset + IMBALANCE_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The side of the auction imbalance at the Reference Price (for the Closing Call). The side of the auction imbalance at the Indicative Price (for the Opening Call and reopening call).
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceSideIndicatorRaw()}
     */
    public ImbalanceSideIndicator imbalanceSideIndicator() {
        return ImbalanceSideIndicator.get(imbalanceSideIndicatorRaw());
    }

    /**
     * The side of the auction imbalance at the Reference Price (for the Closing Call). The side of the auction imbalance at the Indicative Price (for the Opening Call and reopening call).
     *
     * @return the value as it was sent
     */
    public char imbalanceSideIndicatorRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The matched shares at the Reference Price (for the Closing Call). The matched shares at the Indicative Price (for the Opening Call and reopening).
     *
     * @return the value
     */
    public long matchedShares() {
        return Codec.getIntLE(buffer, offset + MATCHED_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price at which the auction book and the continuous book would match.
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_PRICE_DECIMALS
     */
    public long indicativePrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_PRICE_OFFSET);
    }

    /**
     * For the Closing Call: Price at which the Closing Call Book would match using only eligible auction orders. Not used for the Opening Call and reopening call.
     *
     * @return the raw integer, the value times ten to the power of AUCTION_ONLY_PRICE_DECIMALS
     */
    public long auctionOnlyPrice() {
        return Codec.getLongLE(buffer, offset + AUCTION_ONLY_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        builder.append(", symbol=").append(symbol());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", referencePrice=").append(Long.toUnsignedString(referencePrice()));
        builder.append(", imbalanceQuantity=").append(imbalanceQuantity());
        ImbalanceSideIndicator imbalanceSideIndicator = imbalanceSideIndicator();
        if (imbalanceSideIndicator == null) {
            builder.append(", imbalanceSideIndicator=").append(imbalanceSideIndicatorRaw());
        }
        else {
            builder.append(", imbalanceSideIndicator=").append(imbalanceSideIndicator.name());
        }
        builder.append(", matchedShares=").append(matchedShares());
        builder.append(", indicativePrice=").append(Long.toUnsignedString(indicativePrice()));
        builder.append(", auctionOnlyPrice=").append(Long.toUnsignedString(auctionOnlyPrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
