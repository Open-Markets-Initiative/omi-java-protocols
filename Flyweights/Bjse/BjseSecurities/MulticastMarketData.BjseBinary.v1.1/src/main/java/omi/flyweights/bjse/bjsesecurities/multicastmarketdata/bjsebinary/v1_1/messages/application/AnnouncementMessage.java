package omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.messages.application;

import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.enums.NewsType;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Codec;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.DecodeException;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Message;
import omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.TextView;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the AnnouncementMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Carries an announcement file; an empty NewsID marks the announcement summary, a text list of NewsNo, NewsID, Headline, RawDataLength, OrigTime and NewsType for every announcement issued. Under the multicast distribution protocol with announcement landing enabled, each announcement is sent as a summary that carries no content and has RawDataLength fixed to 0, its content being stored as a file.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AnnouncementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Announcement Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 167;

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
    public static final int HEADLINE_OFFSET = 26;

    /**
     * Where {@link #newsType()} starts, from the message's start.
     */
    public static final int NEWS_TYPE_OFFSET = 154;

    /**
     * Where {@link #rawDataFormat()} starts, from the message's start.
     */
    public static final int RAW_DATA_FORMAT_OFFSET = 155;

    /**
     * Where {@link #rawDataLength()} starts, from the message's start.
     */
    public static final int RAW_DATA_LENGTH_OFFSET = 163;

    /**
     * Where {@link #rawData()} starts, from the message's start.
     */
    public static final int RAW_DATA_OFFSET = 167;

    private final TextView newsIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView headlineView = new TextView(128, (byte) ' ', false, true);

    private final TextView rawDataFormatView = new TextView(8, (byte) ' ', false, true);

    private final UnsafeBuffer rawDataView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AnnouncementMessage() {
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
            throw new DecodeException("Announcement Message states a Raw Data of " + stated + " bytes");
        }
        length += stated + 0;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Time the channel heartbeat was generated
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
     * Announcement identifier, effective when ResendType = 2; an empty string requests the announcement summary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newsId() {
        return newsIdView.wrap(buffer, offset + NEWS_ID_OFFSET);
    }

    /**
     * Announcement title, up to 128 bytes that may include Chinese characters
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView headline() {
        return headlineView.wrap(buffer, offset + HEADLINE_OFFSET);
    }

    /**
     * Announcement type
     *
     * @return the value, or null when the protocol declares none for {@link #newsTypeRaw()}
     */
    public NewsType newsType() {
        return NewsType.get(newsTypeRaw());
    }

    /**
     * Announcement type
     *
     * @return the value as it was sent
     */
    public short newsTypeRaw() {
        return (short) (buffer.getByte(offset + NEWS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Binary data format, such as TXT, PDF or DOC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rawDataFormat() {
        return rawDataFormatView.wrap(buffer, offset + RAW_DATA_FORMAT_OFFSET);
    }

    /**
     * Binary data format, such as TXT, PDF or DOC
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
     * Binary data length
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
        NewsType newsType = newsType();
        if (newsType == null) {
            builder.append(", newsType=").append(newsTypeRaw());
        }
        else {
            builder.append(", newsType=").append(newsType.name());
        }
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
