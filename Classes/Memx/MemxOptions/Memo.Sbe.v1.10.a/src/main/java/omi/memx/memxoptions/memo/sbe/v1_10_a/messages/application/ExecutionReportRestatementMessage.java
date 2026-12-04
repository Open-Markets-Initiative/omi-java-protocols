package omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.ClordidField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.CumQtyField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.ExecIdField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.ExecRestatementReasonField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.ExtendedRestatementReasonField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.LastPxField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.LastQtyOptionalField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.LeavesQtyField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.ListSeqNoField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.OrdStatusField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.OrderIdField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.SecurityIdField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.SendingTimeField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.SideField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.TransactTimeField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.Field;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.Message;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.PrintOptions;

/**
 * Represents the ExecutionReportRestatementMessage message from the Memo protocol.
 *
 * <p>ExecutionReport_RestatementMessage</p>
 */
public final class ExecutionReportRestatementMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0016';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 85;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Restatement Message";

    /**
     * OrderID as assigned by the exchange.
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Unique identifier of the order as assigned by the client.
     */
    private final ClordidField clordid = new ClordidField();

    /**
     * Unique identifier for a single Quote within the collection. Note the ListSeqNo must be continuous starting with a value of 1 for the quote group.
     */
    private final ListSeqNoField listSeqNo = new ListSeqNoField();

    /**
     * Identifier of execution message as assigned by the exchange. The ExecID can be correlated with the Memoir OrderID value.
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * The status of the order.
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * The reason for the restatement.
     */
    private final ExecRestatementReasonField execRestatementReason = new ExecRestatementReasonField();

    /**
     * This field provides more RestatementReason info when applicable/available.
     */
    private final ExtendedRestatementReasonField extendedRestatementReason = new ExtendedRestatementReasonField();

    /**
     * Side of the quote.
     */
    private final SideField side = new SideField();

    /**
     * Price of original Trade 3.3.8 Nested Parties Group (Repeating Group 539) The Nested Parties Group repeating group allows for multiple party identifiers to be supplied inside a Allocation Group entry in post trade allocation messages. This group is always preceded by RepeatingGroupDimensions field that denotes the length of this group and the number of the items in the group in the message. Field Offset Length Type Tag Ref Num Req'd Description
     */
    private final LastPxField lastPx = new LastPxField();

    /**
     * Qty of original Trade
     */
    private final LastQtyOptionalField lastQtyOptional = new LastQtyOptionalField();

    /**
     * Quantity open for further execution.
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Total quantity (e.g. number of contracts) filled.
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * The time at which the transaction occurred. UTC timestamp since epoch with nanosecond precision.
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderId, clordid, listSeqNo, execId, ordStatus, securityId, execRestatementReason, extendedRestatementReason, side, lastPx, lastQtyOptional, leavesQty, cumQty, sendingTime, transactTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * OrderID as assigned by the exchange.
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Unique identifier of the order as assigned by the client.
     *
     * @return the Clordid field
     */
    public ClordidField clordid() {
        return clordid;
    }

    /**
     * Unique identifier for a single Quote within the collection. Note the ListSeqNo must be continuous starting with a value of 1 for the quote group.
     *
     * @return the ListSeqNo field
     */
    public ListSeqNoField listSeqNo() {
        return listSeqNo;
    }

    /**
     * Identifier of execution message as assigned by the exchange. The ExecID can be correlated with the Memoir OrderID value.
     *
     * @return the ExecId field
     */
    public ExecIdField execId() {
        return execId;
    }

    /**
     * The status of the order.
     *
     * @return the OrdStatus field
     */
    public OrdStatusField ordStatus() {
        return ordStatus;
    }

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * The reason for the restatement.
     *
     * @return the ExecRestatementReason field
     */
    public ExecRestatementReasonField execRestatementReason() {
        return execRestatementReason;
    }

    /**
     * This field provides more RestatementReason info when applicable/available.
     *
     * @return the ExtendedRestatementReason field
     */
    public ExtendedRestatementReasonField extendedRestatementReason() {
        return extendedRestatementReason;
    }

    /**
     * Side of the quote.
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Price of original Trade 3.3.8 Nested Parties Group (Repeating Group 539) The Nested Parties Group repeating group allows for multiple party identifiers to be supplied inside a Allocation Group entry in post trade allocation messages. This group is always preceded by RepeatingGroupDimensions field that denotes the length of this group and the number of the items in the group in the message. Field Offset Length Type Tag Ref Num Req'd Description
     *
     * @return the LastPx field
     */
    public LastPxField lastPx() {
        return lastPx;
    }

    /**
     * Qty of original Trade
     *
     * @return the LastQtyOptional field
     */
    public LastQtyOptionalField lastQtyOptional() {
        return lastQtyOptional;
    }

    /**
     * Quantity open for further execution.
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * Total quantity (e.g. number of contracts) filled.
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * The time at which the transaction occurred. UTC timestamp since epoch with nanosecond precision.
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!clordid.parse(data, cursor)) {
            return false;
        }
        cursor += ClordidField.BYTE_LENGTH;
        if (!listSeqNo.parse(data, cursor)) {
            return false;
        }
        cursor += ListSeqNoField.BYTE_LENGTH;
        if (!execId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecIdField.BYTE_LENGTH;
        if (!ordStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatusField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!execRestatementReason.parse(data, cursor)) {
            return false;
        }
        cursor += ExecRestatementReasonField.BYTE_LENGTH;
        if (!extendedRestatementReason.parse(data, cursor)) {
            return false;
        }
        cursor += ExtendedRestatementReasonField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!lastQtyOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyOptionalField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        return transactTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderId.encode(data, cursor);
        cursor = clordid.encode(data, cursor);
        cursor = listSeqNo.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = execRestatementReason.encode(data, cursor);
        cursor = extendedRestatementReason.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = lastQtyOptional.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = sendingTime.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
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
            case "OrderId" -> Optional.of(orderId);
            case "Clordid" -> Optional.of(clordid);
            case "ListSeqNo" -> Optional.of(listSeqNo);
            case "ExecId" -> Optional.of(execId);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "SecurityId" -> Optional.of(securityId);
            case "ExecRestatementReason" -> Optional.of(execRestatementReason);
            case "ExtendedRestatementReason" -> Optional.of(extendedRestatementReason);
            case "Side" -> Optional.of(side);
            case "LastPx" -> Optional.of(lastPx);
            case "LastQtyOptional" -> Optional.of(lastQtyOptional);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CumQty" -> Optional.of(cumQty);
            case "SendingTime" -> Optional.of(sendingTime);
            case "TransactTime" -> Optional.of(transactTime);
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
        if (!(other instanceof ExecutionReportRestatementMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
