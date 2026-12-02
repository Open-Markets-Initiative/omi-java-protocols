package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application;

import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums.RejectedReason;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Codec;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Flyweight;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Message;

/**
 * Represents the RejectedOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * Rejected order message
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
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #rejectedReason()} starts, from the message's start.
     */
    public static final int REJECTED_REASON_OFFSET = 12;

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
     * Number of nanoseconds past midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Token must be unique for each Ouch user per trading cycle
     *
     * @return the value
     */
    public long orderToken() {
        return Codec.getIntBE(buffer, offset + ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The reason the order was rejected
     *
     * @return the value, or null when the protocol declares none for {@link #rejectedReasonRaw()}
     */
    public RejectedReason rejectedReason() {
        return RejectedReason.get(rejectedReasonRaw());
    }

    /**
     * The reason the order was rejected
     *
     * @return the value as it was sent
     */
    public char rejectedReasonRaw() {
        return (char) (buffer.getByte(offset + REJECTED_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        RejectedReason rejectedReason = rejectedReason();
        if (rejectedReason == null) {
            builder.append(", rejectedReason=").append(rejectedReasonRaw());
        }
        else {
            builder.append(", rejectedReason=").append(rejectedReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
