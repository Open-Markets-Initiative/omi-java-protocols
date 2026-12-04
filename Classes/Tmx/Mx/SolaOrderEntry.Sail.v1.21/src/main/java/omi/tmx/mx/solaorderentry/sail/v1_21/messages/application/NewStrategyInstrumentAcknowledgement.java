package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.CreationStatusField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NumberOfLegsField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.StrategyGroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.StrategyInstrumentField;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.OutgoingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the NewStrategyInstrumentAcknowledgement message from the SolaOrderEntry protocol.
 */
public final class NewStrategyInstrumentAcknowledgement implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 31;

    /**
     * This message's declared name.
     */
    public static final String NAME = "New Strategy Instrument Acknowledgement";

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final StrategyGroupField strategyGroup = new StrategyGroupField();

    /**
     * Instrument identification within a group
     */
    private final StrategyInstrumentField strategyInstrument = new StrategyInstrumentField();

    /**
     * Stated inline as String (1)
     */
    private final CreationStatusField creationStatus = new CreationStatusField();

    /**
     * Stated inline as Numeric (2)
     */
    private final NumberOfLegsField numberOfLegs = new NumberOfLegsField();

    /**
     * The guide states this block as (2 to 4 occurrences).
     */
    private final NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock = new NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList();

    /**
     * The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final OutgoingMessagesHeader outgoingMessagesHeader = new OutgoingMessagesHeader();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(outgoingMessagesHeader.fields(), List.<Field>of(strategyGroup), List.<Field>of(strategyInstrument), List.<Field>of(creationStatus), List.<Field>of(numberOfLegs)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the StrategyGroup field
     */
    public StrategyGroupField strategyGroup() {
        return strategyGroup;
    }

    /**
     * Instrument identification within a group
     *
     * @return the StrategyInstrument field
     */
    public StrategyInstrumentField strategyInstrument() {
        return strategyInstrument;
    }

    /**
     * Stated inline as String (1)
     *
     * @return the CreationStatus field
     */
    public CreationStatusField creationStatus() {
        return creationStatus;
    }

    /**
     * Stated inline as Numeric (2)
     *
     * @return the NumberOfLegs field
     */
    public NumberOfLegsField numberOfLegs() {
        return numberOfLegs;
    }

    /**
     * The guide states this block as (2 to 4 occurrences).
     *
     * <p>Encode writes this list's size to the NumberOfLegs field.</p>
     *
     * @return the NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock entries
     */
    public NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock() {
        return newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock;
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
        return MINIMUM_BYTE_LENGTH + newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.byteLength();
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
        for (int[] run = OutgoingMessagesHeader.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += OutgoingMessagesHeader.BYTE_LENGTH;
        cursor += 2;
        cursor += 4;
        cursor += 1;
        cursor += 2;
        cursor = newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.padding(runs, cursor);
        return cursor;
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
        if (!outgoingMessagesHeader.parseFrom(data, cursor, end - 9)) {
            return false;
        }
        cursor += outgoingMessagesHeader.byteLength();
        if (!strategyGroup.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyGroupField.BYTE_LENGTH;
        if (!strategyInstrument.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyInstrumentField.BYTE_LENGTH;
        if (!creationStatus.parse(data, cursor)) {
            return false;
        }
        cursor += CreationStatusField.BYTE_LENGTH;
        if (!numberOfLegs.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfLegsField.BYTE_LENGTH;
        if (numberOfLegs.value() == null) {
            return false;
        }
        if (!newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.parse(data, cursor, end, numberOfLegs.value())) {
            return false;
        }
        cursor += newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.size() > 99) {
            throw new IllegalStateException("newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock holds " + newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.size() + " entries, more than its count field can state");
        }
        numberOfLegs.value((long) newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.size());
        int cursor = offset;
        cursor = outgoingMessagesHeader.encode(data, cursor);
        cursor = strategyGroup.encode(data, cursor);
        cursor = strategyInstrument.encode(data, cursor);
        cursor = creationStatus.encode(data, cursor);
        cursor = numberOfLegs.encode(data, cursor);
        cursor = newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.encode(data, cursor);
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
        newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.clear();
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
        return newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.isRecognized();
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
        if (!newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.isValid()) {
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
        if (!strategyGroup.isDecoded()) {
            return Optional.of(strategyGroup);
        }
        if (!strategyInstrument.isDecoded()) {
            return Optional.of(strategyInstrument);
        }
        if (!creationStatus.isDecoded()) {
            return Optional.of(creationStatus);
        }
        if (!numberOfLegs.isDecoded()) {
            return Optional.of(numberOfLegs);
        }
        if (!newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.isDecoded()) {
            return Optional.of(newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.failedEntry().flatMap(NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockEntry::failedAt).orElse(numberOfLegs));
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
            case "StrategyGroup" -> Optional.of(strategyGroup);
            case "StrategyInstrument" -> Optional.of(strategyInstrument);
            case "CreationStatus" -> Optional.of(creationStatus);
            case "NumberOfLegs" -> Optional.of(numberOfLegs);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NewStrategyInstrumentAcknowledgement message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.diffFields(message.newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock));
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
            newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.toFormattedString(builder, options);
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
        newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.toFormattedString(builder, nested);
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
        if (!(other instanceof NewStrategyInstrumentAcknowledgement message)) {
            return false;
        }
        return fields.equals(message.fields) && newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock.equals(message.newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock);
    }
}
