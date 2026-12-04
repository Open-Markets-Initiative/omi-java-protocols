package omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.AskOrdCountField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.AskPxMantissaField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.AskSzMantissaField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.BidOrdCountField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.BidPxMantissaField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.BidSzMantissaField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.InstIdCodeField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.OutTimeField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.PxExponentField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SeqIdField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.SzExponentField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.fields.TsUsField;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.Field;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.Message;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.PrintOptions;

/**
 * Represents the BboTbtChannelEventMessage message from the MarketData protocol.
 *
 * <p>BboTbtChannelEventMessage</p>
 */
public final class BboTbtChannelEventMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bbo Tbt Channel Event Message";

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
     * askPxMantissa
     */
    private final AskPxMantissaField askPxMantissa = new AskPxMantissaField();

    /**
     * askSzMantissa
     */
    private final AskSzMantissaField askSzMantissa = new AskSzMantissaField();

    /**
     * bidPxMantissa
     */
    private final BidPxMantissaField bidPxMantissa = new BidPxMantissaField();

    /**
     * bidSzMantissa
     */
    private final BidSzMantissaField bidSzMantissa = new BidSzMantissaField();

    /**
     * askOrdCount
     */
    private final AskOrdCountField askOrdCount = new AskOrdCountField();

    /**
     * bidOrdCount
     */
    private final BidOrdCountField bidOrdCount = new BidOrdCountField();

    /**
     * pxExponent
     */
    private final PxExponentField pxExponent = new PxExponentField();

    /**
     * szExponent
     */
    private final SzExponentField szExponent = new SzExponentField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instIdCode, tsUs, outTime, seqId, askPxMantissa, askSzMantissa, bidPxMantissa, bidSzMantissa, askOrdCount, bidOrdCount, pxExponent, szExponent);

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
     * askPxMantissa
     *
     * @return the AskPxMantissa field
     */
    public AskPxMantissaField askPxMantissa() {
        return askPxMantissa;
    }

    /**
     * askSzMantissa
     *
     * @return the AskSzMantissa field
     */
    public AskSzMantissaField askSzMantissa() {
        return askSzMantissa;
    }

    /**
     * bidPxMantissa
     *
     * @return the BidPxMantissa field
     */
    public BidPxMantissaField bidPxMantissa() {
        return bidPxMantissa;
    }

    /**
     * bidSzMantissa
     *
     * @return the BidSzMantissa field
     */
    public BidSzMantissaField bidSzMantissa() {
        return bidSzMantissa;
    }

    /**
     * askOrdCount
     *
     * @return the AskOrdCount field
     */
    public AskOrdCountField askOrdCount() {
        return askOrdCount;
    }

    /**
     * bidOrdCount
     *
     * @return the BidOrdCount field
     */
    public BidOrdCountField bidOrdCount() {
        return bidOrdCount;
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
        if (!askPxMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += AskPxMantissaField.BYTE_LENGTH;
        if (!askSzMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += AskSzMantissaField.BYTE_LENGTH;
        if (!bidPxMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += BidPxMantissaField.BYTE_LENGTH;
        if (!bidSzMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += BidSzMantissaField.BYTE_LENGTH;
        if (!askOrdCount.parse(data, cursor)) {
            return false;
        }
        cursor += AskOrdCountField.BYTE_LENGTH;
        if (!bidOrdCount.parse(data, cursor)) {
            return false;
        }
        cursor += BidOrdCountField.BYTE_LENGTH;
        if (!pxExponent.parse(data, cursor)) {
            return false;
        }
        cursor += PxExponentField.BYTE_LENGTH;
        return szExponent.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instIdCode.encode(data, cursor);
        cursor = tsUs.encode(data, cursor);
        cursor = outTime.encode(data, cursor);
        cursor = seqId.encode(data, cursor);
        cursor = askPxMantissa.encode(data, cursor);
        cursor = askSzMantissa.encode(data, cursor);
        cursor = bidPxMantissa.encode(data, cursor);
        cursor = bidSzMantissa.encode(data, cursor);
        cursor = askOrdCount.encode(data, cursor);
        cursor = bidOrdCount.encode(data, cursor);
        cursor = pxExponent.encode(data, cursor);
        cursor = szExponent.encode(data, cursor);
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
            case "AskPxMantissa" -> Optional.of(askPxMantissa);
            case "AskSzMantissa" -> Optional.of(askSzMantissa);
            case "BidPxMantissa" -> Optional.of(bidPxMantissa);
            case "BidSzMantissa" -> Optional.of(bidSzMantissa);
            case "AskOrdCount" -> Optional.of(askOrdCount);
            case "BidOrdCount" -> Optional.of(bidOrdCount);
            case "PxExponent" -> Optional.of(pxExponent);
            case "SzExponent" -> Optional.of(szExponent);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BboTbtChannelEventMessage message)) {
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
        if (!(other instanceof BboTbtChannelEventMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
