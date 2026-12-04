package omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.ClOrdIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.ReasonCodeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.RepeatingGroupsField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.SideUField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.SymbolIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.TransactTimeTimestampField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.groups.LegGroupEntry;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.groups.LegGroupList;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.PrintOptions;

/**
 * Represents the ComplexSeriesRequestAcknowledgementMessage message from the BinaryGateway protocol.
 *
 * <p>Complex Series Request Acknowledgement Message</p>
 */
public final class ComplexSeriesRequestAcknowledgementMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 24;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Complex Series Request Acknowledgement Message";

    /**
     * Exchange application time
     */
    private final TransactTimeTimestampField transactTimeTimestamp = new TransactTimeTimestampField();

    /**
     * Client order identifier unique per Username and MPID
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * Matching engine reason code qualifying the event
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Identifier of the security; both sides of a cross must match
     */
    private final SymbolIdField symbolId = new SymbolIdField();

    /**
     * Optional side change; zero indicates no change
     */
    private final SideUField sideU = new SideUField();

    /**
     * Number of repeating quote acknowledgement groups included
     */
    private final RepeatingGroupsField repeatingGroups = new RepeatingGroupsField();

    /**
     * Complex Series Request Acknowledgement repeating groups
     */
    private final LegGroupList legGroup = new LegGroupList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTimeTimestamp, clOrdId, reasonCode, symbolId, sideU, repeatingGroups);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Exchange application time
     *
     * @return the TransactTimeTimestamp field
     */
    public TransactTimeTimestampField transactTimeTimestamp() {
        return transactTimeTimestamp;
    }

    /**
     * Client order identifier unique per Username and MPID
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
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
     * Identifier of the security; both sides of a cross must match
     *
     * @return the SymbolId field
     */
    public SymbolIdField symbolId() {
        return symbolId;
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
     * Number of repeating quote acknowledgement groups included
     *
     * @return the RepeatingGroups field
     */
    public RepeatingGroupsField repeatingGroups() {
        return repeatingGroups;
    }

    /**
     * Complex Series Request Acknowledgement repeating groups
     *
     * <p>Encode writes this list's size to the RepeatingGroups field.</p>
     *
     * @return the LegGroup entries
     */
    public LegGroupList legGroup() {
        return legGroup;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + legGroup.byteLength();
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
        return Optional.ofNullable(transactTimeTimestamp.value());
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
        if (!transactTimeTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeTimestampField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        if (!symbolId.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIdField.BYTE_LENGTH;
        if (!sideU.parse(data, cursor)) {
            return false;
        }
        cursor += SideUField.BYTE_LENGTH;
        if (!repeatingGroups.parse(data, cursor)) {
            return false;
        }
        cursor += RepeatingGroupsField.BYTE_LENGTH;
        if (!legGroup.parse(data, cursor, end, repeatingGroups.value())) {
            return false;
        }
        cursor += legGroup.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (legGroup.size() > 255) {
            throw new IllegalStateException("legGroup holds " + legGroup.size() + " entries, more than its count field can state");
        }
        repeatingGroups.value((short) legGroup.size());
        int cursor = offset;
        cursor = transactTimeTimestamp.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = reasonCode.encode(data, cursor);
        cursor = symbolId.encode(data, cursor);
        cursor = sideU.encode(data, cursor);
        cursor = repeatingGroups.encode(data, cursor);
        cursor = legGroup.encode(data, cursor);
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
        legGroup.clear();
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
            if (field != repeatingGroups && !field.isRecognized()) {
                return false;
            }
        }
        return legGroup.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != repeatingGroups && !field.isValid()) {
                return false;
            }
        }
        if (!legGroup.isValid()) {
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
        if (!transactTimeTimestamp.isDecoded()) {
            return Optional.of(transactTimeTimestamp);
        }
        if (!clOrdId.isDecoded()) {
            return Optional.of(clOrdId);
        }
        if (!reasonCode.isDecoded()) {
            return Optional.of(reasonCode);
        }
        if (!symbolId.isDecoded()) {
            return Optional.of(symbolId);
        }
        if (!sideU.isDecoded()) {
            return Optional.of(sideU);
        }
        if (!repeatingGroups.isDecoded()) {
            return Optional.of(repeatingGroups);
        }
        if (!legGroup.isDecoded()) {
            return Optional.of(legGroup.failedEntry().flatMap(LegGroupEntry::failedAt).orElse(repeatingGroups));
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
            case "TransactTimeTimestamp" -> Optional.of(transactTimeTimestamp);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "SymbolId" -> Optional.of(symbolId);
            case "SideU" -> Optional.of(sideU);
            case "RepeatingGroups" -> Optional.of(repeatingGroups);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ComplexSeriesRequestAcknowledgementMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(legGroup.diffFields(message.legGroup));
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
            legGroup.toFormattedString(builder, options);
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
        legGroup.toFormattedString(builder, nested);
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
        if (!(other instanceof ComplexSeriesRequestAcknowledgementMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && legGroup.equals(message.legGroup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, legGroup);
    }
}
