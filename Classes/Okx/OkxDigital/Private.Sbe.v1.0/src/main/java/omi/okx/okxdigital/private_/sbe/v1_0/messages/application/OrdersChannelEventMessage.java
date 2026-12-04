package omi.okx.okxdigital.private_.sbe.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.AccFillSzMantissaField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.AmendResultField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.AmendSourceField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.CTimeField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.CancelSourceField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.CategoryField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.ClOrdIdField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.ExecTypeOptionalField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.FeeExponentField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.FeeMantissaField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.FillFeeMantissaField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.FillPxMantissaOptionalField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.FillSzMantissaOptionalField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.FillTimeField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.InstIdCodeField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.OrdIdField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.PxExponentField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.PxMantissaField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.ReqIdField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.RiskBypassResultField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.SideField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.StateField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.SzExponentField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.SzMantissaField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.TagField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.TdModeField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.TradeIdOptionalField;
import omi.okx.okxdigital.private_.sbe.v1_0.fields.UTimeField;
import omi.okx.okxdigital.private_.sbe.v1_0.types.Field;
import omi.okx.okxdigital.private_.sbe.v1_0.types.Message;
import omi.okx.okxdigital.private_.sbe.v1_0.types.PrintOptions;

/**
 * Represents the OrdersChannelEventMessage message from the Private protocol.
 *
 * <p>OrdersChannelEventMessage</p>
 */
