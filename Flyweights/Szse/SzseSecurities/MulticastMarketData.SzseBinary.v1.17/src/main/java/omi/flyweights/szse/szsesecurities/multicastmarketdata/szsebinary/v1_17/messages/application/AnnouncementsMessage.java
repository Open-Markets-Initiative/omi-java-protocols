package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.DecodeException;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.TextView;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the AnnouncementsMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Carries an announcement file. An empty NewsID indicates an announcement summary, an aggregate list of the current announcement files in text format carried in RawData as repeated BulletNum, ID, NAME, SIZE and TIME lines; under the multicast distribution protocol the summary carries no content and RawDataLength is fixed to 0.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AnnouncementsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Announcements Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 158;

    /**
     * Where {@link #origTime()} starts, from the message's start.
     */
    public static final int ORIG_TIME_OFFSET = 0;

    /**
     * Where {@link #channelNo()} starts, from the message's start.
     */
    public static final int CHANNEL_NO_OFFSET = 8;

    /**
     * Where {@link #newsId()} starts, from the message's start.
     */
    public static final int NEWS_ID_OFFSET = 10;

    /**
     * Where {@link #headline()} starts, from the message's start.
     */
    public static final int HEADLINE_OFFSET = 18;

    /**
     * Where {@link #rawDataFormat()} starts, from the message's start.
     */
    public static final int RAW_DATA_FORMAT_OFFSET = 146;

    /**
     * Where {@link #rawDataLength()} starts, from the message's start.
     */
    public static final int RAW_DATA_LENGTH_OFFSET = 154;

    /**
     * Where {@link #rawData()} starts, from the message's start.
     */
    public static final int RAW_DATA_OFFSET = 158;

    private final TextView newsIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView headlineView = new TextView(128, (byte) ' ', false, true);

    private final TextView rawDataFormatView = new TextView(8, (byte) ' ', false, true);

    private final UnsafeBuffer rawDataView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AnnouncementsMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #rawData()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when {@link #rawDataLength()} states a width no payload has
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        long stated = rawDataLength();
        if (stated < 0 || stated + 0 < 0) {
            throw new DecodeException("Announcements Message states a Raw Data of " + stated + " bytes");
        }
        length += stated + 0;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Originated time of data
     *
     * @return the value
     */
    public long origTime() {
        return Codec.getLongBE(buffer, offset + ORIG_TIME_OFFSET);
    }

    /**
     * Channel code
     *
     * @return the value
     */
    public int channelNo() {
        return Codec.getShortBE(buffer, offset + CHANNEL_NO_OFFSET) & 0xFFFF;
    }

    /**
     * Unique mark of the announcement. Empty strings indicate announcement summary, which will be sent repeatedly
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newsId() {
        return newsIdView.wrap(buffer, offset + NEWS_ID_OFFSET);
    }

    /**
     * Unique mark of the announcement. Empty strings indicate announcement summary, which will be sent repeatedly
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long newsIdRaw() {
        return Codec.getLongBE(buffer, offset + NEWS_ID_OFFSET);
    }

    /**
     * Announcement title, may include Chinese characters
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView headline() {
        return headlineView.wrap(buffer, offset + HEADLINE_OFFSET);
    }

    /**
     * Format of binary data, such as TXT, PDF or DOC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rawDataFormat() {
        return rawDataFormatView.wrap(buffer, offset + RAW_DATA_FORMAT_OFFSET);
    }

    /**
     * Format of binary data, such as TXT, PDF or DOC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rawDataFormatRaw() {
        return Codec.getLongBE(buffer, offset + RAW_DATA_FORMAT_OFFSET);
    }

    /**
     * Length of binary data
     *
     * @return the value
     */
    public long rawDataLength() {
        return Codec.getIntBE(buffer, offset + RAW_DATA_LENGTH_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Binary data, its length given by the leading RawDataLength
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes, as many as the message states
     */
    public DirectBuffer rawData() {
        rawDataView.wrap(buffer, offset + RAW_DATA_OFFSET, byteLength() - RAW_DATA_OFFSET);
        return rawDataView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origTime=").append(origTime());
        builder.append(", channelNo=").append(channelNo());
        builder.append(", newsId=").append(newsId());
        builder.append(", headline=").append(headline());
        builder.append(", rawDataFormat=").append(rawDataFormat());
        builder.append(", rawDataLength=").append(rawDataLength());
        builder.append(", rawData=").append('[').append(rawData().capacity()).append(" bytes]");
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
