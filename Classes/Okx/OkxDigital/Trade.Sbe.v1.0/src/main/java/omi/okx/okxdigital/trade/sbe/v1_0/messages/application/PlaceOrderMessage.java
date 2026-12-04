package omi.okx.okxdigital.trade.sbe.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.ClOrdIdField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.ExpTimeField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.IdField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.InstIdCodeField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.OrdTypeField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.PxExponentField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.PxMantissaField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.RpiTakerAccessField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.SideField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.SzExponentField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.SzMantissaField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.TagField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.TdModeField;
import omi.okx.okxdigital.trade.sbe.v1_0.types.Field;
import omi.okx.okxdigital.trade.sbe.v1_0.types.Message;
import omi.okx.okxdigital.trade.sbe.v1_0.types.PrintOptions;

/**
 * Represents the PlaceOrderMessage message from the Trade protocol.
 *
 * <p>PlaceOrderMessage</p>
 */
public final class PlaceOrderMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Place Order Message";

    /**
     * id
     */
    private final IdField id = new IdField();

    /**
     * instIdCode
     */
    private final InstIdCodeField instIdCode = new InstIdCodeField();

    /**
     * side
     */
    private final SideField side = new SideField();

    /**
     * ordType
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * tdMode
     */
    private final TdModeField tdMode = new TdModeField();

    /**
     * szExponent
     */
    private final SzExponentField szExponent = new SzExponentField();

    /**
     * szMantissa
     */
    private final SzMantissaField szMantissa = new SzMantissaField();

    /**
     * pxExponent
     */
    private final PxExponentField pxExponent = new PxExponentField();

    /**
     * pxMantissa
     */
    private final PxMantissaField pxMantissa = new PxMantissaField();

    /**
     * clOrdId
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * expTime
     */
    private final ExpTimeField expTime = new ExpTimeField();

    /**
     * tag
     */
    private final TagField tag = new TagField();

    /**
     * rpiTakerAccess
     */
    private final RpiTakerAccessField rpiTakerAccess = new RpiTakerAccessField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(id, instIdCode, side, ordType, tdMode, szExponent, szMantissa, pxExponent, pxMantissa, clOrdId, expTime, tag, rpiTakerAccess);

    private byte[] buffer;

    private boolean decoded;

    /**
     * id
     *
     * @return the Id field
     */
    public IdField id() {
        return id;
    }

    /**
     * instIdCode
     *
     * @return the InstIdCode field
     */
    public InstIdCodeField instIdCode() {
        return instIdCode;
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
     * ordType
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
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
     * szExponent
     *
     * @return the SzExponent field
     */
    public SzExponentField szExponent() {
        return szExponent;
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
     * pxExponent
     *
     * @return the PxExponent field
     */
    public PxExponentField pxExponent() {
        return pxExponent;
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
     * clOrdId
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * expTime
     *
     * @return the ExpTime field
     */
    public ExpTimeField expTime() {
        return expTime;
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
     * rpiTakerAccess
     *
     * @return the RpiTakerAccess field
     */
    public RpiTakerAccessField rpiTakerAccess() {
        return rpiTakerAccess;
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
        if (!id.parse(data, cursor)) {
            return false;
        }
        cursor += IdField.BYTE_LENGTH;
        if (!instIdCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstIdCodeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!ordType.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeField.BYTE_LENGTH;
        if (!tdMode.parse(data, cursor)) {
            return false;
        }
        cursor += TdModeField.BYTE_LENGTH;
        if (!szExponent.parse(data, cursor)) {
            return false;
        }
        cursor += SzExponentField.BYTE_LENGTH;
        if (!szMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += SzMantissaField.BYTE_LENGTH;
        if (!pxExponent.parse(data, cursor)) {
            return false;
        }
        cursor += PxExponentField.BYTE_LENGTH;
        if (!pxMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += PxMantissaField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!expTime.parse(data, cursor)) {
            return false;
        }
        cursor += ExpTimeField.BYTE_LENGTH;
        if (!tag.parse(data, cursor)) {
            return false;
        }
        cursor += TagField.BYTE_LENGTH;
        return rpiTakerAccess.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = id.encode(data, cursor);
        cursor = instIdCode.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = tdMode.encode(data, cursor);
        cursor = szExponent.encode(data, cursor);
        cursor = szMantissa.encode(data, cursor);
        cursor = pxExponent.encode(data, cursor);
        cursor = pxMantissa.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = expTime.encode(data, cursor);
        cursor = tag.encode(data, cursor);
        cursor = rpiTakerAccess.encode(data, cursor);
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
            case "Id" -> Optional.of(id);
            case "InstIdCode" -> Optional.of(instIdCode);
            case "Side" -> Optional.of(side);
            case "OrdType" -> Optional.of(ordType);
            case "TdMode" -> Optional.of(tdMode);
            case "SzExponent" -> Optional.of(szExponent);
            case "SzMantissa" -> Optional.of(szMantissa);
            case "PxExponent" -> Optional.of(pxExponent);
            case "PxMantissa" -> Optional.of(pxMantissa);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "ExpTime" -> Optional.of(expTime);
            case "Tag" -> Optional.of(tag);
            case "RpiTakerAccess" -> Optional.of(rpiTakerAccess);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof PlaceOrderMessage message)) {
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
        if (!(other instanceof PlaceOrderMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
