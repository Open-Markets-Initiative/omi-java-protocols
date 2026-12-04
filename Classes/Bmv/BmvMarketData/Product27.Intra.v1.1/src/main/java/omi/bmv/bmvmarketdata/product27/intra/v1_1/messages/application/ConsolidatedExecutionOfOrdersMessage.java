package omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.fields.ConsecutiveNumberField;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.fields.ConsecutiveNumberOfTheTradeField;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.fields.DateField;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.fields.ExecutionPriceField;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.fields.IndicatorField;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.fields.OriginField;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.fields.ParticipantField;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.fields.SetsPriceField;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.fields.VolumeField;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.types.PrintOptions;

/**
 * Represents the ConsolidatedExecutionOfOrdersMessage message from the Product27 protocol.
 *
 * <p>The message is published when there is a term matching or closing in the electronic system of the BMV or BIVA.</p>
 */
public final class ConsolidatedExecutionOfOrdersMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Consolidated Execution Of Orders Message";

    /**
     * Sole code throughout the life on the instrument
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * M-BMV
     */
    private final OriginField origin = new OriginField();

    /**
     * Date when the order was registered
     */
    private final DateField date = new DateField();

    /**
     * Consecutive Number Assigned to the order when it is recorded
     */
    private final ConsecutiveNumberField consecutiveNumber = new ConsecutiveNumberField();

    /**
     * Maximum volume to be traded
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Numbering stamp per instrument
     */
    private final ConsecutiveNumberOfTheTradeField consecutiveNumberOfTheTrade = new ConsecutiveNumberOfTheTradeField();

    /**
     * Price with which the trade was made.
     */
    private final ExecutionPriceField executionPrice = new ExecutionPriceField();

    /**
     * Denotes if the execution must be reflected for the volume calculations: "N" – No, "Y" – Yes In the case of the BMV this field does not apply and will be sent blank.
     */
    private final IndicatorField indicator = new IndicatorField();

    /**
     * If the Value is 1, it will be construed as true, in any other case it will be false.
     */
    private final SetsPriceField setsPrice = new SetsPriceField();

    /**
     * Short key of the aggressive Brokerage House (only when the order comes from BIVA)
     */
    private final ParticipantField participant = new ParticipantField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, origin, date, consecutiveNumber, volume, consecutiveNumberOfTheTrade, executionPrice, indicator, setsPrice, participant);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Sole code throughout the life on the instrument
     *
     * @return the InstrumentNumber field
     */
    public InstrumentNumberField instrumentNumber() {
        return instrumentNumber;
    }

    /**
     * M-BMV
     *
     * @return the Origin field
     */
    public OriginField origin() {
        return origin;
    }

    /**
     * Date when the order was registered
     *
     * @return the Date field
     */
    public DateField date() {
        return date;
    }

    /**
     * Consecutive Number Assigned to the order when it is recorded
     *
     * @return the ConsecutiveNumber field
     */
    public ConsecutiveNumberField consecutiveNumber() {
        return consecutiveNumber;
    }

    /**
     * Maximum volume to be traded
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Numbering stamp per instrument
     *
     * @return the ConsecutiveNumberOfTheTrade field
     */
    public ConsecutiveNumberOfTheTradeField consecutiveNumberOfTheTrade() {
        return consecutiveNumberOfTheTrade;
    }

    /**
     * Price with which the trade was made.
     *
     * @return the ExecutionPrice field
     */
    public ExecutionPriceField executionPrice() {
        return executionPrice;
    }

    /**
     * Denotes if the execution must be reflected for the volume calculations: "N" – No, "Y" – Yes In the case of the BMV this field does not apply and will be sent blank.
     *
     * @return the Indicator field
     */
    public IndicatorField indicator() {
        return indicator;
    }

    /**
     * If the Value is 1, it will be construed as true, in any other case it will be false.
     *
     * @return the SetsPrice field
     */
    public SetsPriceField setsPrice() {
        return setsPrice;
    }

    /**
     * Short key of the aggressive Brokerage House (only when the order comes from BIVA)
     *
     * @return the Participant field
     */
    public ParticipantField participant() {
        return participant;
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!instrumentNumber.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNumberField.BYTE_LENGTH;
        if (!origin.parse(data, cursor)) {
            return false;
        }
        cursor += OriginField.BYTE_LENGTH;
        if (!date.parse(data, cursor)) {
            return false;
        }
        cursor += DateField.BYTE_LENGTH;
        if (!consecutiveNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ConsecutiveNumberField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!consecutiveNumberOfTheTrade.parse(data, cursor)) {
            return false;
        }
        cursor += ConsecutiveNumberOfTheTradeField.BYTE_LENGTH;
        if (!executionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionPriceField.BYTE_LENGTH;
        if (!indicator.parse(data, cursor)) {
            return false;
        }
        cursor += IndicatorField.BYTE_LENGTH;
        if (!setsPrice.parse(data, cursor)) {
            return false;
        }
        cursor += SetsPriceField.BYTE_LENGTH;
        return participant.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = origin.encode(data, cursor);
        cursor = date.encode(data, cursor);
        cursor = consecutiveNumber.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = consecutiveNumberOfTheTrade.encode(data, cursor);
        cursor = executionPrice.encode(data, cursor);
        cursor = indicator.encode(data, cursor);
        cursor = setsPrice.encode(data, cursor);
        cursor = participant.encode(data, cursor);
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
            case "InstrumentNumber" -> Optional.of(instrumentNumber);
            case "Origin" -> Optional.of(origin);
            case "Date" -> Optional.of(date);
            case "ConsecutiveNumber" -> Optional.of(consecutiveNumber);
            case "Volume" -> Optional.of(volume);
            case "ConsecutiveNumberOfTheTrade" -> Optional.of(consecutiveNumberOfTheTrade);
            case "ExecutionPrice" -> Optional.of(executionPrice);
            case "Indicator" -> Optional.of(indicator);
            case "SetsPrice" -> Optional.of(setsPrice);
            case "Participant" -> Optional.of(participant);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ConsolidatedExecutionOfOrdersMessage message)) {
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
        if (!(other instanceof ConsolidatedExecutionOfOrdersMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
