package omi._24x._24xequities.memo.sbe.v2_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi._24x._24xequities.memo.sbe.v2_0.fields.ClordidField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.CumQtyField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.ExecIdField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.ExecRestatementReasonField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.ExtendedRestatementReasonField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.LastPxOptionalField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.LastQtyOptionalField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.LeavesQtyField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.LinkIdOptionalField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.OrdStatusField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.OrderIdField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.SendingTimeField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.TransactTimeField;
import omi._24x._24xequities.memo.sbe.v2_0.structs.PartiesGroups;
import omi._24x._24xequities.memo.sbe.v2_0.types.Field;
import omi._24x._24xequities.memo.sbe.v2_0.types.Message;
import omi._24x._24xequities.memo.sbe.v2_0.types.PrintOptions;

/**
 * Represents the ExecutionReportRestatementMessage message from the Memo protocol.
 *
 * <p>ExecutionReport_RestatementMessage</p>
 */
public final class ExecutionReportRestatementMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0011';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 77;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Restatement Message";

    /**
     * SendingTime
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * OrderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * ClOrdID
     */
    private final ClordidField clordid = new ClordidField();

    /**
     * ExecID
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * OrdStatus
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * LastPx
     */
    private final LastPxOptionalField lastPxOptional = new LastPxOptionalField();

    /**
     * LeavesQty
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * CumQty
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * LastQty
     */
    private final LastQtyOptionalField lastQtyOptional = new LastQtyOptionalField();

    /**
     * ExecRestatementReason
     */
    private final ExecRestatementReasonField execRestatementReason = new ExecRestatementReasonField();

    /**
     * TransactTime
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * ExtendedRestatementReason
     */
    private final ExtendedRestatementReasonField extendedRestatementReason = new ExtendedRestatementReasonField();

    /**
     * LnkID
     */
    private final LinkIdOptionalField linkIdOptional = new LinkIdOptionalField();

    /**
     * Parties Block
     */
    private final PartiesGroups partiesGroups = new PartiesGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sendingTime, orderId, clordid, execId, ordStatus, lastPxOptional, leavesQty, cumQty, lastQtyOptional, execRestatementReason, transactTime, extendedRestatementReason, linkIdOptional);

    private byte[] buffer;

    private boolean decoded;

    /**
     * SendingTime
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * OrderID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * ClOrdID
     *
     * @return the Clordid field
     */
    public ClordidField clordid() {
        return clordid;
    }

    /**
     * ExecID
     *
     * @return the ExecId field
     */
    public ExecIdField execId() {
        return execId;
    }

    /**
     * OrdStatus
     *
     * @return the OrdStatus field
     */
    public OrdStatusField ordStatus() {
        return ordStatus;
    }

    /**
     * LastPx
     *
     * @return the LastPxOptional field
     */
    public LastPxOptionalField lastPxOptional() {
        return lastPxOptional;
    }

    /**
     * LeavesQty
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * CumQty
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * LastQty
     *
     * @return the LastQtyOptional field
     */
    public LastQtyOptionalField lastQtyOptional() {
        return lastQtyOptional;
    }

    /**
     * ExecRestatementReason
     *
     * @return the ExecRestatementReason field
     */
    public ExecRestatementReasonField execRestatementReason() {
        return execRestatementReason;
    }

    /**
     * TransactTime
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * ExtendedRestatementReason
     *
     * @return the ExtendedRestatementReason field
     */
    public ExtendedRestatementReasonField extendedRestatementReason() {
        return extendedRestatementReason;
    }

    /**
     * LnkID
     *
     * @return the LinkIdOptional field
     */
    public LinkIdOptionalField linkIdOptional() {
        return linkIdOptional;
    }

    /**
     * Parties Block
     *
     * @return the PartiesGroups record
     */
    public PartiesGroups partiesGroups() {
        return partiesGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + partiesGroups.byteLength() - PartiesGroups.MINIMUM_BYTE_LENGTH;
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
        return Optional.ofNullable(sendingTime.value());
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
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!clordid.parse(data, cursor)) {
            return false;
        }
        cursor += ClordidField.BYTE_LENGTH;
        if (!execId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecIdField.BYTE_LENGTH;
        if (!ordStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatusField.BYTE_LENGTH;
        if (!lastPxOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxOptionalField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!lastQtyOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyOptionalField.BYTE_LENGTH;
        if (!execRestatementReason.parse(data, cursor)) {
            return false;
        }
        cursor += ExecRestatementReasonField.BYTE_LENGTH;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!extendedRestatementReason.parse(data, cursor)) {
            return false;
        }
        cursor += ExtendedRestatementReasonField.BYTE_LENGTH;
        if (!linkIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LinkIdOptionalField.BYTE_LENGTH;
        if (!partiesGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += partiesGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = sendingTime.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = clordid.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = lastPxOptional.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = lastQtyOptional.encode(data, cursor);
        cursor = execRestatementReason.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = extendedRestatementReason.encode(data, cursor);
        cursor = linkIdOptional.encode(data, cursor);
        cursor = partiesGroups.encode(data, cursor);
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
        partiesGroups.clear();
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
        return partiesGroups.isRecognized();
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
        if (!partiesGroups.isValid()) {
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
        if (!sendingTime.isDecoded()) {
            return Optional.of(sendingTime);
        }
        if (!orderId.isDecoded()) {
            return Optional.of(orderId);
        }
        if (!clordid.isDecoded()) {
            return Optional.of(clordid);
        }
        if (!execId.isDecoded()) {
            return Optional.of(execId);
        }
        if (!ordStatus.isDecoded()) {
            return Optional.of(ordStatus);
        }
        if (!lastPxOptional.isDecoded()) {
            return Optional.of(lastPxOptional);
        }
        if (!leavesQty.isDecoded()) {
            return Optional.of(leavesQty);
        }
        if (!cumQty.isDecoded()) {
            return Optional.of(cumQty);
        }
        if (!lastQtyOptional.isDecoded()) {
            return Optional.of(lastQtyOptional);
        }
        if (!execRestatementReason.isDecoded()) {
            return Optional.of(execRestatementReason);
        }
        if (!transactTime.isDecoded()) {
            return Optional.of(transactTime);
        }
        if (!extendedRestatementReason.isDecoded()) {
            return Optional.of(extendedRestatementReason);
        }
        if (!linkIdOptional.isDecoded()) {
            return Optional.of(linkIdOptional);
        }
        if (!partiesGroups.isDecoded()) {
            return partiesGroups.failedAt();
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
            case "SendingTime" -> Optional.of(sendingTime);
            case "OrderId" -> Optional.of(orderId);
            case "Clordid" -> Optional.of(clordid);
            case "ExecId" -> Optional.of(execId);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "LastPxOptional" -> Optional.of(lastPxOptional);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CumQty" -> Optional.of(cumQty);
            case "LastQtyOptional" -> Optional.of(lastQtyOptional);
            case "ExecRestatementReason" -> Optional.of(execRestatementReason);
            case "TransactTime" -> Optional.of(transactTime);
            case "ExtendedRestatementReason" -> Optional.of(extendedRestatementReason);
            case "LinkIdOptional" -> Optional.of(linkIdOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionReportRestatementMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(partiesGroups.diffFields(message.partiesGroups));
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
            partiesGroups.toFormattedString(builder, options);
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
        partiesGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof ExecutionReportRestatementMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && partiesGroups.equals(message.partiesGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, partiesGroups);
    }
}
