package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Codec;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Flyweight;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;

/**
 * Represents the IndexValueMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * This message disseminates index values to market participants.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexValueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Value Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #indexOrderbook()} starts, from the message's start.
     */
    public static final int INDEX_ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #indexValue()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexValueMessage() {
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
     * Value for the index, using the price decimals for the orderbook.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long indexValue() {
        return Codec.getLongBE(buffer, offset + INDEX_VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", indexOrderbook=").append(indexOrderbook());
        builder.append(", indexValue=").append(Long.toUnsignedString(indexValue()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
