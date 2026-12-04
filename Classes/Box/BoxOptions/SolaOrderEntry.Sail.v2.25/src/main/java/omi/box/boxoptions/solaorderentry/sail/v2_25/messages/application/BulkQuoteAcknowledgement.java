package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.GroupField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.NumberOfQuotesInErrorField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.QuoteIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.groups.BulkQuoteAcknowledgementOccurrenceEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.groups.BulkQuoteAcknowledgementOccurrenceList;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the BulkQuoteAcknowledgement message from the SolaOrderEntry protocol.
 */
public final class BulkQuoteAcknowledgement implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 13;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bulk Quote Acknowledgement";

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     */
    private final GroupField group = new GroupField();

    /**
     * If entered by Participant Quote ID is validated against the Quote ID received in the KD “Sail Bulk Quote Acknowledgment message”, On failed validation the system returns an ER “Sail Error Notice” message with the expected Quote ID. An empty Quote ID is accepted and not validated by the system. An empty Quote ID is defined as follows: All ‘ ‘ (blank) spaces 00000000 On all outbound messages with Quote ID, the Quote ID corresponds to the Quote ID referenced in the KD message.
     */
    private final QuoteIdField quoteId = new QuoteIdField();

    /**
     * Stated inline as Numeric (3)
     */
    private final NumberOfQuotesInErrorField numberOfQuotesInError = new NumberOfQuotesInErrorField();

    /**
     * The guide states this block as 1 to 280 occurrences.
     */
    private final BulkQuoteAcknowledgementOccurrenceList bulkQuoteAcknowledgementOccurrence = new BulkQuoteAcknowledgementOccurrenceList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(group, quoteId, numberOfQuotesInError);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * If entered by Participant Quote ID is validated against the Quote ID received in the KD “Sail Bulk Quote Acknowledgment message”, On failed validation the system returns an ER “Sail Error Notice” message with the expected Quote ID. An empty Quote ID is accepted and not validated by the system. An empty Quote ID is defined as follows: All ‘ ‘ (blank) spaces 00000000 On all outbound messages with Quote ID, the Quote ID corresponds to the Quote ID referenced in the KD message.
     *
     * @return the QuoteId field
     */
    public QuoteIdField quoteId() {
        return quoteId;
    }

    /**
     * Stated inline as Numeric (3)
     *
     * @return the NumberOfQuotesInError field
     */
    public NumberOfQuotesInErrorField numberOfQuotesInError() {
        return numberOfQuotesInError;
    }

    /**
     * The guide states this block as 1 to 280 occurrences.
     *
     * <p>Encode writes this list's size to the NumberOfQuotesInError field.</p>
     *
     * @return the BulkQuoteAcknowledgementOccurrence entries
     */
    public BulkQuoteAcknowledgementOccurrenceList bulkQuoteAcknowledgementOccurrence() {
        return bulkQuoteAcknowledgementOccurrence;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + bulkQuoteAcknowledgementOccurrence.byteLength();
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
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!quoteId.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteIdField.BYTE_LENGTH;
        if (!numberOfQuotesInError.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfQuotesInErrorField.BYTE_LENGTH;
        if (numberOfQuotesInError.value() == null) {
            return false;
        }
        if (!bulkQuoteAcknowledgementOccurrence.parse(data, cursor, end, numberOfQuotesInError.value())) {
            return false;
        }
        cursor += bulkQuoteAcknowledgementOccurrence.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (bulkQuoteAcknowledgementOccurrence.size() > 999) {
            throw new IllegalStateException("bulkQuoteAcknowledgementOccurrence holds " + bulkQuoteAcknowledgementOccurrence.size() + " entries, more than its count field can state");
        }
        numberOfQuotesInError.value((long) bulkQuoteAcknowledgementOccurrence.size());
        int cursor = offset;
        cursor = group.encode(data, cursor);
        cursor = quoteId.encode(data, cursor);
        cursor = numberOfQuotesInError.encode(data, cursor);
        cursor = bulkQuoteAcknowledgementOccurrence.encode(data, cursor);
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
        bulkQuoteAcknowledgementOccurrence.clear();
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
            if (field != numberOfQuotesInError && !field.isRecognized()) {
                return false;
            }
        }
        return bulkQuoteAcknowledgementOccurrence.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfQuotesInError && !field.isValid()) {
                return false;
            }
        }
        if (!bulkQuoteAcknowledgementOccurrence.isValid()) {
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
        if (!group.isDecoded()) {
            return Optional.of(group);
        }
        if (!quoteId.isDecoded()) {
            return Optional.of(quoteId);
        }
        if (!numberOfQuotesInError.isDecoded()) {
            return Optional.of(numberOfQuotesInError);
        }
        if (!bulkQuoteAcknowledgementOccurrence.isDecoded()) {
            return Optional.of(bulkQuoteAcknowledgementOccurrence.failedEntry().flatMap(BulkQuoteAcknowledgementOccurrenceEntry::failedAt).orElse(numberOfQuotesInError));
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
            case "QuoteId" -> Optional.of(quoteId);
            case "NumberOfQuotesInError" -> Optional.of(numberOfQuotesInError);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BulkQuoteAcknowledgement message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(bulkQuoteAcknowledgementOccurrence.diffFields(message.bulkQuoteAcknowledgementOccurrence));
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
            bulkQuoteAcknowledgementOccurrence.toFormattedString(builder, options);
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
        bulkQuoteAcknowledgementOccurrence.toFormattedString(builder, nested);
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
        if (!(other instanceof BulkQuoteAcknowledgement message)) {
            return false;
        }
        return fields.equals(message.fields) && bulkQuoteAcknowledgementOccurrence.equals(message.bulkQuoteAcknowledgementOccurrence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, bulkQuoteAcknowledgementOccurrence);
    }
}
