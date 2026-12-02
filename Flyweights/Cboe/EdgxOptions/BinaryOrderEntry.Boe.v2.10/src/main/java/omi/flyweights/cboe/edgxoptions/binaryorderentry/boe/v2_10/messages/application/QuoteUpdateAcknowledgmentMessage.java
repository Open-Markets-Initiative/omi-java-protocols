package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.QuoteRejectReason;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups.QuoteResultGroupEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups.QuoteResultGroupList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the QuoteUpdateAcknowledgmentMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Quote Update Acknowledgment messages are sent in response to a Quote Update message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteUpdateAcknowledgmentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Update Acknowledgment Message";

    /**
     * The least length of the message in bytes, with no Quote Result Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 43;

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

    /**
     * Where {@link #numberOfQuoteResults()} starts, from the message's start.
     */
    public static final int NUMBER_OF_QUOTE_RESULTS_OFFSET = 42;

    /**
     * Where {@link #quoteResultGroup()} starts, from the message's start.
     */
    public static final int QUOTE_RESULT_GROUP_OFFSET = 43;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final QuoteResultGroupList quoteResultGroupList = new QuoteResultGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteUpdateAcknowledgmentMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Result Group entries as {@link #numberOfQuoteResults()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_RESULT_GROUP_OFFSET + (long) numberOfQuoteResults() * QuoteResultGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the Cboe Matching Engine (not the time the message was sent).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * Reason for rejection of an entire Quote Update message by the matching engine. If an error is indicated, then no quotes were entered or updated. QuoteCnt will be 0.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteRejectReasonRaw()}
     */
    public QuoteRejectReason quoteRejectReason() {
        return QuoteRejectReason.get(quoteRejectReasonRaw());
    }

    /**
     * Reason for rejection of an entire Quote Update message by the matching engine. If an error is indicated, then no quotes were entered or updated. QuoteCnt will be 0.
     *
     * @return the value as it was sent
     */
    public char quoteRejectReasonRaw() {
        return (char) (buffer.getByte(offset + QUOTE_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Number of repeating groups included in this quote update. Allowed values are 1-20.
     *
     * @return the value
     */
    public short numberOfQuoteResults() {
        return (short) (buffer.getByte(offset + NUMBER_OF_QUOTE_RESULTS_OFFSET) & 0xFF);
    }

    /**
     * Quote Result Group
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfQuoteResults()} counts
     */
    public QuoteResultGroupList quoteResultGroup() {
        return quoteResultGroupList.wrap(buffer, offset + QUOTE_RESULT_GROUP_OFFSET, (int) numberOfQuoteResults());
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
        builder.append(", numberOfQuoteResults=").append(numberOfQuoteResults());
        builder.append(", quoteResultGroup=[");
        QuoteResultGroupList entries = quoteResultGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
