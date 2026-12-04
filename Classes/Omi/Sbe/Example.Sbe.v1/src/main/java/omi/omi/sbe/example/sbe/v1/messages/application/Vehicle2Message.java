package omi.omi.sbe.example.sbe.v1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.omi.sbe.example.sbe.v1.fields.SerialNumberField2;
import omi.omi.sbe.example.sbe.v1.structs.Manufacturer4;
import omi.omi.sbe.example.sbe.v1.structs.Manufacturer5;
import omi.omi.sbe.example.sbe.v1.structs.Vehicle2MessageG22Groups;
import omi.omi.sbe.example.sbe.v1.structs.Vehicle2MessageG3Groups;
import omi.omi.sbe.example.sbe.v1.types.Field;
import omi.omi.sbe.example.sbe.v1.types.Message;
import omi.omi.sbe.example.sbe.v1.types.PrintOptions;

/**
 * Represents the Vehicle2Message message from the Example protocol.
 *
 * <p>Vehicle2Message</p>
 */
public final class Vehicle2Message implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 17;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Vehicle 2 Message";

    /**
     * serialNumber2
     */
    private final SerialNumberField2 serialNumber = new SerialNumberField2();

    /**
     * G2_2 Block
     */
    private final Vehicle2MessageG22Groups vehicle2MessageG22Groups = new Vehicle2MessageG22Groups();

    /**
     * G3 Block
     */
    private final Vehicle2MessageG3Groups vehicle2MessageG3Groups = new Vehicle2MessageG3Groups();

    /**
     * manufacturer4 data struct
     */
    private final Manufacturer4 manufacturer4 = new Manufacturer4();

    /**
     * manufacturer5 data struct
     */
    private final Manufacturer5 manufacturer5 = new Manufacturer5();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(serialNumber), manufacturer4.fields(), manufacturer5.fields()).flatMap(List::stream).toList();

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
     * G2_2 Block
     *
     * @return the Vehicle2MessageG22Groups record
     */
    public Vehicle2MessageG22Groups vehicle2MessageG22Groups() {
        return vehicle2MessageG22Groups;
    }

    /**
     * G3 Block
     *
     * @return the Vehicle2MessageG3Groups record
     */
    public Vehicle2MessageG3Groups vehicle2MessageG3Groups() {
        return vehicle2MessageG3Groups;
    }

    /**
     * manufacturer4 data struct
     *
     * @return the Manufacturer4 record
     */
    public Manufacturer4 manufacturer4() {
        return manufacturer4;
    }

    /**
     * manufacturer5 data struct
     *
     * @return the Manufacturer5 record
     */
    public Manufacturer5 manufacturer5() {
        return manufacturer5;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + vehicle2MessageG22Groups.byteLength() - Vehicle2MessageG22Groups.MINIMUM_BYTE_LENGTH + vehicle2MessageG3Groups.byteLength() - Vehicle2MessageG3Groups.MINIMUM_BYTE_LENGTH + manufacturer4.byteLength() - Manufacturer4.MINIMUM_BYTE_LENGTH + manufacturer5.byteLength() - Manufacturer5.MINIMUM_BYTE_LENGTH;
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
        if (!vehicle2MessageG22Groups.parseFrom(data, cursor, end - 12)) {
            return false;
        }
        cursor += vehicle2MessageG22Groups.byteLength();
        if (end - cursor < 12) {
            return false;
        }
        if (!vehicle2MessageG3Groups.parseFrom(data, cursor, end - 8)) {
            return false;
        }
        cursor += vehicle2MessageG3Groups.byteLength();
        if (end - cursor < 8) {
            return false;
        }
        if (!manufacturer4.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += manufacturer4.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!manufacturer5.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += manufacturer5.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = serialNumber.encode(data, cursor);
        cursor = vehicle2MessageG22Groups.encode(data, cursor);
        cursor = vehicle2MessageG3Groups.encode(data, cursor);
        cursor = manufacturer4.encode(data, cursor);
        cursor = manufacturer5.encode(data, cursor);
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
        vehicle2MessageG22Groups.clear();
        vehicle2MessageG3Groups.clear();
        manufacturer4.clear();
        manufacturer5.clear();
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
            if (field != manufacturer4.manufacturer4Length() && field != manufacturer5.manufacturer5Length() && !field.isRecognized()) {
                return false;
            }
        }
        if (!vehicle2MessageG22Groups.isRecognized()) {
            return false;
        }
        return vehicle2MessageG3Groups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != manufacturer4.manufacturer4Length() && field != manufacturer5.manufacturer5Length() && !field.isValid()) {
                return false;
            }
        }
        if (!vehicle2MessageG22Groups.isValid()) {
            return false;
        }
        if (!vehicle2MessageG3Groups.isValid()) {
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
        if (!vehicle2MessageG22Groups.isDecoded()) {
            return vehicle2MessageG22Groups.failedAt();
        }
        if (!vehicle2MessageG3Groups.isDecoded()) {
            return vehicle2MessageG3Groups.failedAt();
        }
        if (!manufacturer4.isDecoded()) {
            return manufacturer4.failedAt();
        }
        if (!manufacturer5.isDecoded()) {
            return manufacturer5.failedAt();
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
        if (!(other instanceof Vehicle2Message message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(vehicle2MessageG22Groups.diffFields(message.vehicle2MessageG22Groups));
        changed.addAll(vehicle2MessageG3Groups.diffFields(message.vehicle2MessageG3Groups));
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
            vehicle2MessageG22Groups.toFormattedString(builder, options);
            builder.append(", ");
            vehicle2MessageG3Groups.toFormattedString(builder, options);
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
        vehicle2MessageG22Groups.toFormattedString(builder, nested);
        vehicle2MessageG3Groups.toFormattedString(builder, nested);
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
        if (!(other instanceof Vehicle2Message message)) {
            return false;
        }
        return fields.equals(message.fields) && vehicle2MessageG22Groups.equals(message.vehicle2MessageG22Groups) && vehicle2MessageG3Groups.equals(message.vehicle2MessageG3Groups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, vehicle2MessageG22Groups, vehicle2MessageG3Groups);
    }
}
