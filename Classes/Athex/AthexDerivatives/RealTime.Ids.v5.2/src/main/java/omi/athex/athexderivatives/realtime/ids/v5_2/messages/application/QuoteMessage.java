package omi.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.QuoteLevelsField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SymbolField;
import omi.athex.athexderivatives.realtime.ids.v5_2.groups.QuoteLevelEntry;
import omi.athex.athexderivatives.realtime.ids.v5_2.groups.QuoteLevelList;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Field;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.PrintOptions;

/**
 * Represents the QuoteMessage message from the RealTime protocol.
 *
 * <p>Transmitted when at least one side of the supported Quote levels for the given instrument becomes changed. The Ids will not send a Quote level that contains no data</p>
 */
public final class QuoteMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'B';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 18;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Quote Message";

    /**
     * The Instrument's fifteen character symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * The number of Bid and Ask levels contained in this message for the given instrument
     */
    private final QuoteLevelsField quoteLevels = new QuoteLevelsField();

    /**
     * One Bid and Ask level of the given instrument, repeated as many times as the Quote Levels field states
     */
    private final QuoteLevelList quoteLevel = new QuoteLevelList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, quoteLevels);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The Instrument's fifteen character symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * The number of Bid and Ask levels contained in this message for the given instrument
     *
     * @return the QuoteLevels field
     */
    public QuoteLevelsField quoteLevels() {
        return quoteLevels;
    }

    /**
     * One Bid and Ask level of the given instrument, repeated as many times as the Quote Levels field states
     *
     * <p>Encode writes this list's size to the QuoteLevels field.</p>
     *
     * @return the QuoteLevel entries
     */
    public QuoteLevelList quoteLevel() {
        return quoteLevel;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + quoteLevel.byteLength();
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!quoteLevels.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteLevelsField.BYTE_LENGTH;
        if (quoteLevels.value() == null) {
            return false;
        }
        if (!quoteLevel.parse(data, cursor, end, quoteLevels.value())) {
            return false;
        }
        cursor += quoteLevel.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (quoteLevel.size() > 999) {
            throw new IllegalStateException("quoteLevel holds " + quoteLevel.size() + " entries, more than its count field can state");
        }
        quoteLevels.value((long) quoteLevel.size());
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = quoteLevels.encode(data, cursor);
        cursor = quoteLevel.encode(data, cursor);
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
        quoteLevel.clear();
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
            if (field != quoteLevels && !field.isRecognized()) {
                return false;
            }
        }
        return quoteLevel.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != quoteLevels && !field.isValid()) {
                return false;
            }
        }
        if (!quoteLevel.isValid()) {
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
        if (!symbol.isDecoded()) {
            return Optional.of(symbol);
        }
        if (!quoteLevels.isDecoded()) {
            return Optional.of(quoteLevels);
        }
        if (!quoteLevel.isDecoded()) {
            return Optional.of(quoteLevel.failedEntry().flatMap(QuoteLevelEntry::failedAt).orElse(quoteLevels));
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
            case "Symbol" -> Optional.of(symbol);
            case "QuoteLevels" -> Optional.of(quoteLevels);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof QuoteMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(quoteLevel.diffFields(message.quoteLevel));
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
            quoteLevel.toFormattedString(builder, options);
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
        quoteLevel.toFormattedString(builder, nested);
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
        if (!(other instanceof QuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && quoteLevel.equals(message.quoteLevel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, quoteLevel);
    }
}
