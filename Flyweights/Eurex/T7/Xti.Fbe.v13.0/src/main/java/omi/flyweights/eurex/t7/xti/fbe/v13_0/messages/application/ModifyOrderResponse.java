package omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.BboSetting;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.CrossedIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.ExecRestatementReason;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.ExecType;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.OrdStatus;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.TransactionDelayIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.Triggered;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.groups.OrderEventGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.groups.OrderEventGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the ModifyOrderResponse message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Response";

    /**
     * The least length of the message in bytes, with no Order Event Grp Comp entries.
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
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 106;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 8;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 114;

    /**
     * The decimal places of {@link #leavesQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEAVES_QTY_DECIMALS = 4;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 122;

    /**
     * The decimal places of {@link #cumQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CUM_QTY_DECIMALS = 4;

    /**
     * Where {@link #cxlQty()} starts, from the message's start.
     */
    public static final int CXL_QTY_OFFSET = 130;

    /**
     * The decimal places of {@link #cxlQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CXL_QTY_DECIMALS = 4;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 138;

    /**
     * The decimal places of {@link #displayQty()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_QTY_DECIMALS = 4;

    /**
     * Where {@link #trdRegTsTimePriority()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_PRIORITY_OFFSET = 146;

    /**
     * Where {@link #orderIdSfx()} starts, from the message's start.
     */
    public static final int ORDER_ID_SFX_OFFSET = 154;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 158;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 159;

    /**
     * Where {@link #execRestatementReason()} starts, from the message's start.
     */
    public static final int EXEC_RESTATEMENT_REASON_OFFSET = 160;

    /**
     * Where {@link #crossedIndicator()} starts, from the message's start.
     */
    public static final int CROSSED_INDICATOR_OFFSET = 162;

    /**
     * Where {@link #triggered()} starts, from the message's start.
     */
    public static final int TRIGGERED_OFFSET = 163;

    /**
     * Where {@link #transactionDelayIndicator()} starts, from the message's start.
     */
    public static final int TRANSACTION_DELAY_INDICATOR_OFFSET = 164;

    /**
     * Where {@link #bboSetting()} starts, from the message's start.
     */
    public static final int BBO_SETTING_OFFSET = 165;

    /**
     * Where {@link #noOrderEvents()} starts, from the message's start.
     */
    public static final int NO_ORDER_EVENTS_OFFSET = 166;

    /**
     * Where {@link #orderEventGrpComp()} starts, from the message's start.
     */
    public static final int ORDER_EVENT_GRP_COMP_OFFSET = 170;

    private final UnsafeBuffer applMsgIdView = new UnsafeBuffer(new byte[0]);

    private final OrderEventGrpCompList orderEventGrpCompList = new OrderEventGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Order Event Grp Comp entries as {@link #noOrderEvents()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = ORDER_EVENT_GRP_COMP_OFFSET + (long) noOrderEvents() * OrderEventGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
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
     * Stop Px
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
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
     * Display Qty
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_QTY_DECIMALS
     */
    public long displayQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_QTY_OFFSET);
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
     * Order Id Sfx
     *
     * @return the value
     */
    public long orderIdSfx() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_SFX_OFFSET) & 0xFFFFFFFFL;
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
     * Bbo Setting
     *
     * @return the value, or null when the protocol declares none for {@link #bboSettingRaw()}
     */
    public BboSetting bboSetting() {
        return BboSetting.get(bboSettingRaw());
    }

    /**
     * Bbo Setting
     *
     * @return the value as it was sent
     */
    public short bboSettingRaw() {
        return (short) (buffer.getByte(offset + BBO_SETTING_OFFSET) & 0xFF);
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
     * Order Event Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOrderEvents()} counts
     */
    public OrderEventGrpCompList orderEventGrpComp() {
        return orderEventGrpCompList.wrap(buffer, offset + ORDER_EVENT_GRP_COMP_OFFSET, (int) noOrderEvents());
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
        builder.append(", stopPx=").append(stopPx());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", cxlQty=").append(cxlQty());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", trdRegTsTimePriority=").append(trdRegTsTimePriority());
        builder.append(", orderIdSfx=").append(orderIdSfx());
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
        ExecRestatementReason execRestatementReason = execRestatementReason();
        if (execRestatementReason == null) {
            builder.append(", execRestatementReason=").append(execRestatementReasonRaw());
        }
        else {
            builder.append(", execRestatementReason=").append(execRestatementReason.name());
        }
        CrossedIndicator crossedIndicator = crossedIndicator();
        if (crossedIndicator == null) {
            builder.append(", crossedIndicator=").append(crossedIndicatorRaw());
        }
        else {
            builder.append(", crossedIndicator=").append(crossedIndicator.name());
        }
        Triggered triggered = triggered();
        if (triggered == null) {
            builder.append(", triggered=").append(triggeredRaw());
        }
        else {
            builder.append(", triggered=").append(triggered.name());
        }
        TransactionDelayIndicator transactionDelayIndicator = transactionDelayIndicator();
        if (transactionDelayIndicator == null) {
            builder.append(", transactionDelayIndicator=").append(transactionDelayIndicatorRaw());
        }
        else {
            builder.append(", transactionDelayIndicator=").append(transactionDelayIndicator.name());
        }
        BboSetting bboSetting = bboSetting();
        if (bboSetting == null) {
            builder.append(", bboSetting=").append(bboSettingRaw());
        }
        else {
            builder.append(", bboSetting=").append(bboSetting.name());
        }
        builder.append(", noOrderEvents=").append(noOrderEvents());
        builder.append(", orderEventGrpComp=[");
        OrderEventGrpCompList entries = orderEventGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
