package omi.cme.globex.mdp3.sbe.v1_9.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.cme.globex.mdp3.sbe.v1_9.fields.MatchEventIndicatorField;
import omi.cme.globex.mdp3.sbe.v1_9.fields.TransactTimeField;
import omi.cme.globex.mdp3.sbe.v1_9.structs.IncrementalRefreshTradeSummaryLegacyGroups;
import omi.cme.globex.mdp3.sbe.v1_9.structs.IncrementalRefreshTradeSummaryOrderIdGroups;
import omi.cme.globex.mdp3.sbe.v1_9.types.Field;
import omi.cme.globex.mdp3.sbe.v1_9.types.Message;
import omi.cme.globex.mdp3.sbe.v1_9.types.PrintOptions;

/**
 * Represents the MdIncrementalRefreshTradeSummaryLegacy message from the Mdp3 protocol.
 *
 * <p>MDIncrementalRefreshTradeSummary</p>
 */
public final class MdIncrementalRefreshTradeSummaryLegacy implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 22;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Md Incremental Refresh Trade Summary Legacy";

    /**
     * Start of event processing time in number of nanoseconds since Unix epoch
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * MatchEventIndicator bit set
     */
    private final MatchEventIndicatorField matchEventIndicator = new MatchEventIndicatorField();

    /**
     * NoMDEntries Block
     */
    private final IncrementalRefreshTradeSummaryLegacyGroups incrementalRefreshTradeSummaryLegacyGroups = new IncrementalRefreshTradeSummaryLegacyGroups();

    /**
     * NoOrderIDEntries Block
     */
    private final IncrementalRefreshTradeSummaryOrderIdGroups incrementalRefreshTradeSummaryOrderIdGroups = new IncrementalRefreshTradeSummaryOrderIdGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTime, matchEventIndicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Start of event processing time in number of nanoseconds since Unix epoch
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * MatchEventIndicator bit set
     *
     * @return the MatchEventIndicator field
     */
    public MatchEventIndicatorField matchEventIndicator() {
        return matchEventIndicator;
    }

    /**
     * NoMDEntries Block
     *
     * @return the IncrementalRefreshTradeSummaryLegacyGroups record
     */
    public IncrementalRefreshTradeSummaryLegacyGroups incrementalRefreshTradeSummaryLegacyGroups() {
        return incrementalRefreshTradeSummaryLegacyGroups;
    }

    /**
     * NoOrderIDEntries Block
     *
     * @return the IncrementalRefreshTradeSummaryOrderIdGroups record
     */
    public IncrementalRefreshTradeSummaryOrderIdGroups incrementalRefreshTradeSummaryOrderIdGroups() {
        return incrementalRefreshTradeSummaryOrderIdGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + incrementalRefreshTradeSummaryLegacyGroups.byteLength() - IncrementalRefreshTradeSummaryLegacyGroups.MINIMUM_BYTE_LENGTH + incrementalRefreshTradeSummaryOrderIdGroups.byteLength() - IncrementalRefreshTradeSummaryOrderIdGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 8;
        cursor += 1;
        runs.add(cursor).add(2);
        cursor += 2;
        cursor = incrementalRefreshTradeSummaryLegacyGroups.padding(runs, cursor);
        cursor = incrementalRefreshTradeSummaryOrderIdGroups.padding(runs, cursor);
        return cursor;
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(transactTime.value());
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
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!matchEventIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MatchEventIndicatorField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!incrementalRefreshTradeSummaryLegacyGroups.parseFrom(data, cursor, end - 8)) {
            return false;
        }
        cursor += incrementalRefreshTradeSummaryLegacyGroups.byteLength();
        if (end - cursor < 8) {
            return false;
        }
        if (!incrementalRefreshTradeSummaryOrderIdGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += incrementalRefreshTradeSummaryOrderIdGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = transactTime.encode(data, cursor);
        cursor = matchEventIndicator.encode(data, cursor);
        if (buffer != null && buffer.length >= 11) {
            System.arraycopy(buffer, 9, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = incrementalRefreshTradeSummaryLegacyGroups.encode(data, cursor);
        cursor = incrementalRefreshTradeSummaryOrderIdGroups.encode(data, cursor);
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
        incrementalRefreshTradeSummaryLegacyGroups.clear();
        incrementalRefreshTradeSummaryOrderIdGroups.clear();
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        if (!incrementalRefreshTradeSummaryLegacyGroups.isRecognized()) {
            return false;
        }
        return incrementalRefreshTradeSummaryOrderIdGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!incrementalRefreshTradeSummaryLegacyGroups.isValid()) {
            return false;
        }
        if (!incrementalRefreshTradeSummaryOrderIdGroups.isValid()) {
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
        if (!transactTime.isDecoded()) {
            return Optional.of(transactTime);
        }
        if (!matchEventIndicator.isDecoded()) {
            return Optional.of(matchEventIndicator);
        }
        if (!incrementalRefreshTradeSummaryLegacyGroups.isDecoded()) {
            return incrementalRefreshTradeSummaryLegacyGroups.failedAt();
        }
        if (!incrementalRefreshTradeSummaryOrderIdGroups.isDecoded()) {
            return incrementalRefreshTradeSummaryOrderIdGroups.failedAt();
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
            case "TransactTime" -> Optional.of(transactTime);
            case "MatchEventIndicator" -> Optional.of(matchEventIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MdIncrementalRefreshTradeSummaryLegacy message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(incrementalRefreshTradeSummaryLegacyGroups.diffFields(message.incrementalRefreshTradeSummaryLegacyGroups));
        changed.addAll(incrementalRefreshTradeSummaryOrderIdGroups.diffFields(message.incrementalRefreshTradeSummaryOrderIdGroups));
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
            incrementalRefreshTradeSummaryLegacyGroups.toFormattedString(builder, options);
            builder.append(", ");
            incrementalRefreshTradeSummaryOrderIdGroups.toFormattedString(builder, options);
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
        incrementalRefreshTradeSummaryLegacyGroups.toFormattedString(builder, nested);
        incrementalRefreshTradeSummaryOrderIdGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof MdIncrementalRefreshTradeSummaryLegacy message)) {
            return false;
        }
        return fields.equals(message.fields) && incrementalRefreshTradeSummaryLegacyGroups.equals(message.incrementalRefreshTradeSummaryLegacyGroups) && incrementalRefreshTradeSummaryOrderIdGroups.equals(message.incrementalRefreshTradeSummaryOrderIdGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, incrementalRefreshTradeSummaryLegacyGroups, incrementalRefreshTradeSummaryOrderIdGroups);
    }
}
