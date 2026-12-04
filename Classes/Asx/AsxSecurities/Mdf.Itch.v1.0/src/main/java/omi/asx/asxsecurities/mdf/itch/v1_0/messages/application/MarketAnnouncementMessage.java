package omi.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CommodityCodeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.DocumentUrlField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ExchangeIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.HeaderField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ItemsUrlField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MarketIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MessageInformationTypeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MessagePriorityField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MessageSourceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfMessageItemsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfMessagesItemsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OrderBookIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TimestampNanosecondsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.groups.ArrayOfMessageItemsEntry;
import omi.asx.asxsecurities.mdf.itch.v1_0.groups.ArrayOfMessageItemsList;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Field;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.PrintOptions;

/**
 * Represents the MarketAnnouncementMessage message from the Mdf protocol.
 *
 * <p>Publishes Market Announcements for Order Books, Markets, Underlyings or Exchanges.</p>
 */
public final class MarketAnnouncementMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'N';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 440;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market Announcement Message";

    /**
     * Nanoseconds portion of the timestamp.
     */
    private final TimestampNanosecondsField timestampNanoseconds = new TimestampNanosecondsField();

    /**
     * Denotes the primary identifier of an order book.
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * Exchange code
     */
    private final ExchangeIdField exchangeId = new ExchangeIdField();

    /**
     * Market ID
     */
    private final MarketIdField marketId = new MarketIdField();

    /**
     * Kind of message sent in announcement.
     */
    private final MessageInformationTypeField messageInformationType = new MessageInformationTypeField();

    /**
     * A description of the source of the message, e.g. the market control.
     */
    private final MessageSourceField messageSource = new MessageSourceField();

    /**
     * Message priority
     */
    private final MessagePriorityField messagePriority = new MessagePriorityField();

    /**
     * Header of the message.
     */
    private final HeaderField header = new HeaderField();

    /**
     * Characters in Document URL link.
     */
    private final ItemsUrlField itemsUrl = new ItemsUrlField();

    /**
     * The URL link where more information may be found, typically a document.
     */
    private final DocumentUrlField documentUrl = new DocumentUrlField();

    /**
     * The number of message items in the following array. A maximum of 10 items may be used.
     */
    private final NumberOfMessageItemsField numberOfMessageItems = new NumberOfMessageItemsField();

    /**
     * Duplicate field of Number of Message Items. Not used for current encoding
     */
    private final NumberOfMessagesItemsField numberOfMessagesItems = new NumberOfMessagesItemsField();

    /**
     * ID of the Underlying instrument (Underlying Order Book ID)
     */
    private final CommodityCodeField commodityCode = new CommodityCodeField();

    /**
     * Array of Message items
     */
    private final ArrayOfMessageItemsList arrayOfMessageItems = new ArrayOfMessageItemsList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampNanoseconds, orderBookId, exchangeId, marketId, messageInformationType, messageSource, messagePriority, header, itemsUrl, documentUrl, numberOfMessageItems, numberOfMessagesItems, commodityCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds portion of the timestamp.
     *
     * @return the TimestampNanoseconds field
     */
    public TimestampNanosecondsField timestampNanoseconds() {
        return timestampNanoseconds;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the OrderBookId field
     */
    public OrderBookIdField orderBookId() {
        return orderBookId;
    }

    /**
     * Exchange code
     *
     * @return the ExchangeId field
     */
    public ExchangeIdField exchangeId() {
        return exchangeId;
    }

    /**
     * Market ID
     *
     * @return the MarketId field
     */
    public MarketIdField marketId() {
        return marketId;
    }

    /**
     * Kind of message sent in announcement.
     *
     * @return the MessageInformationType field
     */
    public MessageInformationTypeField messageInformationType() {
        return messageInformationType;
    }

    /**
     * A description of the source of the message, e.g. the market control.
     *
     * @return the MessageSource field
     */
    public MessageSourceField messageSource() {
        return messageSource;
    }

    /**
     * Message priority
     *
     * @return the MessagePriority field
     */
    public MessagePriorityField messagePriority() {
        return messagePriority;
    }

    /**
     * Header of the message.
     *
     * @return the Header field
     */
    public HeaderField header() {
        return header;
    }

    /**
     * Characters in Document URL link.
     *
     * @return the ItemsUrl field
     */
    public ItemsUrlField itemsUrl() {
        return itemsUrl;
    }

    /**
     * The URL link where more information may be found, typically a document.
     *
     * @return the DocumentUrl field
     */
    public DocumentUrlField documentUrl() {
        return documentUrl;
    }

    /**
     * The number of message items in the following array. A maximum of 10 items may be used.
     *
     * @return the NumberOfMessageItems field
     */
    public NumberOfMessageItemsField numberOfMessageItems() {
        return numberOfMessageItems;
    }

    /**
     * Duplicate field of Number of Message Items. Not used for current encoding
     *
     * @return the NumberOfMessagesItems field
     */
    public NumberOfMessagesItemsField numberOfMessagesItems() {
        return numberOfMessagesItems;
    }

    /**
     * ID of the Underlying instrument (Underlying Order Book ID)
     *
     * @return the CommodityCode field
     */
    public CommodityCodeField commodityCode() {
        return commodityCode;
    }

    /**
     * Array of Message items
     *
     * <p>Encode writes this list's size to the NumberOfMessageItems field.</p>
     *
     * @return the ArrayOfMessageItems entries
     */
    public ArrayOfMessageItemsList arrayOfMessageItems() {
        return arrayOfMessageItems;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + arrayOfMessageItems.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!timestampNanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampNanosecondsField.BYTE_LENGTH;
        if (!orderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookIdField.BYTE_LENGTH;
        if (!exchangeId.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeIdField.BYTE_LENGTH;
        if (!marketId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketIdField.BYTE_LENGTH;
        if (!messageInformationType.parse(data, cursor)) {
            return false;
        }
        cursor += MessageInformationTypeField.BYTE_LENGTH;
        if (!messageSource.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSourceField.BYTE_LENGTH;
        if (!messagePriority.parse(data, cursor)) {
            return false;
        }
        cursor += MessagePriorityField.BYTE_LENGTH;
        if (!header.parse(data, cursor)) {
            return false;
        }
        cursor += HeaderField.BYTE_LENGTH;
        if (!itemsUrl.parse(data, cursor)) {
            return false;
        }
        cursor += ItemsUrlField.BYTE_LENGTH;
        if (!documentUrl.parse(data, cursor)) {
            return false;
        }
        cursor += DocumentUrlField.BYTE_LENGTH;
        if (!numberOfMessageItems.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfMessageItemsField.BYTE_LENGTH;
        if (!numberOfMessagesItems.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfMessagesItemsField.BYTE_LENGTH;
        if (!arrayOfMessageItems.parse(data, cursor, end - 4, numberOfMessageItems.value())) {
            return false;
        }
        cursor += arrayOfMessageItems.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        return commodityCode.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (arrayOfMessageItems.size() > 255) {
            throw new IllegalStateException("arrayOfMessageItems holds " + arrayOfMessageItems.size() + " entries, more than its count field can state");
        }
        numberOfMessageItems.value((short) arrayOfMessageItems.size());
        int cursor = offset;
        cursor = timestampNanoseconds.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = exchangeId.encode(data, cursor);
        cursor = marketId.encode(data, cursor);
        cursor = messageInformationType.encode(data, cursor);
        cursor = messageSource.encode(data, cursor);
        cursor = messagePriority.encode(data, cursor);
        cursor = header.encode(data, cursor);
        cursor = itemsUrl.encode(data, cursor);
        cursor = documentUrl.encode(data, cursor);
        cursor = numberOfMessageItems.encode(data, cursor);
        cursor = numberOfMessagesItems.encode(data, cursor);
        cursor = arrayOfMessageItems.encode(data, cursor);
        cursor = commodityCode.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        arrayOfMessageItems.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfMessageItems && !field.isRecognized()) {
                return false;
            }
        }
        return arrayOfMessageItems.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfMessageItems && !field.isValid()) {
                return false;
            }
        }
        if (!arrayOfMessageItems.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        if (!timestampNanoseconds.isDecoded()) {
            return Optional.of(timestampNanoseconds);
        }
        if (!orderBookId.isDecoded()) {
            return Optional.of(orderBookId);
        }
        if (!exchangeId.isDecoded()) {
            return Optional.of(exchangeId);
        }
        if (!marketId.isDecoded()) {
            return Optional.of(marketId);
        }
        if (!messageInformationType.isDecoded()) {
            return Optional.of(messageInformationType);
        }
        if (!messageSource.isDecoded()) {
            return Optional.of(messageSource);
        }
        if (!messagePriority.isDecoded()) {
            return Optional.of(messagePriority);
        }
        if (!header.isDecoded()) {
            return Optional.of(header);
        }
        if (!itemsUrl.isDecoded()) {
            return Optional.of(itemsUrl);
        }
        if (!documentUrl.isDecoded()) {
            return Optional.of(documentUrl);
        }
        if (!numberOfMessageItems.isDecoded()) {
            return Optional.of(numberOfMessageItems);
        }
        if (!numberOfMessagesItems.isDecoded()) {
            return Optional.of(numberOfMessagesItems);
        }
        if (!arrayOfMessageItems.isDecoded()) {
            return Optional.of(arrayOfMessageItems.failedEntry().flatMap(ArrayOfMessageItemsEntry::failedAt).orElse(numberOfMessageItems));
        }
        if (!commodityCode.isDecoded()) {
            return Optional.of(commodityCode);
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "TimestampNanoseconds" -> Optional.of(timestampNanoseconds);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "ExchangeId" -> Optional.of(exchangeId);
            case "MarketId" -> Optional.of(marketId);
            case "MessageInformationType" -> Optional.of(messageInformationType);
            case "MessageSource" -> Optional.of(messageSource);
            case "MessagePriority" -> Optional.of(messagePriority);
            case "Header" -> Optional.of(header);
            case "ItemsUrl" -> Optional.of(itemsUrl);
            case "DocumentUrl" -> Optional.of(documentUrl);
            case "NumberOfMessageItems" -> Optional.of(numberOfMessageItems);
            case "NumberOfMessagesItems" -> Optional.of(numberOfMessagesItems);
            case "CommodityCode" -> Optional.of(commodityCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketAnnouncementMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(arrayOfMessageItems.diffFields(message.arrayOfMessageItems));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            arrayOfMessageItems.toFormattedString(builder, options);
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        arrayOfMessageItems.toFormattedString(builder, nested);
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketAnnouncementMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && arrayOfMessageItems.equals(message.arrayOfMessageItems);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, arrayOfMessageItems);
    }
}
