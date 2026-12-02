package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.types.Message;

/**
 * Represents the ReplacePendingMessage message from the OrderEntry protocol.
 *
 * <p>
 * A replace request cannot be applied immediately
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplacePendingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replace Pending Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #origUserRefNum()} starts, from the message's start.
     */
    public static final int ORIG_USER_REF_NUM_OFFSET = 8;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 12;

    /**
     * Where {@link #replacePendingReason()} starts, from the message's start.
     */
    public static final int REPLACE_PENDING_REASON_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplacePendingMessage() {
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
     * Sequence number of the order being replaced
     *
     * @return the value
     */
    public long origUserRefNum() {
        return Codec.getIntBE(buffer, offset + ORIG_USER_REF_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * @return the character
     */
    public char replacePendingReason() {
        return (char) (buffer.getByte(offset + REPLACE_PENDING_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", origUserRefNum=").append(origUserRefNum());
        builder.append(", userRefNum=").append(userRefNum());
        builder.append(", replacePendingReason=").append(replacePendingReason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
