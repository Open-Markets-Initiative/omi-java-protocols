package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NumberOfQuotesField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.QuoteIdentifierOnThisGroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.BulkQuotePrice10Quantity6OccurrenceEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.BulkQuotePrice10Quantity6OccurrenceList;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.IncomingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the BulkQuotePrice10Quantity6 message from the SolaOrderEntry protocol.
 *
 * <p>This is a set of messages sent by the Participant to enter Bulk Quotes. The second letter of Message Type indicates the quantity and price formats. It is acknowledged by the LA: Bulk Quote Acknowledgement message.</p>
 */
public final class BulkQuotePrice10Quantity6 implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 35;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bulk Quote Price 10 Quantity 6";

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final GroupField group = new GroupField();

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     */
    private final QuoteIdentifierOnThisGroupField quoteIdentifierOnThisGroup = new QuoteIdentifierOnThisGroupField();

    /**
     * Stated inline as Numeric (3)
     */
    private final NumberOfQuotesField numberOfQuotes = new NumberOfQuotesField();

    /**
     * 1 to 280 occurrences
     */
    private final BulkQuotePrice10Quantity6OccurrenceList bulkQuotePrice10Quantity6Occurrence = new BulkQuotePrice10Quantity6OccurrenceList();

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final IncomingMessagesHeader incomingMessagesHeader = new IncomingMessagesHeader();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(incomingMessagesHeader.fields(), List.<Field>of(group), List.<Field>of(quoteIdentifierOnThisGroup), List.<Field>of(numberOfQuotes)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * @return the QuoteIdentifierOnThisGroup field
     */
    public QuoteIdentifierOnThisGroupField quoteIdentifierOnThisGroup() {
        return quoteIdentifierOnThisGroup;
    }

    /**
     * Stated inline as Numeric (3)
     *
     * @return the NumberOfQuotes field
     */
    public NumberOfQuotesField numberOfQuotes() {
        return numberOfQuotes;
    }

    /**
     * 1 to 280 occurrences
     *
     * <p>Encode writes this list's size to the NumberOfQuotes field.</p>
     *
     * @return the BulkQuotePrice10Quantity6Occurrence entries
     */
    public BulkQuotePrice10Quantity6OccurrenceList bulkQuotePrice10Quantity6Occurrence() {
        return bulkQuotePrice10Quantity6Occurrence;
    }

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the IncomingMessagesHeader record
     */
    public IncomingMessagesHeader incomingMessagesHeader() {
        return incomingMessagesHeader;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + bulkQuotePrice10Quantity6Occurrence.byteLength();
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
        if (!incomingMessagesHeader.parseFrom(data, cursor, end - 13)) {
            return false;
        }
        cursor += incomingMessagesHeader.byteLength();
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!quoteIdentifierOnThisGroup.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteIdentifierOnThisGroupField.BYTE_LENGTH;
        if (!numberOfQuotes.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfQuotesField.BYTE_LENGTH;
        if (numberOfQuotes.value() == null) {
            return false;
        }
        if (!bulkQuotePrice10Quantity6Occurrence.parse(data, cursor, end, numberOfQuotes.value())) {
            return false;
        }
        cursor += bulkQuotePrice10Quantity6Occurrence.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (bulkQuotePrice10Quantity6Occurrence.size() > 999) {
            throw new IllegalStateException("bulkQuotePrice10Quantity6Occurrence holds " + bulkQuotePrice10Quantity6Occurrence.size() + " entries, more than its count field can state");
        }
        numberOfQuotes.value((long) bulkQuotePrice10Quantity6Occurrence.size());
        int cursor = offset;
        cursor = incomingMessagesHeader.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = quoteIdentifierOnThisGroup.encode(data, cursor);
        cursor = numberOfQuotes.encode(data, cursor);
        cursor = bulkQuotePrice10Quantity6Occurrence.encode(data, cursor);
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
        incomingMessagesHeader.clear();
        bulkQuotePrice10Quantity6Occurrence.clear();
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
            if (field != numberOfQuotes && !field.isRecognized()) {
                return false;
            }
        }
        return bulkQuotePrice10Quantity6Occurrence.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfQuotes && !field.isValid()) {
                return false;
            }
        }
        if (!bulkQuotePrice10Quantity6Occurrence.isValid()) {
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
        if (!incomingMessagesHeader.isDecoded()) {
            return incomingMessagesHeader.failedAt();
        }
        if (!group.isDecoded()) {
            return Optional.of(group);
        }
        if (!quoteIdentifierOnThisGroup.isDecoded()) {
            return Optional.of(quoteIdentifierOnThisGroup);
        }
        if (!numberOfQuotes.isDecoded()) {
            return Optional.of(numberOfQuotes);
        }
        if (!bulkQuotePrice10Quantity6Occurrence.isDecoded()) {
            return Optional.of(bulkQuotePrice10Quantity6Occurrence.failedEntry().flatMap(BulkQuotePrice10Quantity6OccurrenceEntry::failedAt).orElse(numberOfQuotes));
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
            case "Group" -> Optional.of(group);
            case "QuoteIdentifierOnThisGroup" -> Optional.of(quoteIdentifierOnThisGroup);
            case "NumberOfQuotes" -> Optional.of(numberOfQuotes);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BulkQuotePrice10Quantity6 message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(bulkQuotePrice10Quantity6Occurrence.diffFields(message.bulkQuotePrice10Quantity6Occurrence));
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
            bulkQuotePrice10Quantity6Occurrence.toFormattedString(builder, options);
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
        bulkQuotePrice10Quantity6Occurrence.toFormattedString(builder, nested);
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
        if (!(other instanceof BulkQuotePrice10Quantity6 message)) {
            return false;
        }
        return fields.equals(message.fields) && bulkQuotePrice10Quantity6Occurrence.equals(message.bulkQuotePrice10Quantity6Occurrence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, bulkQuotePrice10Quantity6Occurrence);
    }
}
