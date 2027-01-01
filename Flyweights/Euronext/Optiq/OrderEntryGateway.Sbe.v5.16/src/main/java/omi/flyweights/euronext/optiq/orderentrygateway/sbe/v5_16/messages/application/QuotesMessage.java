package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.enums.AccountType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.enums.LpRole;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.enums.TradingCapacity;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.groups.ClearingDatasetGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.groups.ClearingDatasetGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.groups.MifidShortCodesGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.groups.MifidShortCodesGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.groups.QuotesRepGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.groups.QuotesRepGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.TextView;

/**
 * Represents the QuotesMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * QuotesMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuotesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quotes Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 46;

    /**
     * Where {@link #clMsgSeqNum()} starts, from the message's start.
     */
    public static final int CL_MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 12;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 28;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 32;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 33;

    /**
     * Where {@link #lpRole()} starts, from the message's start.
     */
    public static final int LP_ROLE_OFFSET = 34;

    /**
     * Where {@link #mifidIndicators()} starts, from the message's start.
     */
    public static final int MIFID_INDICATORS_OFFSET = 35;

    /**
     * Where {@link #rfeAnswer()} starts, from the message's start.
     */
    public static final int RFE_ANSWER_OFFSET = 36;

    /**
     * Where {@link #executionInstructionOptional()} starts, from the message's start.
     */
    public static final int EXECUTION_INSTRUCTION_OPTIONAL_OFFSET = 37;

    /**
     * Where {@link #stpid()} starts, from the message's start.
     */
    public static final int STPID_OFFSET = 38;

    /**
     * Where {@link #mifidShortCodesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int MIFID_SHORT_CODES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 40;

    /**
     * Where {@link #mifidShortCodesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MIFID_SHORT_CODES_GROUPS_NUM_IN_GROUP_OFFSET = 41;

    /**
     * Where {@link #mifidShortCodesGroup()} starts, from the message's start.
     */
    public static final int MIFID_SHORT_CODES_GROUP_OFFSET = 42;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final MifidShortCodesGroupList mifidShortCodesGroupList = new MifidShortCodesGroupList();

    private final ClearingDatasetGroupList clearingDatasetGroupList = new ClearingDatasetGroupList();

    private final QuotesRepGroupList quotesRepGroupList = new QuotesRepGroupList();

    private int mifidShortCodesGroupStart;

    private int mifidShortCodesGroupCount;

    private int mifidShortCodesGroupStride;

    private int mifidShortCodesGroupEnd;

    private int clearingDatasetGroupStart;

    private int clearingDatasetGroupCount;

    private int clearingDatasetGroupStride;

    private int clearingDatasetGroupEnd;

    private int quotesRepGroupStart;

    private int quotesRepGroupCount;

    private int quotesRepGroupStride;

    private int quotesRepGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuotesMessage() {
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

        at = MIFID_SHORT_CODES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = mifidShortCodesGroupsNumInGroup();
        stride = mifidShortCodesGroupsBlockLengthShort();
        if (stride < MifidShortCodesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quotes Message states its Mifid Short Codes Group entries are " + stride + " bytes, fewer than the " + MifidShortCodesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        mifidShortCodesGroupStart = (int) at;
        mifidShortCodesGroupCount = (int) count;
        mifidShortCodesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mifidShortCodesGroupEnd = (int) at;

        at = mifidShortCodesGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = clearingDatasetGroupsNumInGroup();
        stride = clearingDatasetGroupsBlockLengthShort();
        if (stride < ClearingDatasetGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quotes Message states its Clearing Dataset Group entries are " + stride + " bytes, fewer than the " + ClearingDatasetGroupEntry.BYTE_LENGTH + " this library reads");
        }
        clearingDatasetGroupStart = (int) at;
        clearingDatasetGroupCount = (int) count;
        clearingDatasetGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        clearingDatasetGroupEnd = (int) at;

        at = clearingDatasetGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = quotesRepGroupsNumInGroup();
        stride = quotesRepGroupsBlockLengthShort();
        if (stride < QuotesRepGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quotes Message states its Quotes Rep Group entries are " + stride + " bytes, fewer than the " + QuotesRepGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quotesRepGroupStart = (int) at;
        quotesRepGroupCount = (int) count;
        quotesRepGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quotesRepGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * clMsgSeqNum
     *
     * @return the value
     */
    public long clMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + CL_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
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
     * tradingCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * tradingCapacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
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
     * lPRole
     *
     * @return the value, or null when the protocol declares none for {@link #lpRoleRaw()}
     */
    public LpRole lpRole() {
        return LpRole.get(lpRoleRaw());
    }

    /**
     * lPRole
     *
     * @return the value as it was sent
     */
    public short lpRoleRaw() {
        return (short) (buffer.getByte(offset + LP_ROLE_OFFSET) & 0xFF);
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
     * rFEAnswer
     *
     * @return the value
     */
    public short rfeAnswer() {
        return (short) (buffer.getByte(offset + RFE_ANSWER_OFFSET) & 0xFF);
    }

    /**
     * ExecutionInstruction_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte executionInstructionOptional() {
        return buffer.getByte(offset + EXECUTION_INSTRUCTION_OPTIONAL_OFFSET);
    }

    /**
     * STPRestingOrder
     *
     * @return bit 0 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalStpRestingOrder() {
        return (executionInstructionOptional() & 1L) != 0L;
    }

    /**
     * STPIncomingOrder
     *
     * @return bit 1 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalStpIncomingOrder() {
        return ((executionInstructionOptional() >>> 1) & 1L) != 0L;
    }

    /**
     * DisclosedQuantityRandomization
     *
     * @return bit 2 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalDisclosedQuantityRandomization() {
        return ((executionInstructionOptional() >>> 2) & 1L) != 0L;
    }

    /**
     * DisabledCancelOnDisconnectIndicator
     *
     * @return bit 3 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalDisabledCancelOnDisconnectIndicator() {
        return ((executionInstructionOptional() >>> 3) & 1L) != 0L;
    }

    /**
     * RFQAnswer
     *
     * @return bit 4 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalRfqAnswer() {
        return ((executionInstructionOptional() >>> 4) & 1L) != 0L;
    }

    /**
     * RFQConfirmation
     *
     * @return bit 5 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalRfqConfirmation() {
        return ((executionInstructionOptional() >>> 5) & 1L) != 0L;
    }

    /**
     * ConditionalOrder
     *
     * @return bit 6 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalConditionalOrder() {
        return ((executionInstructionOptional() >>> 6) & 1L) != 0L;
    }

    /**
     * STPBothOrders
     *
     * @return bit 7 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalStpBothOrders() {
        return ((executionInstructionOptional() >>> 7) & 1L) != 0L;
    }

    /**
     * sTPID
     *
     * @return the value
     */
    public int stpid() {
        return Codec.getShortLE(buffer, offset + STPID_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short mifidShortCodesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + MIFID_SHORT_CODES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short mifidShortCodesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + MIFID_SHORT_CODES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short clearingDatasetGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfClearingDatasetGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfClearingDatasetGroupsBlockLengthShort() {
        return mifidShortCodesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short clearingDatasetGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfClearingDatasetGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfClearingDatasetGroupsNumInGroup() {
        return mifidShortCodesGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short quotesRepGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfQuotesRepGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfQuotesRepGroupsBlockLengthShort() {
        return clearingDatasetGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short quotesRepGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfQuotesRepGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfQuotesRepGroupsNumInGroup() {
        return clearingDatasetGroupEnd + 1;
    }

    /**
     * MiFIDShortcodes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #mifidShortCodesGroupsNumInGroup()} counts
     */
    public MifidShortCodesGroupList mifidShortCodesGroup() {
        return mifidShortCodesGroupList.wrap(buffer, offset + mifidShortCodesGroupStart, mifidShortCodesGroupCount, mifidShortCodesGroupStride);
    }

    /**
     * ClearingDataset
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #clearingDatasetGroupsNumInGroup()} counts
     */
    public ClearingDatasetGroupList clearingDatasetGroup() {
        return clearingDatasetGroupList.wrap(buffer, offset + clearingDatasetGroupStart, clearingDatasetGroupCount, clearingDatasetGroupStride);
    }

    /**
     * QuotesRep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quotesRepGroupsNumInGroup()} counts
     */
    public QuotesRepGroupList quotesRepGroup() {
        return quotesRepGroupList.wrap(buffer, offset + quotesRepGroupStart, quotesRepGroupCount, quotesRepGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", executionWithinFirmShortCode=").append(executionWithinFirmShortCode());
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        LpRole lpRole = lpRole();
        if (lpRole == null) {
            builder.append(", lpRole=").append(lpRoleRaw());
        }
        else {
            builder.append(", lpRole=").append(lpRole.name());
        }
        builder.append(", mifidIndicators=").append(mifidIndicators());
        builder.append(", rfeAnswer=").append(rfeAnswer());
        builder.append(", executionInstructionOptional=").append(executionInstructionOptional());
        builder.append(", stpid=").append(stpid());
        builder.append(", mifidShortCodesGroupsBlockLengthShort=").append(mifidShortCodesGroupsBlockLengthShort());
        builder.append(", mifidShortCodesGroupsNumInGroup=").append(mifidShortCodesGroupsNumInGroup());
        builder.append(", clearingDatasetGroupsBlockLengthShort=").append(clearingDatasetGroupsBlockLengthShort());
        builder.append(", clearingDatasetGroupsNumInGroup=").append(clearingDatasetGroupsNumInGroup());
        builder.append(", quotesRepGroupsBlockLengthShort=").append(quotesRepGroupsBlockLengthShort());
        builder.append(", quotesRepGroupsNumInGroup=").append(quotesRepGroupsNumInGroup());
        builder.append(", mifidShortCodesGroup=[");
        MifidShortCodesGroupList entries = mifidShortCodesGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", clearingDatasetGroup=[");
        ClearingDatasetGroupList entries1 = clearingDatasetGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", quotesRepGroup=[");
        QuotesRepGroupList entries2 = quotesRepGroup();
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
