package omi.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.DropCopyFlagField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.EncryptMethodField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.ExecutionReportTypeField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.HeartBtIntField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.MessageHandlingField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.RecvWindowField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.ResetSeqNumFlagField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.ResponseModeField;
import omi.binance.binancespot.fixapi.sbe.v1_1.structs.RawData;
import omi.binance.binancespot.fixapi.sbe.v1_1.structs.SenderCompId;
import omi.binance.binancespot.fixapi.sbe.v1_1.structs.TargetCompId;
import omi.binance.binancespot.fixapi.sbe.v1_1.structs.Username;
import omi.binance.binancespot.fixapi.sbe.v1_1.types.Field;
import omi.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.binance.binancespot.fixapi.sbe.v1_1.types.PrintOptions;

/**
 * Represents the LogonMessage message from the FixApi protocol.
 *
 * <p>LogonMessage</p>
 */
public final class LogonMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Logon Message";

    /**
     * EncryptMethod
     */
    private final EncryptMethodField encryptMethod = new EncryptMethodField();

    /**
     * HeartBtInt
     */
    private final HeartBtIntField heartBtInt = new HeartBtIntField();

    /**
     * ResetSeqNumFlag
     */
    private final ResetSeqNumFlagField resetSeqNumFlag = new ResetSeqNumFlagField();

    /**
     * MessageHandling
     */
    private final MessageHandlingField messageHandling = new MessageHandlingField();

    /**
     * ResponseMode
     */
    private final ResponseModeField responseMode = new ResponseModeField();

    /**
     * ExecutionReportType
     */
    private final ExecutionReportTypeField executionReportType = new ExecutionReportTypeField();

    /**
     * DropCopyFlag
     */
    private final DropCopyFlagField dropCopyFlag = new DropCopyFlagField();

    /**
     * RecvWindow
     */
    private final RecvWindowField recvWindow = new RecvWindowField();

    /**
     * SenderCompId data struct
     */
    private final SenderCompId senderCompId = new SenderCompId();

    /**
     * TargetCompId data struct
     */
    private final TargetCompId targetCompId = new TargetCompId();

    /**
     * RawData data struct
     */
    private final RawData rawData = new RawData();

    /**
     * Username data struct
     */
    private final Username username = new Username();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(encryptMethod), List.<Field>of(heartBtInt), List.<Field>of(resetSeqNumFlag), List.<Field>of(messageHandling), List.<Field>of(responseMode), List.<Field>of(executionReportType), List.<Field>of(dropCopyFlag), List.<Field>of(recvWindow), senderCompId.fields(), targetCompId.fields(), rawData.fields(), username.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * EncryptMethod
     *
     * @return the EncryptMethod field
     */
    public EncryptMethodField encryptMethod() {
        return encryptMethod;
    }

    /**
     * HeartBtInt
     *
     * @return the HeartBtInt field
     */
    public HeartBtIntField heartBtInt() {
        return heartBtInt;
    }

    /**
     * ResetSeqNumFlag
     *
     * @return the ResetSeqNumFlag field
     */
    public ResetSeqNumFlagField resetSeqNumFlag() {
        return resetSeqNumFlag;
    }

    /**
     * MessageHandling
     *
     * @return the MessageHandling field
     */
    public MessageHandlingField messageHandling() {
        return messageHandling;
    }

    /**
     * ResponseMode
     *
     * @return the ResponseMode field
     */
    public ResponseModeField responseMode() {
        return responseMode;
    }

    /**
     * ExecutionReportType
     *
     * @return the ExecutionReportType field
     */
    public ExecutionReportTypeField executionReportType() {
        return executionReportType;
    }

    /**
     * DropCopyFlag
     *
     * @return the DropCopyFlag field
     */
    public DropCopyFlagField dropCopyFlag() {
        return dropCopyFlag;
    }

    /**
     * RecvWindow
     *
     * @return the RecvWindow field
     */
    public RecvWindowField recvWindow() {
        return recvWindow;
    }

    /**
     * SenderCompId data struct
     *
     * @return the SenderCompId record
     */
    public SenderCompId senderCompId() {
        return senderCompId;
    }

    /**
     * TargetCompId data struct
     *
     * @return the TargetCompId record
     */
    public TargetCompId targetCompId() {
        return targetCompId;
    }

    /**
     * RawData data struct
     *
     * @return the RawData record
     */
    public RawData rawData() {
        return rawData;
    }

    /**
     * Username data struct
     *
     * @return the Username record
     */
    public Username username() {
        return username;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + senderCompId.byteLength() - SenderCompId.MINIMUM_BYTE_LENGTH + targetCompId.byteLength() - TargetCompId.MINIMUM_BYTE_LENGTH + rawData.byteLength() - RawData.MINIMUM_BYTE_LENGTH + username.byteLength() - Username.MINIMUM_BYTE_LENGTH;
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
        if (!encryptMethod.parse(data, cursor)) {
            return false;
        }
        cursor += EncryptMethodField.BYTE_LENGTH;
        if (!heartBtInt.parse(data, cursor)) {
            return false;
        }
        cursor += HeartBtIntField.BYTE_LENGTH;
        if (!resetSeqNumFlag.parse(data, cursor)) {
            return false;
        }
        cursor += ResetSeqNumFlagField.BYTE_LENGTH;
        if (!messageHandling.parse(data, cursor)) {
            return false;
        }
        cursor += MessageHandlingField.BYTE_LENGTH;
        if (!responseMode.parse(data, cursor)) {
            return false;
        }
        cursor += ResponseModeField.BYTE_LENGTH;
        if (!executionReportType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionReportTypeField.BYTE_LENGTH;
        if (!dropCopyFlag.parse(data, cursor)) {
            return false;
        }
        cursor += DropCopyFlagField.BYTE_LENGTH;
        if (!recvWindow.parse(data, cursor)) {
            return false;
        }
        cursor += RecvWindowField.BYTE_LENGTH;
        if (!senderCompId.parseFrom(data, cursor, end - 5)) {
            return false;
        }
        cursor += senderCompId.byteLength();
        if (end - cursor < 5) {
            return false;
        }
        if (!targetCompId.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += targetCompId.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!rawData.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += rawData.byteLength();
        if (end - cursor < 2) {
            return false;
        }
        if (!username.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += username.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = encryptMethod.encode(data, cursor);
        cursor = heartBtInt.encode(data, cursor);
        cursor = resetSeqNumFlag.encode(data, cursor);
        cursor = messageHandling.encode(data, cursor);
        cursor = responseMode.encode(data, cursor);
        cursor = executionReportType.encode(data, cursor);
        cursor = dropCopyFlag.encode(data, cursor);
        cursor = recvWindow.encode(data, cursor);
        cursor = senderCompId.encode(data, cursor);
        cursor = targetCompId.encode(data, cursor);
        cursor = rawData.encode(data, cursor);
        cursor = username.encode(data, cursor);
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
        senderCompId.clear();
        targetCompId.clear();
        rawData.clear();
        username.clear();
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
            if (field != senderCompId.senderCompIdLength() && field != targetCompId.targetCompIdLength() && field != rawData.rawDataLength() && field != username.usernameLength() && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != senderCompId.senderCompIdLength() && field != targetCompId.targetCompIdLength() && field != rawData.rawDataLength() && field != username.usernameLength() && !field.isValid()) {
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
            case "EncryptMethod" -> Optional.of(encryptMethod);
            case "HeartBtInt" -> Optional.of(heartBtInt);
            case "ResetSeqNumFlag" -> Optional.of(resetSeqNumFlag);
            case "MessageHandling" -> Optional.of(messageHandling);
            case "ResponseMode" -> Optional.of(responseMode);
            case "ExecutionReportType" -> Optional.of(executionReportType);
            case "DropCopyFlag" -> Optional.of(dropCopyFlag);
            case "RecvWindow" -> Optional.of(recvWindow);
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
