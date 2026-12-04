package omi.okx.okxdigital.trade.sbe.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.CodeOptionalField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.IdField;
import omi.okx.okxdigital.trade.sbe.v1_0.structs.AmendOrdersResponseMessageDataGroups;
import omi.okx.okxdigital.trade.sbe.v1_0.types.Field;
import omi.okx.okxdigital.trade.sbe.v1_0.types.Message;
import omi.okx.okxdigital.trade.sbe.v1_0.types.PrintOptions;

/**
 * Represents the AmendOrdersResponseMessage message from the Trade protocol.
 *
 * <p>AmendOrdersResponseMessage</p>
 */
public final class AmendOrdersResponseMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Amend Orders Response Message";

    /**
     * id
     */
    private final IdField id = new IdField();

    /**
     * code
     */
    private final CodeOptionalField codeOptional = new CodeOptionalField();

    /**
     * data Block
     */
    private final AmendOrdersResponseMessageDataGroups amendOrdersResponseMessageDataGroups = new AmendOrdersResponseMessageDataGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(id, codeOptional);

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
     * data Block
     *
     * @return the AmendOrdersResponseMessageDataGroups record
     */
    public AmendOrdersResponseMessageDataGroups amendOrdersResponseMessageDataGroups() {
        return amendOrdersResponseMessageDataGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + amendOrdersResponseMessageDataGroups.byteLength() - AmendOrdersResponseMessageDataGroups.MINIMUM_BYTE_LENGTH;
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
        if (!id.parse(data, cursor)) {
            return false;
        }
        cursor += IdField.BYTE_LENGTH;
        if (!codeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += CodeOptionalField.BYTE_LENGTH;
        if (!amendOrdersResponseMessageDataGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += amendOrdersResponseMessageDataGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = id.encode(data, cursor);
        cursor = codeOptional.encode(data, cursor);
        cursor = amendOrdersResponseMessageDataGroups.encode(data, cursor);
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
        amendOrdersResponseMessageDataGroups.clear();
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
        return amendOrdersResponseMessageDataGroups.isRecognized();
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
        if (!amendOrdersResponseMessageDataGroups.isValid()) {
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
        if (!id.isDecoded()) {
            return Optional.of(id);
        }
        if (!codeOptional.isDecoded()) {
            return Optional.of(codeOptional);
        }
        if (!amendOrdersResponseMessageDataGroups.isDecoded()) {
            return amendOrdersResponseMessageDataGroups.failedAt();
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
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AmendOrdersResponseMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(amendOrdersResponseMessageDataGroups.diffFields(message.amendOrdersResponseMessageDataGroups));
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
            amendOrdersResponseMessageDataGroups.toFormattedString(builder, options);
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
        amendOrdersResponseMessageDataGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof AmendOrdersResponseMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && amendOrdersResponseMessageDataGroups.equals(message.amendOrdersResponseMessageDataGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, amendOrdersResponseMessageDataGroups);
    }
}
