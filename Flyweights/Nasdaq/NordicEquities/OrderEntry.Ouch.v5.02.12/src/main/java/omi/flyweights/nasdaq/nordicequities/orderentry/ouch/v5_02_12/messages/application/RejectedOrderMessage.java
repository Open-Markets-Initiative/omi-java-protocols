package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.enums.RejectedOrderReason;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Message;

/**
 * Represents the RejectedOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * An order has been rejected
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RejectedOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rejected Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 8;

    /**
     * Where {@link #rejectedOrderReason()} starts, from the message's start.
     */
    public static final int REJECTED_ORDER_REASON_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectedOrderMessage() {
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
     * Nanoseconds past midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Sequence number, unique and strictly increasing for the day
     *
     * @return the value
     */
    public long userRefNum() {
        return Codec.getIntBE(buffer, offset + USER_REF_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The reason the order was rejected
     *
     * @return the value, or null when the protocol declares none for {@link #rejectedOrderReasonRaw()}
     */
    public RejectedOrderReason rejectedOrderReason() {
        return RejectedOrderReason.get(rejectedOrderReasonRaw());
    }

    /**
     * The reason the order was rejected
     *
     * @return the value as it was sent
     */
    public int rejectedOrderReasonRaw() {
        return Codec.getShortBE(buffer, offset + REJECTED_ORDER_REASON_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", userRefNum=").append(userRefNum());
        RejectedOrderReason rejectedOrderReason = rejectedOrderReason();
        if (rejectedOrderReason == null) {
            builder.append(", rejectedOrderReason=").append(rejectedOrderReasonRaw());
        }
        else {
            builder.append(", rejectedOrderReason=").append(rejectedOrderReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
