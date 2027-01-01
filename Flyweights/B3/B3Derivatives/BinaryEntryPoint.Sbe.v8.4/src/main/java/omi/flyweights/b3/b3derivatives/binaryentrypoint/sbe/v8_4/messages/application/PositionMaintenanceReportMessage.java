package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.AccountType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.ContraryInstructionIndicator;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.PosMaintAction;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.PosMaintStatus;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.PosTransType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.groups.PositionsGroupEntry;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.groups.PositionsGroupList;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.TextView;

/**
 * Represents the PositionMaintenanceReportMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * PositionMaintenanceReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PositionMaintenanceReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Position Maintenance Report Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 101;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 8;

    /**
     * Where {@link #eventIndicator()} starts, from the message's start.
     */
    public static final int EVENT_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #marketSegmentIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OPTIONAL_OFFSET = 17;

    /**
     * Where {@link #posReqIdOptional()} starts, from the message's start.
     */
    public static final int POS_REQ_ID_OPTIONAL_OFFSET = 18;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 26;

    /**
     * Where {@link #posMaintRptId()} starts, from the message's start.
     */
    public static final int POS_MAINT_RPT_ID_OFFSET = 34;

    /**
     * Where {@link #posTransType()} starts, from the message's start.
     */
    public static final int POS_TRANS_TYPE_OFFSET = 42;

    /**
     * Where {@link #posMaintAction()} starts, from the message's start.
     */
    public static final int POS_MAINT_ACTION_OFFSET = 43;

    /**
     * Where {@link #posMaintStatus()} starts, from the message's start.
     */
    public static final int POS_MAINT_STATUS_OFFSET = 44;

    /**
     * Where {@link #tradeIdOptional()} starts, from the message's start.
     */
    public static final int TRADE_ID_OPTIONAL_OFFSET = 45;

    /**
     * Where {@link #origPosReqRefId()} starts, from the message's start.
     */
    public static final int ORIG_POS_REQ_REF_ID_OFFSET = 49;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 57;

    /**
     * Where {@link #clearingBusinessDate()} starts, from the message's start.
     */
    public static final int CLEARING_BUSINESS_DATE_OFFSET = 58;

    /**
     * Where {@link #thresholdAmount()} starts, from the message's start.
     */
    public static final int THRESHOLD_AMOUNT_OFFSET = 60;

    /**
     * The decimal places of {@link #thresholdAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int THRESHOLD_AMOUNT_DECIMALS = 4;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 68;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 76;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 80;

    /**
     * Where {@link #posMaintResult()} starts, from the message's start.
     */
    public static final int POS_MAINT_RESULT_OFFSET = 90;

    /**
     * Where {@link #contraryInstructionIndicator()} starts, from the message's start.
     */
    public static final int CONTRARY_INSTRUCTION_INDICATOR_OFFSET = 94;

    /**
     * Where {@link #positionsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int POSITIONS_GROUPS_BLOCK_LENGTH_OFFSET = 95;

    /**
     * Where {@link #positionsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int POSITIONS_GROUPS_NUM_IN_GROUP_OFFSET = 97;

    /**
     * Where {@link #positionsGroup()} starts, from the message's start.
     */
    public static final int POSITIONS_GROUP_OFFSET = 98;

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView textDataView = new TextView(0, (byte) ' ', false, false);

    private final PositionsGroupList positionsGroupList = new PositionsGroupList();

    private int positionsGroupStart;

    private int positionsGroupCount;

    private int positionsGroupStride;

    private int positionsGroupEnd;

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    private int textDataStart;

    private int textDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PositionMaintenanceReportMessage() {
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

        at = POSITIONS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = positionsGroupsNumInGroup();
        stride = positionsGroupsBlockLength();
        if (stride < PositionsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Position Maintenance Report Message states its Positions Group entries are " + stride + " bytes, fewer than the " + PositionsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        positionsGroupStart = (int) at;
        positionsGroupCount = (int) count;
        positionsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        positionsGroupEnd = (int) at;

        at = positionsGroupEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = deskIdDeskIdLength();
        if (count < 0) {
            throw new DecodeException("Position Maintenance Report Message states a Desk Id Data of " + count + " bytes");
        }
        deskIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        deskIdDataEnd = (int) at;

        at = deskIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = memoMemoLength();
        if (count < 0) {
            throw new DecodeException("Position Maintenance Report Message states a Memo Data of " + count + " bytes");
        }
        memoDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        memoDataEnd = (int) at;

        at = memoDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = textTextLength();
        if (count < 0) {
            throw new DecodeException("Position Maintenance Report Message states a Text Data of " + count + " bytes");
        }
        textDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        textDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * sessionID
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * EventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte eventIndicator() {
        return buffer.getByte(offset + EVENT_INDICATOR_OFFSET);
    }

    /**
     * PossResend
     *
     * @return bit 0 of {@link #eventIndicator()}
     */
    public boolean eventIndicatorPossResend() {
        return (eventIndicator() & 1L) != 0L;
    }

    /**
     * LowPriority
     *
     * @return bit 1 of {@link #eventIndicator()}
     */
    public boolean eventIndicatorLowPriority() {
        return ((eventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #eventIndicator()}
     */
    public int eventIndicatorReserved3To() {
        return (int) ((eventIndicator() >>> 2) & 0x3FL);
    }

    /**
     * marketSegmentID
     *
     * @return the value
     */
    public short marketSegmentIdOptional() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * posReqID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long posReqIdOptional() {
        return Codec.getLongLE(buffer, offset + POS_REQ_ID_OPTIONAL_OFFSET);
    }

    /**
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * posMaintRptID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long posMaintRptId() {
        return Codec.getLongLE(buffer, offset + POS_MAINT_RPT_ID_OFFSET);
    }

    /**
     * posTransType
     *
     * @return the value, or null when the protocol declares none for {@link #posTransTypeRaw()}
     */
    public PosTransType posTransType() {
        return PosTransType.get(posTransTypeRaw());
    }

    /**
     * posTransType
     *
     * @return the value as it was sent
     */
    public short posTransTypeRaw() {
        return (short) (buffer.getByte(offset + POS_TRANS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * posMaintAction
     *
     * @return the value, or null when the protocol declares none for {@link #posMaintActionRaw()}
     */
    public PosMaintAction posMaintAction() {
        return PosMaintAction.get(posMaintActionRaw());
    }

    /**
     * posMaintAction
     *
     * @return the value as it was sent
     */
    public char posMaintActionRaw() {
        return (char) (buffer.getByte(offset + POS_MAINT_ACTION_OFFSET) & 0xFF);
    }

    /**
     * posMaintStatus
     *
     * @return the value, or null when the protocol declares none for {@link #posMaintStatusRaw()}
     */
    public PosMaintStatus posMaintStatus() {
        return PosMaintStatus.get(posMaintStatusRaw());
    }

    /**
     * posMaintStatus
     *
     * @return the value as it was sent
     */
    public char posMaintStatusRaw() {
        return (char) (buffer.getByte(offset + POS_MAINT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * tradeID
     *
     * @return the value
     */
    public long tradeIdOptional() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * origPosReqRefID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origPosReqRefId() {
        return Codec.getLongLE(buffer, offset + ORIG_POS_REQ_REF_ID_OFFSET);
    }

    /**
     * accountType
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * accountType
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * clearingBusinessDate
     *
     * @return the value
     */
    public int clearingBusinessDate() {
        return Codec.getShortLE(buffer, offset + CLEARING_BUSINESS_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * thresholdAmount
     *
     * @return the raw integer, the value times ten to the power of THRESHOLD_AMOUNT_DECIMALS
     */
    public long thresholdAmount() {
        return Codec.getLongLE(buffer, offset + THRESHOLD_AMOUNT_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * account
     *
     * @return the value
     */
    public long account() {
        return Codec.getIntLE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * senderLocation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderLocation() {
        return senderLocationView.wrap(buffer, offset + SENDER_LOCATION_OFFSET);
    }

    /**
     * posMaintResult
     *
     * @return the value
     */
    public long posMaintResult() {
        return Codec.getIntLE(buffer, offset + POS_MAINT_RESULT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * contraryInstructionIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #contraryInstructionIndicatorRaw()}
     */
    public ContraryInstructionIndicator contraryInstructionIndicator() {
        return ContraryInstructionIndicator.get(contraryInstructionIndicatorRaw());
    }

    /**
     * contraryInstructionIndicator
     *
     * @return the value as it was sent
     */
    public short contraryInstructionIndicatorRaw() {
        return (short) (buffer.getByte(offset + CONTRARY_INSTRUCTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int positionsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + POSITIONS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short positionsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + POSITIONS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Length of trading desk identification.
     *
     * @return the value
     */
    public short deskIdDeskIdLength() {
        return (short) (buffer.getByte(offset + offsetOfDeskIdDeskIdLength()) & 0xFF);
    }

    private int offsetOfDeskIdDeskIdLength() {
        return positionsGroupEnd;
    }

    /**
     * Trading desk identification in ASCII format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView deskIdData() {
        return deskIdDataView.wrap(buffer, offset + offsetOfDeskIdData(), deskIdDataEnd - deskIdDataStart);
    }

    private int offsetOfDeskIdData() {
        return positionsGroupEnd + 1;
    }

    /**
     * Length of free format text field defined by client.
     *
     * @return the value
     */
    public short memoMemoLength() {
        return (short) (buffer.getByte(offset + offsetOfMemoMemoLength()) & 0xFF);
    }

    private int offsetOfMemoMemoLength() {
        return deskIdDataEnd;
    }

    /**
     * Free ASCII format text field defined by client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView memoData() {
        return memoDataView.wrap(buffer, offset + offsetOfMemoData(), memoDataEnd - memoDataStart);
    }

    private int offsetOfMemoData() {
        return deskIdDataEnd + 1;
    }

    /**
     * Length of free format text string generated by exchange.
     *
     * @return the value
     */
    public short textTextLength() {
        return (short) (buffer.getByte(offset + offsetOfTextTextLength()) & 0xFF);
    }

    private int offsetOfTextTextLength() {
        return memoDataEnd;
    }

    /**
     * Free ASCII format text string generated by exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView textData() {
        return textDataView.wrap(buffer, offset + offsetOfTextData(), textDataEnd - textDataStart);
    }

    private int offsetOfTextData() {
        return memoDataEnd + 1;
    }

    /**
     * noPositions
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #positionsGroupsNumInGroup()} counts
     */
    public PositionsGroupList positionsGroup() {
        return positionsGroupList.wrap(buffer, offset + positionsGroupStart, positionsGroupCount, positionsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", eventIndicator=").append(eventIndicator());
        builder.append(", marketSegmentIdOptional=").append(marketSegmentIdOptional());
        builder.append(", posReqIdOptional=").append(Long.toUnsignedString(posReqIdOptional()));
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", posMaintRptId=").append(Long.toUnsignedString(posMaintRptId()));
        PosTransType posTransType = posTransType();
        if (posTransType == null) {
            builder.append(", posTransType=").append(posTransTypeRaw());
        }
        else {
            builder.append(", posTransType=").append(posTransType.name());
        }
        PosMaintAction posMaintAction = posMaintAction();
        if (posMaintAction == null) {
            builder.append(", posMaintAction=").append(posMaintActionRaw());
        }
        else {
            builder.append(", posMaintAction=").append(posMaintAction.name());
        }
        PosMaintStatus posMaintStatus = posMaintStatus();
        if (posMaintStatus == null) {
            builder.append(", posMaintStatus=").append(posMaintStatusRaw());
        }
        else {
            builder.append(", posMaintStatus=").append(posMaintStatus.name());
        }
        builder.append(", tradeIdOptional=").append(tradeIdOptional());
        builder.append(", origPosReqRefId=").append(Long.toUnsignedString(origPosReqRefId()));
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        builder.append(", clearingBusinessDate=").append(clearingBusinessDate());
        builder.append(", thresholdAmount=").append(thresholdAmount());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", account=").append(account());
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", posMaintResult=").append(posMaintResult());
        ContraryInstructionIndicator contraryInstructionIndicator = contraryInstructionIndicator();
        if (contraryInstructionIndicator == null) {
            builder.append(", contraryInstructionIndicator=").append(contraryInstructionIndicatorRaw());
        }
        else {
            builder.append(", contraryInstructionIndicator=").append(contraryInstructionIndicator.name());
        }
        builder.append(", positionsGroupsBlockLength=").append(positionsGroupsBlockLength());
        builder.append(", positionsGroupsNumInGroup=").append(positionsGroupsNumInGroup());
        builder.append(", deskIdDeskIdLength=").append(deskIdDeskIdLength());
        builder.append(", deskIdData=").append(deskIdData());
        builder.append(", memoMemoLength=").append(memoMemoLength());
        builder.append(", memoData=").append(memoData());
        builder.append(", textTextLength=").append(textTextLength());
        builder.append(", textData=").append(textData());
        builder.append(", positionsGroup=[");
        PositionsGroupList entries = positionsGroup();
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
