package omi.lseg.ndfmatching.marketdata.sbe.v1_6.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.EncryptedPayloadLengthField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.Field;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.GroupEntry;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.PrintOptions;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.SizedField;

/**
 * The EncryptedPayload record a message holds.
 *
 * <p>EncryptedPayload data struct</p>
 */
public final class EncryptedPayload implements GroupEntry {

    /**
     * This entry's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 2;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "EncryptedPayload";

    /**
     * Encrypted Payload Length
     */
    private final EncryptedPayloadLengthField encryptedPayloadLength = new EncryptedPayloadLengthField();

    /**
     * Encrypted Payload Data
     */
    private final SizedField encryptedPayloadData = new SizedField("EncryptedPayloadData", false);

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(encryptedPayloadLength, encryptedPayloadData);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Encrypted Payload Length
     *
     * @return the EncryptedPayloadLength field
     */
    public EncryptedPayloadLengthField encryptedPayloadLength() {
        return encryptedPayloadLength;
    }

    /**
     * Encrypted Payload Data
     *
     * @return the EncryptedPayloadData field
     */
    public SizedField encryptedPayloadData() {
        return encryptedPayloadData;
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + encryptedPayloadData.byteLength();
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
        if (!encryptedPayloadLength.parse(data, cursor)) {
            return false;
        }
        cursor += EncryptedPayloadLengthField.BYTE_LENGTH;
        if (!encryptedPayloadData.parse(data, cursor, encryptedPayloadLength.value(), end)) {
            return false;
        }
        cursor += encryptedPayloadData.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (encryptedPayloadData.byteLength() > 65535) {
            throw new IllegalStateException("encryptedPayloadData holds " + encryptedPayloadData.byteLength() + " bytes, more than its length field can state");
        }
        encryptedPayloadLength.value((encryptedPayloadData.byteLength()));
        int cursor = offset;
        cursor = encryptedPayloadLength.encode(data, cursor);
        cursor = encryptedPayloadData.encode(data, cursor);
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
            if (field != encryptedPayloadLength && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != encryptedPayloadLength && !field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "EncryptedPayloadLength" -> Optional.of(encryptedPayloadLength);
            case "EncryptedPayloadData" -> Optional.of(encryptedPayloadData);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof EncryptedPayload message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof EncryptedPayload message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
