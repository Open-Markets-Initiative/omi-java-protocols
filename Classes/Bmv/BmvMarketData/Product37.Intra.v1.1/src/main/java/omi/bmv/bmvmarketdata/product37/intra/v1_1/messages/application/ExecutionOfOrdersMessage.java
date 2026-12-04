package omi.bmv.bmvmarketdata.product37.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.DateField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.ExecutionPriceField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.FolioField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.IdInstrumentField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.OperationTypeField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.TradeNumberField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.VolumeField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.types.PrintOptions;

/**
 * Represents the ExecutionOfOrdersMessage message from the Product37 protocol.
 *
 * <p>The message is disseminated as soon as there is a match in the BMV's electronic system.</p>
 */
public final class ExecutionOfOrdersMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Of Orders Message";

    /**
     * Unique code during instrument life
     */
    private final IdInstrumentField idInstrument = new IdInstrumentField();

    /**
     * Addition order date
     */
    private final DateField date = new DateField();

    /**
     * Assigned number to the order when registered
     */
    private final FolioField folio = new FolioField();

    /**
     * Order Volume
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Trade number
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * Price
     */
    private final ExecutionPriceField executionPrice = new ExecutionPriceField();

    /**
     * Operation type, see operation type table in page 2
     */
    private final OperationTypeField operationType = new OperationTypeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(idInstrument, date, folio, volume, tradeNumber, executionPrice, operationType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique code during instrument life
     *
     * @return the IdInstrument field
     */
    public IdInstrumentField idInstrument() {
        return idInstrument;
    }

    /**
     * Addition order date
     *
     * @return the Date field
     */
    public DateField date() {
        return date;
    }

    /**
     * Assigned number to the order when registered
     *
     * @return the Folio field
     */
    public FolioField folio() {
        return folio;
    }

    /**
     * Order Volume
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Trade number
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * Price
     *
     * @return the ExecutionPrice field
     */
    public ExecutionPriceField executionPrice() {
        return executionPrice;
    }

    /**
     * Operation type, see operation type table in page 2
     *
     * @return the OperationType field
     */
    public OperationTypeField operationType() {
        return operationType;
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
        if (!idInstrument.parse(data, cursor)) {
            return false;
        }
        cursor += IdInstrumentField.BYTE_LENGTH;
        if (!date.parse(data, cursor)) {
            return false;
        }
        cursor += DateField.BYTE_LENGTH;
        if (!folio.parse(data, cursor)) {
            return false;
        }
        cursor += FolioField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!tradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeNumberField.BYTE_LENGTH;
        if (!executionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionPriceField.BYTE_LENGTH;
        return operationType.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = idInstrument.encode(data, cursor);
        cursor = date.encode(data, cursor);
        cursor = folio.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = tradeNumber.encode(data, cursor);
        cursor = executionPrice.encode(data, cursor);
        cursor = operationType.encode(data, cursor);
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
            case "IdInstrument" -> Optional.of(idInstrument);
            case "Date" -> Optional.of(date);
            case "Folio" -> Optional.of(folio);
            case "Volume" -> Optional.of(volume);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "ExecutionPrice" -> Optional.of(executionPrice);
            case "OperationType" -> Optional.of(operationType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionOfOrdersMessage message)) {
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
        if (!(other instanceof ExecutionOfOrdersMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
