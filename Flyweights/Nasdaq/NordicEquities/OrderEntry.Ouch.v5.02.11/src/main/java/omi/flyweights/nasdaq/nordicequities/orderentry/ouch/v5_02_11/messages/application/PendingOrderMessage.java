package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums.PendingOrderReason;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Message;

/**
 * Represents the PendingOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * An order is pending while the system processes it
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PendingOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Pending Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 8;

    /**
     * Where {@link #pendingOrderReason()} starts, from the message's start.
     */
    public static final int PENDING_ORDER_REASON_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PendingOrderMessage() {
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
     * Reason the order is pending
     *
     * @return the value, or null when the protocol declares none for {@link #pendingOrderReasonRaw()}
     */
    public PendingOrderReason pendingOrderReason() {
        return PendingOrderReason.get(pendingOrderReasonRaw());
    }

    /**
     * Reason the order is pending
     *
     * @return the value as it was sent
     */
    public char pendingOrderReasonRaw() {
        return (char) (buffer.getByte(offset + PENDING_ORDER_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", userRefNum=").append(userRefNum());
        PendingOrderReason pendingOrderReason = pendingOrderReason();
        if (pendingOrderReason == null) {
            builder.append(", pendingOrderReason=").append(pendingOrderReasonRaw());
        }
        else {
            builder.append(", pendingOrderReason=").append(pendingOrderReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
