package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.messages.application;

import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.enums.RejectReason;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.types.Message;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.types.TextView;

/**
 * Represents the RejectedOrderMessage message from the Rash protocol.
 *
 * <p>
 * A Rejected Order Message may be sent in response to an Enter Order Message if the order cannot be accepted at this time. The Token of a rejected order cannot be re-used.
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
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #orderTokenClientOrderId()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #rejectReason()} starts, from the message's start.
     */
    public static final int REJECT_REASON_OFFSET = 14;

    private final TextView orderTokenClientOrderIdView = new TextView(14, (byte) ' ', false, true);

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
     * See Rejected Order Reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #rejectReasonRaw()}
     */
    public RejectReason rejectReason() {
        return RejectReason.get(rejectReasonRaw());
    }

    /**
     * See Rejected Order Reasons.
     *
     * @return the value as it was sent
     */
    public char rejectReasonRaw() {
        return (char) (buffer.getByte(offset + REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderTokenClientOrderId=").append(orderTokenClientOrderId());
        RejectReason rejectReason = rejectReason();
        if (rejectReason == null) {
            builder.append(", rejectReason=").append(rejectReasonRaw());
        }
        else {
            builder.append(", rejectReason=").append(rejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
