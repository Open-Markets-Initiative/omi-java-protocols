package omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.ContractStreamIdField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.DayHighPriceDiffRangeField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.DayLowPriceDiffRangeField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.OperatingRangeHighPriceDiffRangeField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.OperatingRangeLowPriceDiffRangeField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.TimestampField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.Token1Field;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.Token2Field;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.types.Field;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.types.Message;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.types.PrintOptions;

/**
 * Represents the SpreadContractInformationMessage message from the MtbtNdal protocol.
 *
 * <p>Information about the spread contracts valid in the NSE IX market, sent on Stream Id no. 99.</p>
 */
public final class SpreadContractInformationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'd';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Spread Contract Information Message";

    /**
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Availability of this contract on a particular stream
     */
    private final ContractStreamIdField contractStreamId = new ContractStreamIdField();

    /**
     * Token No. of First Spread Contract
     */
    private final Token1Field token1 = new Token1Field();

    /**
     * Token No. of Second Spread Contract
     */
    private final Token2Field token2 = new Token2Field();

    /**
     * Day low price difference range for the combination, which may be changed intraday; divided by 10000 to get the actual price
     */
    private final DayLowPriceDiffRangeField dayLowPriceDiffRange = new DayLowPriceDiffRangeField();

    /**
     * Day high price difference range for the combination, which may be changed intraday; divided by 10000 to get the actual price
     */
    private final DayHighPriceDiffRangeField dayHighPriceDiffRange = new DayHighPriceDiffRangeField();

    /**
     * Minimum price difference at which the spread order could be placed without being rejected by the system, which may be changed intraday and flexed; divided by 10000 to get the actual price
     */
    private final OperatingRangeLowPriceDiffRangeField operatingRangeLowPriceDiffRange = new OperatingRangeLowPriceDiffRangeField();

    /**
     * Maximum price difference at which the spread order could be placed without being rejected by the system, which may be changed intraday and flexed; divided by 10000 to get the actual price
     */
    private final OperatingRangeHighPriceDiffRangeField operatingRangeHighPriceDiffRange = new OperatingRangeHighPriceDiffRangeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, contractStreamId, token1, token2, dayLowPriceDiffRange, dayHighPriceDiffRange, operatingRangeLowPriceDiffRange, operatingRangeHighPriceDiffRange);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Availability of this contract on a particular stream
     *
     * @return the ContractStreamId field
     */
    public ContractStreamIdField contractStreamId() {
        return contractStreamId;
    }

    /**
     * Token No. of First Spread Contract
     *
     * @return the Token1 field
     */
    public Token1Field token1() {
        return token1;
    }

    /**
     * Token No. of Second Spread Contract
     *
     * @return the Token2 field
     */
    public Token2Field token2() {
        return token2;
    }

    /**
     * Day low price difference range for the combination, which may be changed intraday; divided by 10000 to get the actual price
     *
     * @return the DayLowPriceDiffRange field
     */
    public DayLowPriceDiffRangeField dayLowPriceDiffRange() {
        return dayLowPriceDiffRange;
    }

    /**
     * Day high price difference range for the combination, which may be changed intraday; divided by 10000 to get the actual price
     *
     * @return the DayHighPriceDiffRange field
     */
    public DayHighPriceDiffRangeField dayHighPriceDiffRange() {
        return dayHighPriceDiffRange;
    }

    /**
     * Minimum price difference at which the spread order could be placed without being rejected by the system, which may be changed intraday and flexed; divided by 10000 to get the actual price
     *
     * @return the OperatingRangeLowPriceDiffRange field
     */
    public OperatingRangeLowPriceDiffRangeField operatingRangeLowPriceDiffRange() {
        return operatingRangeLowPriceDiffRange;
    }

    /**
     * Maximum price difference at which the spread order could be placed without being rejected by the system, which may be changed intraday and flexed; divided by 10000 to get the actual price
     *
     * @return the OperatingRangeHighPriceDiffRange field
     */
    public OperatingRangeHighPriceDiffRangeField operatingRangeHighPriceDiffRange() {
        return operatingRangeHighPriceDiffRange;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!contractStreamId.parse(data, cursor)) {
            return false;
        }
        cursor += ContractStreamIdField.BYTE_LENGTH;
        if (!token1.parse(data, cursor)) {
            return false;
        }
        cursor += Token1Field.BYTE_LENGTH;
        if (!token2.parse(data, cursor)) {
            return false;
        }
        cursor += Token2Field.BYTE_LENGTH;
        if (!dayLowPriceDiffRange.parse(data, cursor)) {
            return false;
        }
        cursor += DayLowPriceDiffRangeField.BYTE_LENGTH;
        if (!dayHighPriceDiffRange.parse(data, cursor)) {
            return false;
        }
        cursor += DayHighPriceDiffRangeField.BYTE_LENGTH;
        if (!operatingRangeLowPriceDiffRange.parse(data, cursor)) {
            return false;
        }
        cursor += OperatingRangeLowPriceDiffRangeField.BYTE_LENGTH;
        return operatingRangeHighPriceDiffRange.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = contractStreamId.encode(data, cursor);
        cursor = token1.encode(data, cursor);
        cursor = token2.encode(data, cursor);
        cursor = dayLowPriceDiffRange.encode(data, cursor);
        cursor = dayHighPriceDiffRange.encode(data, cursor);
        cursor = operatingRangeLowPriceDiffRange.encode(data, cursor);
        cursor = operatingRangeHighPriceDiffRange.encode(data, cursor);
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
            case "Timestamp" -> Optional.of(timestampField);
            case "ContractStreamId" -> Optional.of(contractStreamId);
            case "Token1" -> Optional.of(token1);
            case "Token2" -> Optional.of(token2);
            case "DayLowPriceDiffRange" -> Optional.of(dayLowPriceDiffRange);
            case "DayHighPriceDiffRange" -> Optional.of(dayHighPriceDiffRange);
            case "OperatingRangeLowPriceDiffRange" -> Optional.of(operatingRangeLowPriceDiffRange);
            case "OperatingRangeHighPriceDiffRange" -> Optional.of(operatingRangeHighPriceDiffRange);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SpreadContractInformationMessage message)) {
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
        if (!(other instanceof SpreadContractInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
