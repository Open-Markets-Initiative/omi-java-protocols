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
import omi.okx.okxdigital.trade.sbe.v1_0.fields.NewPxExponentField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.NewPxMantissaField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.NewSzExponentField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.NewSzMantissaField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.OrdIdField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.ReqIdField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.RpiTakerAccessField;
import omi.okx.okxdigital.trade.sbe.v1_0.types.Field;
import omi.okx.okxdigital.trade.sbe.v1_0.types.Message;
import omi.okx.okxdigital.trade.sbe.v1_0.types.PrintOptions;

/**
 * Represents the AmendOrderMessage message from the Trade protocol.
 *
 * <p>AmendOrderMessage</p>
 */
public final class AmendOrderMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Amend Order Message";

    /**
     * id
     */
    private final IdField id = new IdField();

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
     * newSzExponent
     */
    private final NewSzExponentField newSzExponent = new NewSzExponentField();

    /**
     * newSzMantissa
     */
    private final NewSzMantissaField newSzMantissa = new NewSzMantissaField();

    /**
     * newPxExponent
     */
    private final NewPxExponentField newPxExponent = new NewPxExponentField();

    /**
     * newPxMantissa
     */
    private final NewPxMantissaField newPxMantissa = new NewPxMantissaField();

    /**
     * reqId
     */
    private final ReqIdField reqId = new ReqIdField();

    /**
     * expTime
     */
    private final ExpTimeField expTime = new ExpTimeField();

    /**
     * rpiTakerAccess
     */
    private final RpiTakerAccessField rpiTakerAccess = new RpiTakerAccessField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(id, instIdCode, ordId, clOrdId, newSzExponent, newSzMantissa, newPxExponent, newPxMantissa, reqId, expTime, rpiTakerAccess);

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
     * newSzExponent
     *
     * @return the NewSzExponent field
     */
    public NewSzExponentField newSzExponent() {
        return newSzExponent;
    }

    /**
     * newSzMantissa
     *
     * @return the NewSzMantissa field
     */
    public NewSzMantissaField newSzMantissa() {
        return newSzMantissa;
    }

    /**
     * newPxExponent
     *
     * @return the NewPxExponent field
     */
    public NewPxExponentField newPxExponent() {
        return newPxExponent;
    }

    /**
     * newPxMantissa
     *
     * @return the NewPxMantissa field
     */
    public NewPxMantissaField newPxMantissa() {
        return newPxMantissa;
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
     * expTime
     *
     * @return the ExpTime field
     */
    public ExpTimeField expTime() {
        return expTime;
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
        if (!ordId.parse(data, cursor)) {
            return false;
        }
        cursor += OrdIdField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!newSzExponent.parse(data, cursor)) {
            return false;
        }
        cursor += NewSzExponentField.BYTE_LENGTH;
        if (!newSzMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += NewSzMantissaField.BYTE_LENGTH;
        if (!newPxExponent.parse(data, cursor)) {
            return false;
        }
        cursor += NewPxExponentField.BYTE_LENGTH;
        if (!newPxMantissa.parse(data, cursor)) {
            return false;
        }
        cursor += NewPxMantissaField.BYTE_LENGTH;
        if (!reqId.parse(data, cursor)) {
            return false;
        }
        cursor += ReqIdField.BYTE_LENGTH;
        if (!expTime.parse(data, cursor)) {
            return false;
        }
        cursor += ExpTimeField.BYTE_LENGTH;
        return rpiTakerAccess.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = id.encode(data, cursor);
        cursor = instIdCode.encode(data, cursor);
        cursor = ordId.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = newSzExponent.encode(data, cursor);
        cursor = newSzMantissa.encode(data, cursor);
        cursor = newPxExponent.encode(data, cursor);
        cursor = newPxMantissa.encode(data, cursor);
        cursor = reqId.encode(data, cursor);
        cursor = expTime.encode(data, cursor);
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
            case "OrdId" -> Optional.of(ordId);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "NewSzExponent" -> Optional.of(newSzExponent);
            case "NewSzMantissa" -> Optional.of(newSzMantissa);
            case "NewPxExponent" -> Optional.of(newPxExponent);
            case "NewPxMantissa" -> Optional.of(newPxMantissa);
            case "ReqId" -> Optional.of(reqId);
            case "ExpTime" -> Optional.of(expTime);
            case "RpiTakerAccess" -> Optional.of(rpiTakerAccess);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AmendOrderMessage message)) {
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
        if (!(other instanceof AmendOrderMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
