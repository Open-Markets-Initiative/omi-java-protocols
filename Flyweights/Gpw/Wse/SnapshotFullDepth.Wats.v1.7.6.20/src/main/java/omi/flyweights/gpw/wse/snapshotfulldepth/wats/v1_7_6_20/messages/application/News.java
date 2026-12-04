package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the News message from the SnapshotFullDepth protocol.
 *
 * <p>
 * News message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class News extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "News";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 890;

    /**
     * Where {@link #marketStructureId()} starts, from the message's start.
     */
    public static final int MARKET_STRUCTURE_ID_OFFSET = 0;

    /**
     * Where {@link #newsId()} starts, from the message's start.
     */
    public static final int NEWS_ID_OFFSET = 4;

    /**
     * Where {@link #title()} starts, from the message's start.
     */
    public static final int TITLE_OFFSET = 8;

    /**
     * Where {@link #entryNumber()} starts, from the message's start.
     */
    public static final int ENTRY_NUMBER_OFFSET = 88;

    /**
     * Where {@link #total()} starts, from the message's start.
     */
    public static final int TOTAL_OFFSET = 89;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 90;

    private final TextView titleView = new TextView(80, (byte) ' ', false, true);

    private final TextView textView = new TextView(800, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public News() {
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
     * ID of the financial instrument’s market segment
     *
     * @return the value
     */
    public long marketStructureId() {
        return Codec.getIntLE(buffer, offset + MARKET_STRUCTURE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * News id - The news id serves as a unique reference for tracking purposes within the WATS system
     *
     * @return the value
     */
    public long newsId() {
        return Codec.getIntLE(buffer, offset + NEWS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * News title, unique per message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView title() {
        return titleView.wrap(buffer, offset + TITLE_OFFSET);
    }

    /**
     * News entry number
     *
     * @return the value
     */
    public short entryNumber() {
        return (short) (buffer.getByte(offset + ENTRY_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Total number of news entries
     *
     * @return the value
     */
    public short total() {
        return (short) (buffer.getByte(offset + TOTAL_OFFSET) & 0xFF);
    }

    /**
     * News text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketStructureId=").append(marketStructureId());
        builder.append(", newsId=").append(newsId());
        builder.append(", title=").append(title());
        builder.append(", entryNumber=").append(entryNumber());
        builder.append(", total=").append(total());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
