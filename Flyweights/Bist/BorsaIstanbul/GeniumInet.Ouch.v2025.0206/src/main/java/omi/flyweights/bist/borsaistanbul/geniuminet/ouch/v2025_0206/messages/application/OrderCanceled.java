package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.Reason;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.Side;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Message;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.TextView;

/**
 * Represents the OrderCanceled message from the GeniumInet protocol.
 *
 * <p>
 * Informs that an order has been canceled. This could be acknowledging a Cancel Order message, or the result of system cancellation. Order Canceled messages are sent when orders are suspended due to connection loss; more than one Order Canceled message may be received for the same order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCanceled extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Canceled";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 22;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 26;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 27;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 35;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCanceled() {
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
     * UNIX time (number of nanoseconds since 1970-01-01 00:00:00 UTC)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long nanoseconds() {
        return Codec.getLongBE(buffer, offset + NANOSECONDS_OFFSET);
    }

    /**
     * Client-generated order identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * Order book identifier
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Order side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The identifier assigned to the order by the system
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * System change reason code for the cancellation
     *
     * @return the value, or null when the protocol declares none for {@link #reasonRaw()}
     */
    public Reason reason() {
        return Reason.get(reasonRaw());
    }

    /**
     * System change reason code for the cancellation
     *
     * @return the value as it was sent
     */
    public short reasonRaw() {
        return (short) (buffer.getByte(offset + REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderToken=").append(orderToken());
        builder.append(", orderBookId=").append(orderBookId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        Reason reason = reason();
        if (reason == null) {
            builder.append(", reason=").append(reasonRaw());
        }
        else {
            builder.append(", reason=").append(reason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
