package omi.flyweights.cme.globex.streamlined.sbe.v5_9.messages.application;

import omi.flyweights.cme.globex.streamlined.sbe.v5_9.groups.LinesOfTextGroupEntry;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.groups.LinesOfTextGroupList;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.groups.NewsIndicesRelatedSymGroupEntry;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.groups.NewsIndicesRelatedSymGroupList;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Codec;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.DecodeException;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Flyweight;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Message;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.TextView;

/**
 * Represents the MdNewsIndices message from the Streamlined protocol.
 *
 * <p>
 * MDNewsIndices
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdNewsIndices extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md News Indices";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 66;

    /**
     * Where {@link #headline()} starts, from the message's start.
     */
    public static final int HEADLINE_OFFSET = 0;

    /**
     * Where {@link #origTime()} starts, from the message's start.
     */
    public static final int ORIG_TIME_OFFSET = 50;

    /**
     * Where {@link #mdFeedType()} starts, from the message's start.
     */
    public static final int MD_FEED_TYPE_OFFSET = 58;

    /**
     * Where {@link #newsIndicesRelatedSymGroupsBlockLength()} starts, from the message's start.
     */
    public static final int NEWS_INDICES_RELATED_SYM_GROUPS_BLOCK_LENGTH_OFFSET = 60;

    /**
     * Where {@link #newsIndicesRelatedSymGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int NEWS_INDICES_RELATED_SYM_GROUPS_NUM_IN_GROUP_OFFSET = 62;

    /**
     * Where {@link #newsIndicesRelatedSymGroup()} starts, from the message's start.
     */
    public static final int NEWS_INDICES_RELATED_SYM_GROUP_OFFSET = 63;

    private final TextView headlineView = new TextView(50, (byte) '\u0000', false, true);

    private final TextView mdFeedTypeView = new TextView(2, (byte) '\u0000', false, true);

    private final NewsIndicesRelatedSymGroupList newsIndicesRelatedSymGroupList = new NewsIndicesRelatedSymGroupList();

    private final LinesOfTextGroupList linesOfTextGroupList = new LinesOfTextGroupList();

    private int newsIndicesRelatedSymGroupStart;

    private int newsIndicesRelatedSymGroupCount;

    private int newsIndicesRelatedSymGroupStride;

    private int newsIndicesRelatedSymGroupEnd;

    private int linesOfTextGroupStart;

    private int linesOfTextGroupCount;

    private int linesOfTextGroupStride;

    private int linesOfTextGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdNewsIndices() {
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

        at = NEWS_INDICES_RELATED_SYM_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = newsIndicesRelatedSymGroupsNumInGroup();
        stride = newsIndicesRelatedSymGroupsBlockLength();
        if (stride < NewsIndicesRelatedSymGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md News Indices states its News Indices Related Sym Group entries are " + stride + " bytes, fewer than the " + NewsIndicesRelatedSymGroupEntry.BYTE_LENGTH + " this library reads");
        }
        newsIndicesRelatedSymGroupStart = (int) at;
        newsIndicesRelatedSymGroupCount = (int) count;
        newsIndicesRelatedSymGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        newsIndicesRelatedSymGroupEnd = (int) at;

        at = newsIndicesRelatedSymGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = linesOfTextGroupsNumInGroup();
        stride = linesOfTextGroupsBlockLength();
        if (stride < LinesOfTextGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md News Indices states its Lines Of Text Group entries are " + stride + " bytes, fewer than the " + LinesOfTextGroupEntry.BYTE_LENGTH + " this library reads");
        }
        linesOfTextGroupStart = (int) at;
        linesOfTextGroupCount = (int) count;
        linesOfTextGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        linesOfTextGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The headline of a News message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView headline() {
        return headlineView.wrap(buffer, offset + HEADLINE_OFFSET);
    }

    /**
     * Time of message origination expressed as number of nanoseconds since unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long origTime() {
        return Codec.getLongLE(buffer, offset + ORIG_TIME_OFFSET);
    }

    /**
     * Describes a class of service for a given data feed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdFeedType() {
        return mdFeedTypeView.wrap(buffer, offset + MD_FEED_TYPE_OFFSET);
    }

    /**
     * Describes a class of service for a given data feed.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mdFeedTypeRaw() {
        return (Codec.getShortBE(buffer, offset + MD_FEED_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int newsIndicesRelatedSymGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + NEWS_INDICES_RELATED_SYM_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short newsIndicesRelatedSymGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + NEWS_INDICES_RELATED_SYM_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int linesOfTextGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfLinesOfTextGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfLinesOfTextGroupsBlockLength() {
        return newsIndicesRelatedSymGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short linesOfTextGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLinesOfTextGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLinesOfTextGroupsNumInGroup() {
        return newsIndicesRelatedSymGroupEnd + 2;
    }

    /**
     * Specifies the number of repeating symbols specified.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #newsIndicesRelatedSymGroupsNumInGroup()} counts
     */
    public NewsIndicesRelatedSymGroupList newsIndicesRelatedSymGroup() {
        return newsIndicesRelatedSymGroupList.wrap(buffer, offset + newsIndicesRelatedSymGroupStart, newsIndicesRelatedSymGroupCount, newsIndicesRelatedSymGroupStride);
    }

    /**
     * Identifies number of lines of text body.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #linesOfTextGroupsNumInGroup()} counts
     */
    public LinesOfTextGroupList linesOfTextGroup() {
        return linesOfTextGroupList.wrap(buffer, offset + linesOfTextGroupStart, linesOfTextGroupCount, linesOfTextGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("headline=").append(headline());
        builder.append(", origTime=").append(origTime());
        builder.append(", mdFeedType=").append(mdFeedType());
        builder.append(", newsIndicesRelatedSymGroupsBlockLength=").append(newsIndicesRelatedSymGroupsBlockLength());
        builder.append(", newsIndicesRelatedSymGroupsNumInGroup=").append(newsIndicesRelatedSymGroupsNumInGroup());
        builder.append(", linesOfTextGroupsBlockLength=").append(linesOfTextGroupsBlockLength());
        builder.append(", linesOfTextGroupsNumInGroup=").append(linesOfTextGroupsNumInGroup());
        builder.append(", newsIndicesRelatedSymGroup=[");
        NewsIndicesRelatedSymGroupList entries = newsIndicesRelatedSymGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", linesOfTextGroup=[");
        LinesOfTextGroupList entries1 = linesOfTextGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
