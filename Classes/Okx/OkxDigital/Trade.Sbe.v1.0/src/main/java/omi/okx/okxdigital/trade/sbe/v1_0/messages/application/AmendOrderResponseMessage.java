package omi.okx.okxdigital.trade.sbe.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.ClOrdIdField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.CodeOptionalField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.IdField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.InTimeField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.OrdIdField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.OutTimeField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.ReqIdField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.SubCodeField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.TsOptionalField;
import omi.okx.okxdigital.trade.sbe.v1_0.types.Field;
import omi.okx.okxdigital.trade.sbe.v1_0.types.Message;
import omi.okx.okxdigital.trade.sbe.v1_0.types.PrintOptions;

/**
 * Represents the AmendOrderResponseMessage message from the Trade protocol.
 *
 * <p>AmendOrderResponseMessage</p>
 */
public final class AmendOrderResponseMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Amend Order Response Message";

    /**
     * id
     */
    private final IdField id = new IdField();

    /**
     * code
     */
    private final CodeOptionalField codeOptional = new CodeOptionalField();

    /**
     * subCode
     */
    private final SubCodeField subCode = new SubCodeField();

    /**
     * ordId
     */
    private final OrdIdField ordId = new OrdIdField();

    /**
     * reqId
     */
    private final ReqIdField reqId = new ReqIdField();

    /**
     * ts
     */
    private final TsOptionalField tsOptional = new TsOptionalField();

    /**
     * clOrdId
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * inTime
     */
    private final InTimeField inTime = new InTimeField();

    /**
     * outTime
     */
    private final OutTimeField outTime = new OutTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(id, codeOptional, subCode, ordId, reqId, tsOptional, clOrdId, inTime, outTime);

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
     * code
     *
     * @return the CodeOptional field
     */
    public CodeOptionalField codeOptional() {
        return codeOptional;
    }

    /**
     * subCode
     *
     * @return the SubCode field
     */
    public SubCodeField subCode() {
        return subCode;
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
     * reqId
     *
     * @return the ReqId field
     */
    public ReqIdField reqId() {
        return reqId;
    }

    /**
     * ts
     *
     * @return the TsOptional field
     */
    public TsOptionalField tsOptional() {
        return tsOptional;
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
     * inTime
     *
     * @return the InTime field
     */
    public InTimeField inTime() {
        return inTime;
    }

    /**
     * outTime
     *
     * @return the OutTime field
     */
    public OutTimeField outTime() {
        return outTime;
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
        if (!codeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += CodeOptionalField.BYTE_LENGTH;
        if (!subCode.parse(data, cursor)) {
            return false;
        }
        cursor += SubCodeField.BYTE_LENGTH;
        if (!ordId.parse(data, cursor)) {
            return false;
        }
        cursor += OrdIdField.BYTE_LENGTH;
        if (!reqId.parse(data, cursor)) {
            return false;
        }
        cursor += ReqIdField.BYTE_LENGTH;
        if (!tsOptional.parse(data, cursor)) {
            return false;
        }
        cursor += TsOptionalField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!inTime.parse(data, cursor)) {
            return false;
        }
        cursor += InTimeField.BYTE_LENGTH;
        return outTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = id.encode(data, cursor);
        cursor = codeOptional.encode(data, cursor);
        cursor = subCode.encode(data, cursor);
        cursor = ordId.encode(data, cursor);
        cursor = reqId.encode(data, cursor);
        cursor = tsOptional.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = inTime.encode(data, cursor);
        cursor = outTime.encode(data, cursor);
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
            case "CodeOptional" -> Optional.of(codeOptional);
            case "SubCode" -> Optional.of(subCode);
            case "OrdId" -> Optional.of(ordId);
            case "ReqId" -> Optional.of(reqId);
            case "TsOptional" -> Optional.of(tsOptional);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "InTime" -> Optional.of(inTime);
            case "OutTime" -> Optional.of(outTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AmendOrderResponseMessage message)) {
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
        if (!(other instanceof AmendOrderResponseMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
