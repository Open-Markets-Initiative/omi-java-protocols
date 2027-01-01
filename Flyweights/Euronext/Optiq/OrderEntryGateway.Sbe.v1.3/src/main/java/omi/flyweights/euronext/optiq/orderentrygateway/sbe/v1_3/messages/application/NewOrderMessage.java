package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.AccountType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.LpRoleOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.OrderType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.Side;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.TimeInForce;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.TradingCapacity;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.groups.FreeTextGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.groups.FreeTextGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.groups.MifidShortCodesGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.groups.MifidShortCodesGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.groups.OrderClearingFieldsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.groups.OrderClearingFieldsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.groups.OrderOptionalFieldsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.groups.OrderOptionalFieldsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.TextView;

/**
 * Represents the NewOrderMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * NewOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 72;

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
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 28;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 32;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 33;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 34;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 35;

    /**
     * Where {@link #orderPx()} starts, from the message's start.
     */
    public static final int ORDER_PX_OFFSET = 36;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 44;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 52;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 56;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 57;

    /**
     * Where {@link #lpRoleOptional()} starts, from the message's start.
     */
    public static final int LP_ROLE_OPTIONAL_OFFSET = 58;

    /**
     * Where {@link #executionInstruction()} starts, from the message's start.
     */
    public static final int EXECUTION_INSTRUCTION_OFFSET = 59;

    /**
     * Where {@link #darkExecutionInstruction()} starts, from the message's start.
     */
    public static final int DARK_EXECUTION_INSTRUCTION_OFFSET = 60;

    /**
     * Where {@link #mifidIndicators()} starts, from the message's start.
     */
    public static final int MIFID_INDICATORS_OFFSET = 61;

    /**
     * Where {@link #stpid()} starts, from the message's start.
     */
    public static final int STPID_OFFSET = 62;

    /**
     * Where {@link #freeTextGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int FREE_TEXT_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 64;

    /**
     * Where {@link #freeTextGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int FREE_TEXT_GROUPS_NUM_IN_GROUP_OFFSET = 65;

    /**
     * Where {@link #freeTextGroup()} starts, from the message's start.
     */
    public static final int FREE_TEXT_GROUP_OFFSET = 66;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final FreeTextGroupList freeTextGroupList = new FreeTextGroupList();

    private final MifidShortCodesGroupList mifidShortCodesGroupList = new MifidShortCodesGroupList();

    private final OrderOptionalFieldsGroupList orderOptionalFieldsGroupList = new OrderOptionalFieldsGroupList();

    private final OrderClearingFieldsGroupList orderClearingFieldsGroupList = new OrderClearingFieldsGroupList();

    private int freeTextGroupStart;

    private int freeTextGroupCount;

    private int freeTextGroupStride;

    private int freeTextGroupEnd;

    private int mifidShortCodesGroupStart;

    private int mifidShortCodesGroupCount;

    private int mifidShortCodesGroupStride;

    private int mifidShortCodesGroupEnd;

    private int orderOptionalFieldsGroupStart;

    private int orderOptionalFieldsGroupCount;

    private int orderOptionalFieldsGroupStride;

    private int orderOptionalFieldsGroupEnd;

    private int orderClearingFieldsGroupStart;

    private int orderClearingFieldsGroupCount;

    private int orderClearingFieldsGroupStride;

    private int orderClearingFieldsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderMessage() {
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

        at = FREE_TEXT_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = freeTextGroupsNumInGroup();
        stride = freeTextGroupsBlockLengthShort();
        if (stride < FreeTextGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Order Message states its Free Text Group entries are " + stride + " bytes, fewer than the " + FreeTextGroupEntry.BYTE_LENGTH + " this library reads");
        }
        freeTextGroupStart = (int) at;
        freeTextGroupCount = (int) count;
        freeTextGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        freeTextGroupEnd = (int) at;

        at = freeTextGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = mifidShortCodesGroupsNumInGroup();
        stride = mifidShortCodesGroupsBlockLengthShort();
        if (stride < MifidShortCodesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Order Message states its Mifid Short Codes Group entries are " + stride + " bytes, fewer than the " + MifidShortCodesGroupEntry.BYTE_LENGTH + " this library reads");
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
        count = orderOptionalFieldsGroupsNumInGroup();
        stride = orderOptionalFieldsGroupsBlockLengthShort();
        if (stride < OrderOptionalFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Order Message states its Order Optional Fields Group entries are " + stride + " bytes, fewer than the " + OrderOptionalFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        orderOptionalFieldsGroupStart = (int) at;
        orderOptionalFieldsGroupCount = (int) count;
        orderOptionalFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        orderOptionalFieldsGroupEnd = (int) at;

        at = orderOptionalFieldsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = orderClearingFieldsGroupsNumInGroup();
        stride = orderClearingFieldsGroupsBlockLengthShort();
        if (stride < OrderClearingFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Order Message states its Order Clearing Fields Group entries are " + stride + " bytes, fewer than the " + OrderClearingFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        orderClearingFieldsGroupStart = (int) at;
        orderClearingFieldsGroupCount = (int) count;
        orderClearingFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        orderClearingFieldsGroupEnd = (int) at;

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
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * orderType
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * orderType
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * orderPx
     *
     * @return the value
     */
    public long orderPx() {
        return Codec.getLongLE(buffer, offset + ORDER_PX_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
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
     * @return the value, or null when the protocol declares none for {@link #lpRoleOptionalRaw()}
     */
    public LpRoleOptional lpRoleOptional() {
        return LpRoleOptional.get(lpRoleOptionalRaw());
    }

    /**
     * lPRole
     *
     * @return the value as it was sent
     */
    public short lpRoleOptionalRaw() {
        return (short) (buffer.getByte(offset + LP_ROLE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * ExecutionInstruction_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte executionInstruction() {
        return buffer.getByte(offset + EXECUTION_INSTRUCTION_OFFSET);
    }

    /**
     * STPRestingOrder
     *
     * @return bit 0 of {@link #executionInstruction()}
     */
    public boolean executionInstructionStpRestingOrder() {
        return (executionInstruction() & 1L) != 0L;
    }

    /**
     * STPIncomingOrder
     *
     * @return bit 1 of {@link #executionInstruction()}
     */
    public boolean executionInstructionStpIncomingOrder() {
        return ((executionInstruction() >>> 1) & 1L) != 0L;
    }

    /**
     * DisclosedQuantityRandomization
     *
     * @return bit 2 of {@link #executionInstruction()}
     */
    public boolean executionInstructionDisclosedQuantityRandomization() {
        return ((executionInstruction() >>> 2) & 1L) != 0L;
    }

    /**
     * DisabledCancelOnDisconnectIndicator
     *
     * @return bit 3 of {@link #executionInstruction()}
     */
    public boolean executionInstructionDisabledCancelOnDisconnectIndicator() {
        return ((executionInstruction() >>> 3) & 1L) != 0L;
    }

    /**
     * RFQAnswer
     *
     * @return bit 4 of {@link #executionInstruction()}
     */
    public boolean executionInstructionRfqAnswer() {
        return ((executionInstruction() >>> 4) & 1L) != 0L;
    }

    /**
     * RFQConfirmation
     *
     * @return bit 5 of {@link #executionInstruction()}
     */
    public boolean executionInstructionRfqConfirmation() {
        return ((executionInstruction() >>> 5) & 1L) != 0L;
    }

    /**
     * 2 reserved bits
     *
     * @return bits 6 through 7 of {@link #executionInstruction()}
     */
    public int executionInstructionReserved7To() {
        return (int) ((executionInstruction() >>> 6) & 0x3L);
    }

    /**
     * DarkExecutionInstruction_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte darkExecutionInstruction() {
        return buffer.getByte(offset + DARK_EXECUTION_INSTRUCTION_OFFSET);
    }

    /**
     * DarkIndicator
     *
     * @return bit 0 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDarkIndicator() {
        return (darkExecutionInstruction() & 1L) != 0L;
    }

    /**
     * DeferredTradeIndicator
     *
     * @return bit 1 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDeferredTradeIndicator() {
        return ((darkExecutionInstruction() >>> 1) & 1L) != 0L;
    }

    /**
     * DisplayedOrderInteraction
     *
     * @return bit 2 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDisplayedOrderInteraction() {
        return ((darkExecutionInstruction() >>> 2) & 1L) != 0L;
    }

    /**
     * SweepOrderIndicator
     *
     * @return bit 3 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionSweepOrderIndicator() {
        return ((darkExecutionInstruction() >>> 3) & 1L) != 0L;
    }

    /**
     * MinimumQuantityType
     *
     * @return bit 4 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionMinimumQuantityType() {
        return ((darkExecutionInstruction() >>> 4) & 1L) != 0L;
    }

    /**
     * 3 reserved bits
     *
     * @return bits 5 through 7 of {@link #darkExecutionInstruction()}
     */
    public int darkExecutionInstructionReserved6To() {
        return (int) ((darkExecutionInstruction() >>> 5) & 0x7L);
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
     * 3 reserved bits
     *
     * @return bits 5 through 7 of {@link #mifidIndicators()}
     */
    public int mifidIndicatorsReserved6To() {
        return (int) ((mifidIndicators() >>> 5) & 0x7L);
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
    public short freeTextGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + FREE_TEXT_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short freeTextGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + FREE_TEXT_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short mifidShortCodesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfMifidShortCodesGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfMifidShortCodesGroupsBlockLengthShort() {
        return freeTextGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short mifidShortCodesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfMifidShortCodesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfMifidShortCodesGroupsNumInGroup() {
        return freeTextGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short orderOptionalFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfOrderOptionalFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfOrderOptionalFieldsGroupsBlockLengthShort() {
        return mifidShortCodesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short orderOptionalFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfOrderOptionalFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfOrderOptionalFieldsGroupsNumInGroup() {
        return mifidShortCodesGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short orderClearingFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfOrderClearingFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfOrderClearingFieldsGroupsBlockLengthShort() {
        return orderOptionalFieldsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short orderClearingFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfOrderClearingFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfOrderClearingFieldsGroupsNumInGroup() {
        return orderOptionalFieldsGroupEnd + 1;
    }

    /**
     * FreeTextSection
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #freeTextGroupsNumInGroup()} counts
     */
    public FreeTextGroupList freeTextGroup() {
        return freeTextGroupList.wrap(buffer, offset + freeTextGroupStart, freeTextGroupCount, freeTextGroupStride);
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
     * OptionalFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #orderOptionalFieldsGroupsNumInGroup()} counts
     */
    public OrderOptionalFieldsGroupList orderOptionalFieldsGroup() {
        return orderOptionalFieldsGroupList.wrap(buffer, offset + orderOptionalFieldsGroupStart, orderOptionalFieldsGroupCount, orderOptionalFieldsGroupStride);
    }

    /**
     * ClearingFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #orderClearingFieldsGroupsNumInGroup()} counts
     */
    public OrderClearingFieldsGroupList orderClearingFieldsGroup() {
        return orderClearingFieldsGroupList.wrap(buffer, offset + orderClearingFieldsGroupStart, orderClearingFieldsGroupCount, orderClearingFieldsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", orderPx=").append(orderPx());
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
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
        LpRoleOptional lpRoleOptional = lpRoleOptional();
        if (lpRoleOptional == null) {
            builder.append(", lpRoleOptional=").append(lpRoleOptionalRaw());
        }
        else {
            builder.append(", lpRoleOptional=").append(lpRoleOptional.name());
        }
        builder.append(", executionInstruction=").append(executionInstruction());
        builder.append(", darkExecutionInstruction=").append(darkExecutionInstruction());
        builder.append(", mifidIndicators=").append(mifidIndicators());
        builder.append(", stpid=").append(stpid());
        builder.append(", freeTextGroupsBlockLengthShort=").append(freeTextGroupsBlockLengthShort());
        builder.append(", freeTextGroupsNumInGroup=").append(freeTextGroupsNumInGroup());
        builder.append(", mifidShortCodesGroupsBlockLengthShort=").append(mifidShortCodesGroupsBlockLengthShort());
        builder.append(", mifidShortCodesGroupsNumInGroup=").append(mifidShortCodesGroupsNumInGroup());
        builder.append(", orderOptionalFieldsGroupsBlockLengthShort=").append(orderOptionalFieldsGroupsBlockLengthShort());
        builder.append(", orderOptionalFieldsGroupsNumInGroup=").append(orderOptionalFieldsGroupsNumInGroup());
        builder.append(", orderClearingFieldsGroupsBlockLengthShort=").append(orderClearingFieldsGroupsBlockLengthShort());
        builder.append(", orderClearingFieldsGroupsNumInGroup=").append(orderClearingFieldsGroupsNumInGroup());
        builder.append(", freeTextGroup=[");
        FreeTextGroupList entries = freeTextGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", mifidShortCodesGroup=[");
        MifidShortCodesGroupList entries1 = mifidShortCodesGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", orderOptionalFieldsGroup=[");
        OrderOptionalFieldsGroupList entries2 = orderOptionalFieldsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", orderClearingFieldsGroup=[");
        OrderClearingFieldsGroupList entries3 = orderClearingFieldsGroup();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
