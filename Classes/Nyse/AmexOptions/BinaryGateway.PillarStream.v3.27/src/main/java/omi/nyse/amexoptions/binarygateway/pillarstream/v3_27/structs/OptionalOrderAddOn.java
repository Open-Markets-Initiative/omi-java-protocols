package omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.ClearingAccountField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.ClearingFirmField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.DeliverToCompIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.MaxFloorField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.OptionalDataField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.StopPxField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.structs.SubMsgHeader;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.GroupEntry;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.PrintOptions;

/**
 * The OptionalOrderAddOn record a message holds.
 *
 * <p>OptionalOrderAddOn</p>
 */
public final class OptionalOrderAddOn implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 47;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "OptionalOrderAddOn";

    /**
     * Trigger price for stop and stop limit orders; must be zero for complex orders
     */
    private final StopPxField stopPx = new StopPxField();

    /**
     * Maximum floor quantity; must be zero for complex orders
     */
    private final MaxFloorField maxFloor = new MaxFloorField();

    /**
     * Market maker MPID for directed or PFOF orders, or override default routing
     */
    private final DeliverToCompIdField deliverToCompId = new DeliverToCompIdField();

    /**
     * Clearing number of CMTA
     */
    private final ClearingFirmField clearingFirm = new ClearingFirmField();

    /**
     * Customer-defined clearing optional data with restricted ASCII characters
     */
    private final OptionalDataField optionalData = new OptionalDataField();

    /**
     * OCC clearing account number if non-default is required
     */
    private final ClearingAccountField clearingAccount = new ClearingAccountField();

    /**
     * Pillar Stream Sub Message Item Header
     */
    private final SubMsgHeader subMsgHeader = new SubMsgHeader();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(subMsgHeader.fields(), List.<Field>of(stopPx), List.<Field>of(maxFloor), List.<Field>of(deliverToCompId), List.<Field>of(clearingFirm), List.<Field>of(optionalData), List.<Field>of(clearingAccount)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Trigger price for stop and stop limit orders; must be zero for complex orders
     *
     * @return the StopPx field
     */
    public StopPxField stopPx() {
        return stopPx;
    }

    /**
     * Maximum floor quantity; must be zero for complex orders
     *
     * @return the MaxFloor field
     */
    public MaxFloorField maxFloor() {
        return maxFloor;
    }

    /**
     * Market maker MPID for directed or PFOF orders, or override default routing
     *
     * @return the DeliverToCompId field
     */
    public DeliverToCompIdField deliverToCompId() {
        return deliverToCompId;
    }

    /**
     * Clearing number of CMTA
     *
     * @return the ClearingFirm field
     */
    public ClearingFirmField clearingFirm() {
        return clearingFirm;
    }

    /**
     * Customer-defined clearing optional data with restricted ASCII characters
     *
     * @return the OptionalData field
     */
    public OptionalDataField optionalData() {
        return optionalData;
    }

    /**
     * OCC clearing account number if non-default is required
     *
     * @return the ClearingAccount field
     */
    public ClearingAccountField clearingAccount() {
        return clearingAccount;
    }

    /**
     * Pillar Stream Sub Message Item Header
     *
     * @return the SubMsgHeader record
     */
    public SubMsgHeader subMsgHeader() {
        return subMsgHeader;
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
        if (!subMsgHeader.parseFrom(data, cursor, end - 43)) {
            return false;
        }
        cursor += subMsgHeader.byteLength();
        if (!stopPx.parse(data, cursor)) {
            return false;
        }
        cursor += StopPxField.BYTE_LENGTH;
        if (!maxFloor.parse(data, cursor)) {
            return false;
        }
        cursor += MaxFloorField.BYTE_LENGTH;
        if (!deliverToCompId.parse(data, cursor)) {
            return false;
        }
        cursor += DeliverToCompIdField.BYTE_LENGTH;
        if (!clearingFirm.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingFirmField.BYTE_LENGTH;
        if (!optionalData.parse(data, cursor)) {
            return false;
        }
        cursor += OptionalDataField.BYTE_LENGTH;
        return clearingAccount.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = subMsgHeader.encode(data, cursor);
        cursor = stopPx.encode(data, cursor);
        cursor = maxFloor.encode(data, cursor);
        cursor = deliverToCompId.encode(data, cursor);
        cursor = clearingFirm.encode(data, cursor);
        cursor = optionalData.encode(data, cursor);
        cursor = clearingAccount.encode(data, cursor);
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
        subMsgHeader.clear();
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
            case "StopPx" -> Optional.of(stopPx);
            case "MaxFloor" -> Optional.of(maxFloor);
            case "DeliverToCompId" -> Optional.of(deliverToCompId);
            case "ClearingFirm" -> Optional.of(clearingFirm);
            case "OptionalData" -> Optional.of(optionalData);
            case "ClearingAccount" -> Optional.of(clearingAccount);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof OptionalOrderAddOn message)) {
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
        if (!(other instanceof OptionalOrderAddOn message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
