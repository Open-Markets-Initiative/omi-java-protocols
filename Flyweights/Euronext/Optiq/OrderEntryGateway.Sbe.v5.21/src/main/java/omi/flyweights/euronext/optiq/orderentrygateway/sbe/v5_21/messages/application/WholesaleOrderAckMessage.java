package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.enums.ResponseType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.enums.StrategyCodeOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.enums.WholesaleSide;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.enums.WholesaleTradeType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.groups.WholesaleAckClearingGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.groups.WholesaleAckClearingGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.groups.WholesaleAckLegsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.groups.WholesaleAckLegsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_21.types.TextView;

/**
 * Represents the WholesaleOrderAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * WholesaleOrderAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WholesaleOrderAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Wholesale Order Ack Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 117;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTimeOptional()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #oegInFromMember()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_MEMBER_OFFSET = 20;

    /**
     * Where {@link #oegOutTimeToMe()} starts, from the message's start.
     */
    public static final int OEG_OUT_TIME_TO_ME_OFFSET = 28;

    /**
     * Where {@link #bookInOptional()} starts, from the message's start.
     */
    public static final int BOOK_IN_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #bookOutTimeOptional()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OPTIONAL_OFFSET = 44;

    /**
     * Where {@link #oegInFromMeOptional()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OPTIONAL_OFFSET = 52;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 60;

    /**
     * Where {@link #clientOrderIdOptional()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OPTIONAL_OFFSET = 68;

    /**
     * Where {@link #contractSymbolIndex()} starts, from the message's start.
     */
    public static final int CONTRACT_SYMBOL_INDEX_OFFSET = 76;

    /**
     * Where {@link #wholesaleTradeType()} starts, from the message's start.
     */
    public static final int WHOLESALE_TRADE_TYPE_OFFSET = 80;

    /**
     * Where {@link #lisTransactionId()} starts, from the message's start.
     */
    public static final int LIS_TRANSACTION_ID_OFFSET = 81;

    /**
     * Where {@link #strategyCodeOptional()} starts, from the message's start.
     */
    public static final int STRATEGY_CODE_OPTIONAL_OFFSET = 85;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 86;

    /**
     * Where {@link #quantityOptional()} starts, from the message's start.
     */
    public static final int QUANTITY_OPTIONAL_OFFSET = 94;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 102;

    /**
     * Where {@link #mifidIndicators()} starts, from the message's start.
     */
    public static final int MIFID_INDICATORS_OFFSET = 106;

    /**
     * Where {@link #wholesaleSide()} starts, from the message's start.
     */
    public static final int WHOLESALE_SIDE_OFFSET = 107;

    /**
     * Where {@link #escbMembership()} starts, from the message's start.
     */
    public static final int ESCB_MEMBERSHIP_OFFSET = 108;

    /**
     * Where {@link #responseType()} starts, from the message's start.
     */
    public static final int RESPONSE_TYPE_OFFSET = 109;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 110;

    /**
     * Where {@link #ackQualifiers()} starts, from the message's start.
     */
    public static final int ACK_QUALIFIERS_OFFSET = 112;

    /**
     * Where {@link #wholesaleAckLegsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int WHOLESALE_ACK_LEGS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 113;

    /**
     * Where {@link #wholesaleAckLegsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int WHOLESALE_ACK_LEGS_GROUPS_NUM_IN_GROUP_OFFSET = 114;

    /**
     * Where {@link #wholesaleAckLegsGroup()} starts, from the message's start.
     */
    public static final int WHOLESALE_ACK_LEGS_GROUP_OFFSET = 115;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final WholesaleAckLegsGroupList wholesaleAckLegsGroupList = new WholesaleAckLegsGroupList();

    private final WholesaleAckClearingGroupList wholesaleAckClearingGroupList = new WholesaleAckClearingGroupList();

    private int wholesaleAckLegsGroupStart;

    private int wholesaleAckLegsGroupCount;

    private int wholesaleAckLegsGroupStride;

    private int wholesaleAckLegsGroupEnd;

    private int wholesaleAckClearingGroupStart;

    private int wholesaleAckClearingGroupCount;

    private int wholesaleAckClearingGroupStride;

    private int wholesaleAckClearingGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WholesaleOrderAckMessage() {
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

        at = WHOLESALE_ACK_LEGS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = wholesaleAckLegsGroupsNumInGroup();
        stride = wholesaleAckLegsGroupsBlockLengthShort();
        if (stride < WholesaleAckLegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Wholesale Order Ack Message states its Wholesale Ack Legs Group entries are " + stride + " bytes, fewer than the " + WholesaleAckLegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        wholesaleAckLegsGroupStart = (int) at;
        wholesaleAckLegsGroupCount = (int) count;
        wholesaleAckLegsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        wholesaleAckLegsGroupEnd = (int) at;

        at = wholesaleAckLegsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = wholesaleAckClearingGroupsNumInGroup();
        stride = wholesaleAckClearingGroupsBlockLengthShort();
        if (stride < WholesaleAckClearingGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Wholesale Order Ack Message states its Wholesale Ack Clearing Group entries are " + stride + " bytes, fewer than the " + WholesaleAckClearingGroupEntry.BYTE_LENGTH + " this library reads");
        }
        wholesaleAckClearingGroupStart = (int) at;
        wholesaleAckClearingGroupCount = (int) count;
        wholesaleAckClearingGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        wholesaleAckClearingGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeOptional() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegInFromMember() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_MEMBER_OFFSET);
    }

    /**
     * oEGOUTTimeToME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegOutTimeToMe() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TIME_TO_ME_OFFSET);
    }

    /**
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookInOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OPTIONAL_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookOutTimeOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegInFromMeOptional() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_ME_OPTIONAL_OFFSET);
    }

    /**
     * oEGOUTToMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegOutToMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderIdOptional() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * contractSymbolIndex
     *
     * @return the value
     */
    public long contractSymbolIndex() {
        return Codec.getIntLE(buffer, offset + CONTRACT_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * wholesaleTradeType
     *
     * @return the value, or null when the protocol declares none for {@link #wholesaleTradeTypeRaw()}
     */
    public WholesaleTradeType wholesaleTradeType() {
        return WholesaleTradeType.get(wholesaleTradeTypeRaw());
    }

    /**
     * wholesaleTradeType
     *
     * @return the value as it was sent
     */
    public short wholesaleTradeTypeRaw() {
        return (short) (buffer.getByte(offset + WHOLESALE_TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * lISTransactionID
     *
     * @return the value
     */
    public long lisTransactionId() {
        return Codec.getIntLE(buffer, offset + LIS_TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * strategyCode
     *
     * @return the value, or null when the protocol declares none for {@link #strategyCodeOptionalRaw()}
     */
    public StrategyCodeOptional strategyCodeOptional() {
        return StrategyCodeOptional.get(strategyCodeOptionalRaw());
    }

    /**
     * strategyCode
     *
     * @return the value as it was sent
     */
    public char strategyCodeOptionalRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_CODE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * price
     *
     * @return the value
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantityOptional() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OPTIONAL_OFFSET);
    }

    /**
     * executionWithinFirmShortCode
     *
     * @return the value
     */
    public int executionWithinFirmShortCode() {
        return Codec.getIntLE(buffer, offset + EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte mifidIndicators() {
        return buffer.getByte(offset + MIFID_INDICATORS_OFFSET);
    }

    /**
     * DEAIndicator
     *
     * @return bit 0 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsDeaIndicator() {
        return (mifidIndicators() & 1L) != 0L;
    }

    /**
     * InvestmentAlgoIndicator
     *
     * @return bit 1 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsInvestmentAlgoIndicator() {
        return ((mifidIndicators() >>> 1) & 1L) != 0L;
    }

    /**
     * ExecutionAlgoIndicator
     *
     * @return bit 2 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsExecutionAlgoIndicator() {
        return ((mifidIndicators() >>> 2) & 1L) != 0L;
    }

    /**
     * CommodityDerivativeIndicator
     *
     * @return bit 3 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsCommodityDerivativeIndicator() {
        return ((mifidIndicators() >>> 3) & 1L) != 0L;
    }

    /**
     * DeferralIndicator
     *
     * @return bit 4 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsDeferralIndicator() {
        return ((mifidIndicators() >>> 4) & 1L) != 0L;
    }

    /**
     * FRMARAMPLP
     *
     * @return bit 5 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsFrmaramplp() {
        return ((mifidIndicators() >>> 5) & 1L) != 0L;
    }

    /**
     * 2 reserved bits
     *
     * @return bits 6 through 7 of {@link #mifidIndicators()}
     */
    public int mifidIndicatorsReserved7To() {
        return (int) ((mifidIndicators() >>> 6) & 0x3L);
    }

    /**
     * wholesaleSide
     *
     * @return the value, or null when the protocol declares none for {@link #wholesaleSideRaw()}
     */
    public WholesaleSide wholesaleSide() {
        return WholesaleSide.get(wholesaleSideRaw());
    }

    /**
     * wholesaleSide
     *
     * @return the value as it was sent
     */
    public short wholesaleSideRaw() {
        return (short) (buffer.getByte(offset + WHOLESALE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * eSCBMembership
     *
     * @return the value
     */
    public short escbMembership() {
        return (short) (buffer.getByte(offset + ESCB_MEMBERSHIP_OFFSET) & 0xFF);
    }

    /**
     * responseType
     *
     * @return the value, or null when the protocol declares none for {@link #responseTypeRaw()}
     */
    public ResponseType responseType() {
        return ResponseType.get(responseTypeRaw());
    }

    /**
     * responseType
     *
     * @return the value as it was sent
     */
    public short responseTypeRaw() {
        return (short) (buffer.getByte(offset + RESPONSE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * errorCode
     *
     * @return the value
     */
    public int errorCode() {
        return Codec.getShortLE(buffer, offset + ERROR_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * AckQualifiers_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte ackQualifiers() {
        return buffer.getByte(offset + ACK_QUALIFIERS_OFFSET);
    }

    /**
     * DarkIndicator
     *
     * @return bit 0 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersDarkIndicator() {
        return (ackQualifiers() & 1L) != 0L;
    }

    /**
     * QueueIndicator
     *
     * @return bit 1 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersQueueIndicator() {
        return ((ackQualifiers() >>> 1) & 1L) != 0L;
    }

    /**
     * RequestWithClientOrderID
     *
     * @return bit 2 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersRequestWithClientOrderId() {
        return ((ackQualifiers() >>> 2) & 1L) != 0L;
    }

    /**
     * UseOfCrossPartition
     *
     * @return bit 3 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersUseOfCrossPartition() {
        return ((ackQualifiers() >>> 3) & 1L) != 0L;
    }

    /**
     * Internal1
     *
     * @return bit 4 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersInternal1() {
        return ((ackQualifiers() >>> 4) & 1L) != 0L;
    }

    /**
     * Internal2
     *
     * @return bit 5 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersInternal2() {
        return ((ackQualifiers() >>> 5) & 1L) != 0L;
    }

    /**
     * ExecutionUponEntryFlagEnabled
     *
     * @return bit 6 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersExecutionUponEntryFlagEnabled() {
        return ((ackQualifiers() >>> 6) & 1L) != 0L;
    }

    /**
     * ExecutedUponEntryFlag
     *
     * @return bit 7 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersExecutedUponEntryFlag() {
        return ((ackQualifiers() >>> 7) & 1L) != 0L;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short wholesaleAckLegsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + WHOLESALE_ACK_LEGS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short wholesaleAckLegsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + WHOLESALE_ACK_LEGS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short wholesaleAckClearingGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfWholesaleAckClearingGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfWholesaleAckClearingGroupsBlockLengthShort() {
        return wholesaleAckLegsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short wholesaleAckClearingGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfWholesaleAckClearingGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfWholesaleAckClearingGroupsNumInGroup() {
        return wholesaleAckLegsGroupEnd + 1;
    }

    /**
     * WholesaleAckLegsRep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #wholesaleAckLegsGroupsNumInGroup()} counts
     */
    public WholesaleAckLegsGroupList wholesaleAckLegsGroup() {
        return wholesaleAckLegsGroupList.wrap(buffer, offset + wholesaleAckLegsGroupStart, wholesaleAckLegsGroupCount, wholesaleAckLegsGroupStride);
    }

    /**
     * WholesaleAckClearingRep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #wholesaleAckClearingGroupsNumInGroup()} counts
     */
    public WholesaleAckClearingGroupList wholesaleAckClearingGroup() {
        return wholesaleAckClearingGroupList.wrap(buffer, offset + wholesaleAckClearingGroupStart, wholesaleAckClearingGroupCount, wholesaleAckClearingGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTimeOptional=").append(sendingTimeOptional());
        builder.append(", oegInFromMember=").append(oegInFromMember());
        builder.append(", oegOutTimeToMe=").append(oegOutTimeToMe());
        builder.append(", bookInOptional=").append(bookInOptional());
        builder.append(", bookOutTimeOptional=").append(bookOutTimeOptional());
        builder.append(", oegInFromMeOptional=").append(oegInFromMeOptional());
        builder.append(", oegOutToMemberOptional=").append(oegOutToMemberOptional());
        builder.append(", clientOrderIdOptional=").append(clientOrderIdOptional());
        builder.append(", contractSymbolIndex=").append(contractSymbolIndex());
        WholesaleTradeType wholesaleTradeType = wholesaleTradeType();
        if (wholesaleTradeType == null) {
            builder.append(", wholesaleTradeType=").append(wholesaleTradeTypeRaw());
        }
        else {
            builder.append(", wholesaleTradeType=").append(wholesaleTradeType.name());
        }
        builder.append(", lisTransactionId=").append(lisTransactionId());
        StrategyCodeOptional strategyCodeOptional = strategyCodeOptional();
        if (strategyCodeOptional == null) {
            builder.append(", strategyCodeOptional=").append(strategyCodeOptionalRaw());
        }
        else {
            builder.append(", strategyCodeOptional=").append(strategyCodeOptional.name());
        }
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", quantityOptional=").append(Long.toUnsignedString(quantityOptional()));
        builder.append(", executionWithinFirmShortCode=").append(executionWithinFirmShortCode());
        builder.append(", mifidIndicators=").append(mifidIndicators());
        WholesaleSide wholesaleSide = wholesaleSide();
        if (wholesaleSide == null) {
            builder.append(", wholesaleSide=").append(wholesaleSideRaw());
        }
        else {
            builder.append(", wholesaleSide=").append(wholesaleSide.name());
        }
        builder.append(", escbMembership=").append(escbMembership());
        ResponseType responseType = responseType();
        if (responseType == null) {
            builder.append(", responseType=").append(responseTypeRaw());
        }
        else {
            builder.append(", responseType=").append(responseType.name());
        }
        builder.append(", errorCode=").append(errorCode());
        builder.append(", ackQualifiers=").append(ackQualifiers());
        builder.append(", wholesaleAckLegsGroupsBlockLengthShort=").append(wholesaleAckLegsGroupsBlockLengthShort());
        builder.append(", wholesaleAckLegsGroupsNumInGroup=").append(wholesaleAckLegsGroupsNumInGroup());
        builder.append(", wholesaleAckClearingGroupsBlockLengthShort=").append(wholesaleAckClearingGroupsBlockLengthShort());
        builder.append(", wholesaleAckClearingGroupsNumInGroup=").append(wholesaleAckClearingGroupsNumInGroup());
        builder.append(", wholesaleAckLegsGroup=[");
        WholesaleAckLegsGroupList entries = wholesaleAckLegsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", wholesaleAckClearingGroup=[");
        WholesaleAckClearingGroupList entries1 = wholesaleAckClearingGroup();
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
