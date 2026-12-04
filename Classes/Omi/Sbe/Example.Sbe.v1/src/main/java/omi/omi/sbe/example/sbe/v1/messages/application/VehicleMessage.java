package omi.omi.sbe.example.sbe.v1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.omi.sbe.example.sbe.v1.fields.SerialNumberField2;
import omi.omi.sbe.example.sbe.v1.structs.VehicleMessageG1Groups;
import omi.omi.sbe.example.sbe.v1.structs.VehicleMessageG2Groups;
import omi.omi.sbe.example.sbe.v1.types.Field;
import omi.omi.sbe.example.sbe.v1.types.Message;
import omi.omi.sbe.example.sbe.v1.types.PrintOptions;

/**
 * Represents the VehicleMessage message from the Example protocol.
 *
 * <p>VehicleMessage</p>
 */
public final class VehicleMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 9;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Vehicle Message";

    /**
     * serialNumber2
     */
    private final SerialNumberField2 serialNumber = new SerialNumberField2();

    /**
     * G1 Block
     */
    private final VehicleMessageG1Groups vehicleMessageG1Groups = new VehicleMessageG1Groups();

    /**
     * G2 Block
     */
    private final VehicleMessageG2Groups vehicleMessageG2Groups = new VehicleMessageG2Groups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(serialNumber);

    private byte[] buffer;

    private boolean decoded;

    /**
     * serialNumber2
     *
     * @return the SerialNumber field
     */
    public SerialNumberField2 serialNumber() {
        return serialNumber;
    }

    /**
     * G1 Block
     *
     * @return the VehicleMessageG1Groups record
     */
    public VehicleMessageG1Groups vehicleMessageG1Groups() {
        return vehicleMessageG1Groups;
    }

    /**
     * G2 Block
     *
     * @return the VehicleMessageG2Groups record
     */
    public VehicleMessageG2Groups vehicleMessageG2Groups() {
        return vehicleMessageG2Groups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + vehicleMessageG1Groups.byteLength() - VehicleMessageG1Groups.MINIMUM_BYTE_LENGTH + vehicleMessageG2Groups.byteLength() - VehicleMessageG2Groups.MINIMUM_BYTE_LENGTH;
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
        if (!serialNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SerialNumberField2.BYTE_LENGTH;
        if (!vehicleMessageG1Groups.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += vehicleMessageG1Groups.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!vehicleMessageG2Groups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += vehicleMessageG2Groups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = serialNumber.encode(data, cursor);
        cursor = vehicleMessageG1Groups.encode(data, cursor);
        cursor = vehicleMessageG2Groups.encode(data, cursor);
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
        vehicleMessageG1Groups.clear();
        vehicleMessageG2Groups.clear();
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
        if (!vehicleMessageG1Groups.isRecognized()) {
            return false;
        }
        return vehicleMessageG2Groups.isRecognized();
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
        if (!vehicleMessageG1Groups.isValid()) {
            return false;
        }
        if (!vehicleMessageG2Groups.isValid()) {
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
        if (!serialNumber.isDecoded()) {
            return Optional.of(serialNumber);
        }
        if (!vehicleMessageG1Groups.isDecoded()) {
            return vehicleMessageG1Groups.failedAt();
        }
        if (!vehicleMessageG2Groups.isDecoded()) {
            return vehicleMessageG2Groups.failedAt();
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return "SerialNumber".equals(name) ? Optional.of(serialNumber) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof VehicleMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(vehicleMessageG1Groups.diffFields(message.vehicleMessageG1Groups));
        changed.addAll(vehicleMessageG2Groups.diffFields(message.vehicleMessageG2Groups));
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
            vehicleMessageG1Groups.toFormattedString(builder, options);
            builder.append(", ");
            vehicleMessageG2Groups.toFormattedString(builder, options);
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
        vehicleMessageG1Groups.toFormattedString(builder, nested);
        vehicleMessageG2Groups.toFormattedString(builder, nested);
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
        if (!(other instanceof VehicleMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && vehicleMessageG1Groups.equals(message.vehicleMessageG1Groups) && vehicleMessageG2Groups.equals(message.vehicleMessageG2Groups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, vehicleMessageG1Groups, vehicleMessageG2Groups);
    }
}
