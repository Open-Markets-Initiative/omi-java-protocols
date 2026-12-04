package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.AppendNoField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.EncryptMethodField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.EndOutBoundNumField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.StatusCodeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.SystemTypeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Field;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Message;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.PrintOptions;

/**
 * Represents the LogonNoticeMessage message from the ClearingMember protocol.
 *
 * <p>Logon notice message, carrying the sequence No of the last message Taifex sent the futures commission merchant in the session.</p>
 */
public final class LogonNoticeMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u001E';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Logon Notice Message";

    /**
     * Status code, referring to the Error Message Tables.
     */
    private final StatusCodeField statusCode = new StatusCodeField();

    /**
     * Appended check value, a three-digit random number the futures commission merchant is asked to include in its logon message for the calculation of KEY-VALUE.
     */
    private final AppendNoField appendNo = new AppendNoField();

    /**
     * The last end message No, the number of the last valid response message Taifex sent the futures commission merchant.
     */
    private final EndOutBoundNumField endOutBoundNum = new EndOutBoundNumField();

    /**
     * System type, naming the market and the trading session.
     */
    private final SystemTypeField systemType = new SystemTypeField();

    /**
     * Encryption method, 0 if unencrypted.
     */
    private final EncryptMethodField encryptMethod = new EncryptMethodField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(statusCode, appendNo, endOutBoundNum, systemType, encryptMethod);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Status code, referring to the Error Message Tables.
     *
     * @return the StatusCode field
     */
    public StatusCodeField statusCode() {
        return statusCode;
    }

    /**
     * Appended check value, a three-digit random number the futures commission merchant is asked to include in its logon message for the calculation of KEY-VALUE.
     *
     * @return the AppendNo field
     */
    public AppendNoField appendNo() {
        return appendNo;
    }

    /**
     * The last end message No, the number of the last valid response message Taifex sent the futures commission merchant.
     *
     * @return the EndOutBoundNum field
     */
    public EndOutBoundNumField endOutBoundNum() {
        return endOutBoundNum;
    }

    /**
     * System type, naming the market and the trading session.
     *
     * @return the SystemType field
     */
    public SystemTypeField systemType() {
        return systemType;
    }

    /**
     * Encryption method, 0 if unencrypted.
     *
     * @return the EncryptMethod field
     */
    public EncryptMethodField encryptMethod() {
        return encryptMethod;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!statusCode.parse(data, cursor)) {
            return false;
        }
        cursor += StatusCodeField.BYTE_LENGTH;
        if (!appendNo.parse(data, cursor)) {
            return false;
        }
        cursor += AppendNoField.BYTE_LENGTH;
        if (!endOutBoundNum.parse(data, cursor)) {
            return false;
        }
        cursor += EndOutBoundNumField.BYTE_LENGTH;
        if (!systemType.parse(data, cursor)) {
            return false;
        }
        cursor += SystemTypeField.BYTE_LENGTH;
        return encryptMethod.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = statusCode.encode(data, cursor);
        cursor = appendNo.encode(data, cursor);
        cursor = endOutBoundNum.encode(data, cursor);
        cursor = systemType.encode(data, cursor);
        cursor = encryptMethod.encode(data, cursor);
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
            case "StatusCode" -> Optional.of(statusCode);
            case "AppendNo" -> Optional.of(appendNo);
            case "EndOutBoundNum" -> Optional.of(endOutBoundNum);
            case "SystemType" -> Optional.of(systemType);
            case "EncryptMethod" -> Optional.of(encryptMethod);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LogonNoticeMessage message)) {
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
        if (!(other instanceof LogonNoticeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
