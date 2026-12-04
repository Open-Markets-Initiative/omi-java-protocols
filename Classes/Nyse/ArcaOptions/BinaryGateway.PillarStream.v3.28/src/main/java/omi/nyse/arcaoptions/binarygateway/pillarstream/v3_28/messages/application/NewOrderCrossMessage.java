package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.AllocationPctField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.ClearingAccountCoveredField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.ClearingAccountExposedField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.ClearingFirmCoveredField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.ClearingFirmExposedField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.CrossIdField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.OptionalDataCoveredField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.OptionalDataExposedField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.structs.Covered;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.structs.Exposed;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.types.Field;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.types.Message;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.types.PrintOptions;

/**
 * Represents the NewOrderCrossMessage message from the BinaryGateway protocol.
 *
 * <p>Used to submit cross orders for single-leg or complex options</p>
 */
public final class NewOrderCrossMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 277;

    /**
     * This message's declared name.
     */
    public static final String NAME = "New Order Cross Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 61, 16 };

    /**
     * Client-assigned identifier for the cross order
     */
    private final CrossIdField crossId = new CrossIdField();

    /**
     * Percentage allocation the covered order is willing to surrender
     */
    private final AllocationPctField allocationPct = new AllocationPctField();

    /**
     * Clearing firm of the exposed side of the cross
     */
    private final ClearingFirmExposedField clearingFirmExposed = new ClearingFirmExposedField();

    /**
     * Clearing account of the exposed side if non-default
     */
    private final ClearingAccountExposedField clearingAccountExposed = new ClearingAccountExposedField();

    /**
     * Customer-defined clearing optional data for the exposed side
     */
    private final OptionalDataExposedField optionalDataExposed = new OptionalDataExposedField();

    /**
     * Clearing firm of the covered side of the cross
     */
    private final ClearingFirmCoveredField clearingFirmCovered = new ClearingFirmCoveredField();

    /**
     * Clearing account of the covered side if non-default
     */
    private final ClearingAccountCoveredField clearingAccountCovered = new ClearingAccountCoveredField();

    /**
     * Customer-defined clearing optional data for the covered side
     */
    private final OptionalDataCoveredField optionalDataCovered = new OptionalDataCoveredField();

    /**
     * Exposed
     */
    private final Exposed exposed = new Exposed();

    /**
     * Covered
     */
    private final Covered covered = new Covered();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(crossId), List.<Field>of(allocationPct), List.<Field>of(clearingFirmExposed), List.<Field>of(clearingAccountExposed), List.<Field>of(optionalDataExposed), List.<Field>of(clearingFirmCovered), List.<Field>of(clearingAccountCovered), List.<Field>of(optionalDataCovered), exposed.fields(), covered.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Client-assigned identifier for the cross order
     *
     * @return the CrossId field
     */
    public CrossIdField crossId() {
        return crossId;
    }

    /**
     * Percentage allocation the covered order is willing to surrender
     *
     * @return the AllocationPct field
     */
    public AllocationPctField allocationPct() {
        return allocationPct;
    }

    /**
     * Clearing firm of the exposed side of the cross
     *
     * @return the ClearingFirmExposed field
     */
    public ClearingFirmExposedField clearingFirmExposed() {
        return clearingFirmExposed;
    }

    /**
     * Clearing account of the exposed side if non-default
     *
     * @return the ClearingAccountExposed field
     */
    public ClearingAccountExposedField clearingAccountExposed() {
        return clearingAccountExposed;
    }

    /**
     * Customer-defined clearing optional data for the exposed side
     *
     * @return the OptionalDataExposed field
     */
    public OptionalDataExposedField optionalDataExposed() {
        return optionalDataExposed;
    }

    /**
     * Clearing firm of the covered side of the cross
     *
     * @return the ClearingFirmCovered field
     */
    public ClearingFirmCoveredField clearingFirmCovered() {
        return clearingFirmCovered;
    }

    /**
     * Clearing account of the covered side if non-default
     *
     * @return the ClearingAccountCovered field
     */
    public ClearingAccountCoveredField clearingAccountCovered() {
        return clearingAccountCovered;
    }

    /**
     * Customer-defined clearing optional data for the covered side
     *
     * @return the OptionalDataCovered field
     */
    public OptionalDataCoveredField optionalDataCovered() {
        return optionalDataCovered;
    }

    /**
     * Exposed
     *
     * @return the Exposed record
     */
    public Exposed exposed() {
        return exposed;
    }

    /**
     * Covered
     *
     * @return the Covered record
     */
    public Covered covered() {
        return covered;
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
        if (!crossId.parse(data, cursor)) {
            return false;
        }
        cursor += CrossIdField.BYTE_LENGTH;
        if (!allocationPct.parse(data, cursor)) {
            return false;
        }
        cursor += AllocationPctField.BYTE_LENGTH;
        if (!clearingFirmExposed.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingFirmExposedField.BYTE_LENGTH;
        if (!clearingAccountExposed.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingAccountExposedField.BYTE_LENGTH;
        if (!optionalDataExposed.parse(data, cursor)) {
            return false;
        }
        cursor += OptionalDataExposedField.BYTE_LENGTH;
        if (!clearingFirmCovered.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingFirmCoveredField.BYTE_LENGTH;
        if (!clearingAccountCovered.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingAccountCoveredField.BYTE_LENGTH;
        if (!optionalDataCovered.parse(data, cursor)) {
            return false;
        }
        cursor += OptionalDataCoveredField.BYTE_LENGTH;
        cursor += 16; // padding
        if (!exposed.parseFrom(data, cursor, end - 100)) {
            return false;
        }
        cursor += exposed.byteLength();
        return covered.parseFrom(data, cursor, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = crossId.encode(data, cursor);
        cursor = allocationPct.encode(data, cursor);
        cursor = clearingFirmExposed.encode(data, cursor);
        cursor = clearingAccountExposed.encode(data, cursor);
        cursor = optionalDataExposed.encode(data, cursor);
        cursor = clearingFirmCovered.encode(data, cursor);
        cursor = clearingAccountCovered.encode(data, cursor);
        cursor = optionalDataCovered.encode(data, cursor);
        if (buffer != null && buffer.length >= 77) {
            System.arraycopy(buffer, 61, data, cursor, 16); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 16, (byte) 0); // padding
        }
        cursor += 16;
        cursor = exposed.encode(data, cursor);
        cursor = covered.encode(data, cursor);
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
        exposed.clear();
        covered.clear();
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
            case "CrossId" -> Optional.of(crossId);
            case "AllocationPct" -> Optional.of(allocationPct);
            case "ClearingFirmExposed" -> Optional.of(clearingFirmExposed);
            case "ClearingAccountExposed" -> Optional.of(clearingAccountExposed);
            case "OptionalDataExposed" -> Optional.of(optionalDataExposed);
            case "ClearingFirmCovered" -> Optional.of(clearingFirmCovered);
            case "ClearingAccountCovered" -> Optional.of(clearingAccountCovered);
            case "OptionalDataCovered" -> Optional.of(optionalDataCovered);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NewOrderCrossMessage message)) {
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
        if (!(other instanceof NewOrderCrossMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
