package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.enums.NewsSource;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.types.Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.types.TextView;

/**
 * Represents the NewsMessage message from the BinaryUmdf protocol.
 *
 * <p>
 * News_5Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "News Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 42;

    /**
     * Where {@link #securityIdOptional()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #newsSource()} starts, from the message's start.
     */
    public static final int NEWS_SOURCE_OFFSET = 9;

    /**
     * Where {@link #languageCode()} starts, from the message's start.
     */
    public static final int LANGUAGE_CODE_OFFSET = 10;

    /**
     * Where {@link #partCount()} starts, from the message's start.
     */
    public static final int PART_COUNT_OFFSET = 12;

    /**
     * Where {@link #partNumber()} starts, from the message's start.
     */
    public static final int PART_NUMBER_OFFSET = 14;

    /**
     * Where {@link #newsId()} starts, from the message's start.
     */
    public static final int NEWS_ID_OFFSET = 16;

    /**
     * Where {@link #origTime()} starts, from the message's start.
     */
    public static final int ORIG_TIME_OFFSET = 24;

    /**
     * Where {@link #totalTextLength()} starts, from the message's start.
     */
    public static final int TOTAL_TEXT_LENGTH_OFFSET = 32;

    /**
     * Where {@link #headlineHeadlineLength()} starts, from the message's start.
     */
    public static final int HEADLINE_HEADLINE_LENGTH_OFFSET = 36;

    /**
     * Where {@link #headlineData()} starts, from the message's start.
     */
    public static final int HEADLINE_DATA_OFFSET = 38;

    private final TextView languageCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView headlineDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView textDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView urlLinkDataView = new TextView(0, (byte) ' ', false, false);

    private int headlineDataStart;

    private int headlineDataEnd;

    private int textDataStart;

    private int textDataEnd;

    private int urlLinkDataStart;

    private int urlLinkDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewsMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = HEADLINE_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = headlineHeadlineLength();
        if (count < 0) {
            throw new DecodeException("News Message states a Headline Data of " + count + " bytes");
        }
        headlineDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        headlineDataEnd = (int) at;

        at = headlineDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = textTextLength();
        if (count < 0) {
            throw new DecodeException("News Message states a Text Data of " + count + " bytes");
        }
        textDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        textDataEnd = (int) at;

        at = textDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = urlLinkUrlLinkLength();
        if (count < 0) {
            throw new DecodeException("News Message states a Url Link Data of " + count + " bytes");
        }
        urlLinkDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        urlLinkDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Security Id as defined by B3. For the Security Id list, see the Security Definition message in the market data feed
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityIdOptional() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OPTIONAL_OFFSET);
    }

    /**
     * MatchEventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte matchEventIndicator() {
        return buffer.getByte(offset + MATCH_EVENT_INDICATOR_OFFSET);
    }

    /**
     * LastTradeMsg
     *
     * @return bit 0 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastTradeMsg() {
        return (matchEventIndicator() & 1L) != 0L;
    }

    /**
     * LastVolumeMsg
     *
     * @return bit 1 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastVolumeMsg() {
        return ((matchEventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * LastQuoteMsg
     *
     * @return bit 2 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastQuoteMsg() {
        return ((matchEventIndicator() >>> 2) & 1L) != 0L;
    }

    /**
     * LastStatsMsg
     *
     * @return bit 3 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastStatsMsg() {
        return ((matchEventIndicator() >>> 3) & 1L) != 0L;
    }

    /**
     * LastImpliedMsg
     *
     * @return bit 4 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastImpliedMsg() {
        return ((matchEventIndicator() >>> 4) & 1L) != 0L;
    }

    /**
     * RecoveryMsg
     *
     * @return bit 5 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorRecoveryMsg() {
        return ((matchEventIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 6 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorReserved() {
        return ((matchEventIndicator() >>> 6) & 1L) != 0L;
    }

    /**
     * EndOfEvent
     *
     * @return bit 7 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorEndOfEvent() {
        return ((matchEventIndicator() >>> 7) & 1L) != 0L;
    }

    /**
     * newsSource
     *
     * @return the value, or null when the protocol declares none for {@link #newsSourceRaw()}
     */
    public NewsSource newsSource() {
        return NewsSource.get(newsSourceRaw());
    }

    /**
     * newsSource
     *
     * @return the value as it was sent
     */
    public short newsSourceRaw() {
        return (short) (buffer.getByte(offset + NEWS_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * languageCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView languageCode() {
        return languageCodeView.wrap(buffer, offset + LANGUAGE_CODE_OFFSET);
    }

    /**
     * languageCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long languageCodeRaw() {
        return (Codec.getShortBE(buffer, offset + LANGUAGE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * partCount
     *
     * @return the value
     */
    public int partCount() {
        return Codec.getShortLE(buffer, offset + PART_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * partNumber
     *
     * @return the value
     */
    public int partNumber() {
        return Codec.getShortLE(buffer, offset + PART_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * newsID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newsId() {
        return Codec.getLongLE(buffer, offset + NEWS_ID_OFFSET);
    }

    /**
     * origTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long origTime() {
        return Codec.getLongLE(buffer, offset + ORIG_TIME_OFFSET);
    }

    /**
     * totalTextLength
     *
     * @return the value
     */
    public long totalTextLength() {
        return Codec.getIntLE(buffer, offset + TOTAL_TEXT_LENGTH_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Length of a string, in bytes. For instance, the string 'Ação', converted to UTF-8, has 6 bytes, so length = 6.
     *
     * @return the value
     */
    public int headlineHeadlineLength() {
        return Codec.getShortLE(buffer, offset + HEADLINE_HEADLINE_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Bytes of the string, encoded in UTF-8.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView headlineData() {
        return headlineDataView.wrap(buffer, offset + HEADLINE_DATA_OFFSET, headlineDataEnd - headlineDataStart);
    }

    /**
     * Length of a string, in bytes. For instance, the string 'Ação', converted to UTF-8, has 6 bytes, so length = 6.
     *
     * @return the value
     */
    public int textTextLength() {
        return Codec.getShortLE(buffer, offset + offsetOfTextTextLength()) & 0xFFFF;
    }

    private int offsetOfTextTextLength() {
        return headlineDataEnd;
    }

    /**
     * Bytes of the string, encoded in UTF-8.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView textData() {
        return textDataView.wrap(buffer, offset + offsetOfTextData(), textDataEnd - textDataStart);
    }

    private int offsetOfTextData() {
        return headlineDataEnd + 2;
    }

    /**
     * Length of a string, in bytes. For instance, the string 'Ação', converted to UTF-8, has 6 bytes, so length = 6.
     *
     * @return the value
     */
    public int urlLinkUrlLinkLength() {
        return Codec.getShortLE(buffer, offset + offsetOfUrlLinkUrlLinkLength()) & 0xFFFF;
    }

    private int offsetOfUrlLinkUrlLinkLength() {
        return textDataEnd;
    }

    /**
     * Bytes of the string, encoded in UTF-8.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView urlLinkData() {
        return urlLinkDataView.wrap(buffer, offset + offsetOfUrlLinkData(), urlLinkDataEnd - urlLinkDataStart);
    }

    private int offsetOfUrlLinkData() {
        return textDataEnd + 2;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityIdOptional=").append(Long.toUnsignedString(securityIdOptional()));
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        NewsSource newsSource = newsSource();
        if (newsSource == null) {
            builder.append(", newsSource=").append(newsSourceRaw());
        }
        else {
            builder.append(", newsSource=").append(newsSource.name());
        }
        builder.append(", languageCode=").append(languageCode());
        builder.append(", partCount=").append(partCount());
        builder.append(", partNumber=").append(partNumber());
        builder.append(", newsId=").append(Long.toUnsignedString(newsId()));
        builder.append(", origTime=").append(origTime());
        builder.append(", totalTextLength=").append(totalTextLength());
        builder.append(", headlineHeadlineLength=").append(headlineHeadlineLength());
        builder.append(", headlineData=").append(headlineData());
        builder.append(", textTextLength=").append(textTextLength());
        builder.append(", textData=").append(textData());
        builder.append(", urlLinkUrlLinkLength=").append(urlLinkUrlLinkLength());
        builder.append(", urlLinkData=").append(urlLinkData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
