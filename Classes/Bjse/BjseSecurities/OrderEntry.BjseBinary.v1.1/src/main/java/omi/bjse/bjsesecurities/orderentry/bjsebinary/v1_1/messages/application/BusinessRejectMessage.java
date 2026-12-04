package omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ApplIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.BusinessRejectReasonField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.BusinessRejectRefIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.BusinessRejectTextField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.RefMsgTypeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.RefSeqNumField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SecurityIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SecurityIdSourceField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SubmittingPbuidField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TransactTimeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Field;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Message;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.PrintOptions;

/**
 * Represents the BusinessRejectMessage message from the OrderEntry protocol.
 *
 * <p>Sent by the trading gateway when a submission fails a basic validity check, such as an unknown security code or a submission outside its time window.</p>
 */
public final class BusinessRejectMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 103;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Business Reject Message";

    /**
     * Application identifier
     */
    private final ApplIdField applId = new ApplIdField();

    /**
     * Report time
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * Submitting trading unit
     */
    private final SubmittingPbuidField submittingPbuid = new SubmittingPbuidField();

    /**
     * Security code, 6 digits behind 2 leading spaces
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Security code source, 3 digits behind a leading space
     */
    private final SecurityIdSourceField securityIdSource = new SecurityIdSourceField();

    /**
     * Message sequence number of the rejected message
     */
    private final RefSeqNumField refSeqNum = new RefSeqNumField();

    /**
     * Message type of the rejected message
     */
    private final RefMsgTypeField refMsgType = new RefMsgTypeField();

    /**
     * Business layer ID of the rejected message: ClOrdID for a new order, an order cancel request or a quote response, QuoteMsgID for a quote, TradeReportID for a trade capture report
     */
    private final BusinessRejectRefIdField businessRejectRefId = new BusinessRejectRefIdField();

    /**
     * Reject reason
     */
    private final BusinessRejectReasonField businessRejectReason = new BusinessRejectReasonField();

    /**
     * Reject reason text, up to 50 bytes that may include Chinese characters
     */
    private final BusinessRejectTextField businessRejectText = new BusinessRejectTextField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(applId, transactTime, submittingPbuid, securityId, securityIdSource, refSeqNum, refMsgType, businessRejectRefId, businessRejectReason, businessRejectText);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Application identifier
     *
     * @return the ApplId field
     */
    public ApplIdField applId() {
        return applId;
    }

    /**
     * Report time
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * Submitting trading unit
     *
     * @return the SubmittingPbuid field
     */
    public SubmittingPbuidField submittingPbuid() {
        return submittingPbuid;
    }

    /**
     * Security code, 6 digits behind 2 leading spaces
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Security code source, 3 digits behind a leading space
     *
     * @return the SecurityIdSource field
     */
    public SecurityIdSourceField securityIdSource() {
        return securityIdSource;
    }

    /**
     * Message sequence number of the rejected message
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
     * Business layer ID of the rejected message: ClOrdID for a new order, an order cancel request or a quote response, QuoteMsgID for a quote, TradeReportID for a trade capture report
     *
     * @return the BusinessRejectRefId field
     */
    public BusinessRejectRefIdField businessRejectRefId() {
        return businessRejectRefId;
    }

    /**
     * Reject reason
     *
     * @return the BusinessRejectReason field
     */
    public BusinessRejectReasonField businessRejectReason() {
        return businessRejectReason;
    }

    /**
     * Reject reason text, up to 50 bytes that may include Chinese characters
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
        if (!applId.parse(data, cursor)) {
            return false;
        }
        cursor += ApplIdField.BYTE_LENGTH;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!submittingPbuid.parse(data, cursor)) {
            return false;
        }
        cursor += SubmittingPbuidField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!securityIdSource.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdSourceField.BYTE_LENGTH;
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
        cursor = applId.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = submittingPbuid.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = securityIdSource.encode(data, cursor);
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
            case "ApplId" -> Optional.of(applId);
            case "TransactTime" -> Optional.of(transactTime);
            case "SubmittingPbuid" -> Optional.of(submittingPbuid);
            case "SecurityId" -> Optional.of(securityId);
            case "SecurityIdSource" -> Optional.of(securityIdSource);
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
