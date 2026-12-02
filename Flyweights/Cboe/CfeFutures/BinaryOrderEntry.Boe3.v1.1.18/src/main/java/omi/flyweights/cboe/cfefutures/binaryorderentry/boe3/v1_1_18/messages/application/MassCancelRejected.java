package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.enums.MassCancelRejectReason;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.TextView;

/**
 * Represents the MassCancelRejected message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Mass Cancel Rejected message is sent in response to a Mass Cancel Order message to indicate that the mass cancellation cannot occur
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelRejected extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Rejected";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 89;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 8;

    /**
     * Where {@link #massCancelRejectReason()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECT_REASON_OFFSET = 28;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 29;

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelRejected() {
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
     * The time the event occurred in the CFE Matching Engine (not the time the message was sent)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * User-defined identifier of the mass cancel or purge request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView massCancelId() {
        return massCancelIdView.wrap(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * Reason for the mass cancel rejection
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRejectReasonRaw()}
     */
    public MassCancelRejectReason massCancelRejectReason() {
        return MassCancelRejectReason.get(massCancelRejectReasonRaw());
    }

    /**
     * Reason for the mass cancel rejection
     *
     * @return the value as it was sent
     */
    public char massCancelRejectReasonRaw() {
        return (char) (buffer.getByte(offset + MASS_CANCEL_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Human readable text with more information
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", massCancelId=").append(massCancelId());
        MassCancelRejectReason massCancelRejectReason = massCancelRejectReason();
        if (massCancelRejectReason == null) {
            builder.append(", massCancelRejectReason=").append(massCancelRejectReasonRaw());
        }
        else {
            builder.append(", massCancelRejectReason=").append(massCancelRejectReason.name());
        }
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
