package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.messages.application;

import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.enums.CancelOrderReason;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.Codec;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.Message;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.TextView;

/**
 * Represents the CanceledMessage message from the Orders protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CanceledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Canceled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #decrementShares()} starts, from the message's start.
     */
    public static final int DECREMENT_SHARES_OFFSET = 22;

    /**
     * Where {@link #cancelOrderReason()} starts, from the message's start.
     */
    public static final int CANCEL_ORDER_REASON_OFFSET = 26;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CanceledMessage() {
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
     * As described above in Data Types. You can put any information you like. Token must be day- unique for each OUCH account.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * The number of shares just decremented from the order. This number is incremental, not cumulative.
     *
     * @return the value
     */
    public long decrementShares() {
        return Codec.getIntBE(buffer, offset + DECREMENT_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reason the order was reduced or canceled. See currently supported Cancel Order Reasons below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
     *
     * @return the value, or null when the protocol declares none for {@link #cancelOrderReasonRaw()}
     */
    public CancelOrderReason cancelOrderReason() {
        return CancelOrderReason.get(cancelOrderReasonRaw());
    }

    /**
     * Reason the order was reduced or canceled. See currently supported Cancel Order Reasons below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
     *
     * @return the value as it was sent
     */
    public char cancelOrderReasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_ORDER_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        builder.append(", decrementShares=").append(decrementShares());
        CancelOrderReason cancelOrderReason = cancelOrderReason();
        if (cancelOrderReason == null) {
            builder.append(", cancelOrderReason=").append(cancelOrderReasonRaw());
        }
        else {
            builder.append(", cancelOrderReason=").append(cancelOrderReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
