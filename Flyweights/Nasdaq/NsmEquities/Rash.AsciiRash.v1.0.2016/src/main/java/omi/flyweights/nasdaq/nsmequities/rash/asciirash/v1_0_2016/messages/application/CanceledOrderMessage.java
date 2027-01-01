package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application;

import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.enums.CancelReason;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Codec;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Message;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.TextView;

/**
 * Represents the CanceledOrderMessage message from the Rash protocol.
 *
 * <p>
 * A Canceled Order Message informs you that an order has been reduced or canceled. Canceled shares reflect the number of shares that are out.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CanceledOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Canceled Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #orderTokenClientOrderId()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 14;

    /**
     * Where {@link #cancelReason()} starts, from the message's start.
     */
    public static final int CANCEL_REASON_OFFSET = 20;

    private final TextView orderTokenClientOrderIdView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CanceledOrderMessage() {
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
     * Token must be day unique for each RASH port account.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderTokenClientOrderId() {
        return orderTokenClientOrderIdView.wrap(buffer, offset + ORDER_TOKEN_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Specify zero to cancel the order; otherwise the new intended order size.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long shares() {
        return Codec.getDigits(buffer, offset + SHARES_OFFSET, 6);
    }

    /**
     * The reason the order was reduced or canceled. See Cancel Order Reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #cancelReasonRaw()}
     */
    public CancelReason cancelReason() {
        return CancelReason.get(cancelReasonRaw());
    }

    /**
     * The reason the order was reduced or canceled. See Cancel Order Reasons.
     *
     * @return the value as it was sent
     */
    public char cancelReasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderTokenClientOrderId=").append(orderTokenClientOrderId());
        builder.append(", shares=");
        Codec.appendText(builder, buffer, offset + SHARES_OFFSET, 6);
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
