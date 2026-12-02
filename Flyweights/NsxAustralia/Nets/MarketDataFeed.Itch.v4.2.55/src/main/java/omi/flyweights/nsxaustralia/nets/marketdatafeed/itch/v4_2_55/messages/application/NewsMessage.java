package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Codec;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Flyweight;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.TextView;

/**
 * Represents the NewsMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * This message disseminates exchange news.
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
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 891;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #newsId()} starts, from the message's start.
     */
    public static final int NEWS_ID_OFFSET = 8;

    /**
     * Where {@link #firmCode()} starts, from the message's start.
     */
    public static final int FIRM_CODE_OFFSET = 12;

    /**
     * Where {@link #title()} starts, from the message's start.
     */
    public static final int TITLE_OFFSET = 42;

    /**
     * Where {@link #referenceNullTerminatedChar()} starts, from the message's start.
     */
    public static final int REFERENCE_NULL_TERMINATED_CHAR_OFFSET = 123;

    /**
     * Where {@link #newsText()} starts, from the message's start.
     */
    public static final int NEWS_TEXT_OFFSET = 379;

    private final TextView firmCodeView = new TextView(30, (byte) ' ', false, true);

    private final TextView titleView = new TextView(81, (byte) '\u0000', false, true);

    private final TextView referenceNullTerminatedCharView = new TextView(256, (byte) '\u0000', false, true);

    private final TextView newsTextView = new TextView(512, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewsMessage() {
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
     * Nanoseconds since last ITCH Timestamp "T" message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the Orderbook for which this event applies. Set to 0 if not at Orderbook level.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique news item identifier.
     *
     * @return the value
     */
    public long newsId() {
        return Codec.getIntBE(buffer, offset + NEWS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The firm's text identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmCode() {
        return firmCodeView.wrap(buffer, offset + FIRM_CODE_OFFSET);
    }

    /**
     * News Title. Null-terminated string, maximum 81 characters.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView title() {
        return titleView.wrap(buffer, offset + TITLE_OFFSET);
    }

    /**
     * Reference text for the news item (e.g. a URL, file pathname). Null-terminated string, maximum 256 characters.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceNullTerminatedChar() {
        return referenceNullTerminatedCharView.wrap(buffer, offset + REFERENCE_NULL_TERMINATED_CHAR_OFFSET);
    }

    /**
     * News data. Null-terminated string, maximum 512 characters.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newsText() {
        return newsTextView.wrap(buffer, offset + NEWS_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderbook=").append(orderbook());
        builder.append(", newsId=").append(newsId());
        builder.append(", firmCode=").append(firmCode());
        builder.append(", title=").append(title());
        builder.append(", referenceNullTerminatedChar=").append(referenceNullTerminatedChar());
        builder.append(", newsText=").append(newsText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
