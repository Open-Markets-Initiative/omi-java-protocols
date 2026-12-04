package omi.sse.ssesecurities.mdgw.is120.v0_63.messages.session;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.ApplveridField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.HeartbtintField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.SendercompidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TargetcompidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Field;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Message;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.PrintOptions;

/**
 * Represents the LogonMessage message from the Mdgw protocol.
 *
 * <p>The client must send this message first when starting a market data session.</p>
 */
public final class LogonMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Logon Message";

    /**
     * Sender code
     */
    private final SendercompidField sendercompid = new SendercompidField();

    /**
     * Receiver code
     */
    private final TargetcompidField targetcompid = new TargetcompidField();

    /**
     * Heartbeat interval, in seconds
     */
    private final HeartbtintField heartbtint = new HeartbtintField();

    /**
     * Protocol version, in the format mm.nn, where mm is the major version number and nn is the minor version number, for example 0.30, 12.22
     */
    private final ApplveridField applverid = new ApplveridField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sendercompid, targetcompid, heartbtint, applverid);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Sender code
     *
     * @return the Sendercompid field
     */
    public SendercompidField sendercompid() {
        return sendercompid;
    }

    /**
     * Receiver code
     *
     * @return the Targetcompid field
     */
    public TargetcompidField targetcompid() {
        return targetcompid;
    }

    /**
     * Heartbeat interval, in seconds
     *
     * @return the Heartbtint field
     */
    public HeartbtintField heartbtint() {
        return heartbtint;
    }

    /**
     * Protocol version, in the format mm.nn, where mm is the major version number and nn is the minor version number, for example 0.30, 12.22
     *
     * @return the Applverid field
     */
    public ApplveridField applverid() {
        return applverid;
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
        if (!sendercompid.parse(data, cursor)) {
            return false;
        }
        cursor += SendercompidField.BYTE_LENGTH;
        if (!targetcompid.parse(data, cursor)) {
            return false;
        }
        cursor += TargetcompidField.BYTE_LENGTH;
        if (!heartbtint.parse(data, cursor)) {
            return false;
        }
        cursor += HeartbtintField.BYTE_LENGTH;
        return applverid.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sendercompid.encode(data, cursor);
        cursor = targetcompid.encode(data, cursor);
        cursor = heartbtint.encode(data, cursor);
        cursor = applverid.encode(data, cursor);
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
            case "Sendercompid" -> Optional.of(sendercompid);
            case "Targetcompid" -> Optional.of(targetcompid);
            case "Heartbtint" -> Optional.of(heartbtint);
            case "Applverid" -> Optional.of(applverid);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LogonMessage message)) {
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
        if (!(other instanceof LogonMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
