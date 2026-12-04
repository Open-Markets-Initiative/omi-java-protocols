package omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.fields.NoPartitionsField;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.groups.PartitionReportsEntry;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.groups.PartitionReportsList;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.types.Field;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.types.Message;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.types.PrintOptions;

/**
 * Represents the ReportSynchronizationMessage message from the OrderEntry protocol.
 *
 * <p>Sent by the order management system after logon to give, for each platform partition, the record number of the next report it expects; the gateway sends no reports for a partition the message omits.</p>
 */
public final class ReportSynchronizationMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 4;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Report Synchronization Message";

    /**
     * Number of platform partitions
     */
    private final NoPartitionsField noPartitions = new NoPartitionsField();

    /**
     * One entry per platform partition the order management system expects to receive
     */
    private final PartitionReportsList partitionReports = new PartitionReportsList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(noPartitions);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Number of platform partitions
     *
     * @return the NoPartitions field
     */
    public NoPartitionsField noPartitions() {
        return noPartitions;
    }

    /**
     * One entry per platform partition the order management system expects to receive
     *
     * <p>Encode writes this list's size to the NoPartitions field.</p>
     *
     * @return the PartitionReports entries
     */
    public PartitionReportsList partitionReports() {
        return partitionReports;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + partitionReports.byteLength();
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
        if (!noPartitions.parse(data, cursor)) {
            return false;
        }
        cursor += NoPartitionsField.BYTE_LENGTH;
        if (!partitionReports.parse(data, cursor, end, noPartitions.value())) {
            return false;
        }
        cursor += partitionReports.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        noPartitions.value(partitionReports.size());
        int cursor = offset;
        cursor = noPartitions.encode(data, cursor);
        cursor = partitionReports.encode(data, cursor);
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
        partitionReports.clear();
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
            if (field != noPartitions && !field.isRecognized()) {
                return false;
            }
        }
        return partitionReports.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != noPartitions && !field.isValid()) {
                return false;
            }
        }
        if (!partitionReports.isValid()) {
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
        if (!noPartitions.isDecoded()) {
            return Optional.of(noPartitions);
        }
        if (!partitionReports.isDecoded()) {
            return Optional.of(partitionReports.failedEntry().flatMap(PartitionReportsEntry::failedAt).orElse(noPartitions));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return "NoPartitions".equals(name) ? Optional.of(noPartitions) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ReportSynchronizationMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(partitionReports.diffFields(message.partitionReports));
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
            partitionReports.toFormattedString(builder, options);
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
        partitionReports.toFormattedString(builder, nested);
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
        if (!(other instanceof ReportSynchronizationMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && partitionReports.equals(message.partitionReports);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, partitionReports);
    }
}
