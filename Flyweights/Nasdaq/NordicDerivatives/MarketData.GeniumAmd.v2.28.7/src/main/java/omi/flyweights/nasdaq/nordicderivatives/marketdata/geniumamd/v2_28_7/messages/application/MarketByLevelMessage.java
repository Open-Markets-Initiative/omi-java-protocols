package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums.EntryType;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums.LastMessage;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums.LevelUpdateAction;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Message;

/**
 * Represents the MarketByLevelMessage message from the MarketData protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketByLevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market By Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #lastMessage()} starts, from the message's start.
     */
    public static final int LAST_MESSAGE_OFFSET = 8;

    /**
     * Where {@link #levelUpdateAction()} starts, from the message's start.
     */
    public static final int LEVEL_UPDATE_ACTION_OFFSET = 9;

    /**
     * Where {@link #maxDepth()} starts, from the message's start.
     */
    public static final int MAX_DEPTH_OFFSET = 10;

    /**
     * Where {@link #levelUpdate()} starts, from the message's start.
     */
    public static final int LEVEL_UPDATE_OFFSET = 12;

    /**
     * Where {@link #entryType()} starts, from the message's start.
     */
    public static final int ENTRY_TYPE_OFFSET = 14;

    /**
     * Where {@link #marketByLevelPrice()} starts, from the message's start.
     */
    public static final int MARKET_BY_LEVEL_PRICE_OFFSET = 15;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 19;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketByLevelMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates if the message is the final message in a Market by Level update 0 = Not Last Message 1 = Last Message Where Last Message = 0, there will be more mes- sages to follow to complete the Market by Level update. When Last Message = 1, the full Market by Level update will have been received.
     *
     * @return the value, or null when the protocol declares none for {@link #lastMessageRaw()}
     */
    public LastMessage lastMessage() {
        return LastMessage.get(lastMessageRaw());
    }

    /**
     * Indicates if the message is the final message in a Market by Level update 0 = Not Last Message 1 = Last Message Where Last Message = 0, there will be more mes- sages to follow to complete the Market by Level update. When Last Message = 1, the full Market by Level update will have been received.
     *
     * @return the value as it was sent
     */
    public short lastMessageRaw() {
        return (short) (buffer.getByte(offset + LAST_MESSAGE_OFFSET) & 0xFF);
    }

    /**
     * Type of market update action. 0 = New 1 = Change 2 = Delete 3 = Max Depth Where Level Update Action = 3 (Max Depth), the following fields will have a zero (0) value: • Level Update • Entry Type • Price • Quantity.
     *
     * @return the value, or null when the protocol declares none for {@link #levelUpdateActionRaw()}
     */
    public LevelUpdateAction levelUpdateAction() {
        return LevelUpdateAction.get(levelUpdateActionRaw());
    }

    /**
     * Type of market update action. 0 = New 1 = Change 2 = Delete 3 = Max Depth Where Level Update Action = 3 (Max Depth), the following fields will have a zero (0) value: • Level Update • Entry Type • Price • Quantity.
     *
     * @return the value as it was sent
     */
    public short levelUpdateActionRaw() {
        return (short) (buffer.getByte(offset + LEVEL_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Maximum number of available price levels.
     *
     * @return the value
     */
    public int maxDepth() {
        return Codec.getShortBE(buffer, offset + MAX_DEPTH_OFFSET) & 0xFFFF;
    }

    /**
     * Integer to convey the price level of the bid or offer. 1 is the highest level.
     *
     * @return the value
     */
    public int levelUpdate() {
        return Codec.getShortBE(buffer, offset + LEVEL_UPDATE_OFFSET) & 0xFFFF;
    }

    /**
     * Valid values: B = Buy S = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #entryTypeRaw()}
     */
    public EntryType entryType() {
        return EntryType.get(entryTypeRaw());
    }

    /**
     * Valid values: B = Buy S = Sell
     *
     * @return the value as it was sent
     */
    public char entryTypeRaw() {
        return (char) (buffer.getByte(offset + ENTRY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Market by Level Price
     *
     * @return the value
     */
    public long marketByLevelPrice() {
        return Codec.getIntBE(buffer, offset + MARKET_BY_LEVEL_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Requested Quote quantity. Zero means any quanti- ty.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        LastMessage lastMessage = lastMessage();
        if (lastMessage == null) {
            builder.append(", lastMessage=").append(lastMessageRaw());
        }
        else {
            builder.append(", lastMessage=").append(lastMessage.name());
        }
        LevelUpdateAction levelUpdateAction = levelUpdateAction();
        if (levelUpdateAction == null) {
            builder.append(", levelUpdateAction=").append(levelUpdateActionRaw());
        }
        else {
            builder.append(", levelUpdateAction=").append(levelUpdateAction.name());
        }
        builder.append(", maxDepth=").append(maxDepth());
        builder.append(", levelUpdate=").append(levelUpdate());
        EntryType entryType = entryType();
        if (entryType == null) {
            builder.append(", entryType=").append(entryTypeRaw());
        }
        else {
            builder.append(", entryType=").append(entryType.name());
        }
        builder.append(", marketByLevelPrice=").append(marketByLevelPrice());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
