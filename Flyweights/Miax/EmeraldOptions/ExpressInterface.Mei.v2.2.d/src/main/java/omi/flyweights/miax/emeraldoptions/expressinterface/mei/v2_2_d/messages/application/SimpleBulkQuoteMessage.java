package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.messages.application;

import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.groups.SingleSideQuoteEntry;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.groups.SingleSideQuoteList;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Codec;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Message;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.TextView;

/**
 * Represents the SimpleBulkQuoteMessage message from the ExpressInterface protocol.
 *
 * <p>
 * Firms can use this message format to send up to 50 single-sided quotes. Single sided quotes enables the firms to prioritize the update of more important quotes and sides ahead of other quotes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleBulkQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Bulk Quote Message";

    /**
     * The least length of the message in bytes, with no Single Side Quote entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 49;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #clientSendTime()} starts, from the message's start.
     */
    public static final int CLIENT_SEND_TIME_OFFSET = 8;

    /**
     * Where {@link #quoteCount()} starts, from the message's start.
     */
    public static final int QUOTE_COUNT_OFFSET = 16;

    /**
     * Where {@link #singleSideQuote()} starts, from the message's start.
     */
    public static final int SINGLE_SIDE_QUOTE_OFFSET = 49;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final SingleSideQuoteList singleSideQuoteList = new SingleSideQuoteList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleBulkQuoteMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Single Side Quote entries as {@link #quoteCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SINGLE_SIDE_QUOTE_OFFSET + (long) quoteCount() * SingleSideQuoteEntry.BYTE_LENGTH;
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
     * Firm’s send time for the Quotes. Nanoseconds since Epoch.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long clientSendTime() {
        return Codec.getLongLE(buffer, offset + CLIENT_SEND_TIME_OFFSET);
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
     * 1 to 50 single-side quotes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCount()} counts
     */
    public SingleSideQuoteList singleSideQuote() {
        return singleSideQuoteList.wrap(buffer, offset + SINGLE_SIDE_QUOTE_OFFSET, (int) quoteCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        builder.append(", clientSendTime=").append(clientSendTime());
        builder.append(", quoteCount=").append(quoteCount());
        builder.append(", singleSideQuote=[");
        SingleSideQuoteList entries = singleSideQuote();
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
