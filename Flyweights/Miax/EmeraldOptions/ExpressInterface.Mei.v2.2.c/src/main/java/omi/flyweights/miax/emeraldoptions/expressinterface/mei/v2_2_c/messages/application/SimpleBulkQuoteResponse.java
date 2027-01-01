package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application;

import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_c.enums.BulkQuoteStatus;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_c.groups.SingleSideQuoteResponseEntry;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_c.groups.SingleSideQuoteResponseList;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.Codec;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.Message;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.TextView;

/**
 * Represents the SimpleBulkQuoteResponse message from the ExpressInterface protocol.
 *
 * <p>
 * This message format will be used to inform the firm of the status of quotes sent in the bulk quote request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleBulkQuoteResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Bulk Quote Response";

    /**
     * The least length of the message in bytes, with no Single Side Quote Response entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 19;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #bulkQuoteStatus()} starts, from the message's start.
     */
    public static final int BULK_QUOTE_STATUS_OFFSET = 8;

    /**
     * Where {@link #quoteCount()} starts, from the message's start.
     */
    public static final int QUOTE_COUNT_OFFSET = 9;

    /**
     * Where {@link #invalidQuoteCount()} starts, from the message's start.
     */
    public static final int INVALID_QUOTE_COUNT_OFFSET = 10;

    /**
     * Where {@link #quoteAckTime()} starts, from the message's start.
     */
    public static final int QUOTE_ACK_TIME_OFFSET = 11;

    /**
     * Where {@link #singleSideQuoteResponse()} starts, from the message's start.
     */
    public static final int SINGLE_SIDE_QUOTE_RESPONSE_OFFSET = 19;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final SingleSideQuoteResponseList singleSideQuoteResponseList = new SingleSideQuoteResponseList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleBulkQuoteResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Single Side Quote Response entries as {@link #quoteCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SINGLE_SIDE_QUOTE_RESPONSE_OFFSET + (long) quoteCount() * SingleSideQuoteResponseEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Bulk Quote Status
     *
     * @return the value, or null when the protocol declares none for {@link #bulkQuoteStatusRaw()}
     */
    public BulkQuoteStatus bulkQuoteStatus() {
        return BulkQuoteStatus.get(bulkQuoteStatusRaw());
    }

    /**
     * Bulk Quote Status
     *
     * @return the value as it was sent
     */
    public char bulkQuoteStatusRaw() {
        return (char) (buffer.getByte(offset + BULK_QUOTE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Number of quotes in this bulk quote message.
     *
     * @return the value
     */
    public short quoteCount() {
        return (short) (buffer.getByte(offset + QUOTE_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Number of quotes that were rejected (quotes with a status other than “ “)
     *
     * @return the value
     */
    public short invalidQuoteCount() {
        return (short) (buffer.getByte(offset + INVALID_QUOTE_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Time at which Emerald engine generated this response.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteAckTime() {
        return Codec.getLongLE(buffer, offset + QUOTE_ACK_TIME_OFFSET);
    }

    /**
     * 1 to 50 single-side quote responses
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCount()} counts
     */
    public SingleSideQuoteResponseList singleSideQuoteResponse() {
        return singleSideQuoteResponseList.wrap(buffer, offset + SINGLE_SIDE_QUOTE_RESPONSE_OFFSET, (int) quoteCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        BulkQuoteStatus bulkQuoteStatus = bulkQuoteStatus();
        if (bulkQuoteStatus == null) {
            builder.append(", bulkQuoteStatus=").append(bulkQuoteStatusRaw());
        }
        else {
            builder.append(", bulkQuoteStatus=").append(bulkQuoteStatus.name());
        }
        builder.append(", quoteCount=").append(quoteCount());
        builder.append(", invalidQuoteCount=").append(invalidQuoteCount());
        builder.append(", quoteAckTime=").append(Long.toUnsignedString(quoteAckTime()));
        builder.append(", singleSideQuoteResponse=[");
        SingleSideQuoteResponseList entries = singleSideQuoteResponse();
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
