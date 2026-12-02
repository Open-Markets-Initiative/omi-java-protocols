package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.enums.QuoteRejectReason;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.TextView;

/**
 * Represents the QuoteUpdateRejected message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Quote Update Rejected messages are sent in response to a Quote Update or Quote Update Option message when the entire quote block is rejected by the order handler
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteUpdateRejected extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Update Rejected";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 8;

    /**
     * Where {@link #quoteRejectReason()} starts, from the message's start.
     */
    public static final int QUOTE_REJECT_REASON_OFFSET = 24;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteUpdateRejected() {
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
     * Id chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * Reason for the quote rejection
     *
     * @return the value, or null when the protocol declares none for {@link #quoteRejectReasonRaw()}
     */
    public QuoteRejectReason quoteRejectReason() {
        return QuoteRejectReason.get(quoteRejectReasonRaw());
    }

    /**
     * Reason for the quote rejection
     *
     * @return the value as it was sent
     */
    public char quoteRejectReasonRaw() {
        return (char) (buffer.getByte(offset + QUOTE_REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", quoteUpdateId=").append(quoteUpdateId());
        QuoteRejectReason quoteRejectReason = quoteRejectReason();
        if (quoteRejectReason == null) {
            builder.append(", quoteRejectReason=").append(quoteRejectReasonRaw());
        }
        else {
            builder.append(", quoteRejectReason=").append(quoteRejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
