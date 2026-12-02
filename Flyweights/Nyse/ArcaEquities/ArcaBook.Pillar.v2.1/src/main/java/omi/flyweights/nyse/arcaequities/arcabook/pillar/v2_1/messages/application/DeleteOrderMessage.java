package omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_1.messages.application;

import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_1.enums.DeleteReasonCode;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_1.enums.OrderIdgtcIndicator;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_1.enums.Side;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_1.types.Codec;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_1.types.Flyweight;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_1.types.Message;

/**
 * Represents the DeleteOrderMessage message from the ArcaBook protocol.
 *
 * <p>
 * ArcaBook Delete Order Message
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
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 0;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 4;

    /**
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #orderIdgtcIndicator()} starts, from the message's start.
     */
    public static final int ORDER_IDGTC_INDICATOR_OFFSET = 17;

    /**
     * Where {@link #deleteReasonCode()} starts, from the message's start.
     */
    public static final int DELETE_REASON_CODE_OFFSET = 18;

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
     * This field represents the nanosecond offset from the time reference second in UTC time (EPOCH)
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field identifies the numerical representation of the symbol.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the symbol sequence number
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Order ID identifies a unique order.
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field indicates the side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * This field indicates the side of the order.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * This field specifies if Trade Order ID is a GTC order
     *
     * @return the value, or null when the protocol declares none for {@link #orderIdgtcIndicatorRaw()}
     */
    public OrderIdgtcIndicator orderIdgtcIndicator() {
        return OrderIdgtcIndicator.get(orderIdgtcIndicatorRaw());
    }

    /**
     * This field specifies if Trade Order ID is a GTC order
     *
     * @return the value as it was sent
     */
    public short orderIdgtcIndicatorRaw() {
        return (short) (buffer.getByte(offset + ORDER_IDGTC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Delete Reason
     *
     * @return the value, or null when the protocol declares none for {@link #deleteReasonCodeRaw()}
     */
    public DeleteReasonCode deleteReasonCode() {
        return DeleteReasonCode.get(deleteReasonCodeRaw());
    }

    /**
     * Delete Reason
     *
     * @return the value as it was sent
     */
    public short deleteReasonCodeRaw() {
        return (short) (buffer.getByte(offset + DELETE_REASON_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", orderId=").append(orderId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrderIdgtcIndicator orderIdgtcIndicator = orderIdgtcIndicator();
        if (orderIdgtcIndicator == null) {
            builder.append(", orderIdgtcIndicator=").append(orderIdgtcIndicatorRaw());
        }
        else {
            builder.append(", orderIdgtcIndicator=").append(orderIdgtcIndicator.name());
        }
        DeleteReasonCode deleteReasonCode = deleteReasonCode();
        if (deleteReasonCode == null) {
            builder.append(", deleteReasonCode=").append(deleteReasonCodeRaw());
        }
        else {
            builder.append(", deleteReasonCode=").append(deleteReasonCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
