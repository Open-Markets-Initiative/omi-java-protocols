package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.enums.CancelReason;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.types.Message;

/**
 * Represents the CancelledOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * An order has been reduced or cancelled
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelledOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancelled Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 8;

    /**
     * Where {@link #decrementQuantity()} starts, from the message's start.
     */
    public static final int DECREMENT_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #cancelReason()} starts, from the message's start.
     */
    public static final int CANCEL_REASON_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelledOrderMessage() {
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
     * Quantity just decremented from the order
     *
     * @return the value
     */
    public long decrementQuantity() {
        return Codec.getIntBE(buffer, offset + DECREMENT_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reason the order was reduced or cancelled
     *
     * @return the value, or null when the protocol declares none for {@link #cancelReasonRaw()}
     */
    public CancelReason cancelReason() {
        return CancelReason.get(cancelReasonRaw());
    }

    /**
     * Reason the order was reduced or cancelled
     *
     * @return the value as it was sent
     */
    public char cancelReasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", userRefNum=").append(userRefNum());
        builder.append(", decrementQuantity=").append(decrementQuantity());
        CancelReason cancelReason = cancelReason();
        if (cancelReason == null) {
            builder.append(", cancelReason=").append(cancelReasonRaw());
        }
        else {
            builder.append(", cancelReason=").append(cancelReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
