package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.AvgPxIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ClearingAccountType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ClearingTradePriceType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.CmtaGiveupCd;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.CustOrderCapacity;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.CustOrderHandlingInst;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ListUpdateAction;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.SelfMatchPreventionInstruction;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.SplitMsg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.PartyDetailsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.PartyDetailsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.TrdRegPublicationsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.TrdRegPublicationsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the PartyDetailsDefinitionRequestAck message from the iLink3 protocol.
 *
 * <p>
 * Used to respond to the Party Details Definition Request message indicating whether the request has been accepted.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PartyDetailsDefinitionRequestAck extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Party Details Definition Request Ack";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 165;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 4;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 12;

    /**
     * Where {@link #avgPxGroupId()} starts, from the message's start.
     */
    public static final int AVG_PX_GROUP_ID_OFFSET = 87;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 107;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 115;

    /**
     * Where {@link #selfMatchPreventionId()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_ID_OFFSET = 123;

    /**
     * Where {@link #partyDetailRequestStatus()} starts, from the message's start.
     */
    public static final int PARTY_DETAIL_REQUEST_STATUS_OFFSET = 131;

    /**
     * Where {@link #custOrderCapacity()} starts, from the message's start.
     */
    public static final int CUST_ORDER_CAPACITY_OFFSET = 132;

    /**
     * Where {@link #clearingAccountType()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_TYPE_OFFSET = 133;

    /**
     * Where {@link #selfMatchPreventionInstruction()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_INSTRUCTION_OFFSET = 134;

    /**
     * Where {@link #avgPxIndicator()} starts, from the message's start.
     */
    public static final int AVG_PX_INDICATOR_OFFSET = 135;

    /**
     * Where {@link #clearingTradePriceType()} starts, from the message's start.
     */
    public static final int CLEARING_TRADE_PRICE_TYPE_OFFSET = 136;

    /**
     * Where {@link #cmtaGiveupCd()} starts, from the message's start.
     */
    public static final int CMTA_GIVEUP_CD_OFFSET = 137;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 138;

    /**
     * Where {@link #listUpdateAction()} starts, from the message's start.
     */
    public static final int LIST_UPDATE_ACTION_OFFSET = 139;

    /**
     * Where {@link #partyDetailDefinitionStatus()} starts, from the message's start.
     */
    public static final int PARTY_DETAIL_DEFINITION_STATUS_OFFSET = 140;

    /**
     * Where {@link #executor()} starts, from the message's start.
     */
    public static final int EXECUTOR_OFFSET = 141;

    /**
     * Where {@link #idmShortCode()} starts, from the message's start.
     */
    public static final int IDM_SHORT_CODE_OFFSET = 149;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 157;

    /**
     * Where {@link #splitMsg()} starts, from the message's start.
     */
    public static final int SPLIT_MSG_OFFSET = 158;

    /**
     * Where {@link #partyDetailsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_GROUPS_BLOCK_LENGTH_OFFSET = 159;

    /**
     * Where {@link #partyDetailsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_GROUPS_NUM_IN_GROUP_OFFSET = 161;

    /**
     * Where {@link #partyDetailsGroup()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_GROUP_OFFSET = 162;

    private final TextView memoView = new TextView(75, (byte) '\u0000', false, true);

    private final TextView avgPxGroupIdView = new TextView(20, (byte) '\u0000', false, true);

    private final PartyDetailsGroupList partyDetailsGroupList = new PartyDetailsGroupList();

    private final TrdRegPublicationsGroupList trdRegPublicationsGroupList = new TrdRegPublicationsGroupList();

    private int partyDetailsGroupStart;

    private int partyDetailsGroupCount;

    private int partyDetailsGroupStride;

    private int partyDetailsGroupEnd;

    private int trdRegPublicationsGroupStart;

    private int trdRegPublicationsGroupCount;

    private int trdRegPublicationsGroupStride;

    private int trdRegPublicationsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PartyDetailsDefinitionRequestAck() {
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

        at = PARTY_DETAILS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = partyDetailsGroupsNumInGroup();
        stride = partyDetailsGroupsBlockLength();
        if (stride < PartyDetailsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Party Details Definition Request Ack states its Party Details Group entries are " + stride + " bytes, fewer than the " + PartyDetailsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        partyDetailsGroupStart = (int) at;
        partyDetailsGroupCount = (int) count;
        partyDetailsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        partyDetailsGroupEnd = (int) at;

        at = partyDetailsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = trdRegPublicationsGroupsNumInGroup();
        stride = trdRegPublicationsGroupsBlockLength();
        if (stride < TrdRegPublicationsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Party Details Definition Request Ack states its Trd Reg Publications Group entries are " + stride + " bytes, fewer than the " + TrdRegPublicationsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        trdRegPublicationsGroupStart = (int) at;
        trdRegPublicationsGroupCount = (int) count;
        trdRegPublicationsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        trdRegPublicationsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Sequence number as assigned to message
     *
     * @return the value
     */
    public long seqNum() {
        return Codec.getIntLE(buffer, offset + SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Session Identifier defined as type long (uInt64); recommended to use timestamp as number of microseconds since epoch (Jan 1, 1970)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * This general purpose text field could be mapped from iLink to Clearing STP for trades. Not available for use with the short format where PartyDetailsListRequestID not equal to FFFFFFFF. Available for use only with the long format where PartyDetailsListRequestID=FFFFFFFF
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * Used by submitting firm to group trades being allocated into an average price group. The trades in average price group will be used to calculate an average price for the group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView avgPxGroupId() {
        return avgPxGroupIdView.wrap(buffer, offset + AVG_PX_GROUP_ID_OFFSET);
    }

    /**
     * Refers to the ID of the related PartyDetailsDefinitionRequest message which will logically be tied to this message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyDetailsListReqId() {
        return Codec.getLongLE(buffer, offset + PARTY_DETAILS_LIST_REQ_ID_OFFSET);
    }

    /**
     * Time when the message is sent. 64-bit integer expressing the number of nano seconds since midnight January 1, 1970.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeEpoch() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_EPOCH_OFFSET);
    }

    /**
     * Identifies an order or trade that should not be matched to an opposite order or trade if both buy and sell orders for the same asset contain the same SelfMatchPreventionID (2362) and submitted by the same firm
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long selfMatchPreventionId() {
        return Codec.getLongLE(buffer, offset + SELF_MATCH_PREVENTION_ID_OFFSET);
    }

    /**
     * Status of party details definition request
     *
     * @return the value
     */
    public short partyDetailRequestStatus() {
        return (short) (buffer.getByte(offset + PARTY_DETAIL_REQUEST_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Capacity of customer placing the order. Used by futures exchanges to indicate the CTICode (customer type indicator) as required by the US CFTC (Commodity Futures Trading Commission)
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderCapacityRaw()}
     */
    public CustOrderCapacity custOrderCapacity() {
        return CustOrderCapacity.get(custOrderCapacityRaw());
    }

    /**
     * Capacity of customer placing the order. Used by futures exchanges to indicate the CTICode (customer type indicator) as required by the US CFTC (Commodity Futures Trading Commission)
     *
     * @return the value as it was sent
     */
    public short custOrderCapacityRaw() {
        return (short) (buffer.getByte(offset + CUST_ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Designates the account type to be used for the order when submitted to clearing
     *
     * @return the value, or null when the protocol declares none for {@link #clearingAccountTypeRaw()}
     */
    public ClearingAccountType clearingAccountType() {
        return ClearingAccountType.get(clearingAccountTypeRaw());
    }

    /**
     * Designates the account type to be used for the order when submitted to clearing
     *
     * @return the value as it was sent
     */
    public short clearingAccountTypeRaw() {
        return (short) (buffer.getByte(offset + CLEARING_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Used to act upon the outcome when a self-match is detected and an order is prevented from trading against another order with the same SelfMatchPreventionID (Tag 2362). 1=Cancel newest signifies that incoming order is cancelled. 2=Cancel Oldest signifies that the resting order is cancelled. Absence of this field (with Tag 2362) is interpreted as cancel oldest
     *
     * @return the value, or null when the protocol declares none for {@link #selfMatchPreventionInstructionRaw()}
     */
    public SelfMatchPreventionInstruction selfMatchPreventionInstruction() {
        return SelfMatchPreventionInstruction.get(selfMatchPreventionInstructionRaw());
    }

    /**
     * Used to act upon the outcome when a self-match is detected and an order is prevented from trading against another order with the same SelfMatchPreventionID (Tag 2362). 1=Cancel newest signifies that incoming order is cancelled. 2=Cancel Oldest signifies that the resting order is cancelled. Absence of this field (with Tag 2362) is interpreted as cancel oldest
     *
     * @return the value as it was sent
     */
    public char selfMatchPreventionInstructionRaw() {
        return (char) (buffer.getByte(offset + SELF_MATCH_PREVENTION_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Average pricing indicator
     *
     * @return the value, or null when the protocol declares none for {@link #avgPxIndicatorRaw()}
     */
    public AvgPxIndicator avgPxIndicator() {
        return AvgPxIndicator.get(avgPxIndicatorRaw());
    }

    /**
     * Average pricing indicator
     *
     * @return the value as it was sent
     */
    public short avgPxIndicatorRaw() {
        return (short) (buffer.getByte(offset + AVG_PX_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates to recipient whether trade is clearing at execution prices LastPx (tag 31) or alternate clearing price (prior day settlement price)
     *
     * @return the value, or null when the protocol declares none for {@link #clearingTradePriceTypeRaw()}
     */
    public ClearingTradePriceType clearingTradePriceType() {
        return ClearingTradePriceType.get(clearingTradePriceTypeRaw());
    }

    /**
     * Indicates to recipient whether trade is clearing at execution prices LastPx (tag 31) or alternate clearing price (prior day settlement price)
     *
     * @return the value as it was sent
     */
    public short clearingTradePriceTypeRaw() {
        return (short) (buffer.getByte(offset + CLEARING_TRADE_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the order is a give-up or SGX offset. Reject if greater than max length or not containing valid value.
     *
     * @return the value, or null when the protocol declares none for {@link #cmtaGiveupCdRaw()}
     */
    public CmtaGiveupCd cmtaGiveupCd() {
        return CmtaGiveupCd.get(cmtaGiveupCdRaw());
    }

    /**
     * Indicates if the order is a give-up or SGX offset. Reject if greater than max length or not containing valid value.
     *
     * @return the value as it was sent
     */
    public char cmtaGiveupCdRaw() {
        return (char) (buffer.getByte(offset + CMTA_GIVEUP_CD_OFFSET) & 0xFF);
    }

    /**
     * Codes that apply special information that the Broker / Dealer needs to report, as specified by the customer. Defines source of the order
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderHandlingInstRaw()}
     */
    public CustOrderHandlingInst custOrderHandlingInst() {
        return CustOrderHandlingInst.get(custOrderHandlingInstRaw());
    }

    /**
     * Codes that apply special information that the Broker / Dealer needs to report, as specified by the customer. Defines source of the order
     *
     * @return the value as it was sent
     */
    public char custOrderHandlingInstRaw() {
        return (char) (buffer.getByte(offset + CUST_ORDER_HANDLING_INST_OFFSET) & 0xFF);
    }

    /**
     * Indicates if all of the information sent in this message with a unique new PartyDetailsListRequestID is a new addition or deletion of existing information associated with an existing PartyDetailsListRequestID. For PartyDetailsListRequestID=FFFFFFFF this should always be set to A
     *
     * @return the value, or null when the protocol declares none for {@link #listUpdateActionRaw()}
     */
    public ListUpdateAction listUpdateAction() {
        return ListUpdateAction.get(listUpdateActionRaw());
    }

    /**
     * Indicates if all of the information sent in this message with a unique new PartyDetailsListRequestID is a new addition or deletion of existing information associated with an existing PartyDetailsListRequestID. For PartyDetailsListRequestID=FFFFFFFF this should always be set to A
     *
     * @return the value as it was sent
     */
    public char listUpdateActionRaw() {
        return (char) (buffer.getByte(offset + LIST_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Status of party detail definition for one party
     *
     * @return the value
     */
    public short partyDetailDefinitionStatus() {
        return (short) (buffer.getByte(offset + PARTY_DETAIL_DEFINITION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Will be populated with a short code for the person or algo identified in FIX tag 5392 which will be mapped to National ID or Algo at reporting time. Applicable for EU fixed income markets only
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executor() {
        return Codec.getLongLE(buffer, offset + EXECUTOR_OFFSET);
    }

    /**
     * Represents the Investment Decision Maker Short Code. Applicable for EU fixed income markets only
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long idmShortCode() {
        return Codec.getLongLE(buffer, offset + IDM_SHORT_CODE_OFFSET);
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value, or null when the protocol declares none for {@link #possRetransFlagRaw()}
     */
    public PossRetransFlag possRetransFlag() {
        return PossRetransFlag.get(possRetransFlagRaw());
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value as it was sent
     */
    public short possRetransFlagRaw() {
        return (short) (buffer.getByte(offset + POSS_RETRANS_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     *
     * @return the value, or null when the protocol declares none for {@link #splitMsgRaw()}
     */
    public SplitMsg splitMsg() {
        return SplitMsg.get(splitMsgRaw());
    }

    /**
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     *
     * @return the value as it was sent
     */
    public short splitMsgRaw() {
        return (short) (buffer.getByte(offset + SPLIT_MSG_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int partyDetailsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + PARTY_DETAILS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short partyDetailsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + PARTY_DETAILS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int trdRegPublicationsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfTrdRegPublicationsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfTrdRegPublicationsGroupsBlockLength() {
        return partyDetailsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short trdRegPublicationsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfTrdRegPublicationsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfTrdRegPublicationsGroupsNumInGroup() {
        return partyDetailsGroupEnd + 2;
    }

    /**
     * Number of party details. More than one occurrence of the same party role is not allowed and will be rejected
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #partyDetailsGroupsNumInGroup()} counts
     */
    public PartyDetailsGroupList partyDetailsGroup() {
        return partyDetailsGroupList.wrap(buffer, offset + partyDetailsGroupStart, partyDetailsGroupCount, partyDetailsGroupStride);
    }

    /**
     * Number of regulatory publication rules in repeating group. Should always be set to 1 if being used otherwise set to 0
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #trdRegPublicationsGroupsNumInGroup()} counts
     */
    public TrdRegPublicationsGroupList trdRegPublicationsGroup() {
        return trdRegPublicationsGroupList.wrap(buffer, offset + trdRegPublicationsGroupStart, trdRegPublicationsGroupCount, trdRegPublicationsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seqNum=").append(seqNum());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", memo=").append(memo());
        builder.append(", avgPxGroupId=").append(avgPxGroupId());
        builder.append(", partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", selfMatchPreventionId=").append(Long.toUnsignedString(selfMatchPreventionId()));
        builder.append(", partyDetailRequestStatus=").append(partyDetailRequestStatus());
        CustOrderCapacity custOrderCapacity = custOrderCapacity();
        if (custOrderCapacity == null) {
            builder.append(", custOrderCapacity=").append(custOrderCapacityRaw());
        }
        else {
            builder.append(", custOrderCapacity=").append(custOrderCapacity.name());
        }
        ClearingAccountType clearingAccountType = clearingAccountType();
        if (clearingAccountType == null) {
            builder.append(", clearingAccountType=").append(clearingAccountTypeRaw());
        }
        else {
            builder.append(", clearingAccountType=").append(clearingAccountType.name());
        }
        SelfMatchPreventionInstruction selfMatchPreventionInstruction = selfMatchPreventionInstruction();
        if (selfMatchPreventionInstruction == null) {
            builder.append(", selfMatchPreventionInstruction=").append(selfMatchPreventionInstructionRaw());
        }
        else {
            builder.append(", selfMatchPreventionInstruction=").append(selfMatchPreventionInstruction.name());
        }
        AvgPxIndicator avgPxIndicator = avgPxIndicator();
        if (avgPxIndicator == null) {
            builder.append(", avgPxIndicator=").append(avgPxIndicatorRaw());
        }
        else {
            builder.append(", avgPxIndicator=").append(avgPxIndicator.name());
        }
        ClearingTradePriceType clearingTradePriceType = clearingTradePriceType();
        if (clearingTradePriceType == null) {
            builder.append(", clearingTradePriceType=").append(clearingTradePriceTypeRaw());
        }
        else {
            builder.append(", clearingTradePriceType=").append(clearingTradePriceType.name());
        }
        CmtaGiveupCd cmtaGiveupCd = cmtaGiveupCd();
        if (cmtaGiveupCd == null) {
            builder.append(", cmtaGiveupCd=").append(cmtaGiveupCdRaw());
        }
        else {
            builder.append(", cmtaGiveupCd=").append(cmtaGiveupCd.name());
        }
        CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
        if (custOrderHandlingInst == null) {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
        }
        else {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
        }
        ListUpdateAction listUpdateAction = listUpdateAction();
        if (listUpdateAction == null) {
            builder.append(", listUpdateAction=").append(listUpdateActionRaw());
        }
        else {
            builder.append(", listUpdateAction=").append(listUpdateAction.name());
        }
        builder.append(", partyDetailDefinitionStatus=").append(partyDetailDefinitionStatus());
        builder.append(", executor=").append(Long.toUnsignedString(executor()));
        builder.append(", idmShortCode=").append(Long.toUnsignedString(idmShortCode()));
        PossRetransFlag possRetransFlag = possRetransFlag();
        if (possRetransFlag == null) {
            builder.append(", possRetransFlag=").append(possRetransFlagRaw());
        }
        else {
            builder.append(", possRetransFlag=").append(possRetransFlag.name());
        }
        SplitMsg splitMsg = splitMsg();
        if (splitMsg == null) {
            builder.append(", splitMsg=").append(splitMsgRaw());
        }
        else {
            builder.append(", splitMsg=").append(splitMsg.name());
        }
        builder.append(", partyDetailsGroupsBlockLength=").append(partyDetailsGroupsBlockLength());
        builder.append(", partyDetailsGroupsNumInGroup=").append(partyDetailsGroupsNumInGroup());
        builder.append(", trdRegPublicationsGroupsBlockLength=").append(trdRegPublicationsGroupsBlockLength());
        builder.append(", trdRegPublicationsGroupsNumInGroup=").append(trdRegPublicationsGroupsNumInGroup());
        builder.append(", partyDetailsGroup=[");
        PartyDetailsGroupList entries = partyDetailsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", trdRegPublicationsGroup=[");
        TrdRegPublicationsGroupList entries1 = trdRegPublicationsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
