package omi.nasdaq.gemxoptions.quoting.sqf.v9_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.BadgeField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.MessageIdField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.NumberOfLegsField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.UnderlyingSymbolField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.groups.ComplexLegsEntry;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.groups.ComplexLegsList;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Field;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Message;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.types.PrintOptions;

/**
 * Represents the AddComplexInstrumentRequestMessage message from the Quoting protocol.
 *
 * <p>Defines a new complex instrument. A valid request results in an Add Complex Instrument Reply with Status Code space and a Complex Instrument Directory message.</p>
 */
public final class AddComplexInstrumentRequestMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Add Complex Instrument Request Message";

    /**
     * Participant identifier
     */
    private final BadgeField badge = new BadgeField();

    /**
     * Message ID. Binary data type: any combination of bits.
     */
    private final MessageIdField messageId = new MessageIdField();

    /**
     * Denotes the unique underlying stock symbol for the option symbol. Normally matches the stock symbol.
     */
    private final UnderlyingSymbolField underlyingSymbol = new UnderlyingSymbolField();

    /**
     * Number of legs in the combo.
     */
    private final NumberOfLegsField numberOfLegs = new NumberOfLegsField();

    /**
     * Leg Definitions, Repeated Number Of Legs times
     */
    private final ComplexLegsList complexLegs = new ComplexLegsList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(badge, messageId, underlyingSymbol, numberOfLegs);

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
     * Denotes the unique underlying stock symbol for the option symbol. Normally matches the stock symbol.
     *
     * @return the UnderlyingSymbol field
     */
    public UnderlyingSymbolField underlyingSymbol() {
        return underlyingSymbol;
    }

    /**
     * Number of legs in the combo.
     *
     * @return the NumberOfLegs field
     */
    public NumberOfLegsField numberOfLegs() {
        return numberOfLegs;
    }

    /**
     * Leg Definitions, Repeated Number Of Legs times
     *
     * <p>Encode writes this list's size to the NumberOfLegs field.</p>
     *
     * @return the ComplexLegs entries
     */
    public ComplexLegsList complexLegs() {
        return complexLegs;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + complexLegs.byteLength();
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
        if (!badge.parse(data, cursor)) {
            return false;
        }
        cursor += BadgeField.BYTE_LENGTH;
        if (!messageId.parse(data, cursor)) {
            return false;
        }
        cursor += MessageIdField.BYTE_LENGTH;
        if (!underlyingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolField.BYTE_LENGTH;
        if (!numberOfLegs.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfLegsField.BYTE_LENGTH;
        if (!complexLegs.parse(data, cursor, end, numberOfLegs.value())) {
            return false;
        }
        cursor += complexLegs.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (complexLegs.size() > 255) {
            throw new IllegalStateException("complexLegs holds " + complexLegs.size() + " entries, more than its count field can state");
        }
        numberOfLegs.value((short) complexLegs.size());
        int cursor = offset;
        cursor = badge.encode(data, cursor);
        cursor = messageId.encode(data, cursor);
        cursor = underlyingSymbol.encode(data, cursor);
        cursor = numberOfLegs.encode(data, cursor);
        cursor = complexLegs.encode(data, cursor);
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
        complexLegs.clear();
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
            if (field != numberOfLegs && !field.isRecognized()) {
                return false;
            }
        }
        return complexLegs.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfLegs && !field.isValid()) {
                return false;
            }
        }
        if (!complexLegs.isValid()) {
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
        if (!underlyingSymbol.isDecoded()) {
            return Optional.of(underlyingSymbol);
        }
        if (!numberOfLegs.isDecoded()) {
            return Optional.of(numberOfLegs);
        }
        if (!complexLegs.isDecoded()) {
            return Optional.of(complexLegs.failedEntry().flatMap(ComplexLegsEntry::failedAt).orElse(numberOfLegs));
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
            case "UnderlyingSymbol" -> Optional.of(underlyingSymbol);
            case "NumberOfLegs" -> Optional.of(numberOfLegs);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AddComplexInstrumentRequestMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(complexLegs.diffFields(message.complexLegs));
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
            complexLegs.toFormattedString(builder, options);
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
        complexLegs.toFormattedString(builder, nested);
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
        if (!(other instanceof AddComplexInstrumentRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && complexLegs.equals(message.complexLegs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, complexLegs);
    }
}
