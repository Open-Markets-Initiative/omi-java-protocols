package omi.flyweights.eurex.t7.eti.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.CrossedIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ExecRestatementReason;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ExecType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.OrdStatus;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.TransactionDelayIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.Triggered;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.FillsGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.FillsGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.InstrmntLegExecGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.InstrmntLegExecGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.OrderEventGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.OrderEventGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the OrderExecResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Exec Response";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 170;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #trdRegTsTimeIn()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_IN_OFFSET = 10;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 18;

    /**
     * Where {@link #responseIn()} starts, from the message's start.
     */
    public static final int RESPONSE_IN_OFFSET = 26;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 34;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 42;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 46;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 48;

    /**
     * Where {@link #applMsgId()} starts, from the message's start.
     */
    public static final int APPL_MSG_ID_OFFSET = 49;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 65;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 66;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 74;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 82;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 90;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 98;

    /**
     * Where {@link #trdRegTsEntryTime()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_ENTRY_TIME_OFFSET = 106;

    /**
     * Where {@link #trdRegTsTimePriority()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_PRIORITY_OFFSET = 114;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 122;

    /**
     * The decimal places of {@link #leavesQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEAVES_QTY_DECIMALS = 4;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 130;

    /**
     * The decimal places of {@link #cumQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CUM_QTY_DECIMALS = 4;

    /**
     * Where {@link #cxlQty()} starts, from the message's start.
     */
    public static final int CXL_QTY_OFFSET = 138;

    /**
     * The decimal places of {@link #cxlQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CXL_QTY_DECIMALS = 4;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 146;

    /**
     * Where {@link #noLegExecs()} starts, from the message's start.
     */
    public static final int NO_LEG_EXECS_OFFSET = 150;

    /**
     * Where {@link #execRestatementReason()} starts, from the message's start.
     */
    public static final int EXEC_RESTATEMENT_REASON_OFFSET = 152;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 154;

    /**
     * Where {@link #productComplex()} starts, from the message's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 155;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 156;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 157;

    /**
     * Where {@link #triggered()} starts, from the message's start.
     */
    public static final int TRIGGERED_OFFSET = 158;

    /**
     * Where {@link #crossedIndicator()} starts, from the message's start.
     */
    public static final int CROSSED_INDICATOR_OFFSET = 159;

    /**
     * Where {@link #transactionDelayIndicator()} starts, from the message's start.
     */
    public static final int TRANSACTION_DELAY_INDICATOR_OFFSET = 160;

    /**
     * Where {@link #noFills()} starts, from the message's start.
     */
    public static final int NO_FILLS_OFFSET = 161;

    /**
     * Where {@link #noOrderEvents()} starts, from the message's start.
     */
    public static final int NO_ORDER_EVENTS_OFFSET = 162;

    /**
     * Where {@link #fillsGrpComp()} starts, from the message's start.
     */
    public static final int FILLS_GRP_COMP_OFFSET = 170;

    private final UnsafeBuffer applMsgIdView = new UnsafeBuffer(new byte[0]);

    private final FillsGrpCompList fillsGrpCompList = new FillsGrpCompList();

    private final InstrmntLegExecGrpCompList instrmntLegExecGrpCompList = new InstrmntLegExecGrpCompList();

    private final OrderEventGrpCompList orderEventGrpCompList = new OrderEventGrpCompList();

    private int fillsGrpCompStart;

    private int fillsGrpCompCount;

    private int fillsGrpCompStride;

    private int fillsGrpCompEnd;

    private int instrmntLegExecGrpCompStart;

    private int instrmntLegExecGrpCompCount;

    private int instrmntLegExecGrpCompStride;

    private int instrmntLegExecGrpCompEnd;

    private int orderEventGrpCompStart;

    private int orderEventGrpCompCount;

    private int orderEventGrpCompStride;

    private int orderEventGrpCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = FILLS_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noFills();
        stride = FillsGrpCompEntry.BYTE_LENGTH;
        fillsGrpCompStart = (int) at;
        fillsGrpCompCount = (int) count;
        fillsGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        fillsGrpCompEnd = (int) at;

        at = fillsGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noLegExecs();
        stride = InstrmntLegExecGrpCompEntry.BYTE_LENGTH;
        instrmntLegExecGrpCompStart = (int) at;
        instrmntLegExecGrpCompCount = (int) count;
        instrmntLegExecGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrmntLegExecGrpCompEnd = (int) at;

        at = instrmntLegExecGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noOrderEvents();
        stride = OrderEventGrpCompEntry.BYTE_LENGTH;
        orderEventGrpCompStart = (int) at;
        orderEventGrpCompCount = (int) count;
        orderEventGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        orderEventGrpCompEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Trd Reg Ts Time In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeIn() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_IN_OFFSET);
    }

    /**
     * Trd Reg Ts Time Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeOut() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_OUT_OFFSET);
    }

    /**
     * Response In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long responseIn() {
        return Codec.getLongLE(buffer, offset + RESPONSE_IN_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #applIdRaw()}
     */
    public ApplId applId() {
        return ApplId.get(applIdRaw());
    }

    /**
     * Appl Id
     *
     * @return the value as it was sent
     */
    public short applIdRaw() {
        return (short) (buffer.getByte(offset + APPL_ID_OFFSET) & 0xFF);
    }

    /**
     * Appl Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer applMsgId() {
        applMsgIdView.wrap(buffer, offset + APPL_MSG_ID_OFFSET, 16);
        return applMsgIdView;
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Order Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Orig Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Exec Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Trd Reg Ts Entry Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsEntryTime() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_ENTRY_TIME_OFFSET);
    }

    /**
     * Trd Reg Ts Time Priority
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimePriority() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_PRIORITY_OFFSET);
    }

    /**
     * Leaves Qty
     *
     * @return the raw integer, the value times ten to the power of LEAVES_QTY_DECIMALS
     */
    public long leavesQty() {
        return Codec.getLongLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * Cum Qty
     *
     * @return the raw integer, the value times ten to the power of CUM_QTY_DECIMALS
     */
    public long cumQty() {
        return Codec.getLongLE(buffer, offset + CUM_QTY_OFFSET);
    }

    /**
     * Cxl Qty
     *
     * @return the raw integer, the value times ten to the power of CXL_QTY_DECIMALS
     */
    public long cxlQty() {
        return Codec.getLongLE(buffer, offset + CXL_QTY_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * No Leg Execs
     *
     * @return the value
     */
    public int noLegExecs() {
        return Codec.getShortLE(buffer, offset + NO_LEG_EXECS_OFFSET) & 0xFFFF;
    }

    /**
     * Exec Restatement Reason
     *
     * @return the value, or null when the protocol declares none for {@link #execRestatementReasonRaw()}
     */
    public ExecRestatementReason execRestatementReason() {
        return ExecRestatementReason.get(execRestatementReasonRaw());
    }

    /**
     * Exec Restatement Reason
     *
     * @return the value as it was sent
     */
    public int execRestatementReasonRaw() {
        return Codec.getShortLE(buffer, offset + EXEC_RESTATEMENT_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Product Complex
     *
     * @return the value, or null when the protocol declares none for {@link #productComplexRaw()}
     */
    public ProductComplex productComplex() {
        return ProductComplex.get(productComplexRaw());
    }

    /**
     * Product Complex
     *
     * @return the value as it was sent
     */
    public short productComplexRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_COMPLEX_OFFSET) & 0xFF);
    }

    /**
     * Ord Status
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * Ord Status
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Exec Type
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * Exec Type
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Triggered
     *
     * @return the value, or null when the protocol declares none for {@link #triggeredRaw()}
     */
    public Triggered triggered() {
        return Triggered.get(triggeredRaw());
    }

    /**
     * Triggered
     *
     * @return the value as it was sent
     */
    public short triggeredRaw() {
        return (short) (buffer.getByte(offset + TRIGGERED_OFFSET) & 0xFF);
    }

    /**
     * Crossed Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #crossedIndicatorRaw()}
     */
    public CrossedIndicator crossedIndicator() {
        return CrossedIndicator.get(crossedIndicatorRaw());
    }

    /**
     * Crossed Indicator
     *
     * @return the value as it was sent
     */
    public short crossedIndicatorRaw() {
        return (short) (buffer.getByte(offset + CROSSED_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Transaction Delay Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #transactionDelayIndicatorRaw()}
     */
    public TransactionDelayIndicator transactionDelayIndicator() {
        return TransactionDelayIndicator.get(transactionDelayIndicatorRaw());
    }

    /**
     * Transaction Delay Indicator
     *
     * @return the value as it was sent
     */
    public short transactionDelayIndicatorRaw() {
        return (short) (buffer.getByte(offset + TRANSACTION_DELAY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * No Fills
     *
     * @return the value
     */
    public short noFills() {
        return (short) (buffer.getByte(offset + NO_FILLS_OFFSET) & 0xFF);
    }

    /**
     * No Order Events
     *
     * @return the value
     */
    public short noOrderEvents() {
        return (short) (buffer.getByte(offset + NO_ORDER_EVENTS_OFFSET) & 0xFF);
    }

    /**
     * Fills Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noFills()} counts
     */
    public FillsGrpCompList fillsGrpComp() {
        return fillsGrpCompList.wrap(buffer, offset + fillsGrpCompStart, fillsGrpCompCount);
    }

    /**
     * Instrmnt Leg Exec Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLegExecs()} counts
     */
    public InstrmntLegExecGrpCompList instrmntLegExecGrpComp() {
        return instrmntLegExecGrpCompList.wrap(buffer, offset + instrmntLegExecGrpCompStart, instrmntLegExecGrpCompCount);
    }

    /**
     * Order Event Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOrderEvents()} counts
     */
    public OrderEventGrpCompList orderEventGrpComp() {
        return orderEventGrpCompList.wrap(buffer, offset + orderEventGrpCompStart, orderEventGrpCompCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", trdRegTsTimeIn=").append(trdRegTsTimeIn());
        builder.append(", trdRegTsTimeOut=").append(trdRegTsTimeOut());
        builder.append(", responseIn=").append(responseIn());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", partitionId=").append(partitionId());
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        builder.append(", applMsgId=");
        Codec.appendHex(builder, buffer, offset + APPL_MSG_ID_OFFSET, 16);
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", origClOrdId=").append(Long.toUnsignedString(origClOrdId()));
        builder.append(", securityId=").append(securityId());
        builder.append(", execId=").append(execId());
        builder.append(", trdRegTsEntryTime=").append(trdRegTsEntryTime());
        builder.append(", trdRegTsTimePriority=").append(trdRegTsTimePriority());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", cxlQty=").append(cxlQty());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", noLegExecs=").append(noLegExecs());
        ExecRestatementReason execRestatementReason = execRestatementReason();
        if (execRestatementReason == null) {
            builder.append(", execRestatementReason=").append(execRestatementReasonRaw());
        }
        else {
            builder.append(", execRestatementReason=").append(execRestatementReason.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        Triggered triggered = triggered();
        if (triggered == null) {
            builder.append(", triggered=").append(triggeredRaw());
        }
        else {
            builder.append(", triggered=").append(triggered.name());
        }
        CrossedIndicator crossedIndicator = crossedIndicator();
        if (crossedIndicator == null) {
            builder.append(", crossedIndicator=").append(crossedIndicatorRaw());
        }
        else {
            builder.append(", crossedIndicator=").append(crossedIndicator.name());
        }
        TransactionDelayIndicator transactionDelayIndicator = transactionDelayIndicator();
        if (transactionDelayIndicator == null) {
            builder.append(", transactionDelayIndicator=").append(transactionDelayIndicatorRaw());
        }
        else {
            builder.append(", transactionDelayIndicator=").append(transactionDelayIndicator.name());
        }
        builder.append(", noFills=").append(noFills());
        builder.append(", noOrderEvents=").append(noOrderEvents());
        builder.append(", fillsGrpComp=[");
        FillsGrpCompList entries = fillsGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instrmntLegExecGrpComp=[");
        InstrmntLegExecGrpCompList entries1 = instrmntLegExecGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", orderEventGrpComp=[");
        OrderEventGrpCompList entries2 = orderEventGrpComp();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