public final class OrdersChannelEventMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 140;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Orders Channel Event Message";

    /**
     * instIdCode
     */
    private final InstIdCodeField instIdCode = new InstIdCodeField();

    /**
     * ordId
     */
    private final OrdIdField ordId = new OrdIdField();

    /**
     * clOrdId
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * tag
     */
    private final TagField tag = new TagField();

    /**
     * pxMantissa
     */
    private final PxMantissaField pxMantissa = new PxMantissaField();

    /**
     * pxExponent
     */
    private final PxExponentField pxExponent = new PxExponentField();

    /**
     * szMantissa
     */
    private final SzMantissaField szMantissa = new SzMantissaField();

    /**
     * szExponent
     */
    private final SzExponentField szExponent = new SzExponentField();

    /**
     * side
     */
    private final SideField side = new SideField();

    /**
     * tdMode
     */
    private final TdModeField tdMode = new TdModeField();

    /**
     * fillPxMantissa
     */
    private final FillPxMantissaOptionalField fillPxMantissaOptional = new FillPxMantissaOptionalField();

    /**
     * fillSzMantissa
     */
    private final FillSzMantissaOptionalField fillSzMantissaOptional = new FillSzMantissaOptionalField();

    /**
     * fillTime
     */
    private final FillTimeField fillTime = new FillTimeField();

    /**
     * tradeId
     */
    private final TradeIdOptionalField tradeIdOptional = new TradeIdOptionalField();

    /**
     * execType
     */
    private final ExecTypeOptionalField execTypeOptional = new ExecTypeOptionalField();

    /**
     * fillFeeMantissa
     */
    private final FillFeeMantissaField fillFeeMantissa = new FillFeeMantissaField();

    /**
     * accFillSzMantissa
     */
    private final AccFillSzMantissaField accFillSzMantissa = new AccFillSzMantissaField();

    /**
     * state
     */
    private final StateField state = new StateField();

    /**
     * feeMantissa
     */
    private final FeeMantissaField feeMantissa = new FeeMantissaField();

    /**
     * feeExponent
     */
    private final FeeExponentField feeExponent = new FeeExponentField();

    /**
     * cancelSource
     */
    private final CancelSourceField cancelSource = new CancelSourceField();

    /**
     * amendSource
     */
    private final AmendSourceField amendSource = new AmendSourceField();

    /**
     * category
     */
    private final CategoryField category = new CategoryField();

    /**
     * uTime
     */
    private final UTimeField uTime = new UTimeField();

    /**
     * cTime
     */
    private final CTimeField cTime = new CTimeField();

    /**
     * reqId
     */
    private final ReqIdField reqId = new ReqIdField();

    /**
     * amendResult
     */
    private final AmendResultField amendResult = new AmendResultField();

    /**
     * riskBypassResult
     */
    private final RiskBypassResultField riskBypassResult = new RiskBypassResultField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instIdCode, ordId, clOrdId, tag, pxMantissa, pxExponent, szMantissa, szExponent, side, tdMode, fillPxMantissaOptional, fillSzMantissaOptional, fillTime, tradeIdOptional, execTypeOptional, fillFeeMantissa, accFillSzMantissa, state, feeMantissa, feeExponent, cancelSource, amendSource, category, uTime, cTime, reqId, amendResult, riskBypassResult);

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
     * ordId
     *
     * @return the OrdId field
     */
    public OrdIdField ordId() {
        return ordId;
    }

    /**
     * clOrdId
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * tag
     *
     * @return the Tag field
     */
    public TagField tag() {
        return tag;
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
     * pxExponent
     *
     * @return the PxExponent field
     */
    public PxExponentField pxExponent() {
        return pxExponent;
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
     * szExponent
     *
     * @return the SzExponent field
     */
    public SzExponentField szExponent() {
        return szExponent;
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
     * tdMode
     *
     * @return the TdMode field
     */
    public TdModeField tdMode() {
        return tdMode;
    }

    /**
     * fillPxMantissa
     *
     * @return the FillPxMantissaOptional field
     */
    public FillPxMantissaOptionalField fillPxMantissaOptional() {
        return fillPxMantissaOptional;
    }

    /**
     * fillSzMantissa
     *
     * @return the FillSzMantissaOptional field
     */
    public FillSzMantissaOptionalField fillSzMantissaOptional() {
        return fillSzMantissaOptional;
    }

    /**
     * fillTime
     *
     * @return the FillTime field
     */
    public FillTimeField fillTime() {
        return fillTime;
    }

    /**
     * tradeId
     *
     * @return the TradeIdOptional field
     */
    public TradeIdOptionalField tradeIdOptional() {
        return tradeIdOptional;
    }

    /**
     * execType
     *
     * @return the ExecTypeOptional field
     */
    public ExecTypeOptionalField execTypeOptional() {
        return execTypeOptional;
    }

    /**
     * fillFeeMantissa
     *
     * @return the FillFeeMantissa field
     */
    public FillFeeMantissaField fillFeeMantissa() {
        return fillFeeMantissa;
    }

    /**
     * accFillSzMantissa
     *
     * @return the AccFillSzMantissa field
     */
    public AccFillSzMantissaField accFillSzMantissa() {
        return accFillSzMantissa;
    }

    /**
     * state
     *
     * @return the State field
     */
    public StateField state() {
        return state;
    }

    /**
     * feeMantissa
     *
     * @return the FeeMantissa field
     */
    public FeeMantissaField feeMantissa() {
        return feeMantissa;
    }

    /**
     * feeExponent
     *
     * @return the FeeExponent field
     */
    public FeeExponentField feeExponent() {
        return feeExponent;
    }

    /**
     * cancelSource
     *
     * @return the CancelSource field
     */
    public CancelSourceField cancelSource() {
        return cancelSource;
    }

    /**
     * amendSource
     *
     * @return the AmendSource field
     */
    public AmendSourceField amendSource() {
        return amendSource;
    }

    /**
     * category
     *
     * @return the Category field
     */
    public CategoryField category() {
        return category;
    }

    /**
     * uTime
     *
     * @return the UTime field
     */
    public UTimeField uTime() {
        return uTime;
    }

    /**
     * cTime
     *
     * @return the CTime field
     */
    public CTimeField cTime() {
        return cTime;
    }

    /**
     * reqId
     *
     * @return the ReqId field
     */
    public ReqIdField reqId() {
        return reqId;
    }

    /**
     * amendResult
     *
     * @return the AmendResult field
     */
    public AmendResultField amendResult() {
        return amendResult;
    }

    /**
     * riskBypassResult
     *
     * @return the RiskBypassResult field
     */
    public RiskBypassResultField riskBypassResult() {
        return riskBypassResult;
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
        if (!ordId.parse(data, cursor)) {
            return false;
        }
        cursor += OrdIdField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!tag.parse(data, cursor)) {
            return false;
        }
        cursor += TagField.BYTE_LENGTH;
        if (!pxMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += PxMantissaField.BYTE_LENGTH;
        if (!pxExponent.parse(data, cursor)) {
            return false;
        }
        cursor += PxExponentField.BYTE_LENGTH;
        if (!szMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += SzMantissaField.BYTE_LENGTH;
        if (!szExponent.parse(data, cursor)) {
            return false;
        }
        cursor += SzExponentField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!tdMode.parse(data, cursor)) {
            return false;
        }
        cursor += TdModeField.BYTE_LENGTH;
        if (!fillPxMantissaOptional.parse(data, cursor)) {
            return false;
        }
        cursor += FillPxMantissaOptionalField.BYTE_LENGTH;
        if (!fillSzMantissaOptional.parse(data, cursor)) {
            return false;
        }
        cursor += FillSzMantissaOptionalField.BYTE_LENGTH;
        if (!fillTime.parse(data, cursor)) {
            return false;
        }
        cursor += FillTimeField.BYTE_LENGTH;
        if (!tradeIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdOptionalField.BYTE_LENGTH;
        if (!execTypeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeOptionalField.BYTE_LENGTH;
        if (!fillFeeMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += FillFeeMantissaField.BYTE_LENGTH;
        if (!accFillSzMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += AccFillSzMantissaField.BYTE_LENGTH;
        if (!state.parse(data, cursor)) {
            return false;
        }
        cursor += StateField.BYTE_LENGTH;
        if (!feeMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += FeeMantissaField.BYTE_LENGTH;
        if (!feeExponent.parse(data, cursor)) {
            return false;
        }
        cursor += FeeExponentField.BYTE_LENGTH;
        if (!cancelSource.parse(data, cursor)) {
            return false;
        }
        cursor += CancelSourceField.BYTE_LENGTH;
        if (!amendSource.parse(data, cursor)) {
            return false;
        }
        cursor += AmendSourceField.BYTE_LENGTH;
        if (!category.parse(data, cursor)) {
            return false;
        }
        cursor += CategoryField.BYTE_LENGTH;
        if (!uTime.parse(data, cursor)) {
            return false;
        }
        cursor += UTimeField.BYTE_LENGTH;
        if (!cTime.parse(data, cursor)) {
            return false;
        }
        cursor += CTimeField.BYTE_LENGTH;
        if (!reqId.parse(data, cursor)) {
            return false;
        }
        cursor += ReqIdField.BYTE_LENGTH;
        if (!amendResult.parse(data, cursor)) {
            return false;
        }
        cursor += AmendResultField.BYTE_LENGTH;
        return riskBypassResult.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instIdCode.encode(data, cursor);
        cursor = ordId.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = tag.encode(data, cursor);
        cursor = pxMantissa.encode(data, cursor);
        cursor = pxExponent.encode(data, cursor);
        cursor = szMantissa.encode(data, cursor);
        cursor = szExponent.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = tdMode.encode(data, cursor);
        cursor = fillPxMantissaOptional.encode(data, cursor);
        cursor = fillSzMantissaOptional.encode(data, cursor);
        cursor = fillTime.encode(data, cursor);
        cursor = tradeIdOptional.encode(data, cursor);
        cursor = execTypeOptional.encode(data, cursor);
        cursor = fillFeeMantissa.encode(data, cursor);
        cursor = accFillSzMantissa.encode(data, cursor);
        cursor = state.encode(data, cursor);
        cursor = feeMantissa.encode(data, cursor);
        cursor = feeExponent.encode(data, cursor);
        cursor = cancelSource.encode(data, cursor);
        cursor = amendSource.encode(data, cursor);
        cursor = category.encode(data, cursor);
        cursor = uTime.encode(data, cursor);
        cursor = cTime.encode(data, cursor);
        cursor = reqId.encode(data, cursor);
        cursor = amendResult.encode(data, cursor);
        cursor = riskBypassResult.encode(data, cursor);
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
            case "OrdId" -> Optional.of(ordId);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "Tag" -> Optional.of(tag);
            case "PxMantissa" -> Optional.of(pxMantissa);
            case "PxExponent" -> Optional.of(pxExponent);
            case "SzMantissa" -> Optional.of(szMantissa);
            case "SzExponent" -> Optional.of(szExponent);
            case "Side" -> Optional.of(side);
            case "TdMode" -> Optional.of(tdMode);
            case "FillPxMantissaOptional" -> Optional.of(fillPxMantissaOptional);
            case "FillSzMantissaOptional" -> Optional.of(fillSzMantissaOptional);
            case "FillTime" -> Optional.of(fillTime);
            case "TradeIdOptional" -> Optional.of(tradeIdOptional);
            case "ExecTypeOptional" -> Optional.of(execTypeOptional);
            case "FillFeeMantissa" -> Optional.of(fillFeeMantissa);
            case "AccFillSzMantissa" -> Optional.of(accFillSzMantissa);
            case "State" -> Optional.of(state);
            case "FeeMantissa" -> Optional.of(feeMantissa);
            case "FeeExponent" -> Optional.of(feeExponent);
            case "CancelSource" -> Optional.of(cancelSource);
            case "AmendSource" -> Optional.of(amendSource);
            case "Category" -> Optional.of(category);
            case "UTime" -> Optional.of(uTime);
            case "CTime" -> Optional.of(cTime);
            case "ReqId" -> Optional.of(reqId);
            case "AmendResult" -> Optional.of(amendResult);
            case "RiskBypassResult" -> Optional.of(riskBypassResult);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrdersChannelEventMessage message)) {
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
        if (!(other instanceof OrdersChannelEventMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
