package omi.flyweights.txse.txseequities.feed.rake.v1_1.messages.application;

import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Codec;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Flyweight;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Message;

/**
 * Represents the DeleteOrderMessage message from the Feed protocol.
 *
 * <p>
 * Details for an order deleted in its entirety from the TXSE book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeleteOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeleteOrderMessage() {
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
     * Transaction time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Symbol identifier
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Order identifier
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", orderId=").append(orderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
