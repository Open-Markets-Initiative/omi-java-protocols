package omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.MpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.MpidStatusField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.TransactTimeTimestampField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.UsernameField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.PrintOptions;

/**
 * Represents the MpidConfigurationMessage message from the BinaryGateway protocol.
 *
 * <p>Publishes the current configuration and status of each MPID configured on a gateway session</p>
 */
public final class MpidConfigurationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 79;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mpid Configuration Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 29, 50 };

    /**
     * Exchange application time
     */
    private final TransactTimeTimestampField transactTimeTimestamp = new TransactTimeTimestampField();

    /**
     * Status of the MPID
     */
    private final MpidStatusField mpidStatus = new MpidStatusField();

    /**
     * Firm identifier; must match original order on cancel/replace
     */
    private final MpidField mpid = new MpidField();

    /**
     * Gateway session identifier (SenderCompID)
     */
    private final UsernameField username = new UsernameField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTimeTimestamp, mpidStatus, mpid, username);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Exchange application time
     *
     * @return the TransactTimeTimestamp field
     */
    public TransactTimeTimestampField transactTimeTimestamp() {
        return transactTimeTimestamp;
    }

    /**
     * Status of the MPID
     *
     * @return the MpidStatus field
     */
    public MpidStatusField mpidStatus() {
        return mpidStatus;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Gateway session identifier (SenderCompID)
     *
     * @return the Username field
     */
    public UsernameField username() {
        return username;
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
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(transactTimeTimestamp.value());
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
        if (!transactTimeTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeTimestampField.BYTE_LENGTH;
        if (!mpidStatus.parse(data, cursor)) {
            return false;
        }
        cursor += MpidStatusField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!username.parse(data, cursor)) {
            return false;
        }
        cursor += UsernameField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = transactTimeTimestamp.encode(data, cursor);
        cursor = mpidStatus.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = username.encode(data, cursor);
        if (buffer != null && buffer.length >= 79) {
            System.arraycopy(buffer, 29, data, cursor, 50); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 50, (byte) 0); // padding
        }
        cursor += 50;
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
            case "TransactTimeTimestamp" -> Optional.of(transactTimeTimestamp);
            case "MpidStatus" -> Optional.of(mpidStatus);
            case "Mpid" -> Optional.of(mpid);
            case "Username" -> Optional.of(username);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MpidConfigurationMessage message)) {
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
        if (!(other instanceof MpidConfigurationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
