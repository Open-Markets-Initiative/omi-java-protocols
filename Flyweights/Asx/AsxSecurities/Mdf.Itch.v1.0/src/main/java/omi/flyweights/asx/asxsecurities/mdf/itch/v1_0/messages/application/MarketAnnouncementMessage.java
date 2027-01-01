package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.MessageInformationType;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.MessagePriority;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.groups.ArrayOfMessageItemsEntry;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.groups.ArrayOfMessageItemsList;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.TextView;

/**
 * Represents the MarketAnnouncementMessage message from the Mdf protocol.
 *
 * <p>
 * Publishes Market Announcements for Order Books, Markets, Underlyings or Exchanges.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketAnnouncementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Announcement Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 440;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 8;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 12;

    /**
     * Where {@link #messageInformationType()} starts, from the message's start.
     */
    public static final int MESSAGE_INFORMATION_TYPE_OFFSET = 16;

    /**
     * Where {@link #messageSource()} starts, from the message's start.
     */
    public static final int MESSAGE_SOURCE_OFFSET = 17;

    /**
     * Where {@link #messagePriority()} starts, from the message's start.
     */
    public static final int MESSAGE_PRIORITY_OFFSET = 97;

    /**
     * Where {@link #header()} starts, from the message's start.
     */
    public static final int HEADER_OFFSET = 98;

    /**
     * Where {@link #itemsUrl()} starts, from the message's start.
     */
    public static final int ITEMS_URL_OFFSET = 178;

    /**
     * Where {@link #documentUrl()} starts, from the message's start.
     */
    public static final int DOCUMENT_URL_OFFSET = 179;

    /**
     * Where {@link #numberOfMessageItems()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MESSAGE_ITEMS_OFFSET = 434;

    /**
     * Where {@link #numberOfMessagesItems()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MESSAGES_ITEMS_OFFSET = 435;

    /**
     * Where {@link #arrayOfMessageItems()} starts, from the message's start.
     */
    public static final int ARRAY_OF_MESSAGE_ITEMS_OFFSET = 436;

    private final TextView messageSourceView = new TextView(80, (byte) ' ', false, true);

    private final TextView headerView = new TextView(80, (byte) ' ', false, true);

    private final TextView documentUrlView = new TextView(255, (byte) ' ', false, true);

    private final ArrayOfMessageItemsList arrayOfMessageItemsList = new ArrayOfMessageItemsList();

    private int arrayOfMessageItemsStart;

    private int arrayOfMessageItemsCount;

    private int arrayOfMessageItemsStride;

    private int arrayOfMessageItemsEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketAnnouncementMessage() {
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

        at = ARRAY_OF_MESSAGE_ITEMS_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = numberOfMessageItems();
        stride = ArrayOfMessageItemsEntry.BYTE_LENGTH;
        arrayOfMessageItemsStart = (int) at;
        arrayOfMessageItemsCount = (int) count;
        arrayOfMessageItemsStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        arrayOfMessageItemsEnd = (int) at;

        return (int) Math.min(at + 4, Integer.MAX_VALUE);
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
     * Exchange code
     *
     * @return the value
     */
    public long exchangeId() {
        return Codec.getIntBE(buffer, offset + EXCHANGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market ID
     *
     * @return the value
     */
    public long marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Kind of message sent in announcement.
     *
     * @return the value, or null when the protocol declares none for {@link #messageInformationTypeRaw()}
     */
    public MessageInformationType messageInformationType() {
        return MessageInformationType.get(messageInformationTypeRaw());
    }

    /**
     * Kind of message sent in announcement.
     *
     * @return the value as it was sent
     */
    public short messageInformationTypeRaw() {
        return (short) (buffer.getByte(offset + MESSAGE_INFORMATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * A description of the source of the message, e.g. the market control.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView messageSource() {
        return messageSourceView.wrap(buffer, offset + MESSAGE_SOURCE_OFFSET);
    }

    /**
     * Message priority
     *
     * @return the value, or null when the protocol declares none for {@link #messagePriorityRaw()}
     */
    public MessagePriority messagePriority() {
        return MessagePriority.get(messagePriorityRaw());
    }

    /**
     * Message priority
     *
     * @return the value as it was sent
     */
    public short messagePriorityRaw() {
        return (short) (buffer.getByte(offset + MESSAGE_PRIORITY_OFFSET) & 0xFF);
    }

    /**
     * Header of the message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView header() {
        return headerView.wrap(buffer, offset + HEADER_OFFSET);
    }

    /**
     * Characters in Document URL link.
     *
     * @return the value
     */
    public short itemsUrl() {
        return (short) (buffer.getByte(offset + ITEMS_URL_OFFSET) & 0xFF);
    }

    /**
     * The URL link where more information may be found, typically a document.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView documentUrl() {
        return documentUrlView.wrap(buffer, offset + DOCUMENT_URL_OFFSET);
    }

    /**
     * The number of message items in the following array. A maximum of 10 items may be used.
     *
     * @return the value
     */
    public short numberOfMessageItems() {
        return (short) (buffer.getByte(offset + NUMBER_OF_MESSAGE_ITEMS_OFFSET) & 0xFF);
    }

    /**
     * Duplicate field of Number of Message Items. Not used for current encoding
     *
     * @return the value
     */
    public short numberOfMessagesItems() {
        return (short) (buffer.getByte(offset + NUMBER_OF_MESSAGES_ITEMS_OFFSET) & 0xFF);
    }

    /**
     * ID of the Underlying instrument (Underlying Order Book ID)
     *
     * @return the value
     */
    public long commodityCode() {
        return Codec.getIntBE(buffer, offset + offsetOfCommodityCode()) & 0xFFFFFFFFL;
    }

    private int offsetOfCommodityCode() {
        return arrayOfMessageItemsEnd;
    }

    /**
     * Array of Message items
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfMessageItems()} counts
     */
    public ArrayOfMessageItemsList arrayOfMessageItems() {
        return arrayOfMessageItemsList.wrap(buffer, offset + arrayOfMessageItemsStart, arrayOfMessageItemsCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", exchangeId=").append(exchangeId());
        builder.append(", marketId=").append(marketId());
        MessageInformationType messageInformationType = messageInformationType();
        if (messageInformationType == null) {
            builder.append(", messageInformationType=").append(messageInformationTypeRaw());
        }
        else {
            builder.append(", messageInformationType=").append(messageInformationType.name());
        }
        builder.append(", messageSource=").append(messageSource());
        MessagePriority messagePriority = messagePriority();
        if (messagePriority == null) {
            builder.append(", messagePriority=").append(messagePriorityRaw());
        }
        else {
            builder.append(", messagePriority=").append(messagePriority.name());
        }
        builder.append(", header=").append(header());
        builder.append(", itemsUrl=").append(itemsUrl());
        builder.append(", documentUrl=").append(documentUrl());
        builder.append(", numberOfMessageItems=").append(numberOfMessageItems());
        builder.append(", numberOfMessagesItems=").append(numberOfMessagesItems());
        builder.append(", commodityCode=").append(commodityCode());
        builder.append(", arrayOfMessageItems=[");
        ArrayOfMessageItemsList entries = arrayOfMessageItems();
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
