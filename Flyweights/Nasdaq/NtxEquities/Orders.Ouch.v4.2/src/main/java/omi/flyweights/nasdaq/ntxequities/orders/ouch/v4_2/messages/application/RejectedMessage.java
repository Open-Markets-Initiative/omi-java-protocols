package omi.flyweights.nasdaq.ntxequities.orders.ouch.v4_2.messages.application;

import omi.flyweights.nasdaq.ntxequities.orders.ouch.v4_2.enums.RejectedReason;
import omi.flyweights.nasdaq.ntxequities.orders.ouch.v4_2.types.Codec;
import omi.flyweights.nasdaq.ntxequities.orders.ouch.v4_2.types.Flyweight;
import omi.flyweights.nasdaq.ntxequities.orders.ouch.v4_2.types.Message;
import omi.flyweights.nasdaq.ntxequities.orders.ouch.v4_2.types.TextView;

/**
 * Represents the RejectedMessage message from the Orders protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 23;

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
    public static final int REJECTED_REASON_OFFSET = 22;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectedMessage() {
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
     * Timestamp – reflected as the number of nanoseconds past midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * As described above in Data Types. You can put any information you like. Token must be day-unique for each OUCH account.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * The reason the order was rejected. See currently supported Rejected Order Reasons below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
     *
     * @return the value, or null when the protocol declares none for {@link #rejectedReasonRaw()}
     */
    public RejectedReason rejectedReason() {
        return RejectedReason.get(rejectedReasonRaw());
    }

    /**
     * The reason the order was rejected. See currently supported Rejected Order Reasons below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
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
