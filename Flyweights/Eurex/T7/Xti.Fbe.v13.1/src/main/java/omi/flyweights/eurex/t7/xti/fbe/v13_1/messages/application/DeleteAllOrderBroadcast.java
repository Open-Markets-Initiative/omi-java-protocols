package omi.flyweights.eurex.t7.xti.fbe.v13_1.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.ExecInst;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.MassActionReason;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.PartyIdEnteringFirm;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.Side;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.groups.AffectedOrdGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.groups.AffectedOrdGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.groups.AffectedOrderRequestsGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.groups.AffectedOrderRequestsGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.groups.NotAffectedOrdersGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.groups.NotAffectedOrdersGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the DeleteAllOrderBroadcast message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeleteAllOrderBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete All Order Broadcast";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 114;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 2;

    /**
     * Where {@link #notificationIn()} starts, from the message's start.
     */
    public static final int NOTIFICATION_IN_OFFSET = 10;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 18;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 26;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 30;

    /**
     * Where {@link #applMsgId()} starts, from the message's start.
     */
    public static final int APPL_MSG_ID_OFFSET = 32;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 48;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 49;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 50;

    /**
     * Where {@link #massActionReportId()} starts, from the message's start.
     */
    public static final int MASS_ACTION_REPORT_ID_OFFSET = 58;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 66;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 74;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 82;

    /**
     * Where {@link #targetPartyIdSessionId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_SESSION_ID_OFFSET = 86;

    /**
     * Where {@link #targetPartyIdExecutingTrader()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_EXECUTING_TRADER_OFFSET = 90;

    /**
     * Where {@link #partyIdEnteringTrader()} starts, from the message's start.
     */
    public static final int PARTY_ID_ENTERING_TRADER_OFFSET = 94;

    /**
     * Where {@link #noNotAffectedOrders()} starts, from the message's start.
     */
    public static final int NO_NOT_AFFECTED_ORDERS_OFFSET = 98;

    /**
     * Where {@link #noAffectedOrders()} starts, from the message's start.
     */
    public static final int NO_AFFECTED_ORDERS_OFFSET = 100;

    /**
     * Where {@link #noAffectedOrderRequests()} starts, from the message's start.
     */
    public static final int NO_AFFECTED_ORDER_REQUESTS_OFFSET = 102;

    /**
     * Where {@link #partyIdEnteringFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_ENTERING_FIRM_OFFSET = 104;

    /**
     * Where {@link #massActionReason()} starts, from the message's start.
     */
    public static final int MASS_ACTION_REASON_OFFSET = 105;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 106;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 107;

    /**
     * Where {@link #notAffectedOrdersGrpComp()} starts, from the message's start.
     */
    public static final int NOT_AFFECTED_ORDERS_GRP_COMP_OFFSET = 114;

    private final UnsafeBuffer applMsgIdView = new UnsafeBuffer(new byte[0]);

    private final NotAffectedOrdersGrpCompList notAffectedOrdersGrpCompList = new NotAffectedOrdersGrpCompList();

    private final AffectedOrdGrpCompList affectedOrdGrpCompList = new AffectedOrdGrpCompList();

    private final AffectedOrderRequestsGrpCompList affectedOrderRequestsGrpCompList = new AffectedOrderRequestsGrpCompList();

    private int notAffectedOrdersGrpCompStart;

    private int notAffectedOrdersGrpCompCount;

    private int notAffectedOrdersGrpCompStride;

    private int notAffectedOrdersGrpCompEnd;

    private int affectedOrdGrpCompStart;

    private int affectedOrdGrpCompCount;

    private int affectedOrdGrpCompStride;

    private int affectedOrdGrpCompEnd;

    private int affectedOrderRequestsGrpCompStart;

    private int affectedOrderRequestsGrpCompCount;

    private int affectedOrderRequestsGrpCompStride;

    private int affectedOrderRequestsGrpCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeleteAllOrderBroadcast() {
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

        at = NOT_AFFECTED_ORDERS_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noNotAffectedOrders();
        stride = NotAffectedOrdersGrpCompEntry.BYTE_LENGTH;
        notAffectedOrdersGrpCompStart = (int) at;
        notAffectedOrdersGrpCompCount = (int) count;
        notAffectedOrdersGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        notAffectedOrdersGrpCompEnd = (int) at;

        at = notAffectedOrdersGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noAffectedOrders();
        stride = AffectedOrdGrpCompEntry.BYTE_LENGTH;
        affectedOrdGrpCompStart = (int) at;
        affectedOrdGrpCompCount = (int) count;
        affectedOrdGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        affectedOrdGrpCompEnd = (int) at;

        at = affectedOrdGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noAffectedOrderRequests();
        stride = AffectedOrderRequestsGrpCompEntry.BYTE_LENGTH;
        affectedOrderRequestsGrpCompStart = (int) at;
        affectedOrderRequestsGrpCompCount = (int) count;
        affectedOrderRequestsGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        affectedOrderRequestsGrpCompEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Notification In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long notificationIn() {
        return Codec.getLongLE(buffer, offset + NOTIFICATION_IN_OFFSET);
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
     * Appl Sub Id
     *
     * @return the value
     */
    public long applSubId() {
        return Codec.getIntLE(buffer, offset + APPL_SUB_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Appl Resend Flag
     *
     * @return the value, or null when the protocol declares none for {@link #applResendFlagRaw()}
     */
    public ApplResendFlag applResendFlag() {
        return ApplResendFlag.get(applResendFlagRaw());
    }

    /**
     * Appl Resend Flag
     *
     * @return the value as it was sent
     */
    public short applResendFlagRaw() {
        return (short) (buffer.getByte(offset + APPL_RESEND_FLAG_OFFSET) & 0xFF);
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
     * Mass Action Report Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long massActionReportId() {
        return Codec.getLongLE(buffer, offset + MASS_ACTION_REPORT_ID_OFFSET);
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
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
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
     * Target Party Id Session Id
     *
     * @return the value
     */
    public long targetPartyIdSessionId() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Target Party Id Executing Trader
     *
     * @return the value
     */
    public long targetPartyIdExecutingTrader() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Entering Trader
     *
     * @return the value
     */
    public long partyIdEnteringTrader() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_ENTERING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * No Not Affected Orders
     *
     * @return the value
     */
    public int noNotAffectedOrders() {
        return Codec.getShortLE(buffer, offset + NO_NOT_AFFECTED_ORDERS_OFFSET) & 0xFFFF;
    }

    /**
     * No Affected Orders
     *
     * @return the value
     */
    public int noAffectedOrders() {
        return Codec.getShortLE(buffer, offset + NO_AFFECTED_ORDERS_OFFSET) & 0xFFFF;
    }

    /**
     * No Affected Order Requests
     *
     * @return the value
     */
    public int noAffectedOrderRequests() {
        return Codec.getShortLE(buffer, offset + NO_AFFECTED_ORDER_REQUESTS_OFFSET) & 0xFFFF;
    }

    /**
     * Party Id Entering Firm
     *
     * @return the value, or null when the protocol declares none for {@link #partyIdEnteringFirmRaw()}
     */
    public PartyIdEnteringFirm partyIdEnteringFirm() {
        return PartyIdEnteringFirm.get(partyIdEnteringFirmRaw());
    }

    /**
     * Party Id Entering Firm
     *
     * @return the value as it was sent
     */
    public short partyIdEnteringFirmRaw() {
        return (short) (buffer.getByte(offset + PARTY_ID_ENTERING_FIRM_OFFSET) & 0xFF);
    }

    /**
     * Mass Action Reason
     *
     * @return the value, or null when the protocol declares none for {@link #massActionReasonRaw()}
     */
    public MassActionReason massActionReason() {
        return MassActionReason.get(massActionReasonRaw());
    }

    /**
     * Mass Action Reason
     *
     * @return the value as it was sent
     */
    public short massActionReasonRaw() {
        return (short) (buffer.getByte(offset + MASS_ACTION_REASON_OFFSET) & 0xFF);
    }

    /**
     * Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Exec Inst
     *
     * @return the value as it was sent
     */
    public short execInstRaw() {
        return (short) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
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
     * Not Affected Orders Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noNotAffectedOrders()} counts
     */
    public NotAffectedOrdersGrpCompList notAffectedOrdersGrpComp() {
        return notAffectedOrdersGrpCompList.wrap(buffer, offset + notAffectedOrdersGrpCompStart, notAffectedOrdersGrpCompCount);
    }

    /**
     * Affected Ord Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noAffectedOrders()} counts
     */
    public AffectedOrdGrpCompList affectedOrdGrpComp() {
        return affectedOrdGrpCompList.wrap(buffer, offset + affectedOrdGrpCompStart, affectedOrdGrpCompCount);
    }

    /**
     * Affected Order Requests Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noAffectedOrderRequests()} counts
     */
    public AffectedOrderRequestsGrpCompList affectedOrderRequestsGrpComp() {
        return affectedOrderRequestsGrpCompList.wrap(buffer, offset + affectedOrderRequestsGrpCompStart, affectedOrderRequestsGrpCompCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trdRegTsTimeOut=").append(trdRegTsTimeOut());
        builder.append(", notificationIn=").append(notificationIn());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", applSubId=").append(applSubId());
        builder.append(", partitionId=").append(partitionId());
        builder.append(", applMsgId=");
        Codec.appendHex(builder, buffer, offset + APPL_MSG_ID_OFFSET, 16);
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        ApplResendFlag applResendFlag = applResendFlag();
        if (applResendFlag == null) {
            builder.append(", applResendFlag=").append(applResendFlagRaw());
        }
        else {
            builder.append(", applResendFlag=").append(applResendFlag.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", massActionReportId=").append(massActionReportId());
        builder.append(", securityId=").append(securityId());
        builder.append(", price=").append(price());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", targetPartyIdSessionId=").append(targetPartyIdSessionId());
        builder.append(", targetPartyIdExecutingTrader=").append(targetPartyIdExecutingTrader());
        builder.append(", partyIdEnteringTrader=").append(partyIdEnteringTrader());
        builder.append(", noNotAffectedOrders=").append(noNotAffectedOrders());
        builder.append(", noAffectedOrders=").append(noAffectedOrders());
        builder.append(", noAffectedOrderRequests=").append(noAffectedOrderRequests());
        PartyIdEnteringFirm partyIdEnteringFirm = partyIdEnteringFirm();
        if (partyIdEnteringFirm == null) {
            builder.append(", partyIdEnteringFirm=").append(partyIdEnteringFirmRaw());
        }
        else {
            builder.append(", partyIdEnteringFirm=").append(partyIdEnteringFirm.name());
        }
        MassActionReason massActionReason = massActionReason();
        if (massActionReason == null) {
            builder.append(", massActionReason=").append(massActionReasonRaw());
        }
        else {
            builder.append(", massActionReason=").append(massActionReason.name());
        }
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", notAffectedOrdersGrpComp=[");
        NotAffectedOrdersGrpCompList entries = notAffectedOrdersGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", affectedOrdGrpComp=[");
        AffectedOrdGrpCompList entries1 = affectedOrdGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", affectedOrderRequestsGrpComp=[");
        AffectedOrderRequestsGrpCompList entries2 = affectedOrderRequestsGrpComp();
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
