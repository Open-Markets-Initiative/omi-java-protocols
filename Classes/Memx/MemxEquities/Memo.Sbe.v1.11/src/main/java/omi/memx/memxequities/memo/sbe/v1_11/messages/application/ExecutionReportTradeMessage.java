package omi.memx.memxequities.memo.sbe.v1_11.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.memx.memxequities.memo.sbe.v1_11.fields.ClordidField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.CumQtyField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.ExecIdField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.LastLiquidityIndField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.LastMktField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.LastPxField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.LastQtyField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.LeavesQtyField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.LinkIdOptionalField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.OrdStatusField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.OrderIdField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.SecurityGroupField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.SendingTimeField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.TransactTimeField;
import omi.memx.memxequities.memo.sbe.v1_11.fields.TrdMatchingIdField;
import omi.memx.memxequities.memo.sbe.v1_11.types.Field;
import omi.memx.memxequities.memo.sbe.v1_11.types.Message;
import omi.memx.memxequities.memo.sbe.v1_11.types.PrintOptions;

/**
 * Represents the ExecutionReportTradeMessage message from the Memo protocol.
 *
 * <p>ExecutionReport_TradeMessage</p>
 */
public final class ExecutionReportTradeMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\b';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 84;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Trade Message";

    /**
     * The time the ExecutionReport was sent. UTC timestamp since unix epoch with nanosecond precision.
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * OrderID as assigned by the exchange.
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * ClOrdID
     */
    private final ClordidField clordid = new ClordidField();

    /**
     * Unique identifier of execution message as assigned by the exchange. Uniqueness is guaranteed within a single trading day.
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * The status of the order.
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * Quantity (e.g. shares) bought/sold on this (last) fill.
     */
    private final LastQtyField lastQty = new LastQtyField();

    /**
     * Price of this (last) fill.
     */
    private final LastPxField lastPx = new LastPxField();

    /**
     * Quantity open for further execution.
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Total quantity (e.g. number of shares) filled.
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * The time at which the transaction occurred. UTC timestamp since epoch with nanosecond precision.
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * Indicator denoting whether the referenced order removed liquidity from or added MEMO SBE v1.12 COPYRIGHT MEMX LLC 2023. ALL RIGHTS RESERVED. 37 Field Offset Length Type Tag Ref Num Req'd Description liquidity to the MEMX book.
     */
    private final LastLiquidityIndField lastLiquidityInd = new LastLiquidityIndField();

    /**
     * Market of execution for last fill, or an indication of the market where an order was routed.
     */
    private final LastMktField lastMkt = new LastMktField();

    /**
     * TrdMatchingID
     */
    private final TrdMatchingIdField trdMatchingId = new TrdMatchingIdField();

    /**
     * LnkId
     */
    private final LinkIdOptionalField linkIdOptional = new LinkIdOptionalField();

    /**
     * Security Listing Tape indicator (“A”, “B”, “C”). MEMO SBE v1.12 COPYRIGHT MEMX LLC 2023. ALL RIGHTS RESERVED. 38 5.2.1.5 ExecutionReport_PendingCancel The ExecutionReport_PendingCancel is a response to OrderCancelRequest request indicating the request has been received by the exchange and is in the process of being handled. Field Offset Length Type Tag Ref Num Req'd Description SBE
     */
    private final SecurityGroupField securityGroup = new SecurityGroupField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sendingTime, orderId, clordid, execId, ordStatus, lastQty, lastPx, leavesQty, cumQty, transactTime, lastLiquidityInd, lastMkt, trdMatchingId, linkIdOptional, securityGroup);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The time the ExecutionReport was sent. UTC timestamp since unix epoch with nanosecond precision.
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * OrderID as assigned by the exchange.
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
     * Unique identifier of execution message as assigned by the exchange. Uniqueness is guaranteed within a single trading day.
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
     * Quantity (e.g. shares) bought/sold on this (last) fill.
     *
     * @return the LastQty field
     */
    public LastQtyField lastQty() {
        return lastQty;
    }

    /**
     * Price of this (last) fill.
     *
     * @return the LastPx field
     */
    public LastPxField lastPx() {
        return lastPx;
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
     * Total quantity (e.g. number of shares) filled.
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * The time at which the transaction occurred. UTC timestamp since epoch with nanosecond precision.
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * Indicator denoting whether the referenced order removed liquidity from or added MEMO SBE v1.12 COPYRIGHT MEMX LLC 2023. ALL RIGHTS RESERVED. 37 Field Offset Length Type Tag Ref Num Req'd Description liquidity to the MEMX book.
     *
     * @return the LastLiquidityInd field
     */
    public LastLiquidityIndField lastLiquidityInd() {
        return lastLiquidityInd;
    }

    /**
     * Market of execution for last fill, or an indication of the market where an order was routed.
     *
     * @return the LastMkt field
     */
    public LastMktField lastMkt() {
        return lastMkt;
    }

    /**
     * TrdMatchingID
     *
     * @return the TrdMatchingId field
     */
    public TrdMatchingIdField trdMatchingId() {
        return trdMatchingId;
    }

    /**
     * LnkId
     *
     * @return the LinkIdOptional field
     */
    public LinkIdOptionalField linkIdOptional() {
        return linkIdOptional;
    }

    /**
     * Security Listing Tape indicator (“A”, “B”, “C”). MEMO SBE v1.12 COPYRIGHT MEMX LLC 2023. ALL RIGHTS RESERVED. 38 5.2.1.5 ExecutionReport_PendingCancel The ExecutionReport_PendingCancel is a response to OrderCancelRequest request indicating the request has been received by the exchange and is in the process of being handled. Field Offset Length Type Tag Ref Num Req'd Description SBE
     *
     * @return the SecurityGroup field
     */
    public SecurityGroupField securityGroup() {
        return securityGroup;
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
        if (!lastQty.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!lastLiquidityInd.parse(data, cursor)) {
            return false;
        }
        cursor += LastLiquidityIndField.BYTE_LENGTH;
        if (!lastMkt.parse(data, cursor)) {
            return false;
        }
        cursor += LastMktField.BYTE_LENGTH;
        if (!trdMatchingId.parse(data, cursor)) {
            return false;
        }
        cursor += TrdMatchingIdField.BYTE_LENGTH;
        if (!linkIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LinkIdOptionalField.BYTE_LENGTH;
        return securityGroup.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sendingTime.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = clordid.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = lastQty.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = lastLiquidityInd.encode(data, cursor);
        cursor = lastMkt.encode(data, cursor);
        cursor = trdMatchingId.encode(data, cursor);
        cursor = linkIdOptional.encode(data, cursor);
        cursor = securityGroup.encode(data, cursor);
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
            case "SendingTime" -> Optional.of(sendingTime);
            case "OrderId" -> Optional.of(orderId);
            case "Clordid" -> Optional.of(clordid);
            case "ExecId" -> Optional.of(execId);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "LastQty" -> Optional.of(lastQty);
            case "LastPx" -> Optional.of(lastPx);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CumQty" -> Optional.of(cumQty);
            case "TransactTime" -> Optional.of(transactTime);
            case "LastLiquidityInd" -> Optional.of(lastLiquidityInd);
            case "LastMkt" -> Optional.of(lastMkt);
            case "TrdMatchingId" -> Optional.of(trdMatchingId);
            case "LinkIdOptional" -> Optional.of(linkIdOptional);
            case "SecurityGroup" -> Optional.of(securityGroup);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionReportTradeMessage message)) {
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
        if (!(other instanceof ExecutionReportTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
