package omi.cme.globex.streamlined.sbe.v5_9.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cme.globex.streamlined.sbe.v5_9.fields.BatchTotalMessagesOptionalField;
import omi.cme.globex.streamlined.sbe.v5_9.fields.MatchEventIndicatorField;
import omi.cme.globex.streamlined.sbe.v5_9.fields.MdFeedTypeField;
import omi.cme.globex.streamlined.sbe.v5_9.fields.TransactTimeField;
import omi.cme.globex.streamlined.sbe.v5_9.structs.IncrementalRefreshIndicesGroups;
import omi.cme.globex.streamlined.sbe.v5_9.types.Field;
import omi.cme.globex.streamlined.sbe.v5_9.types.Message;
import omi.cme.globex.streamlined.sbe.v5_9.types.PrintOptions;

/**
 * Represents the MdIncrementalRefreshIndices message from the Streamlined protocol.
 *
 * <p>MDIncrementalRefreshIndices</p>
 */
public final class MdIncrementalRefreshIndices implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Md Incremental Refresh Indices";

    /**
     * Start of event processing time in number of nanoseconds since Unix epoch
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * Describes a class of service for a given data feed.
     */
    private final MdFeedTypeField mdFeedType = new MdFeedTypeField();

    /**
     * MatchEventIndicator bit set
     */
    private final MatchEventIndicatorField matchEventIndicator = new MatchEventIndicatorField();

    /**
     * Total number of messages contained within batch which is defined by match event indicator (5799)
     */
    private final BatchTotalMessagesOptionalField batchTotalMessagesOptional = new BatchTotalMessagesOptionalField();

    /**
     * NoMDEntries Block
     */
    private final IncrementalRefreshIndicesGroups incrementalRefreshIndicesGroups = new IncrementalRefreshIndicesGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTime, mdFeedType, matchEventIndicator, batchTotalMessagesOptional);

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
     * Describes a class of service for a given data feed.
     *
     * @return the MdFeedType field
     */
    public MdFeedTypeField mdFeedType() {
        return mdFeedType;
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
     * Total number of messages contained within batch which is defined by match event indicator (5799)
     *
     * @return the BatchTotalMessagesOptional field
     */
    public BatchTotalMessagesOptionalField batchTotalMessagesOptional() {
        return batchTotalMessagesOptional;
    }

    /**
     * NoMDEntries Block
     *
     * @return the IncrementalRefreshIndicesGroups record
     */
    public IncrementalRefreshIndicesGroups incrementalRefreshIndicesGroups() {
        return incrementalRefreshIndicesGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + incrementalRefreshIndicesGroups.byteLength() - IncrementalRefreshIndicesGroups.MINIMUM_BYTE_LENGTH;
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
        if (!mdFeedType.parse(data, cursor)) {
            return false;
        }
        cursor += MdFeedTypeField.BYTE_LENGTH;
        if (!matchEventIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MatchEventIndicatorField.BYTE_LENGTH;
        if (!batchTotalMessagesOptional.parse(data, cursor)) {
            return false;
        }
        cursor += BatchTotalMessagesOptionalField.BYTE_LENGTH;
        if (!incrementalRefreshIndicesGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += incrementalRefreshIndicesGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = transactTime.encode(data, cursor);
        cursor = mdFeedType.encode(data, cursor);
        cursor = matchEventIndicator.encode(data, cursor);
        cursor = batchTotalMessagesOptional.encode(data, cursor);
        cursor = incrementalRefreshIndicesGroups.encode(data, cursor);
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
        incrementalRefreshIndicesGroups.clear();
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
        return incrementalRefreshIndicesGroups.isRecognized();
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
        if (!incrementalRefreshIndicesGroups.isValid()) {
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
        if (!mdFeedType.isDecoded()) {
            return Optional.of(mdFeedType);
        }
        if (!matchEventIndicator.isDecoded()) {
            return Optional.of(matchEventIndicator);
        }
        if (!batchTotalMessagesOptional.isDecoded()) {
            return Optional.of(batchTotalMessagesOptional);
        }
        if (!incrementalRefreshIndicesGroups.isDecoded()) {
            return incrementalRefreshIndicesGroups.failedAt();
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
            case "MdFeedType" -> Optional.of(mdFeedType);
            case "MatchEventIndicator" -> Optional.of(matchEventIndicator);
            case "BatchTotalMessagesOptional" -> Optional.of(batchTotalMessagesOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MdIncrementalRefreshIndices message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(incrementalRefreshIndicesGroups.diffFields(message.incrementalRefreshIndicesGroups));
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
            incrementalRefreshIndicesGroups.toFormattedString(builder, options);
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
        incrementalRefreshIndicesGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof MdIncrementalRefreshIndices message)) {
            return false;
        }
        return fields.equals(message.fields) && incrementalRefreshIndicesGroups.equals(message.incrementalRefreshIndicesGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, incrementalRefreshIndicesGroups);
    }
}
