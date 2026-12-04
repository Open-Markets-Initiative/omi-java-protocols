package omi.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.ErrorCodeOptionalField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.RefSeqNumField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.RefTagIdField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.SessionRejectReasonField;
import omi.binance.binancespot.fixapi.sbe.v1_1.structs.RefMsgType;
import omi.binance.binancespot.fixapi.sbe.v1_1.structs.Text;
import omi.binance.binancespot.fixapi.sbe.v1_1.types.Field;
import omi.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.binance.binancespot.fixapi.sbe.v1_1.types.PrintOptions;

/**
 * Represents the RejectMessage message from the FixApi protocol.
 *
 * <p>RejectMessage</p>
 */
public final class RejectMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Reject Message";

    /**
     * RefSeqNum
     */
    private final RefSeqNumField refSeqNum = new RefSeqNumField();

    /**
     * RefTagID
     */
    private final RefTagIdField refTagId = new RefTagIdField();

    /**
     * SessionRejectReason
     */
    private final SessionRejectReasonField sessionRejectReason = new SessionRejectReasonField();

    /**
     * ErrorCode
     */
    private final ErrorCodeOptionalField errorCodeOptional = new ErrorCodeOptionalField();

    /**
     * RefMsgType data struct
     */
    private final RefMsgType refMsgType = new RefMsgType();

    /**
     * Text data struct
     */
    private final Text text = new Text();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(refSeqNum), List.<Field>of(refTagId), List.<Field>of(sessionRejectReason), List.<Field>of(errorCodeOptional), refMsgType.fields(), text.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * RefSeqNum
     *
     * @return the RefSeqNum field
     */
    public RefSeqNumField refSeqNum() {
        return refSeqNum;
    }

    /**
     * RefTagID
     *
     * @return the RefTagId field
     */
    public RefTagIdField refTagId() {
        return refTagId;
    }

    /**
     * SessionRejectReason
     *
     * @return the SessionRejectReason field
     */
    public SessionRejectReasonField sessionRejectReason() {
        return sessionRejectReason;
    }

    /**
     * ErrorCode
     *
     * @return the ErrorCodeOptional field
     */
    public ErrorCodeOptionalField errorCodeOptional() {
        return errorCodeOptional;
    }

    /**
     * RefMsgType data struct
     *
     * @return the RefMsgType record
     */
    public RefMsgType refMsgType() {
        return refMsgType;
    }

    /**
     * Text data struct
     *
     * @return the Text record
     */
    public Text text() {
        return text;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + refMsgType.byteLength() - RefMsgType.MINIMUM_BYTE_LENGTH + text.byteLength() - Text.MINIMUM_BYTE_LENGTH;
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
        if (!refSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += RefSeqNumField.BYTE_LENGTH;
        if (!refTagId.parse(data, cursor)) {
            return false;
        }
        cursor += RefTagIdField.BYTE_LENGTH;
        if (!sessionRejectReason.parse(data, cursor)) {
            return false;
        }
        cursor += SessionRejectReasonField.BYTE_LENGTH;
        if (!errorCodeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += ErrorCodeOptionalField.BYTE_LENGTH;
        if (!refMsgType.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += refMsgType.byteLength();
        if (end - cursor < 2) {
            return false;
        }
        if (!text.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += text.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = refSeqNum.encode(data, cursor);
        cursor = refTagId.encode(data, cursor);
        cursor = sessionRejectReason.encode(data, cursor);
        cursor = errorCodeOptional.encode(data, cursor);
        cursor = refMsgType.encode(data, cursor);
        cursor = text.encode(data, cursor);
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
        refMsgType.clear();
        text.clear();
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
            if (field != refMsgType.refMsgTypeLength() && field != text.textLength() && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != refMsgType.refMsgTypeLength() && field != text.textLength() && !field.isValid()) {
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
            case "RefSeqNum" -> Optional.of(refSeqNum);
            case "RefTagId" -> Optional.of(refTagId);
            case "SessionRejectReason" -> Optional.of(sessionRejectReason);
            case "ErrorCodeOptional" -> Optional.of(errorCodeOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RejectMessage message)) {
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
        if (!(other instanceof RejectMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
