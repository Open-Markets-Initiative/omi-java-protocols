package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.AntiWashIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.CalculationTimeIntervalField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DeltaMaximumValueField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DeltaMaximumVolumeField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.MaximumNumberTradesField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.MaximumTotalValueField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.MaximumTotalVolumeField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.MinimumVolumeField;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.ClearingData;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.IncomingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.OwnerData;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the BulkQuoteData message from the SolaOrderEntry protocol.
 */
public final class BulkQuoteData implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 174;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bulk Quote Data";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 39, 5, 104, 2, 154, 20 };

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final GroupField group = new GroupField();

    /**
     * Stated inline as Numeric (2)
     */
    private final MaximumNumberTradesField maximumNumberTrades = new MaximumNumberTradesField();

    /**
     * Number of contracts or shares
     */
    private final MinimumVolumeField minimumVolume = new MinimumVolumeField();

    /**
     * Stated inline as Numeric (8)
     */
    private final CalculationTimeIntervalField calculationTimeInterval = new CalculationTimeIntervalField();

    /**
     * Number of contracts or shares
     */
    private final MaximumTotalVolumeField maximumTotalVolume = new MaximumTotalVolumeField();

    /**
     * Stated inline as Numeric (8)
     */
    private final MaximumTotalValueField maximumTotalValue = new MaximumTotalValueField();

    /**
     * Number of contracts or shares
     */
    private final DeltaMaximumVolumeField deltaMaximumVolume = new DeltaMaximumVolumeField();

    /**
     * Stated inline as Numeric (8)
     */
    private final DeltaMaximumValueField deltaMaximumValue = new DeltaMaximumValueField();

    /**
     * Anti-Wash ID for the Wash Trade Protection. Note: This field cannot be empty if the AntiWashInstruction is set to a value.
     */
    private final AntiWashIdField antiWashId = new AntiWashIdField();

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final IncomingMessagesHeader incomingMessagesHeader = new IncomingMessagesHeader();

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     */
    private final ClearingData clearingData = new ClearingData();

    /**
     * The guide states this field once, as Owner Data, for every message that carries it.
     */
    private final OwnerData ownerData = new OwnerData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(incomingMessagesHeader.fields(), List.<Field>of(group), clearingData.fields(), ownerData.fields(), List.<Field>of(maximumNumberTrades), List.<Field>of(minimumVolume), List.<Field>of(calculationTimeInterval), List.<Field>of(maximumTotalVolume), List.<Field>of(maximumTotalValue), List.<Field>of(deltaMaximumVolume), List.<Field>of(deltaMaximumValue), List.<Field>of(antiWashId)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Stated inline as Numeric (2)
     *
     * @return the MaximumNumberTrades field
     */
    public MaximumNumberTradesField maximumNumberTrades() {
        return maximumNumberTrades;
    }

    /**
     * Number of contracts or shares
     *
     * @return the MinimumVolume field
     */
    public MinimumVolumeField minimumVolume() {
        return minimumVolume;
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the CalculationTimeInterval field
     */
    public CalculationTimeIntervalField calculationTimeInterval() {
        return calculationTimeInterval;
    }

    /**
     * Number of contracts or shares
     *
     * @return the MaximumTotalVolume field
     */
    public MaximumTotalVolumeField maximumTotalVolume() {
        return maximumTotalVolume;
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the MaximumTotalValue field
     */
    public MaximumTotalValueField maximumTotalValue() {
        return maximumTotalValue;
    }

    /**
     * Number of contracts or shares
     *
     * @return the DeltaMaximumVolume field
     */
    public DeltaMaximumVolumeField deltaMaximumVolume() {
        return deltaMaximumVolume;
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the DeltaMaximumValue field
     */
    public DeltaMaximumValueField deltaMaximumValue() {
        return deltaMaximumValue;
    }

    /**
     * Anti-Wash ID for the Wash Trade Protection. Note: This field cannot be empty if the AntiWashInstruction is set to a value.
     *
     * @return the AntiWashId field
     */
    public AntiWashIdField antiWashId() {
        return antiWashId;
    }

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the IncomingMessagesHeader record
     */
    public IncomingMessagesHeader incomingMessagesHeader() {
        return incomingMessagesHeader;
    }

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     *
     * @return the ClearingData record
     */
    public ClearingData clearingData() {
        return clearingData;
    }

    /**
     * The guide states this field once, as Owner Data, for every message that carries it.
     *
     * @return the OwnerData record
     */
    public OwnerData ownerData() {
        return ownerData;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!incomingMessagesHeader.parseFrom(data, cursor, end - 152)) {
            return false;
        }
        cursor += incomingMessagesHeader.byteLength();
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!clearingData.parseFrom(data, cursor, end - 130)) {
            return false;
        }
        cursor += clearingData.byteLength();
        if (!ownerData.parseFrom(data, cursor, end - 80)) {
            return false;
        }
        cursor += ownerData.byteLength();
        if (!maximumNumberTrades.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumNumberTradesField.BYTE_LENGTH;
        if (!minimumVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumVolumeField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!calculationTimeInterval.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationTimeIntervalField.BYTE_LENGTH;
        if (!maximumTotalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumTotalVolumeField.BYTE_LENGTH;
        if (!maximumTotalValue.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumTotalValueField.BYTE_LENGTH;
        if (!deltaMaximumVolume.parse(data, cursor)) {
            return false;
        }
        cursor += DeltaMaximumVolumeField.BYTE_LENGTH;
        if (!deltaMaximumValue.parse(data, cursor)) {
            return false;
        }
        cursor += DeltaMaximumValueField.BYTE_LENGTH;
        if (!antiWashId.parse(data, cursor)) {
            return false;
        }
        cursor += AntiWashIdField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = incomingMessagesHeader.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = clearingData.encode(data, cursor);
        cursor = ownerData.encode(data, cursor);
        cursor = maximumNumberTrades.encode(data, cursor);
        cursor = minimumVolume.encode(data, cursor);
        if (buffer != null && buffer.length >= 106) {
            System.arraycopy(buffer, 104, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = calculationTimeInterval.encode(data, cursor);
        cursor = maximumTotalVolume.encode(data, cursor);
        cursor = maximumTotalValue.encode(data, cursor);
        cursor = deltaMaximumVolume.encode(data, cursor);
        cursor = deltaMaximumValue.encode(data, cursor);
        cursor = antiWashId.encode(data, cursor);
        if (buffer != null && buffer.length >= 174) {
            System.arraycopy(buffer, 154, data, cursor, 20); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 20, (byte) 0); // padding
        }
        cursor += 20;
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        incomingMessagesHeader.clear();
        clearingData.clear();
        ownerData.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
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
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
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
            case "MaximumNumberTrades" -> Optional.of(maximumNumberTrades);
            case "MinimumVolume" -> Optional.of(minimumVolume);
            case "CalculationTimeInterval" -> Optional.of(calculationTimeInterval);
            case "MaximumTotalVolume" -> Optional.of(maximumTotalVolume);
            case "MaximumTotalValue" -> Optional.of(maximumTotalValue);
            case "DeltaMaximumVolume" -> Optional.of(deltaMaximumVolume);
            case "DeltaMaximumValue" -> Optional.of(deltaMaximumValue);
            case "AntiWashId" -> Optional.of(antiWashId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BulkQuoteData message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof BulkQuoteData message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
