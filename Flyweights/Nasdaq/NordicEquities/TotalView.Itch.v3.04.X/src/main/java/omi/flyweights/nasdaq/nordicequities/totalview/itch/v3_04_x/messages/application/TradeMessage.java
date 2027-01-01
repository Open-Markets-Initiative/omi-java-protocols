package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.messages.application;

import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.enums.TradeType;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.types.Codec;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.types.Message;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.types.TextView;

/**
 * Represents the TradeMessage message from the TotalView protocol.
 *
 * <p>
 * Execution details for a match involving non displayable order types
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 10;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 18;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 19;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 23;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 27;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 31;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #participantIdBuyer()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_BUYER_OFFSET = 35;

    /**
     * Where {@link #participantIdSeller()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_SELLER_OFFSET = 39;

    private final TextView participantIdBuyerView = new TextView(4, (byte) ' ', false, true);

    private final TextView participantIdSellerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Nasdaq Nordic internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Unique reference number assigned to the new order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Where a non displayed order has been executed
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Where a non displayed order has been executed
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Total number of shares in the order
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order book id
     *
     * @return the value
     */
    public long orderBook() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day unique match number of this execution
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price at which the order execution occurred
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getIntBE(buffer, offset + TRADE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Mpid of the buyer, if public
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantIdBuyer() {
        return participantIdBuyerView.wrap(buffer, offset + PARTICIPANT_ID_BUYER_OFFSET);
    }

    /**
     * The Mpid of the buyer, if public
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdBuyerRaw() {
        return (Codec.getIntBE(buffer, offset + PARTICIPANT_ID_BUYER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The Mpid of the seller, if public
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantIdSeller() {
        return participantIdSellerView.wrap(buffer, offset + PARTICIPANT_ID_SELLER_OFFSET);
    }

    /**
     * The Mpid of the seller, if public
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdSellerRaw() {
        return (Codec.getIntBE(buffer, offset + PARTICIPANT_ID_SELLER_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", orderBook=").append(orderBook());
        builder.append(", matchNumber=").append(matchNumber());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", participantIdBuyer=").append(participantIdBuyer());
        builder.append(", participantIdSeller=").append(participantIdSeller());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
