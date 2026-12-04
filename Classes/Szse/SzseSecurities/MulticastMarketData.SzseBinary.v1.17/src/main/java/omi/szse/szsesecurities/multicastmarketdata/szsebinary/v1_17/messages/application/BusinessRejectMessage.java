package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.BusinessRejectReasonField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.BusinessRejectRefIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.BusinessRejectTextField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.RefMsgTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.RefSeqNumField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * Represents the BusinessRejectMessage message from the MulticastMarketData protocol.
 *
 * <p>Rejects an application layer message that satisfies the session layer rules but does not satisfy the rules of the business layer. It reports on an incorrect re-transmitted message or client user information reporting message declared by the user.</p>
 */
public final class BusinessRejectMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Business Reject Message";

    /**
     * Sequence number of the rejected message
     */
    private final RefSeqNumField refSeqNum = new RefSeqNumField();

    /**
     * Message type of the rejected message
     */
    private final RefMsgTypeField refMsgType = new RefMsgTypeField();

    /**
     * Business Layer ID of the rejected message
     */
    private final BusinessRejectRefIdField businessRejectRefId = new BusinessRejectRefIdField();

    /**
     * Reasons of rejection
     */
    private final BusinessRejectReasonField businessRejectReason = new BusinessRejectReasonField();

    /**
     * Explanation of rejection reasons, may include Chinese characters
     */
    private final BusinessRejectTextField businessRejectText = new BusinessRejectTextField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(refSeqNum, refMsgType, businessRejectRefId, businessRejectReason, businessRejectText);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Sequence number of the rejected message
     *
     * @return the RefSeqNum field
     */
    public RefSeqNumField refSeqNum() {
        return refSeqNum;
    }

    /**
     * Message type of the rejected message
     *
     * @return the RefMsgType field
     */
    public RefMsgTypeField refMsgType() {
        return refMsgType;
    }

    /**
     * Business Layer ID of the rejected message
     *
     * @return the BusinessRejectRefId field
     */
    public BusinessRejectRefIdField businessRejectRefId() {
        return businessRejectRefId;
    }

    /**
     * Reasons of rejection
     *
     * @return the BusinessRejectReason field
     */
    public BusinessRejectReasonField businessRejectReason() {
        return businessRejectReason;
    }

    /**
     * Explanation of rejection reasons, may include Chinese characters
     *
     * @return the BusinessRejectText field
     */
    public BusinessRejectTextField businessRejectText() {
        return businessRejectText;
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
        if (!refSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += RefSeqNumField.BYTE_LENGTH;
        if (!refMsgType.parse(data, cursor)) {
            return false;
        }
        cursor += RefMsgTypeField.BYTE_LENGTH;
        if (!businessRejectRefId.parse(data, cursor)) {
            return false;
        }
        cursor += BusinessRejectRefIdField.BYTE_LENGTH;
        if (!businessRejectReason.parse(data, cursor)) {
            return false;
        }
        cursor += BusinessRejectReasonField.BYTE_LENGTH;
        return businessRejectText.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = refSeqNum.encode(data, cursor);
        cursor = refMsgType.encode(data, cursor);
        cursor = businessRejectRefId.encode(data, cursor);
        cursor = businessRejectReason.encode(data, cursor);
        cursor = businessRejectText.encode(data, cursor);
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
            case "RefSeqNum" -> Optional.of(refSeqNum);
            case "RefMsgType" -> Optional.of(refMsgType);
            case "BusinessRejectRefId" -> Optional.of(businessRejectRefId);
            case "BusinessRejectReason" -> Optional.of(businessRejectReason);
            case "BusinessRejectText" -> Optional.of(businessRejectText);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BusinessRejectMessage message)) {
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
        if (!(other instanceof BusinessRejectMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
