package omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.InstIdCodeField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.OutTimeField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.PrevSeqIdField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.PxExponentField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SeqIdField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SzExponentField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.TsUsField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.structs.BooksL2TbtElpChannelEventMessageAsksGroups;
import omi.okx.okxdigital.marketdata.sbe.v1_0.structs.BooksL2TbtElpChannelEventMessageBidsGroups;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.Field;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.Message;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.PrintOptions;

/**
 * Represents the BooksL2TbtElpChannelEventMessage message from the MarketData protocol.
 *
 * <p>BooksL2TbtElpChannelEventMessage</p>
 */
public final class BooksL2TbtElpChannelEventMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 50;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Books L 2 Tbt Elp Channel Event Message";

    /**
     * instIdCode
     */
    private final InstIdCodeField instIdCode = new InstIdCodeField();

    /**
     * tsUs
     */
    private final TsUsField tsUs = new TsUsField();

    /**
     * outTime
     */
    private final OutTimeField outTime = new OutTimeField();

    /**
     * seqId
     */
    private final SeqIdField seqId = new SeqIdField();

    /**
     * prevSeqId
     */
    private final PrevSeqIdField prevSeqId = new PrevSeqIdField();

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
    private final BooksL2TbtElpChannelEventMessageAsksGroups booksL2TbtElpChannelEventMessageAsksGroups = new BooksL2TbtElpChannelEventMessageAsksGroups();

    /**
     * bids Block
     */
    private final BooksL2TbtElpChannelEventMessageBidsGroups booksL2TbtElpChannelEventMessageBidsGroups = new BooksL2TbtElpChannelEventMessageBidsGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instIdCode, tsUs, outTime, seqId, prevSeqId, pxExponent, szExponent);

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
     * outTime
     *
     * @return the OutTime field
     */
    public OutTimeField outTime() {
        return outTime;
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
     * prevSeqId
     *
     * @return the PrevSeqId field
     */
    public PrevSeqIdField prevSeqId() {
        return prevSeqId;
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
     * @return the BooksL2TbtElpChannelEventMessageAsksGroups record
     */
    public BooksL2TbtElpChannelEventMessageAsksGroups booksL2TbtElpChannelEventMessageAsksGroups() {
        return booksL2TbtElpChannelEventMessageAsksGroups;
    }

    /**
     * bids Block
     *
     * @return the BooksL2TbtElpChannelEventMessageBidsGroups record
     */
    public BooksL2TbtElpChannelEventMessageBidsGroups booksL2TbtElpChannelEventMessageBidsGroups() {
        return booksL2TbtElpChannelEventMessageBidsGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + booksL2TbtElpChannelEventMessageAsksGroups.byteLength() - BooksL2TbtElpChannelEventMessageAsksGroups.MINIMUM_BYTE_LENGTH + booksL2TbtElpChannelEventMessageBidsGroups.byteLength() - BooksL2TbtElpChannelEventMessageBidsGroups.MINIMUM_BYTE_LENGTH;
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
        if (!outTime.parse(data, cursor)) {
            return false;
        }
        cursor += OutTimeField.BYTE_LENGTH;
        if (!seqId.parse(data, cursor)) {
            return false;
        }
        cursor += SeqIdField.BYTE_LENGTH;
        if (!prevSeqId.parse(data, cursor)) {
            return false;
        }
        cursor += PrevSeqIdField.BYTE_LENGTH;
        if (!pxExponent.parse(data, cursor)) {
            return false;
        }
        cursor += PxExponentField.BYTE_LENGTH;
        if (!szExponent.parse(data, cursor)) {
            return false;
        }
        cursor += SzExponentField.BYTE_LENGTH;
        if (!booksL2TbtElpChannelEventMessageAsksGroups.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += booksL2TbtElpChannelEventMessageAsksGroups.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!booksL2TbtElpChannelEventMessageBidsGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += booksL2TbtElpChannelEventMessageBidsGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = instIdCode.encode(data, cursor);
        cursor = tsUs.encode(data, cursor);
        cursor = outTime.encode(data, cursor);
        cursor = seqId.encode(data, cursor);
        cursor = prevSeqId.encode(data, cursor);
        cursor = pxExponent.encode(data, cursor);
        cursor = szExponent.encode(data, cursor);
        cursor = booksL2TbtElpChannelEventMessageAsksGroups.encode(data, cursor);
        cursor = booksL2TbtElpChannelEventMessageBidsGroups.encode(data, cursor);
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
        booksL2TbtElpChannelEventMessageAsksGroups.clear();
        booksL2TbtElpChannelEventMessageBidsGroups.clear();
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
        if (!booksL2TbtElpChannelEventMessageAsksGroups.isRecognized()) {
            return false;
        }
        return booksL2TbtElpChannelEventMessageBidsGroups.isRecognized();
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
        if (!booksL2TbtElpChannelEventMessageAsksGroups.isValid()) {
            return false;
        }
        if (!booksL2TbtElpChannelEventMessageBidsGroups.isValid()) {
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
        if (!outTime.isDecoded()) {
            return Optional.of(outTime);
        }
        if (!seqId.isDecoded()) {
            return Optional.of(seqId);
        }
        if (!prevSeqId.isDecoded()) {
            return Optional.of(prevSeqId);
        }
        if (!pxExponent.isDecoded()) {
            return Optional.of(pxExponent);
        }
        if (!szExponent.isDecoded()) {
            return Optional.of(szExponent);
        }
        if (!booksL2TbtElpChannelEventMessageAsksGroups.isDecoded()) {
            return booksL2TbtElpChannelEventMessageAsksGroups.failedAt();
        }
        if (!booksL2TbtElpChannelEventMessageBidsGroups.isDecoded()) {
            return booksL2TbtElpChannelEventMessageBidsGroups.failedAt();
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
            case "OutTime" -> Optional.of(outTime);
            case "SeqId" -> Optional.of(seqId);
            case "PrevSeqId" -> Optional.of(prevSeqId);
            case "PxExponent" -> Optional.of(pxExponent);
            case "SzExponent" -> Optional.of(szExponent);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BooksL2TbtElpChannelEventMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(booksL2TbtElpChannelEventMessageAsksGroups.diffFields(message.booksL2TbtElpChannelEventMessageAsksGroups));
        changed.addAll(booksL2TbtElpChannelEventMessageBidsGroups.diffFields(message.booksL2TbtElpChannelEventMessageBidsGroups));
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
            booksL2TbtElpChannelEventMessageAsksGroups.toFormattedString(builder, options);
            builder.append(", ");
            booksL2TbtElpChannelEventMessageBidsGroups.toFormattedString(builder, options);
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
        booksL2TbtElpChannelEventMessageAsksGroups.toFormattedString(builder, nested);
        booksL2TbtElpChannelEventMessageBidsGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof BooksL2TbtElpChannelEventMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && booksL2TbtElpChannelEventMessageAsksGroups.equals(message.booksL2TbtElpChannelEventMessageAsksGroups) && booksL2TbtElpChannelEventMessageBidsGroups.equals(message.booksL2TbtElpChannelEventMessageBidsGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, booksL2TbtElpChannelEventMessageAsksGroups, booksL2TbtElpChannelEventMessageBidsGroups);
    }
}
