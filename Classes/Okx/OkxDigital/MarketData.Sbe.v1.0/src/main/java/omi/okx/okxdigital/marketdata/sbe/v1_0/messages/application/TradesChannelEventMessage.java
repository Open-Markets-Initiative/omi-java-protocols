package omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.CountField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.InstIdCodeField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.OutTimeField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.PxExponentField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.PxMantissaField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SeqIdField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SideField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SourceField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SzExponentField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SzMantissaField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.TradeIdField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.TsUsField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.Field;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.Message;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.PrintOptions;

/**
 * Represents the TradesChannelEventMessage message from the MarketData protocol.
 *
 * <p>TradesChannelEventMessage</p>
 */
public final class TradesChannelEventMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trades Channel Event Message";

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
     * pxMantissa
     */
    private final PxMantissaField pxMantissa = new PxMantissaField();

    /**
     * szMantissa
     */
    private final SzMantissaField szMantissa = new SzMantissaField();

    /**
     * tradeId
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * count
     */
    private final CountField count = new CountField();

    /**
     * side
     */
    private final SideField side = new SideField();

    /**
     * pxExponent
     */
    private final PxExponentField pxExponent = new PxExponentField();

    /**
     * szExponent
     */
    private final SzExponentField szExponent = new SzExponentField();

    /**
     * source
     */
    private final SourceField source = new SourceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instIdCode, tsUs, outTime, seqId, pxMantissa, szMantissa, tradeId, count, side, pxExponent, szExponent, source);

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
     * pxMantissa
     *
     * @return the PxMantissa field
     */
    public PxMantissaField pxMantissa() {
        return pxMantissa;
    }

    /**
     * szMantissa
     *
     * @return the SzMantissa field
     */
    public SzMantissaField szMantissa() {
        return szMantissa;
    }

    /**
     * tradeId
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * count
     *
     * @return the Count field
     */
    public CountField count() {
        return count;
    }

    /**
     * side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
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
     * source
     *
     * @return the Source field
     */
    public SourceField source() {
        return source;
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
        if (!pxMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += PxMantissaField.BYTE_LENGTH;
        if (!szMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += SzMantissaField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
        if (!count.parse(data, cursor)) {
            return false;
        }
        cursor += CountField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!pxExponent.parse(data, cursor)) {
            return false;
        }
        cursor += PxExponentField.BYTE_LENGTH;
        if (!szExponent.parse(data, cursor)) {
            return false;
        }
        cursor += SzExponentField.BYTE_LENGTH;
        return source.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instIdCode.encode(data, cursor);
        cursor = tsUs.encode(data, cursor);
        cursor = outTime.encode(data, cursor);
        cursor = seqId.encode(data, cursor);
        cursor = pxMantissa.encode(data, cursor);
        cursor = szMantissa.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = count.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = pxExponent.encode(data, cursor);
        cursor = szExponent.encode(data, cursor);
        cursor = source.encode(data, cursor);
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
            case "InstIdCode" -> Optional.of(instIdCode);
            case "TsUs" -> Optional.of(tsUs);
            case "OutTime" -> Optional.of(outTime);
            case "SeqId" -> Optional.of(seqId);
            case "PxMantissa" -> Optional.of(pxMantissa);
            case "SzMantissa" -> Optional.of(szMantissa);
            case "TradeId" -> Optional.of(tradeId);
            case "Count" -> Optional.of(count);
            case "Side" -> Optional.of(side);
            case "PxExponent" -> Optional.of(pxExponent);
            case "SzExponent" -> Optional.of(szExponent);
            case "Source" -> Optional.of(source);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradesChannelEventMessage message)) {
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
        if (!(other instanceof TradesChannelEventMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
