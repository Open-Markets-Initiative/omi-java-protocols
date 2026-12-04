package omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.messages.application;

import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Codec;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Flyweight;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Message;

/**
 * Represents the IndexMemberDirectoryMessage message from the TotalView protocol.
 *
 * <p>
 * Provides a member of an Index.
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
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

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
     * Nanoseconds since last Time Stamp seconds message (see section 5.1).
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique orderbook identifier for index.
     *
     * @return the value
     */
    public long indexOrderbook() {
        return Codec.getIntBE(buffer, offset + INDEX_ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique orderbook identifier for member.
     *
     * @return the value
     */
    public long memberOrderbook() {
        return Codec.getIntBE(buffer, offset + MEMBER_ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Index member's relative weight based on the number of shares issued.
     *
     * @return the value
     */
    public long weight() {
        return Codec.getIntBE(buffer, offset + WEIGHT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", indexOrderbook=").append(indexOrderbook());
        builder.append(", memberOrderbook=").append(memberOrderbook());
        builder.append(", weight=").append(weight());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
