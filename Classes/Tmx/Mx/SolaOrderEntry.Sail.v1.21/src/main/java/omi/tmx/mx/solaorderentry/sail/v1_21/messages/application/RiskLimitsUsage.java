package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NumberOfUsageBlocksField;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.RiskLimitsUsageOccurrenceEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.RiskLimitsUsageOccurrenceList;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.OutgoingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the RiskLimitsUsage message from the SolaOrderEntry protocol.
 */
public final class RiskLimitsUsage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Risk Limits Usage";

    /**
     * Stated inline as Numeric (4)
     */
    private final NumberOfUsageBlocksField numberOfUsageBlocks = new NumberOfUsageBlocksField();

    /**
     * The guide states this block as (1 to 350 occurrences).
     */
    private final RiskLimitsUsageOccurrenceList riskLimitsUsageOccurrence = new RiskLimitsUsageOccurrenceList();

    /**
     * The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final OutgoingMessagesHeader outgoingMessagesHeader = new OutgoingMessagesHeader();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(outgoingMessagesHeader.fields(), List.<Field>of(numberOfUsageBlocks)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Stated inline as Numeric (4)
     *
     * @return the NumberOfUsageBlocks field
     */
    public NumberOfUsageBlocksField numberOfUsageBlocks() {
        return numberOfUsageBlocks;
    }

    /**
     * The guide states this block as (1 to 350 occurrences).
     *
     * <p>Encode writes this list's size to the NumberOfUsageBlocks field.</p>
     *
     * @return the RiskLimitsUsageOccurrence entries
     */
    public RiskLimitsUsageOccurrenceList riskLimitsUsageOccurrence() {
        return riskLimitsUsageOccurrence;
    }

    /**
     * The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the OutgoingMessagesHeader record
     */
    public OutgoingMessagesHeader outgoingMessagesHeader() {
        return outgoingMessagesHeader;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + riskLimitsUsageOccurrence.byteLength();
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
        if (!outgoingMessagesHeader.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += outgoingMessagesHeader.byteLength();
        if (!numberOfUsageBlocks.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfUsageBlocksField.BYTE_LENGTH;
        if (numberOfUsageBlocks.value() == null) {
            return false;
        }
        if (!riskLimitsUsageOccurrence.parse(data, cursor, end, numberOfUsageBlocks.value())) {
            return false;
        }
        cursor += riskLimitsUsageOccurrence.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (riskLimitsUsageOccurrence.size() > 9999) {
            throw new IllegalStateException("riskLimitsUsageOccurrence holds " + riskLimitsUsageOccurrence.size() + " entries, more than its count field can state");
        }
        numberOfUsageBlocks.value((long) riskLimitsUsageOccurrence.size());
        int cursor = offset;
        cursor = outgoingMessagesHeader.encode(data, cursor);
        cursor = numberOfUsageBlocks.encode(data, cursor);
        cursor = riskLimitsUsageOccurrence.encode(data, cursor);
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
        outgoingMessagesHeader.clear();
        riskLimitsUsageOccurrence.clear();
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
            if (field != numberOfUsageBlocks && !field.isRecognized()) {
                return false;
            }
        }
        return riskLimitsUsageOccurrence.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfUsageBlocks && !field.isValid()) {
                return false;
            }
        }
        if (!riskLimitsUsageOccurrence.isValid()) {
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
        if (!outgoingMessagesHeader.isDecoded()) {
            return outgoingMessagesHeader.failedAt();
        }
        if (!numberOfUsageBlocks.isDecoded()) {
            return Optional.of(numberOfUsageBlocks);
        }
        if (!riskLimitsUsageOccurrence.isDecoded()) {
            return Optional.of(riskLimitsUsageOccurrence.failedEntry().flatMap(RiskLimitsUsageOccurrenceEntry::failedAt).orElse(numberOfUsageBlocks));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return "NumberOfUsageBlocks".equals(name) ? Optional.of(numberOfUsageBlocks) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RiskLimitsUsage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(riskLimitsUsageOccurrence.diffFields(message.riskLimitsUsageOccurrence));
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
            riskLimitsUsageOccurrence.toFormattedString(builder, options);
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
        riskLimitsUsageOccurrence.toFormattedString(builder, nested);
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
        if (!(other instanceof RiskLimitsUsage message)) {
            return false;
        }
        return fields.equals(message.fields) && riskLimitsUsageOccurrence.equals(message.riskLimitsUsageOccurrence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, riskLimitsUsageOccurrence);
    }
}
