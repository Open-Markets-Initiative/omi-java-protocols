package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_36.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_36.groups.QuoteUpdateAcknowledgementGroupEntry;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_36.groups.QuoteUpdateAcknowledgementGroupList;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_36.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_36.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_36.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_36.types.TextView;

/**
 * Represents the QuoteUpdateAcknowledgement message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Quote Update Acknowledgment messages are sent in response to a Quote Update or Quote Update Option message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteUpdateAcknowledgement extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Update Acknowledgement";

    /**
     * The least length of the message in bytes, with no Quote Update Acknowledgement Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 33;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 8;

    /**
     * Where {@link #requestReceivedTime()} starts, from the message's start.
     */
    public static final int REQUEST_RECEIVED_TIME_OFFSET = 24;

    /**
     * Where {@link #quoteCnt()} starts, from the message's start.
     */
    public static final int QUOTE_CNT_OFFSET = 32;

    /**
     * Where {@link #quoteUpdateAcknowledgementGroup()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ACKNOWLEDGEMENT_GROUP_OFFSET = 33;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final QuoteUpdateAcknowledgementGroupList quoteUpdateAcknowledgementGroupList = new QuoteUpdateAcknowledgementGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteUpdateAcknowledgement() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Update Acknowledgement Group entries as {@link #quoteCnt()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_UPDATE_ACKNOWLEDGEMENT_GROUP_OFFSET + (long) quoteCnt() * QuoteUpdateAcknowledgementGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * The earliest timestamp, populated with nanosecond precision, recorded by CFE of the corresponding inbound message being acknowledged
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestReceivedTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_RECEIVED_TIME_OFFSET);
    }

    /**
     * Number of repeating groups included in this message
     *
     * @return the value
     */
    public short quoteCnt() {
        return (short) (buffer.getByte(offset + QUOTE_CNT_OFFSET) & 0xFF);
    }

    /**
     * Quote Update Acknowledgement Group
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCnt()} counts
     */
    public QuoteUpdateAcknowledgementGroupList quoteUpdateAcknowledgementGroup() {
        return quoteUpdateAcknowledgementGroupList.wrap(buffer, offset + QUOTE_UPDATE_ACKNOWLEDGEMENT_GROUP_OFFSET, (int) quoteCnt());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", quoteUpdateId=").append(quoteUpdateId());
        builder.append(", requestReceivedTime=").append(requestReceivedTime());
        builder.append(", quoteCnt=").append(quoteCnt());
        builder.append(", quoteUpdateAcknowledgementGroup=[");
        QuoteUpdateAcknowledgementGroupList entries = quoteUpdateAcknowledgementGroup();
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
