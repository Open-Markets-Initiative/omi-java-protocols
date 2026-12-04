package omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.AckTypeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.OrderIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.PriceField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.QuantityField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.ReasonCodeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.SeriesIndexField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.SideUField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.WorkingAwayFromDisplayField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.GroupEntry;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.PrintOptions;

/**
 * One entry of the QuoteAckWithIdGroup repeating group.
 *
 * <p>Quote acknowledgment structure including OrderID for Bulk Quote acknowledgments</p>
 */
public final class QuoteAckWithIdGroupEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "QuoteAckWithIdGroup";

    /**
     * Options series index used for order entry
     */
    private final SeriesIndexField seriesIndex = new SeriesIndexField();

    /**
     * Optional side change; zero indicates no change
     */
    private final SideUField sideU = new SideUField();

    /**
     * Acknowledgement event type
     */
    private final AckTypeField ackType = new AckTypeField();

    /**
     * Order price; net limit price for complex orders
     */
    private final PriceField price = new PriceField();

    /**
     * Quote quantity
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Matching engine reason code qualifying the event
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Indicates whether working price differs from display price
     */
    private final WorkingAwayFromDisplayField workingAwayFromDisplay = new WorkingAwayFromDisplayField();

    /**
     * Exchange-assigned identifier of the most recent order
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(seriesIndex, sideU, ackType, price, quantity, reasonCode, workingAwayFromDisplay, orderId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Options series index used for order entry
     *
     * @return the SeriesIndex field
     */
    public SeriesIndexField seriesIndex() {
        return seriesIndex;
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the SideU field
     */
    public SideUField sideU() {
        return sideU;
    }

    /**
     * Acknowledgement event type
     *
     * @return the AckType field
     */
    public AckTypeField ackType() {
        return ackType;
    }

    /**
     * Order price; net limit price for complex orders
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Quote quantity
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Indicates whether working price differs from display price
     *
     * @return the WorkingAwayFromDisplay field
     */
    public WorkingAwayFromDisplayField workingAwayFromDisplay() {
        return workingAwayFromDisplay;
    }

    /**
     * Exchange-assigned identifier of the most recent order
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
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
        if (!seriesIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesIndexField.BYTE_LENGTH;
        if (!sideU.parse(data, cursor)) {
            return false;
        }
        cursor += SideUField.BYTE_LENGTH;
        if (!ackType.parse(data, cursor)) {
            return false;
        }
        cursor += AckTypeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        if (!workingAwayFromDisplay.parse(data, cursor)) {
            return false;
        }
        cursor += WorkingAwayFromDisplayField.BYTE_LENGTH;
        return orderId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = seriesIndex.encode(data, cursor);
        cursor = sideU.encode(data, cursor);
        cursor = ackType.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = reasonCode.encode(data, cursor);
        cursor = workingAwayFromDisplay.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "SeriesIndex" -> Optional.of(seriesIndex);
            case "SideU" -> Optional.of(sideU);
            case "AckType" -> Optional.of(ackType);
            case "Price" -> Optional.of(price);
            case "Quantity" -> Optional.of(quantity);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "WorkingAwayFromDisplay" -> Optional.of(workingAwayFromDisplay);
            case "OrderId" -> Optional.of(orderId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof QuoteAckWithIdGroupEntry message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof QuoteAckWithIdGroupEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
