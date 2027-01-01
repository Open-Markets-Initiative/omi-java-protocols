package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.enums.CancelRejectedReason;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Message;

/**
 * Represents the CancelRejectedMessage message from the OrderEntry protocol.
 *
 * <p>
 * A cancel request has been rejected
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Rejected Message";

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
     * Where {@link #cancelRejectedReason()} starts, from the message's start.
     */
    public static final int CANCEL_REJECTED_REASON_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelRejectedMessage() {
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
     * The reason the cancel was rejected
     *
     * @return the value, or null when the protocol declares none for {@link #cancelRejectedReasonRaw()}
     */
    public CancelRejectedReason cancelRejectedReason() {
        return CancelRejectedReason.get(cancelRejectedReasonRaw());
    }

    /**
     * The reason the cancel was rejected
     *
     * @return the value as it was sent
     */
    public int cancelRejectedReasonRaw() {
        return Codec.getShortBE(buffer, offset + CANCEL_REJECTED_REASON_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", userRefNum=").append(userRefNum());
        CancelRejectedReason cancelRejectedReason = cancelRejectedReason();
        if (cancelRejectedReason == null) {
            builder.append(", cancelRejectedReason=").append(cancelRejectedReasonRaw());
        }
        else {
            builder.append(", cancelRejectedReason=").append(cancelRejectedReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
