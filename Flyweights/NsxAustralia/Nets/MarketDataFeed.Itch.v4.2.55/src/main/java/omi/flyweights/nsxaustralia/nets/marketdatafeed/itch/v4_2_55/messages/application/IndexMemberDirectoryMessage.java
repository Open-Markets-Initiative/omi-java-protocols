package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Codec;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Flyweight;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;

/**
 * Represents the IndexMemberDirectoryMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * This message provides details about index members and their respective weightings within an index.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexMemberDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Member Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #indexOrderbook()} starts, from the message's start.
     */
    public static final int INDEX_ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #memberOrderbook()} starts, from the message's start.
     */
    public static final int MEMBER_ORDERBOOK_OFFSET = 8;

    /**
     * Where {@link #weight()} starts, from the message's start.
     */
    public static final int WEIGHT_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexMemberDirectoryMessage() {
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
     * Unique orderbook identifier for the index.
     *
     * @return the value
     */
    public long indexOrderbook() {
        return Codec.getIntBE(buffer, offset + INDEX_ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique orderbook identifier for the index member.
     *
     * @return the value
     */
    public long memberOrderbook() {
        return Codec.getIntBE(buffer, offset + MEMBER_ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Index member's weighting as part of the index.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long weight() {
        return Codec.getLongBE(buffer, offset + WEIGHT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", indexOrderbook=").append(indexOrderbook());
        builder.append(", memberOrderbook=").append(memberOrderbook());
        builder.append(", weight=").append(Long.toUnsignedString(weight()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
