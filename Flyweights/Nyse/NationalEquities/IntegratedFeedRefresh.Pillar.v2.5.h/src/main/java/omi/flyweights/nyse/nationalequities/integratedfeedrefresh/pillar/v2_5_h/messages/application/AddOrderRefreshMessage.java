package omi.flyweights.nyse.nationalequities.integratedfeedrefresh.pillar.v2_5_h.messages.application;

import omi.flyweights.nyse.nationalequities.integratedfeedrefresh.pillar.v2_5_h.enums.Side;
import omi.flyweights.nyse.nationalequities.integratedfeedrefresh.pillar.v2_5_h.types.Codec;
import omi.flyweights.nyse.nationalequities.integratedfeedrefresh.pillar.v2_5_h.types.Flyweight;
import omi.flyweights.nyse.nationalequities.integratedfeedrefresh.pillar.v2_5_h.types.Message;
import omi.flyweights.nyse.nationalequities.integratedfeedrefresh.pillar.v2_5_h.types.TextView;

/**
 * Represents the AddOrderRefreshMessage message from the IntegratedFeedRefresh protocol.
 *
 * <p>
 * The Add Order Refresh message can be sent in either of two contexts: refresh response or symbol refresh.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderRefreshMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Refresh Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 4;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 8;

    /**
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 24;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 28;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 32;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 33;

    private final TextView firmIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderRefreshMessage() {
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
     * The time when this msg was generated in the order book, in secs since 1/1/1970 00:00:00 UTC
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The nanosecond offset from the Source Time
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the symbol in the Symbol Index msg
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The sequence number of this message in the set of all messages for this symbol
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID assigned by the matching engine to this order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * The order price. Use the Price scale from the symbol-mapping index.
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The order quantity in shares.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The side of the order (Buy/sell).
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The side of the order (Buy/sell).
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The participant's firm ID, or blanks if firm ID was not specified OR if the order is not marked as attributed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * The participant's firm ID, or blanks if firm ID was not specified OR if the order is not marked as attributed.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + FIRM_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", firmId=").append(firmId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
