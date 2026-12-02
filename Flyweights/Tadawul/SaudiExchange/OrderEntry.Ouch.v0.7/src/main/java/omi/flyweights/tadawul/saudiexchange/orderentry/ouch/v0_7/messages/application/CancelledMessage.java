package omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.messages.application;

import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.enums.CancelledReason;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.types.Codec;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.types.Flyweight;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.types.Message;

/**
 * Represents the CancelledMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent by the exchange when an order is cancelled or reduced. May be sent in response to a Cancel Order or Replace Order request, or unsolicited
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancelled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 12;

    /**
     * Where {@link #cancelledReason()} starts, from the message's start.
     */
    public static final int CANCELLED_REASON_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelledMessage() {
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
     * Timestamp reflected as number of nanoseconds past midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Token must be unique for each OUCH user per trading cycle
     *
     * @return the value
     */
    public long orderToken() {
        return Codec.getIntBE(buffer, offset + ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of shares. Maximum value 9223372036854775807
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Reason the order was cancelled. See enum for Cancel Order, unsolicited and Replace Order response codes
     *
     * @return the value, or null when the protocol declares none for {@link #cancelledReasonRaw()}
     */
    public CancelledReason cancelledReason() {
        return CancelledReason.get(cancelledReasonRaw());
    }

    /**
     * Reason the order was cancelled. See enum for Cancel Order, unsolicited and Replace Order response codes
     *
     * @return the value as it was sent
     */
    public char cancelledReasonRaw() {
        return (char) (buffer.getByte(offset + CANCELLED_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        CancelledReason cancelledReason = cancelledReason();
        if (cancelledReason == null) {
            builder.append(", cancelledReason=").append(cancelledReasonRaw());
        }
        else {
            builder.append(", cancelledReason=").append(cancelledReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
