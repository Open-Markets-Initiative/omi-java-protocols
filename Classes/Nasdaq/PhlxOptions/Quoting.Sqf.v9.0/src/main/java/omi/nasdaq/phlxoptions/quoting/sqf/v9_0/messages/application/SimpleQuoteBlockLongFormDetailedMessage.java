package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.BadgeField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.MessageIdField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.QuoteCountField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.SentTimestampField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.groups.SimpleQuotesLongFormEntry;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.groups.SimpleQuotesLongFormList;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Field;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.PrintOptions;

/**
 * Represents the SimpleQuoteBlockLongFormDetailedMessage message from the Quoting protocol.
 *
 * <p>Simple Quote Block (long form) including SentTimestamp, results in a Detailed Quote Block Reply (Qs).</p>
 */
public final class SimpleQuoteBlockLongFormDetailedMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 22;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Simple Quote Block Long Form Detailed Message";

    /**
     * Participant identifier
     */
    private final BadgeField badge = new BadgeField();

    /**
     * Message ID. Binary data type: any combination of bits.
     */
    private final MessageIdField messageId = new MessageIdField();

    /**
     * UNIX epoch time in nanoseconds. Time the message is sent to the Exchange; passed to CAT
     */
    private final SentTimestampField sentTimestamp = new SentTimestampField();

    /**
     * Number of quotes in the message (1 to 200)
     */
    private final QuoteCountField quoteCount = new QuoteCountField();

    /**
     * Quotes of a Simple Quote Block (long form)
     */
    private final SimpleQuotesLongFormList simpleQuotesLongForm = new SimpleQuotesLongFormList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(badge, messageId, sentTimestamp, quoteCount);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Participant identifier
     *
     * @return the Badge field
     */
    public BadgeField badge() {
        return badge;
    }

    /**
     * Message ID. Binary data type: any combination of bits.
     *
     * @return the MessageId field
     */
    public MessageIdField messageId() {
        return messageId;
    }

    /**
     * UNIX epoch time in nanoseconds. Time the message is sent to the Exchange; passed to CAT
     *
     * @return the SentTimestamp field
     */
    public SentTimestampField sentTimestamp() {
        return sentTimestamp;
    }

    /**
     * Number of quotes in the message (1 to 200)
     *
     * @return the QuoteCount field
     */
    public QuoteCountField quoteCount() {
        return quoteCount;
    }

    /**
     * Quotes of a Simple Quote Block (long form)
     *
     * <p>Encode writes this list's size to the QuoteCount field.</p>
     *
     * @return the SimpleQuotesLongForm entries
     */
    public SimpleQuotesLongFormList simpleQuotesLongForm() {
        return simpleQuotesLongForm;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + simpleQuotesLongForm.byteLength();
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
        return Optional.ofNullable(sentTimestamp.value());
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
        if (!badge.parse(data, cursor)) {
            return false;
        }
        cursor += BadgeField.BYTE_LENGTH;
        if (!messageId.parse(data, cursor)) {
            return false;
        }
        cursor += MessageIdField.BYTE_LENGTH;
        if (!sentTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += SentTimestampField.BYTE_LENGTH;
        if (!quoteCount.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteCountField.BYTE_LENGTH;
        if (!simpleQuotesLongForm.parse(data, cursor, end, quoteCount.value())) {
            return false;
        }
        cursor += simpleQuotesLongForm.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (simpleQuotesLongForm.size() > 65535) {
            throw new IllegalStateException("simpleQuotesLongForm holds " + simpleQuotesLongForm.size() + " entries, more than its count field can state");
        }
        quoteCount.value(simpleQuotesLongForm.size());
        int cursor = offset;
        cursor = badge.encode(data, cursor);
        cursor = messageId.encode(data, cursor);
        cursor = sentTimestamp.encode(data, cursor);
        cursor = quoteCount.encode(data, cursor);
        cursor = simpleQuotesLongForm.encode(data, cursor);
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
        simpleQuotesLongForm.clear();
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
            if (field != quoteCount && !field.isRecognized()) {
                return false;
            }
        }
        return simpleQuotesLongForm.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != quoteCount && !field.isValid()) {
                return false;
            }
        }
        if (!simpleQuotesLongForm.isValid()) {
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
        if (!badge.isDecoded()) {
            return Optional.of(badge);
        }
        if (!messageId.isDecoded()) {
            return Optional.of(messageId);
        }
        if (!sentTimestamp.isDecoded()) {
            return Optional.of(sentTimestamp);
        }
        if (!quoteCount.isDecoded()) {
            return Optional.of(quoteCount);
        }
        if (!simpleQuotesLongForm.isDecoded()) {
            return Optional.of(simpleQuotesLongForm.failedEntry().flatMap(SimpleQuotesLongFormEntry::failedAt).orElse(quoteCount));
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
            case "Badge" -> Optional.of(badge);
            case "MessageId" -> Optional.of(messageId);
            case "SentTimestamp" -> Optional.of(sentTimestamp);
            case "QuoteCount" -> Optional.of(quoteCount);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SimpleQuoteBlockLongFormDetailedMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(simpleQuotesLongForm.diffFields(message.simpleQuotesLongForm));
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
            simpleQuotesLongForm.toFormattedString(builder, options);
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
        simpleQuotesLongForm.toFormattedString(builder, nested);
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
        if (!(other instanceof SimpleQuoteBlockLongFormDetailedMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && simpleQuotesLongForm.equals(message.simpleQuotesLongForm);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, simpleQuotesLongForm);
    }
}
