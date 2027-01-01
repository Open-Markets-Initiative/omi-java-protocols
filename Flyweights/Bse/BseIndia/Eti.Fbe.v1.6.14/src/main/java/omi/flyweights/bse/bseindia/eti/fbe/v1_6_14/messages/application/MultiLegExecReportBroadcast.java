package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.AccountType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplId;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplResendFlag;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.LastFragment;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.InstrmntLegExecGrpCompEntry;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.InstrmntLegExecGrpCompList;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.MultiLegFillGrpCompEntry;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.MultiLegFillGrpCompList;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.MultiLegGrpCompEntry;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.MultiLegGrpCompList;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the MultiLegExecReportBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MultiLegExecReportBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Multi Leg Exec Report Broadcast";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 122;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 18;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 22;

    /**
     * Where {@link #applMsgId()} starts, from the message's start.
     */
    public static final int APPL_MSG_ID_OFFSET = 24;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 40;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 41;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 42;

    /**
     * Where {@link #senderLocationId()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_ID_OFFSET = 50;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 58;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 66;

    /**
     * Where {@link #noLegExecs()} starts, from the message's start.
     */
    public static final int NO_LEG_EXECS_OFFSET = 74;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 76;

    /**
     * Where {@link #noOfMultiLeg()} starts, from the message's start.
     */
    public static final int NO_OF_MULTI_LEG_OFFSET = 77;

    /**
     * Where {@link #noOfMultiLegExecs()} starts, from the message's start.
     */
    public static final int NO_OF_MULTI_LEG_EXECS_OFFSET = 78;

    /**
     * Where {@link #algoId()} starts, from the message's start.
     */
    public static final int ALGO_ID_OFFSET = 79;

    /**
     * Where {@link #clientCode()} starts, from the message's start.
     */
    public static final int CLIENT_CODE_OFFSET = 95;

    /**
     * Where {@link #cpCode()} starts, from the message's start.
     */
    public static final int CP_CODE_OFFSET = 107;

    /**
     * Where {@link #multiLegGrpComp()} starts, from the message's start.
     */
    public static final int MULTI_LEG_GRP_COMP_OFFSET = 122;

    private final UnsafeBuffer applMsgIdView = new UnsafeBuffer(new byte[0]);

    private final TextView algoIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clientCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView cpCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final MultiLegGrpCompList multiLegGrpCompList = new MultiLegGrpCompList();

    private final MultiLegFillGrpCompList multiLegFillGrpCompList = new MultiLegFillGrpCompList();

    private final InstrmntLegExecGrpCompList instrmntLegExecGrpCompList = new InstrmntLegExecGrpCompList();

    private int multiLegGrpCompStart;

    private int multiLegGrpCompCount;

    private int multiLegGrpCompStride;

    private int multiLegGrpCompEnd;

    private int multiLegFillGrpCompStart;

    private int multiLegFillGrpCompCount;

    private int multiLegFillGrpCompStride;

    private int multiLegFillGrpCompEnd;

    private int instrmntLegExecGrpCompStart;

    private int instrmntLegExecGrpCompCount;

    private int instrmntLegExecGrpCompStride;

    private int instrmntLegExecGrpCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MultiLegExecReportBroadcast() {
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

        at = MULTI_LEG_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noOfMultiLeg();
        stride = MultiLegGrpCompEntry.BYTE_LENGTH;
        multiLegGrpCompStart = (int) at;
        multiLegGrpCompCount = (int) count;
        multiLegGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        multiLegGrpCompEnd = (int) at;

        at = multiLegGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noOfMultiLegExecs();
        stride = MultiLegFillGrpCompEntry.BYTE_LENGTH;
        multiLegFillGrpCompStart = (int) at;
        multiLegFillGrpCompCount = (int) count;
        multiLegFillGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        multiLegFillGrpCompEnd = (int) at;

        at = multiLegFillGrpCompEnd + 0;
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
     * Sender Location Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long senderLocationId() {
        return Codec.getLongLE(buffer, offset + SENDER_LOCATION_ID_OFFSET);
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
     * Exec Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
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
     * Account Type
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account Type
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * No Of Multi Leg
     *
     * @return the value
     */
    public short noOfMultiLeg() {
        return (short) (buffer.getByte(offset + NO_OF_MULTI_LEG_OFFSET) & 0xFF);
    }

    /**
     * No Of Multi Leg Execs
     *
     * @return the value
     */
    public short noOfMultiLegExecs() {
        return (short) (buffer.getByte(offset + NO_OF_MULTI_LEG_EXECS_OFFSET) & 0xFF);
    }

    /**
     * Algo Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView algoId() {
        return algoIdView.wrap(buffer, offset + ALGO_ID_OFFSET);
    }

    /**
     * Client Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientCode() {
        return clientCodeView.wrap(buffer, offset + CLIENT_CODE_OFFSET);
    }

    /**
     * Cp Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cpCode() {
        return cpCodeView.wrap(buffer, offset + CP_CODE_OFFSET);
    }

    /**
     * Multi Leg Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOfMultiLeg()} counts
     */
    public MultiLegGrpCompList multiLegGrpComp() {
        return multiLegGrpCompList.wrap(buffer, offset + multiLegGrpCompStart, multiLegGrpCompCount);
    }

    /**
     * Multi Leg Fill Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOfMultiLegExecs()} counts
     */
    public MultiLegFillGrpCompList multiLegFillGrpComp() {
        return multiLegFillGrpCompList.wrap(buffer, offset + multiLegFillGrpCompStart, multiLegFillGrpCompCount);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trdRegTsTimeOut=").append(trdRegTsTimeOut());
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
        builder.append(", senderLocationId=").append(Long.toUnsignedString(senderLocationId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", execId=").append(execId());
        builder.append(", noLegExecs=").append(noLegExecs());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        builder.append(", noOfMultiLeg=").append(noOfMultiLeg());
        builder.append(", noOfMultiLegExecs=").append(noOfMultiLegExecs());
        builder.append(", algoId=").append(algoId());
        builder.append(", clientCode=").append(clientCode());
        builder.append(", cpCode=").append(cpCode());
        builder.append(", multiLegGrpComp=[");
        MultiLegGrpCompList entries = multiLegGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", multiLegFillGrpComp=[");
        MultiLegFillGrpCompList entries1 = multiLegFillGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instrmntLegExecGrpComp=[");
        InstrmntLegExecGrpCompList entries2 = instrmntLegExecGrpComp();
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
