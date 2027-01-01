package omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.AffectedOrdGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.AffectedOrdGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.AffectedOrderRequestsGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.AffectedOrderRequestsGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.NotAffectedOrdersGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.NotAffectedOrdersGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the DeleteAllOrderResponse message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeleteAllOrderResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete All Order Response";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 82;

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
     * Where {@link #massActionReportId()} starts, from the message's start.
     */
    public static final int MASS_ACTION_REPORT_ID_OFFSET = 66;

    /**
     * Where {@link #noNotAffectedOrders()} starts, from the message's start.
     */
    public static final int NO_NOT_AFFECTED_ORDERS_OFFSET = 74;

    /**
     * Where {@link #noAffectedOrders()} starts, from the message's start.
     */
    public static final int NO_AFFECTED_ORDERS_OFFSET = 76;

    /**
     * Where {@link #noAffectedOrderRequests()} starts, from the message's start.
     */
    public static final int NO_AFFECTED_ORDER_REQUESTS_OFFSET = 78;

    /**
     * Where {@link #notAffectedOrdersGrpComp()} starts, from the message's start.
     */
    public static final int NOT_AFFECTED_ORDERS_GRP_COMP_OFFSET = 82;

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
    public DeleteAllOrderResponse() {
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
     * Mass Action Report Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long massActionReportId() {
        return Codec.getLongLE(buffer, offset + MASS_ACTION_REPORT_ID_OFFSET);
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
        builder.append(", massActionReportId=").append(massActionReportId());
        builder.append(", noNotAffectedOrders=").append(noNotAffectedOrders());
        builder.append(", noAffectedOrders=").append(noAffectedOrders());
        builder.append(", noAffectedOrderRequests=").append(noAffectedOrderRequests());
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
