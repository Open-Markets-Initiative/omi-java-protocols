package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.groups.QuoteAcknowledgementEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.groups.QuoteAcknowledgementList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.TextView;

/**
 * Represents the QuoteUpdateAcknowledgementMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Quote Update Acknowledgment messages are sent in response to a Quote Update message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteUpdateAcknowledgementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Update Acknowledgement Message";

    /**
     * The least length of the message in bytes, with no Quote Acknowledgement entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 35;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 10;

    /**
     * Where {@link #requestReceivedTime()} starts, from the message's start.
     */
    public static final int REQUEST_RECEIVED_TIME_OFFSET = 26;

    /**
     * Where {@link #quoteCnt()} starts, from the message's start.
     */
    public static final int QUOTE_CNT_OFFSET = 34;

    /**
     * Where {@link #quoteAcknowledgement()} starts, from the message's start.
     */
    public static final int QUOTE_ACKNOWLEDGEMENT_OFFSET = 35;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final QuoteAcknowledgementList quoteAcknowledgementList = new QuoteAcknowledgementList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteUpdateAcknowledgementMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Acknowledgement entries as {@link #quoteCnt()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_ACKNOWLEDGEMENT_OFFSET + (long) quoteCnt() * QuoteAcknowledgementEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Total number of messages "in-flight" from the port
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The exchange timestamp of the transaction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * A hardware timestamp, populated with nanosecond precision, that
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestReceivedTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_RECEIVED_TIME_OFFSET);
    }

    /**
     * Number of quotes in the message
     *
     * @return the value
     */
    public short quoteCnt() {
        return (short) (buffer.getByte(offset + QUOTE_CNT_OFFSET) & 0xFF);
    }

    /**
     * Quote Acknowledgement
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCnt()} counts
     */
    public QuoteAcknowledgementList quoteAcknowledgement() {
        return quoteAcknowledgementList.wrap(buffer, offset + QUOTE_ACKNOWLEDGEMENT_OFFSET, (int) quoteCnt());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", quoteUpdateId=").append(quoteUpdateId());
        builder.append(", requestReceivedTime=").append(requestReceivedTime());
        builder.append(", quoteCnt=").append(quoteCnt());
        builder.append(", quoteAcknowledgement=[");
        QuoteAcknowledgementList entries = quoteAcknowledgement();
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
