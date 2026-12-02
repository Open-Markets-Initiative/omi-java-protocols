package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.enums.CancelPendingReason;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.types.Message;

/**
 * Represents the CancelPendingMessage message from the OrderEntry protocol.
 *
 * <p>
 * A cancel request cannot be applied immediately
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelPendingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Pending Message";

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
     * Where {@link #cancelPendingReason()} starts, from the message's start.
     */
    public static final int CANCEL_PENDING_REASON_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelPendingMessage() {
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
     * Reason the order was pended
     *
     * @return the value, or null when the protocol declares none for {@link #cancelPendingReasonRaw()}
     */
    public CancelPendingReason cancelPendingReason() {
        return CancelPendingReason.get(cancelPendingReasonRaw());
    }

    /**
     * Reason the order was pended
     *
     * @return the value as it was sent
     */
    public char cancelPendingReasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_PENDING_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", userRefNum=").append(userRefNum());
        CancelPendingReason cancelPendingReason = cancelPendingReason();
        if (cancelPendingReason == null) {
            builder.append(", cancelPendingReason=").append(cancelPendingReasonRaw());
        }
        else {
            builder.append(", cancelPendingReason=").append(cancelPendingReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
