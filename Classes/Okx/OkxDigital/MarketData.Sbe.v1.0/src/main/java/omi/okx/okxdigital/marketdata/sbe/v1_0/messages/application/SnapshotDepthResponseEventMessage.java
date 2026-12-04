package omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.InstIdCodeField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.PxExponentField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SeqIdField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SzExponentField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.TsUsField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.structs.SnapshotDepthResponseEventMessageAsksGroups;
import omi.okx.okxdigital.marketdata.sbe.v1_0.structs.SnapshotDepthResponseEventMessageBidsGroups;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.Field;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.Message;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.PrintOptions;

/**
 * Represents the SnapshotDepthResponseEventMessage message from the MarketData protocol.
 *
 * <p>SnapshotDepthResponseEventMessage</p>
 */
public final class SnapshotDepthResponseEventMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 34;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Snapshot Depth Response Event Message";

    /**
     * instIdCode
     */
    private final InstIdCodeField instIdCode = new InstIdCodeField();

    /**
     * tsUs
     */
    private final TsUsField tsUs = new TsUsField();

    /**
     * seqId
     */
    private final SeqIdField seqId = new SeqIdField();

    /**
     * pxExponent
     */
    private final PxExponentField pxExponent = new PxExponentField();

    /**
     * szExponent
     */
    private final SzExponentField szExponent = new SzExponentField();

    /**
     * asks Block
     */
    private final SnapshotDepthResponseEventMessageAsksGroups snapshotDepthResponseEventMessageAsksGroups = new SnapshotDepthResponseEventMessageAsksGroups();

    /**
     * bids Block
     */
    private final SnapshotDepthResponseEventMessageBidsGroups snapshotDepthResponseEventMessageBidsGroups = new SnapshotDepthResponseEventMessageBidsGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instIdCode, tsUs, seqId, pxExponent, szExponent);

    private byte[] buffer;

    private boolean decoded;

    /**
     * instIdCode
     *
     * @return the InstIdCode field
     */
    public InstIdCodeField instIdCode() {
        return instIdCode;
    }

    /**
     * tsUs
     *
     * @return the TsUs field
     */
    public TsUsField tsUs() {
        return tsUs;
    }

    /**
     * seqId
     *
     * @return the SeqId field
     */
    public SeqIdField seqId() {
        return seqId;
    }

    /**
     * pxExponent
     *
     * @return the PxExponent field
     */
    public PxExponentField pxExponent() {
        return pxExponent;
    }

    /**
     * szExponent
     *
     * @return the SzExponent field
     */
    public SzExponentField szExponent() {
        return szExponent;
    }

    /**
     * asks Block
     *
     * @return the SnapshotDepthResponseEventMessageAsksGroups record
     */
    public SnapshotDepthResponseEventMessageAsksGroups snapshotDepthResponseEventMessageAsksGroups() {
        return snapshotDepthResponseEventMessageAsksGroups;
    }

    /**
     * bids Block
     *
     * @return the SnapshotDepthResponseEventMessageBidsGroups record
     */
    public SnapshotDepthResponseEventMessageBidsGroups snapshotDepthResponseEventMessageBidsGroups() {
        return snapshotDepthResponseEventMessageBidsGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + snapshotDepthResponseEventMessageAsksGroups.byteLength() - SnapshotDepthResponseEventMessageAsksGroups.MINIMUM_BYTE_LENGTH + snapshotDepthResponseEventMessageBidsGroups.byteLength() - SnapshotDepthResponseEventMessageBidsGroups.MINIMUM_BYTE_LENGTH;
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
        if (!instIdCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstIdCodeField.BYTE_LENGTH;
        if (!tsUs.parse(data, cursor)) {
            return false;
        }
        cursor += TsUsField.BYTE_LENGTH;
        if (!seqId.parse(data, cursor)) {
            return false;
        }
        cursor += SeqIdField.BYTE_LENGTH;
        if (!pxExponent.parse(data, cursor)) {
            return false;
        }
        cursor += PxExponentField.BYTE_LENGTH;
        if (!szExponent.parse(data, cursor)) {
            return false;
        }
        cursor += SzExponentField.BYTE_LENGTH;
        if (!snapshotDepthResponseEventMessageAsksGroups.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += snapshotDepthResponseEventMessageAsksGroups.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!snapshotDepthResponseEventMessageBidsGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += snapshotDepthResponseEventMessageBidsGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = instIdCode.encode(data, cursor);
        cursor = tsUs.encode(data, cursor);
        cursor = seqId.encode(data, cursor);
        cursor = pxExponent.encode(data, cursor);
        cursor = szExponent.encode(data, cursor);
        cursor = snapshotDepthResponseEventMessageAsksGroups.encode(data, cursor);
        cursor = snapshotDepthResponseEventMessageBidsGroups.encode(data, cursor);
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
        snapshotDepthResponseEventMessageAsksGroups.clear();
        snapshotDepthResponseEventMessageBidsGroups.clear();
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
        if (!snapshotDepthResponseEventMessageAsksGroups.isRecognized()) {
            return false;
        }
        return snapshotDepthResponseEventMessageBidsGroups.isRecognized();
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
        if (!snapshotDepthResponseEventMessageAsksGroups.isValid()) {
            return false;
        }
        if (!snapshotDepthResponseEventMessageBidsGroups.isValid()) {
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
        if (!instIdCode.isDecoded()) {
            return Optional.of(instIdCode);
        }
        if (!tsUs.isDecoded()) {
            return Optional.of(tsUs);
        }
        if (!seqId.isDecoded()) {
            return Optional.of(seqId);
        }
        if (!pxExponent.isDecoded()) {
            return Optional.of(pxExponent);
        }
        if (!szExponent.isDecoded()) {
            return Optional.of(szExponent);
        }
        if (!snapshotDepthResponseEventMessageAsksGroups.isDecoded()) {
            return snapshotDepthResponseEventMessageAsksGroups.failedAt();
        }
        if (!snapshotDepthResponseEventMessageBidsGroups.isDecoded()) {
            return snapshotDepthResponseEventMessageBidsGroups.failedAt();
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
            case "InstIdCode" -> Optional.of(instIdCode);
            case "TsUs" -> Optional.of(tsUs);
            case "SeqId" -> Optional.of(seqId);
            case "PxExponent" -> Optional.of(pxExponent);
            case "SzExponent" -> Optional.of(szExponent);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SnapshotDepthResponseEventMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(snapshotDepthResponseEventMessageAsksGroups.diffFields(message.snapshotDepthResponseEventMessageAsksGroups));
        changed.addAll(snapshotDepthResponseEventMessageBidsGroups.diffFields(message.snapshotDepthResponseEventMessageBidsGroups));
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
            snapshotDepthResponseEventMessageAsksGroups.toFormattedString(builder, options);
            builder.append(", ");
            snapshotDepthResponseEventMessageBidsGroups.toFormattedString(builder, options);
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
        snapshotDepthResponseEventMessageAsksGroups.toFormattedString(builder, nested);
        snapshotDepthResponseEventMessageBidsGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof SnapshotDepthResponseEventMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && snapshotDepthResponseEventMessageAsksGroups.equals(message.snapshotDepthResponseEventMessageAsksGroups) && snapshotDepthResponseEventMessageBidsGroups.equals(message.snapshotDepthResponseEventMessageBidsGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, snapshotDepthResponseEventMessageAsksGroups, snapshotDepthResponseEventMessageBidsGroups);
    }
}
