package omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.fields.ClearingFirmField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.fields.PurgeResetIdField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.fields.RiskGroupIdField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.fields.SymbolField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.fields.TargetMatchingUnitField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.structs.PurgeReset;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.types.Field;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.types.Message;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.types.PrintOptions;

/**
 * Represents the PurgeResetEuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>Releases a self-imposed lockout set by a Purge Orders message</p>
 */
public final class PurgeResetEuEquitiesV implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Purge Reset Eu Equities V";

    /**
     * Identifier for a Purge Reset request, returned on the Purge Reset Acknowledgement
     */
    private final PurgeResetIdField purgeResetId = new PurgeResetIdField();

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     */
    private final ClearingFirmField clearingFirm = new ClearingFirmField();

    /**
     * Uniform symbology identifier for the instrument
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Matching unit the message is sent to; if zero, it is sent to all matching units
     */
    private final TargetMatchingUnitField targetMatchingUnit = new TargetMatchingUnitField();

    /**
     * Custom risk group identifier
     */
    private final RiskGroupIdField riskGroupId = new RiskGroupIdField();

    /**
     * Purge Reset
     */
    private final PurgeReset purgeReset = new PurgeReset();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(purgeResetId, clearingFirm, symbol, targetMatchingUnit, riskGroupId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifier for a Purge Reset request, returned on the Purge Reset Acknowledgement
     *
     * @return the PurgeResetId field
     */
    public PurgeResetIdField purgeResetId() {
        return purgeResetId;
    }

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     *
     * @return the ClearingFirm field
     */
    public ClearingFirmField clearingFirm() {
        return clearingFirm;
    }

    /**
     * Uniform symbology identifier for the instrument
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Matching unit the message is sent to; if zero, it is sent to all matching units
     *
     * @return the TargetMatchingUnit field
     */
    public TargetMatchingUnitField targetMatchingUnit() {
        return targetMatchingUnit;
    }

    /**
     * Custom risk group identifier
     *
     * @return the RiskGroupId field
     */
    public RiskGroupIdField riskGroupId() {
        return riskGroupId;
    }

    /**
     * Purge Reset
     *
     * @return the PurgeReset record
     */
    public PurgeReset purgeReset() {
        return purgeReset;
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
        if (!purgeResetId.parse(data, cursor)) {
            return false;
        }
        cursor += PurgeResetIdField.BYTE_LENGTH;
        if (!purgeReset.parseFrom(data, cursor, end - 15)) {
            return false;
        }
        cursor += purgeReset.byteLength();
        if (!clearingFirm.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingFirmField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!targetMatchingUnit.parse(data, cursor)) {
            return false;
        }
        cursor += TargetMatchingUnitField.BYTE_LENGTH;
        return riskGroupId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = purgeResetId.encode(data, cursor);
        cursor = purgeReset.encode(data, cursor);
        cursor = clearingFirm.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = targetMatchingUnit.encode(data, cursor);
        cursor = riskGroupId.encode(data, cursor);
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
        purgeReset.clear();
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        return purgeReset.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!purgeReset.isValid()) {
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
        if (!purgeResetId.isDecoded()) {
            return Optional.of(purgeResetId);
        }
        if (!purgeReset.isDecoded()) {
            return purgeReset.failedAt();
        }
        if (!clearingFirm.isDecoded()) {
            return Optional.of(clearingFirm);
        }
        if (!symbol.isDecoded()) {
            return Optional.of(symbol);
        }
        if (!targetMatchingUnit.isDecoded()) {
            return Optional.of(targetMatchingUnit);
        }
        if (!riskGroupId.isDecoded()) {
            return Optional.of(riskGroupId);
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
            case "PurgeResetId" -> Optional.of(purgeResetId);
            case "ClearingFirm" -> Optional.of(clearingFirm);
            case "Symbol" -> Optional.of(symbol);
            case "TargetMatchingUnit" -> Optional.of(targetMatchingUnit);
            case "RiskGroupId" -> Optional.of(riskGroupId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof PurgeResetEuEquitiesV message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(purgeReset.diffFields(message.purgeReset));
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
            purgeReset.toFormattedString(builder, options);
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
        purgeReset.toFormattedString(builder, nested);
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
        if (!(other instanceof PurgeResetEuEquitiesV message)) {
            return false;
        }
        return fields.equals(message.fields) && purgeReset.equals(message.purgeReset);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, purgeReset);
    }
}
