package omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.nomoptions.itto.itch.v3_2.fields.NanosecondsField;
import omi.nasdaq.nomoptions.itto.itch.v3_2.fields.TotalNumberOfReferenceNumberDeltasField;
import omi.nasdaq.nomoptions.itto.itch.v3_2.groups.ReferenceNumberDeltasEntry;
import omi.nasdaq.nomoptions.itto.itch.v3_2.groups.ReferenceNumberDeltasList;
import omi.nasdaq.nomoptions.itto.itch.v3_2.types.Field;
import omi.nasdaq.nomoptions.itto.itch.v3_2.types.Message;
import omi.nasdaq.nomoptions.itto.itch.v3_2.types.PrintOptions;

/**
 * Represents the BlockSingleSideDeleteMessage message from the Itto protocol.
 *
 * <p>Contains a block of Single Side Deletes. Each reference number inside the block represents an order or a side of a quote that is being cancelled; all remaining contracts are no longer accessible so the side should be removed from the book.</p>
 */
public final class BlockSingleSideDeleteMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'Z';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 6;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Block Single Side Delete Message";

    /**
     * Nanoseconds portion of timestamp
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * The number of single side deletes in this block. Max possible value = 360
     */
    private final TotalNumberOfReferenceNumberDeltasField totalNumberOfReferenceNumberDeltas = new TotalNumberOfReferenceNumberDeltasField();

    /**
     * The block of single side deletes, one four byte reference number delta per entry at offset 4n + 7, repeated Total Number of Reference Number Deltas times.
     */
    private final ReferenceNumberDeltasList referenceNumberDeltas = new ReferenceNumberDeltasList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, totalNumberOfReferenceNumberDeltas);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds portion of timestamp
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * The number of single side deletes in this block. Max possible value = 360
     *
     * @return the TotalNumberOfReferenceNumberDeltas field
     */
    public TotalNumberOfReferenceNumberDeltasField totalNumberOfReferenceNumberDeltas() {
        return totalNumberOfReferenceNumberDeltas;
    }

    /**
     * The block of single side deletes, one four byte reference number delta per entry at offset 4n + 7, repeated Total Number of Reference Number Deltas times.
     *
     * <p>Encode writes this list's size to the TotalNumberOfReferenceNumberDeltas field.</p>
     *
     * @return the ReferenceNumberDeltas entries
     */
    public ReferenceNumberDeltasList referenceNumberDeltas() {
        return referenceNumberDeltas;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + referenceNumberDeltas.byteLength();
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
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!totalNumberOfReferenceNumberDeltas.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfReferenceNumberDeltasField.BYTE_LENGTH;
        if (!referenceNumberDeltas.parse(data, cursor, end, totalNumberOfReferenceNumberDeltas.value())) {
            return false;
        }
        cursor += referenceNumberDeltas.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (referenceNumberDeltas.size() > 65535) {
            throw new IllegalStateException("referenceNumberDeltas holds " + referenceNumberDeltas.size() + " entries, more than its count field can state");
        }
        totalNumberOfReferenceNumberDeltas.value(referenceNumberDeltas.size());
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = totalNumberOfReferenceNumberDeltas.encode(data, cursor);
        cursor = referenceNumberDeltas.encode(data, cursor);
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
        referenceNumberDeltas.clear();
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
            if (field != totalNumberOfReferenceNumberDeltas && !field.isRecognized()) {
                return false;
            }
        }
        return referenceNumberDeltas.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != totalNumberOfReferenceNumberDeltas && !field.isValid()) {
                return false;
            }
        }
        if (!referenceNumberDeltas.isValid()) {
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
        if (!nanoseconds.isDecoded()) {
            return Optional.of(nanoseconds);
        }
        if (!totalNumberOfReferenceNumberDeltas.isDecoded()) {
            return Optional.of(totalNumberOfReferenceNumberDeltas);
        }
        if (!referenceNumberDeltas.isDecoded()) {
            return Optional.of(referenceNumberDeltas.failedEntry().flatMap(ReferenceNumberDeltasEntry::failedAt).orElse(totalNumberOfReferenceNumberDeltas));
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
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "TotalNumberOfReferenceNumberDeltas" -> Optional.of(totalNumberOfReferenceNumberDeltas);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BlockSingleSideDeleteMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(referenceNumberDeltas.diffFields(message.referenceNumberDeltas));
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
            referenceNumberDeltas.toFormattedString(builder, options);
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
        referenceNumberDeltas.toFormattedString(builder, nested);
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
        if (!(other instanceof BlockSingleSideDeleteMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && referenceNumberDeltas.equals(message.referenceNumberDeltas);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, referenceNumberDeltas);
    }
}
