package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.groups.ArrayOfLevelItemsEntry;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.groups.ArrayOfLevelItemsList;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;

/**
 * Represents the MarketByPriceMessage message from the Mdf protocol.
 *
 * <p>
 * Publishes order book Prices per Price level.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketByPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market By Price Message";

    /**
     * The least length of the message in bytes, with no Array Of Level Items entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 10;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #maximumLevel()} starts, from the message's start.
     */
    public static final int MAXIMUM_LEVEL_OFFSET = 8;

    /**
     * Where {@link #numberOfLevelItems()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEVEL_ITEMS_OFFSET = 9;

    /**
     * Where {@link #arrayOfLevelItems()} starts, from the message's start.
     */
    public static final int ARRAY_OF_LEVEL_ITEMS_OFFSET = 10;

    private final ArrayOfLevelItemsList arrayOfLevelItemsList = new ArrayOfLevelItemsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketByPriceMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Array Of Level Items entries as {@link #numberOfLevelItems()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = ARRAY_OF_LEVEL_ITEMS_OFFSET + (long) numberOfLevelItems() * ArrayOfLevelItemsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The maximum price level. Price levels above Maximum Level shall be deleted by a consumer.
     *
     * @return the value
     */
    public short maximumLevel() {
        return (short) (buffer.getByte(offset + MAXIMUM_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * The number of times the item fields below are repeated.
     *
     * @return the value
     */
    public short numberOfLevelItems() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEVEL_ITEMS_OFFSET) & 0xFF);
    }

    /**
     * Array of Level items
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLevelItems()} counts
     */
    public ArrayOfLevelItemsList arrayOfLevelItems() {
        return arrayOfLevelItemsList.wrap(buffer, offset + ARRAY_OF_LEVEL_ITEMS_OFFSET, (int) numberOfLevelItems());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", maximumLevel=").append(maximumLevel());
        builder.append(", numberOfLevelItems=").append(numberOfLevelItems());
        builder.append(", arrayOfLevelItems=[");
        ArrayOfLevelItemsList entries = arrayOfLevelItems();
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
