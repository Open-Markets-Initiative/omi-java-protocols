package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.AccountTypeInternal;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.AckPhase;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.AckType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.CollarRejType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.CounterpartyReasonType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.ExecutionPhaseOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.KillReason;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.LpRoleOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.OrderEventType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.OrderSide;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.OrderSweepReason;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.OrderType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.RejectionOrigin;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.TimeInForce;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.TradeType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.WholesaleTradeType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderAdditionalInfosGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderAdditionalInfosGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderClearingFieldsGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderClearingFieldsGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderCommercialFieldsGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderCommercialFieldsGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderExtendedClearingAccountGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderExtendedClearingAccountGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderFreeTextSectionGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderFreeTextSectionGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderModifiableCommercialInvestorFieldGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderModifiableCommercialInvestorFieldGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderNonModifiableCommercialInvestorFieldGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderNonModifiableCommercialInvestorFieldGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderNonModifiableOptFieldsGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderNonModifiableOptFieldsGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderOptionalFieldsDerivativesGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderOptionalFieldsDerivativesGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderOptionalFieldsGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderOptionalFieldsGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderStrategyFieldsGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.LongOrderStrategyFieldsGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.ModifiableShortCodesGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.ModifiableShortCodesGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.NonModifiableShortCodesGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.NonModifiableShortCodesGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.ShortCodesDetailsModifiableGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.ShortCodesDetailsModifiableGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.ShortCodesDetailsNonModifiableGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.ShortCodesDetailsNonModifiableGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.DecodeException;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Message;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.TextView;

/**
 * Represents the LongOrderMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCLongOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long Order Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 303;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #produceTime()} starts, from the message's start.
     */
    public static final int PRODUCE_TIME_OFFSET = 4;

    /**
     * Where {@link #consumeTime()} starts, from the message's start.
     */
    public static final int CONSUME_TIME_OFFSET = 12;

    /**
     * Where {@link #orderEventType()} starts, from the message's start.
     */
    public static final int ORDER_EVENT_TYPE_OFFSET = 20;

    /**
     * Where {@link #accountTypeInternal()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_INTERNAL_OFFSET = 21;

    /**
     * Where {@link #ackPhase()} starts, from the message's start.
     */
    public static final int ACK_PHASE_OFFSET = 22;

    /**
     * Where {@link #ackQualifiers()} starts, from the message's start.
     */
    public static final int ACK_QUALIFIERS_OFFSET = 23;

    /**
     * Where {@link #ackType()} starts, from the message's start.
     */
    public static final int ACK_TYPE_OFFSET = 24;

    /**
     * Where {@link #bookInOptional()} starts, from the message's start.
     */
    public static final int BOOK_IN_OPTIONAL_OFFSET = 25;

    /**
     * Where {@link #bookOutTimeOptional()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OPTIONAL_OFFSET = 33;

    /**
     * Where {@link #clientOrderIdOptional()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OPTIONAL_OFFSET = 41;

    /**
     * Where {@link #darkExecutionInstruction()} starts, from the message's start.
     */
    public static final int DARK_EXECUTION_INSTRUCTION_OFFSET = 49;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 50;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 51;

    /**
     * Where {@link #executionInstruction()} starts, from the message's start.
     */
    public static final int EXECUTION_INSTRUCTION_OFFSET = 59;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 60;

    /**
     * Where {@link #indicativeAuctionPrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_AUCTION_PRICE_OFFSET = 68;

    /**
     * Where {@link #indicativeAuctionVolume()} starts, from the message's start.
     */
    public static final int INDICATIVE_AUCTION_VOLUME_OFFSET = 76;

    /**
     * Where {@link #oeSessionId()} starts, from the message's start.
     */
    public static final int OE_SESSION_ID_OFFSET = 84;

    /**
     * Where {@link #lpRoleOptional()} starts, from the message's start.
     */
    public static final int LP_ROLE_OPTIONAL_OFFSET = 92;

    /**
     * Where {@link #miFidIndicators()} starts, from the message's start.
     */
    public static final int MI_FID_INDICATORS_OFFSET = 93;

    /**
     * Where {@link #oeginFromMemberOptional()} starts, from the message's start.
     */
    public static final int OEGIN_FROM_MEMBER_OPTIONAL_OFFSET = 94;

    /**
     * Where {@link #oegoutTimeToMeOptional()} starts, from the message's start.
     */
    public static final int OEGOUT_TIME_TO_ME_OPTIONAL_OFFSET = 102;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 110;

    /**
     * Where {@link #orderPriority()} starts, from the message's start.
     */
    public static final int ORDER_PRIORITY_OFFSET = 118;

    /**
     * Where {@link #orderPx()} starts, from the message's start.
     */
    public static final int ORDER_PX_OFFSET = 126;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 134;

    /**
     * Where {@link #orderSide()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OFFSET = 142;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 143;

    /**
     * Where {@link #origClientOrderId()} starts, from the message's start.
     */
    public static final int ORIG_CLIENT_ORDER_ID_OFFSET = 144;

    /**
     * Where {@link #stpid()} starts, from the message's start.
     */
    public static final int STPID_OFFSET = 152;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 154;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 158;

    /**
     * Where {@link #displayedQty()} starts, from the message's start.
     */
    public static final int DISPLAYED_QTY_OFFSET = 159;

    /**
     * Where {@link #crossOrderIndicator()} starts, from the message's start.
     */
    public static final int CROSS_ORDER_INDICATOR_OFFSET = 167;

    /**
     * Where {@link #counterpartFirmId()} starts, from the message's start.
     */
    public static final int COUNTERPART_FIRM_ID_OFFSET = 168;

    /**
     * Where {@link #executionIdOptional()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OPTIONAL_OFFSET = 176;

    /**
     * Where {@link #executionPhaseOptional()} starts, from the message's start.
     */
    public static final int EXECUTION_PHASE_OPTIONAL_OFFSET = 180;

    /**
     * Where {@link #lastSharesOptional()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OPTIONAL_OFFSET = 181;

    /**
     * Where {@link #lastTradedPxOptional()} starts, from the message's start.
     */
    public static final int LAST_TRADED_PX_OPTIONAL_OFFSET = 189;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 197;

    /**
     * Where {@link #tradeQualifierOptional()} starts, from the message's start.
     */
    public static final int TRADE_QUALIFIER_OPTIONAL_OFFSET = 205;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 206;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 214;

    /**
     * Where {@link #killReason()} starts, from the message's start.
     */
    public static final int KILL_REASON_OFFSET = 215;

    /**
     * Where {@link #breachedCollarPrice()} starts, from the message's start.
     */
    public static final int BREACHED_COLLAR_PRICE_OFFSET = 217;

    /**
     * Where {@link #collarRejType()} starts, from the message's start.
     */
    public static final int COLLAR_REJ_TYPE_OFFSET = 225;

    /**
     * Where {@link #rejectedMessage()} starts, from the message's start.
     */
    public static final int REJECTED_MESSAGE_OFFSET = 226;

    /**
     * Where {@link #errorCodeOptional()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OPTIONAL_OFFSET = 227;

    /**
     * Where {@link #stopQueuePriority()} starts, from the message's start.
     */
    public static final int STOP_QUEUE_PRIORITY_OFFSET = 229;

    /**
     * Where {@link #counterpartyReasonType()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_REASON_TYPE_OFFSET = 237;

    /**
     * Where {@link #quoteIndicator()} starts, from the message's start.
     */
    public static final int QUOTE_INDICATOR_OFFSET = 238;

    /**
     * Where {@link #lisTransactionId()} starts, from the message's start.
     */
    public static final int LIS_TRANSACTION_ID_OFFSET = 239;

    /**
     * Where {@link #wholesaleTradeType()} starts, from the message's start.
     */
    public static final int WHOLESALE_TRADE_TYPE_OFFSET = 243;

    /**
     * Where {@link #escbMembership()} starts, from the message's start.
     */
    public static final int ESCB_MEMBERSHIP_OFFSET = 244;

    /**
     * Where {@link #tradeUniqueIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_UNIQUE_IDENTIFIER_OFFSET = 245;

    /**
     * Where {@link #orderTolerablePrice()} starts, from the message's start.
     */
    public static final int ORDER_TOLERABLE_PRICE_OFFSET = 261;

    /**
     * Where {@link #orderSweepReason()} starts, from the message's start.
     */
    public static final int ORDER_SWEEP_REASON_OFFSET = 269;

    /**
     * Where {@link #orderQualifiersExtension()} starts, from the message's start.
     */
    public static final int ORDER_QUALIFIERS_EXTENSION_OFFSET = 270;

    /**
     * Where {@link #rejectionOrigin()} starts, from the message's start.
     */
    public static final int REJECTION_ORIGIN_OFFSET = 272;

    /**
     * Where {@link #longOrderFreeTextSectionGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int LONG_ORDER_FREE_TEXT_SECTION_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 273;

    /**
     * Where {@link #longOrderFreeTextSectionGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int LONG_ORDER_FREE_TEXT_SECTION_GROUPS_NUM_IN_GROUP_OFFSET = 274;

    /**
     * Where {@link #longOrderFreeTextSectionGroup()} starts, from the message's start.
     */
    public static final int LONG_ORDER_FREE_TEXT_SECTION_GROUP_OFFSET = 275;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView counterpartFirmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView tradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    private final LongOrderFreeTextSectionGroupList longOrderFreeTextSectionGroupList = new LongOrderFreeTextSectionGroupList();

    private final LongOrderOptionalFieldsGroupList longOrderOptionalFieldsGroupList = new LongOrderOptionalFieldsGroupList();

    private final LongOrderClearingFieldsGroupList longOrderClearingFieldsGroupList = new LongOrderClearingFieldsGroupList();

    private final LongOrderNonModifiableOptFieldsGroupList longOrderNonModifiableOptFieldsGroupList = new LongOrderNonModifiableOptFieldsGroupList();

    private final NonModifiableShortCodesGroupList nonModifiableShortCodesGroupList = new NonModifiableShortCodesGroupList();

    private final ModifiableShortCodesGroupList modifiableShortCodesGroupList = new ModifiableShortCodesGroupList();

    private final LongOrderCommercialFieldsGroupList longOrderCommercialFieldsGroupList = new LongOrderCommercialFieldsGroupList();

    private final LongOrderModifiableCommercialInvestorFieldGroupList longOrderModifiableCommercialInvestorFieldGroupList = new LongOrderModifiableCommercialInvestorFieldGroupList();

    private final LongOrderNonModifiableCommercialInvestorFieldGroupList longOrderNonModifiableCommercialInvestorFieldGroupList = new LongOrderNonModifiableCommercialInvestorFieldGroupList();

    private final LongOrderExtendedClearingAccountGroupList longOrderExtendedClearingAccountGroupList = new LongOrderExtendedClearingAccountGroupList();

    private final LongOrderStrategyFieldsGroupList longOrderStrategyFieldsGroupList = new LongOrderStrategyFieldsGroupList();

    private final LongOrderOptionalFieldsDerivativesGroupList longOrderOptionalFieldsDerivativesGroupList = new LongOrderOptionalFieldsDerivativesGroupList();

    private final LongOrderAdditionalInfosGroupList longOrderAdditionalInfosGroupList = new LongOrderAdditionalInfosGroupList();

    private final ShortCodesDetailsNonModifiableGroupList shortCodesDetailsNonModifiableGroupList = new ShortCodesDetailsNonModifiableGroupList();

    private final ShortCodesDetailsModifiableGroupList shortCodesDetailsModifiableGroupList = new ShortCodesDetailsModifiableGroupList();

    private int longOrderFreeTextSectionGroupStart;

    private int longOrderFreeTextSectionGroupCount;

    private int longOrderFreeTextSectionGroupStride;

    private int longOrderFreeTextSectionGroupEnd;

    private int longOrderOptionalFieldsGroupStart;

    private int longOrderOptionalFieldsGroupCount;

    private int longOrderOptionalFieldsGroupStride;

    private int longOrderOptionalFieldsGroupEnd;

    private int longOrderClearingFieldsGroupStart;

    private int longOrderClearingFieldsGroupCount;

    private int longOrderClearingFieldsGroupStride;

    private int longOrderClearingFieldsGroupEnd;

    private int longOrderNonModifiableOptFieldsGroupStart;

    private int longOrderNonModifiableOptFieldsGroupCount;

    private int longOrderNonModifiableOptFieldsGroupStride;

    private int longOrderNonModifiableOptFieldsGroupEnd;

    private int nonModifiableShortCodesGroupStart;

    private int nonModifiableShortCodesGroupCount;

    private int nonModifiableShortCodesGroupStride;

    private int nonModifiableShortCodesGroupEnd;

    private int modifiableShortCodesGroupStart;

    private int modifiableShortCodesGroupCount;

    private int modifiableShortCodesGroupStride;

    private int modifiableShortCodesGroupEnd;

    private int longOrderCommercialFieldsGroupStart;

    private int longOrderCommercialFieldsGroupCount;

    private int longOrderCommercialFieldsGroupStride;

    private int longOrderCommercialFieldsGroupEnd;

    private int longOrderModifiableCommercialInvestorFieldGroupStart;

    private int longOrderModifiableCommercialInvestorFieldGroupCount;

    private int longOrderModifiableCommercialInvestorFieldGroupStride;

    private int longOrderModifiableCommercialInvestorFieldGroupEnd;

    private int longOrderNonModifiableCommercialInvestorFieldGroupStart;

    private int longOrderNonModifiableCommercialInvestorFieldGroupCount;

    private int longOrderNonModifiableCommercialInvestorFieldGroupStride;

    private int longOrderNonModifiableCommercialInvestorFieldGroupEnd;

    private int longOrderExtendedClearingAccountGroupStart;

    private int longOrderExtendedClearingAccountGroupCount;

    private int longOrderExtendedClearingAccountGroupStride;

    private int longOrderExtendedClearingAccountGroupEnd;

    private int longOrderStrategyFieldsGroupStart;

    private int longOrderStrategyFieldsGroupCount;

    private int longOrderStrategyFieldsGroupStride;

    private int longOrderStrategyFieldsGroupEnd;

    private int longOrderOptionalFieldsDerivativesGroupStart;

    private int longOrderOptionalFieldsDerivativesGroupCount;

    private int longOrderOptionalFieldsDerivativesGroupStride;

    private int longOrderOptionalFieldsDerivativesGroupEnd;

    private int longOrderAdditionalInfosGroupStart;

    private int longOrderAdditionalInfosGroupCount;

    private int longOrderAdditionalInfosGroupStride;

    private int longOrderAdditionalInfosGroupEnd;

    private int shortCodesDetailsNonModifiableGroupStart;

    private int shortCodesDetailsNonModifiableGroupCount;

    private int shortCodesDetailsNonModifiableGroupStride;

    private int shortCodesDetailsNonModifiableGroupEnd;

    private int shortCodesDetailsModifiableGroupStart;

    private int shortCodesDetailsModifiableGroupCount;

    private int shortCodesDetailsModifiableGroupStride;

    private int shortCodesDetailsModifiableGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongOrderMessage() {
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

        at = LONG_ORDER_FREE_TEXT_SECTION_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderFreeTextSectionGroupsNumInGroup();
        stride = longOrderFreeTextSectionGroupsBlockLengthShort();
        if (stride < LongOrderFreeTextSectionGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Free Text Section Group entries are " + stride + " bytes, fewer than the " + LongOrderFreeTextSectionGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderFreeTextSectionGroupStart = (int) at;
        longOrderFreeTextSectionGroupCount = (int) count;
        longOrderFreeTextSectionGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderFreeTextSectionGroupEnd = (int) at;

        at = longOrderFreeTextSectionGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderOptionalFieldsGroupsNumInGroup();
        stride = longOrderOptionalFieldsGroupsBlockLengthShort();
        if (stride < LongOrderOptionalFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Optional Fields Group entries are " + stride + " bytes, fewer than the " + LongOrderOptionalFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderOptionalFieldsGroupStart = (int) at;
        longOrderOptionalFieldsGroupCount = (int) count;
        longOrderOptionalFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderOptionalFieldsGroupEnd = (int) at;

        at = longOrderOptionalFieldsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderClearingFieldsGroupsNumInGroup();
        stride = longOrderClearingFieldsGroupsBlockLengthShort();
        if (stride < LongOrderClearingFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Clearing Fields Group entries are " + stride + " bytes, fewer than the " + LongOrderClearingFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderClearingFieldsGroupStart = (int) at;
        longOrderClearingFieldsGroupCount = (int) count;
        longOrderClearingFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderClearingFieldsGroupEnd = (int) at;

        at = longOrderClearingFieldsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderNonModifiableOptFieldsGroupsNumInGroup();
        stride = longOrderNonModifiableOptFieldsGroupsBlockLengthShort();
        if (stride < LongOrderNonModifiableOptFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Non Modifiable Opt Fields Group entries are " + stride + " bytes, fewer than the " + LongOrderNonModifiableOptFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderNonModifiableOptFieldsGroupStart = (int) at;
        longOrderNonModifiableOptFieldsGroupCount = (int) count;
        longOrderNonModifiableOptFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderNonModifiableOptFieldsGroupEnd = (int) at;

        at = longOrderNonModifiableOptFieldsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = nonModifiableShortCodesGroupsNumInGroup();
        stride = nonModifiableShortCodesGroupsBlockLengthShort();
        if (stride < NonModifiableShortCodesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Non Modifiable Short Codes Group entries are " + stride + " bytes, fewer than the " + NonModifiableShortCodesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        nonModifiableShortCodesGroupStart = (int) at;
        nonModifiableShortCodesGroupCount = (int) count;
        nonModifiableShortCodesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        nonModifiableShortCodesGroupEnd = (int) at;

        at = nonModifiableShortCodesGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = modifiableShortCodesGroupsNumInGroup();
        stride = modifiableShortCodesGroupsBlockLengthShort();
        if (stride < ModifiableShortCodesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Modifiable Short Codes Group entries are " + stride + " bytes, fewer than the " + ModifiableShortCodesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        modifiableShortCodesGroupStart = (int) at;
        modifiableShortCodesGroupCount = (int) count;
        modifiableShortCodesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        modifiableShortCodesGroupEnd = (int) at;

        at = modifiableShortCodesGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderCommercialFieldsGroupsNumInGroup();
        stride = longOrderCommercialFieldsGroupsBlockLengthShort();
        if (stride < LongOrderCommercialFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Commercial Fields Group entries are " + stride + " bytes, fewer than the " + LongOrderCommercialFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderCommercialFieldsGroupStart = (int) at;
        longOrderCommercialFieldsGroupCount = (int) count;
        longOrderCommercialFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderCommercialFieldsGroupEnd = (int) at;

        at = longOrderCommercialFieldsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderModifiableCommercialInvestorFieldGroupsNumInGroup();
        stride = longOrderModifiableCommercialInvestorFieldGroupsBlockLengthShort();
        if (stride < LongOrderModifiableCommercialInvestorFieldGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Modifiable Commercial Investor Field Group entries are " + stride + " bytes, fewer than the " + LongOrderModifiableCommercialInvestorFieldGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderModifiableCommercialInvestorFieldGroupStart = (int) at;
        longOrderModifiableCommercialInvestorFieldGroupCount = (int) count;
        longOrderModifiableCommercialInvestorFieldGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderModifiableCommercialInvestorFieldGroupEnd = (int) at;

        at = longOrderModifiableCommercialInvestorFieldGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderNonModifiableCommercialInvestorFieldGroupsNumInGroup();
        stride = longOrderNonModifiableCommercialInvestorFieldGroupsBlockLengthShort();
        if (stride < LongOrderNonModifiableCommercialInvestorFieldGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Non Modifiable Commercial Investor Field Group entries are " + stride + " bytes, fewer than the " + LongOrderNonModifiableCommercialInvestorFieldGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderNonModifiableCommercialInvestorFieldGroupStart = (int) at;
        longOrderNonModifiableCommercialInvestorFieldGroupCount = (int) count;
        longOrderNonModifiableCommercialInvestorFieldGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderNonModifiableCommercialInvestorFieldGroupEnd = (int) at;

        at = longOrderNonModifiableCommercialInvestorFieldGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderExtendedClearingAccountGroupsNumInGroup();
        stride = longOrderExtendedClearingAccountGroupsBlockLengthShort();
        if (stride < LongOrderExtendedClearingAccountGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Extended Clearing Account Group entries are " + stride + " bytes, fewer than the " + LongOrderExtendedClearingAccountGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderExtendedClearingAccountGroupStart = (int) at;
        longOrderExtendedClearingAccountGroupCount = (int) count;
        longOrderExtendedClearingAccountGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderExtendedClearingAccountGroupEnd = (int) at;

        at = longOrderExtendedClearingAccountGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderStrategyFieldsGroupsNumInGroup();
        stride = longOrderStrategyFieldsGroupsBlockLengthShort();
        if (stride < LongOrderStrategyFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Strategy Fields Group entries are " + stride + " bytes, fewer than the " + LongOrderStrategyFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderStrategyFieldsGroupStart = (int) at;
        longOrderStrategyFieldsGroupCount = (int) count;
        longOrderStrategyFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderStrategyFieldsGroupEnd = (int) at;

        at = longOrderStrategyFieldsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderOptionalFieldsDerivativesGroupsNumInGroup();
        stride = longOrderOptionalFieldsDerivativesGroupsBlockLengthShort();
        if (stride < LongOrderOptionalFieldsDerivativesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Optional Fields Derivatives Group entries are " + stride + " bytes, fewer than the " + LongOrderOptionalFieldsDerivativesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderOptionalFieldsDerivativesGroupStart = (int) at;
        longOrderOptionalFieldsDerivativesGroupCount = (int) count;
        longOrderOptionalFieldsDerivativesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderOptionalFieldsDerivativesGroupEnd = (int) at;

        at = longOrderOptionalFieldsDerivativesGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderAdditionalInfosGroupsNumInGroup();
        stride = longOrderAdditionalInfosGroupsBlockLengthShort();
        if (stride < LongOrderAdditionalInfosGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Long Order Additional Infos Group entries are " + stride + " bytes, fewer than the " + LongOrderAdditionalInfosGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderAdditionalInfosGroupStart = (int) at;
        longOrderAdditionalInfosGroupCount = (int) count;
        longOrderAdditionalInfosGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderAdditionalInfosGroupEnd = (int) at;

        at = longOrderAdditionalInfosGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = shortCodesDetailsNonModifiableGroupsNumInGroup();
        stride = shortCodesDetailsNonModifiableGroupsBlockLengthShort();
        if (stride < ShortCodesDetailsNonModifiableGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Short Codes Details Non Modifiable Group entries are " + stride + " bytes, fewer than the " + ShortCodesDetailsNonModifiableGroupEntry.BYTE_LENGTH + " this library reads");
        }
        shortCodesDetailsNonModifiableGroupStart = (int) at;
        shortCodesDetailsNonModifiableGroupCount = (int) count;
        shortCodesDetailsNonModifiableGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        shortCodesDetailsNonModifiableGroupEnd = (int) at;

        at = shortCodesDetailsNonModifiableGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = shortCodesDetailsModifiableGroupsNumInGroup();
        stride = shortCodesDetailsModifiableGroupsBlockLengthShort();
        if (stride < ShortCodesDetailsModifiableGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Message states its Short Codes Details Modifiable Group entries are " + stride + " bytes, fewer than the " + ShortCodesDetailsModifiableGroupEntry.BYTE_LENGTH + " this library reads");
        }
        shortCodesDetailsModifiableGroupStart = (int) at;
        shortCodesDetailsModifiableGroupCount = (int) count;
        shortCodesDetailsModifiableGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        shortCodesDetailsModifiableGroupEnd = (int) at;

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
     * produceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long produceTime() {
        return Codec.getLongLE(buffer, offset + PRODUCE_TIME_OFFSET);
    }

    /**
     * consumeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long consumeTime() {
        return Codec.getLongLE(buffer, offset + CONSUME_TIME_OFFSET);
    }

    /**
     * orderEventType
     *
     * @return the value, or null when the protocol declares none for {@link #orderEventTypeRaw()}
     */
    public OrderEventType orderEventType() {
        return OrderEventType.get(orderEventTypeRaw());
    }

    /**
     * orderEventType
     *
     * @return the value as it was sent
     */
    public short orderEventTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * accountTypeInternal
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeInternalRaw()}
     */
    public AccountTypeInternal accountTypeInternal() {
        return AccountTypeInternal.get(accountTypeInternalRaw());
    }

    /**
     * accountTypeInternal
     *
     * @return the value as it was sent
     */
    public short accountTypeInternalRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_INTERNAL_OFFSET) & 0xFF);
    }

    /**
     * ackPhase
     *
     * @return the value, or null when the protocol declares none for {@link #ackPhaseRaw()}
     */
    public AckPhase ackPhase() {
        return AckPhase.get(ackPhaseRaw());
    }

    /**
     * ackPhase
     *
     * @return the value as it was sent
     */
    public short ackPhaseRaw() {
        return (short) (buffer.getByte(offset + ACK_PHASE_OFFSET) & 0xFF);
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
     * ackType
     *
     * @return the value, or null when the protocol declares none for {@link #ackTypeRaw()}
     */
    public AckType ackType() {
        return AckType.get(ackTypeRaw());
    }

    /**
     * ackType
     *
     * @return the value as it was sent
     */
    public short ackTypeRaw() {
        return (short) (buffer.getByte(offset + ACK_TYPE_OFFSET) & 0xFF);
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
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderIdOptional() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OPTIONAL_OFFSET);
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
     * DarkSTPIndicator
     *
     * @return bit 5 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDarkStpIndicator() {
        return ((darkExecutionInstruction() >>> 5) & 1L) != 0L;
    }

    /**
     * DarkPassiveOrderIndicator
     *
     * @return bit 6 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDarkPassiveOrderIndicator() {
        return ((darkExecutionInstruction() >>> 6) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 7 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionReserved() {
        return ((darkExecutionInstruction() >>> 7) & 1L) != 0L;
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
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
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
     * ConditionalOrder
     *
     * @return bit 6 of {@link #executionInstruction()}
     */
    public boolean executionInstructionConditionalOrder() {
        return ((executionInstruction() >>> 6) & 1L) != 0L;
    }

    /**
     * STPBothOrders
     *
     * @return bit 7 of {@link #executionInstruction()}
     */
    public boolean executionInstructionStpBothOrders() {
        return ((executionInstruction() >>> 7) & 1L) != 0L;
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
     * indicativeAuctionPrice
     *
     * @return the value
     */
    public long indicativeAuctionPrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_AUCTION_PRICE_OFFSET);
    }

    /**
     * indicativeAuctionVolume
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long indicativeAuctionVolume() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_AUCTION_VOLUME_OFFSET);
    }

    /**
     * oESessionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oeSessionId() {
        return Codec.getLongLE(buffer, offset + OE_SESSION_ID_OFFSET);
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
     * MiFIDIndicators_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte miFidIndicators() {
        return buffer.getByte(offset + MI_FID_INDICATORS_OFFSET);
    }

    /**
     * DEAIndicator
     *
     * @return bit 0 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsDeaIndicator() {
        return (miFidIndicators() & 1L) != 0L;
    }

    /**
     * InvestmentAlgoIndicator
     *
     * @return bit 1 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsInvestmentAlgoIndicator() {
        return ((miFidIndicators() >>> 1) & 1L) != 0L;
    }

    /**
     * ExecutionAlgoIndicator
     *
     * @return bit 2 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsExecutionAlgoIndicator() {
        return ((miFidIndicators() >>> 2) & 1L) != 0L;
    }

    /**
     * CommodityDerivativeIndicator
     *
     * @return bit 3 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsCommodityDerivativeIndicator() {
        return ((miFidIndicators() >>> 3) & 1L) != 0L;
    }

    /**
     * DeferralIndicator
     *
     * @return bit 4 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsDeferralIndicator() {
        return ((miFidIndicators() >>> 4) & 1L) != 0L;
    }

    /**
     * FRMARAMPLP
     *
     * @return bit 5 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsFrmaramplp() {
        return ((miFidIndicators() >>> 5) & 1L) != 0L;
    }

    /**
     * 2 reserved bits
     *
     * @return bits 6 through 7 of {@link #miFidIndicators()}
     */
    public int miFidIndicatorsReserved7To() {
        return (int) ((miFidIndicators() >>> 6) & 0x3L);
    }

    /**
     * oEGINFromMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oeginFromMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEGIN_FROM_MEMBER_OPTIONAL_OFFSET);
    }

    /**
     * oEGOUTTimeToME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegoutTimeToMeOptional() {
        return Codec.getLongLE(buffer, offset + OEGOUT_TIME_TO_ME_OPTIONAL_OFFSET);
    }

    /**
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * orderPriority
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderPriority() {
        return Codec.getLongLE(buffer, offset + ORDER_PRIORITY_OFFSET);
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
     * orderSide
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * orderSide
     *
     * @return the value as it was sent
     */
    public short orderSideRaw() {
        return (short) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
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
     * origClientOrderID
     *
     * @return the value
     */
    public long origClientOrderId() {
        return Codec.getLongLE(buffer, offset + ORIG_CLIENT_ORDER_ID_OFFSET);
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
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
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
     * displayedQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long displayedQty() {
        return Codec.getLongLE(buffer, offset + DISPLAYED_QTY_OFFSET);
    }

    /**
     * crossOrderIndicator
     *
     * @return the value
     */
    public short crossOrderIndicator() {
        return (short) (buffer.getByte(offset + CROSS_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * counterpartFirmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterpartFirmId() {
        return counterpartFirmIdView.wrap(buffer, offset + COUNTERPART_FIRM_ID_OFFSET);
    }

    /**
     * counterpartFirmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterpartFirmIdRaw() {
        return Codec.getLongBE(buffer, offset + COUNTERPART_FIRM_ID_OFFSET);
    }

    /**
     * executionID
     *
     * @return the value
     */
    public long executionIdOptional() {
        return Codec.getIntLE(buffer, offset + EXECUTION_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * executionPhase
     *
     * @return the value, or null when the protocol declares none for {@link #executionPhaseOptionalRaw()}
     */
    public ExecutionPhaseOptional executionPhaseOptional() {
        return ExecutionPhaseOptional.get(executionPhaseOptionalRaw());
    }

    /**
     * executionPhase
     *
     * @return the value as it was sent
     */
    public short executionPhaseOptionalRaw() {
        return (short) (buffer.getByte(offset + EXECUTION_PHASE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * lastShares
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastSharesOptional() {
        return Codec.getLongLE(buffer, offset + LAST_SHARES_OPTIONAL_OFFSET);
    }

    /**
     * lastTradedPx
     *
     * @return the value
     */
    public long lastTradedPxOptional() {
        return Codec.getLongLE(buffer, offset + LAST_TRADED_PX_OPTIONAL_OFFSET);
    }

    /**
     * leavesQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long leavesQty() {
        return Codec.getLongLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * TradeQualifier_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeQualifierOptional() {
        return buffer.getByte(offset + TRADE_QUALIFIER_OPTIONAL_OFFSET);
    }

    /**
     * UncrossingTrade
     *
     * @return bit 0 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalUncrossingTrade() {
        return (tradeQualifierOptional() & 1L) != 0L;
    }

    /**
     * FirstTradePrice
     *
     * @return bit 1 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalFirstTradePrice() {
        return ((tradeQualifierOptional() >>> 1) & 1L) != 0L;
    }

    /**
     * PassiveOrder
     *
     * @return bit 2 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalPassiveOrder() {
        return ((tradeQualifierOptional() >>> 2) & 1L) != 0L;
    }

    /**
     * AggressiveOrder
     *
     * @return bit 3 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalAggressiveOrder() {
        return ((tradeQualifierOptional() >>> 3) & 1L) != 0L;
    }

    /**
     * TradeCreationByMarketOperations
     *
     * @return bit 4 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalTradeCreationByMarketOperations() {
        return ((tradeQualifierOptional() >>> 4) & 1L) != 0L;
    }

    /**
     * NAVTradeExpressedInBps
     *
     * @return bit 5 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalNavTradeExpressedInBps() {
        return ((tradeQualifierOptional() >>> 5) & 1L) != 0L;
    }

    /**
     * NAVTradeExpressedInPriceCurrency
     *
     * @return bit 6 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalNavTradeExpressedInPriceCurrency() {
        return ((tradeQualifierOptional() >>> 6) & 1L) != 0L;
    }

    /**
     * DeferredPublication
     *
     * @return bit 7 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalDeferredPublication() {
        return ((tradeQualifierOptional() >>> 7) & 1L) != 0L;
    }

    /**
     * tradeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTime() {
        return Codec.getLongLE(buffer, offset + TRADE_TIME_OFFSET);
    }

    /**
     * tradeType
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * tradeType
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * killReason
     *
     * @return the value, or null when the protocol declares none for {@link #killReasonRaw()}
     */
    public KillReason killReason() {
        return KillReason.get(killReasonRaw());
    }

    /**
     * killReason
     *
     * @return the value as it was sent
     */
    public int killReasonRaw() {
        return Codec.getShortLE(buffer, offset + KILL_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * breachedCollarPrice
     *
     * @return the value
     */
    public long breachedCollarPrice() {
        return Codec.getLongLE(buffer, offset + BREACHED_COLLAR_PRICE_OFFSET);
    }

    /**
     * collarRejType
     *
     * @return the value, or null when the protocol declares none for {@link #collarRejTypeRaw()}
     */
    public CollarRejType collarRejType() {
        return CollarRejType.get(collarRejTypeRaw());
    }

    /**
     * collarRejType
     *
     * @return the value as it was sent
     */
    public short collarRejTypeRaw() {
        return (short) (buffer.getByte(offset + COLLAR_REJ_TYPE_OFFSET) & 0xFF);
    }

    /**
     * rejectedMessage
     *
     * @return the value
     */
    public short rejectedMessage() {
        return (short) (buffer.getByte(offset + REJECTED_MESSAGE_OFFSET) & 0xFF);
    }

    /**
     * errorCode
     *
     * @return the value
     */
    public int errorCodeOptional() {
        return Codec.getShortLE(buffer, offset + ERROR_CODE_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * stopQueuePriority
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long stopQueuePriority() {
        return Codec.getLongLE(buffer, offset + STOP_QUEUE_PRIORITY_OFFSET);
    }

    /**
     * counterpartyReasonType
     *
     * @return the value, or null when the protocol declares none for {@link #counterpartyReasonTypeRaw()}
     */
    public CounterpartyReasonType counterpartyReasonType() {
        return CounterpartyReasonType.get(counterpartyReasonTypeRaw());
    }

    /**
     * counterpartyReasonType
     *
     * @return the value as it was sent
     */
    public short counterpartyReasonTypeRaw() {
        return (short) (buffer.getByte(offset + COUNTERPARTY_REASON_TYPE_OFFSET) & 0xFF);
    }

    /**
     * quoteIndicator
     *
     * @return the value
     */
    public short quoteIndicator() {
        return (short) (buffer.getByte(offset + QUOTE_INDICATOR_OFFSET) & 0xFF);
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
     * eSCBMembership
     *
     * @return the value
     */
    public short escbMembership() {
        return (short) (buffer.getByte(offset + ESCB_MEMBERSHIP_OFFSET) & 0xFF);
    }

    /**
     * tradeUniqueIdentifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeUniqueIdentifier() {
        return tradeUniqueIdentifierView.wrap(buffer, offset + TRADE_UNIQUE_IDENTIFIER_OFFSET);
    }

    /**
     * orderTolerablePrice
     *
     * @return the value
     */
    public long orderTolerablePrice() {
        return Codec.getLongLE(buffer, offset + ORDER_TOLERABLE_PRICE_OFFSET);
    }

    /**
     * orderSweepReason
     *
     * @return the value, or null when the protocol declares none for {@link #orderSweepReasonRaw()}
     */
    public OrderSweepReason orderSweepReason() {
        return OrderSweepReason.get(orderSweepReasonRaw());
    }

    /**
     * orderSweepReason
     *
     * @return the value as it was sent
     */
    public short orderSweepReasonRaw() {
        return (short) (buffer.getByte(offset + ORDER_SWEEP_REASON_OFFSET) & 0xFF);
    }

    /**
     * OrderQualifiersExtension_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderQualifiersExtension() {
        return Codec.getShortLE(buffer, offset + ORDER_QUALIFIERS_EXTENSION_OFFSET);
    }

    /**
     * PLPQueued
     *
     * @return bit 0 of {@link #orderQualifiersExtension()}
     */
    public boolean orderQualifiersExtensionPlpQueued() {
        return (orderQualifiersExtension() & 1L) != 0L;
    }

    /**
     * 15 reserved bits
     *
     * @return bits 1 through 15 of {@link #orderQualifiersExtension()}
     */
    public int orderQualifiersExtensionReserved2To() {
        return (int) ((orderQualifiersExtension() >>> 1) & 0x7FFFL);
    }

    /**
     * rejectionOrigin
     *
     * @return the value, or null when the protocol declares none for {@link #rejectionOriginRaw()}
     */
    public RejectionOrigin rejectionOrigin() {
        return RejectionOrigin.get(rejectionOriginRaw());
    }

    /**
     * rejectionOrigin
     *
     * @return the value as it was sent
     */
    public short rejectionOriginRaw() {
        return (short) (buffer.getByte(offset + REJECTION_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderFreeTextSectionGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + LONG_ORDER_FREE_TEXT_SECTION_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderFreeTextSectionGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + LONG_ORDER_FREE_TEXT_SECTION_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderOptionalFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderOptionalFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOrderOptionalFieldsGroupsBlockLengthShort() {
        return longOrderFreeTextSectionGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderOptionalFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderOptionalFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOrderOptionalFieldsGroupsNumInGroup() {
        return longOrderFreeTextSectionGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderClearingFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderClearingFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOrderClearingFieldsGroupsBlockLengthShort() {
        return longOrderOptionalFieldsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderClearingFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderClearingFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOrderClearingFieldsGroupsNumInGroup() {
        return longOrderOptionalFieldsGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderNonModifiableOptFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderNonModifiableOptFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOrderNonModifiableOptFieldsGroupsBlockLengthShort() {
        return longOrderClearingFieldsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderNonModifiableOptFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderNonModifiableOptFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOrderNonModifiableOptFieldsGroupsNumInGroup() {
        return longOrderClearingFieldsGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short nonModifiableShortCodesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfNonModifiableShortCodesGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfNonModifiableShortCodesGroupsBlockLengthShort() {
        return longOrderNonModifiableOptFieldsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short nonModifiableShortCodesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfNonModifiableShortCodesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfNonModifiableShortCodesGroupsNumInGroup() {
        return longOrderNonModifiableOptFieldsGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short modifiableShortCodesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfModifiableShortCodesGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfModifiableShortCodesGroupsBlockLengthShort() {
        return nonModifiableShortCodesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short modifiableShortCodesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfModifiableShortCodesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfModifiableShortCodesGroupsNumInGroup() {
        return nonModifiableShortCodesGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderCommercialFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderCommercialFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOrderCommercialFieldsGroupsBlockLengthShort() {
        return modifiableShortCodesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderCommercialFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderCommercialFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOrderCommercialFieldsGroupsNumInGroup() {
        return modifiableShortCodesGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderModifiableCommercialInvestorFieldGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderModifiableCommercialInvestorFieldGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOrderModifiableCommercialInvestorFieldGroupsBlockLengthShort() {
        return longOrderCommercialFieldsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderModifiableCommercialInvestorFieldGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderModifiableCommercialInvestorFieldGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOrderModifiableCommercialInvestorFieldGroupsNumInGroup() {
        return longOrderCommercialFieldsGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderNonModifiableCommercialInvestorFieldGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderNonModifiableCommercialInvestorFieldGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOrderNonModifiableCommercialInvestorFieldGroupsBlockLengthShort() {
        return longOrderModifiableCommercialInvestorFieldGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderNonModifiableCommercialInvestorFieldGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderNonModifiableCommercialInvestorFieldGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOrderNonModifiableCommercialInvestorFieldGroupsNumInGroup() {
        return longOrderModifiableCommercialInvestorFieldGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderExtendedClearingAccountGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderExtendedClearingAccountGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOrderExtendedClearingAccountGroupsBlockLengthShort() {
        return longOrderNonModifiableCommercialInvestorFieldGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderExtendedClearingAccountGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderExtendedClearingAccountGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOrderExtendedClearingAccountGroupsNumInGroup() {
        return longOrderNonModifiableCommercialInvestorFieldGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderStrategyFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderStrategyFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOrderStrategyFieldsGroupsBlockLengthShort() {
        return longOrderExtendedClearingAccountGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderStrategyFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderStrategyFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOrderStrategyFieldsGroupsNumInGroup() {
        return longOrderExtendedClearingAccountGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderOptionalFieldsDerivativesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderOptionalFieldsDerivativesGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOrderOptionalFieldsDerivativesGroupsBlockLengthShort() {
        return longOrderStrategyFieldsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderOptionalFieldsDerivativesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderOptionalFieldsDerivativesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOrderOptionalFieldsDerivativesGroupsNumInGroup() {
        return longOrderStrategyFieldsGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderAdditionalInfosGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderAdditionalInfosGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOrderAdditionalInfosGroupsBlockLengthShort() {
        return longOrderOptionalFieldsDerivativesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderAdditionalInfosGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOrderAdditionalInfosGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOrderAdditionalInfosGroupsNumInGroup() {
        return longOrderOptionalFieldsDerivativesGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short shortCodesDetailsNonModifiableGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfShortCodesDetailsNonModifiableGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfShortCodesDetailsNonModifiableGroupsBlockLengthShort() {
        return longOrderAdditionalInfosGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short shortCodesDetailsNonModifiableGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfShortCodesDetailsNonModifiableGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfShortCodesDetailsNonModifiableGroupsNumInGroup() {
        return longOrderAdditionalInfosGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short shortCodesDetailsModifiableGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfShortCodesDetailsModifiableGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfShortCodesDetailsModifiableGroupsBlockLengthShort() {
        return shortCodesDetailsNonModifiableGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short shortCodesDetailsModifiableGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfShortCodesDetailsModifiableGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfShortCodesDetailsModifiableGroupsNumInGroup() {
        return shortCodesDetailsNonModifiableGroupEnd + 1;
    }

    /**
     * FreeTextSection
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderFreeTextSectionGroupsNumInGroup()} counts
     */
    public LongOrderFreeTextSectionGroupList longOrderFreeTextSectionGroup() {
        return longOrderFreeTextSectionGroupList.wrap(buffer, offset + longOrderFreeTextSectionGroupStart, longOrderFreeTextSectionGroupCount, longOrderFreeTextSectionGroupStride);
    }

    /**
     * OptionalFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderOptionalFieldsGroupsNumInGroup()} counts
     */
    public LongOrderOptionalFieldsGroupList longOrderOptionalFieldsGroup() {
        return longOrderOptionalFieldsGroupList.wrap(buffer, offset + longOrderOptionalFieldsGroupStart, longOrderOptionalFieldsGroupCount, longOrderOptionalFieldsGroupStride);
    }

    /**
     * ClearingFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderClearingFieldsGroupsNumInGroup()} counts
     */
    public LongOrderClearingFieldsGroupList longOrderClearingFieldsGroup() {
        return longOrderClearingFieldsGroupList.wrap(buffer, offset + longOrderClearingFieldsGroupStart, longOrderClearingFieldsGroupCount, longOrderClearingFieldsGroupStride);
    }

    /**
     * NonModifiableOptFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderNonModifiableOptFieldsGroupsNumInGroup()} counts
     */
    public LongOrderNonModifiableOptFieldsGroupList longOrderNonModifiableOptFieldsGroup() {
        return longOrderNonModifiableOptFieldsGroupList.wrap(buffer, offset + longOrderNonModifiableOptFieldsGroupStart, longOrderNonModifiableOptFieldsGroupCount, longOrderNonModifiableOptFieldsGroupStride);
    }

    /**
     * NonModifiableShortCodes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #nonModifiableShortCodesGroupsNumInGroup()} counts
     */
    public NonModifiableShortCodesGroupList nonModifiableShortCodesGroup() {
        return nonModifiableShortCodesGroupList.wrap(buffer, offset + nonModifiableShortCodesGroupStart, nonModifiableShortCodesGroupCount, nonModifiableShortCodesGroupStride);
    }

    /**
     * ModifiableShortCodes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #modifiableShortCodesGroupsNumInGroup()} counts
     */
    public ModifiableShortCodesGroupList modifiableShortCodesGroup() {
        return modifiableShortCodesGroupList.wrap(buffer, offset + modifiableShortCodesGroupStart, modifiableShortCodesGroupCount, modifiableShortCodesGroupStride);
    }

    /**
     * CommercialFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderCommercialFieldsGroupsNumInGroup()} counts
     */
    public LongOrderCommercialFieldsGroupList longOrderCommercialFieldsGroup() {
        return longOrderCommercialFieldsGroupList.wrap(buffer, offset + longOrderCommercialFieldsGroupStart, longOrderCommercialFieldsGroupCount, longOrderCommercialFieldsGroupStride);
    }

    /**
     * ModifiableCommercialInvestorField
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderModifiableCommercialInvestorFieldGroupsNumInGroup()} counts
     */
    public LongOrderModifiableCommercialInvestorFieldGroupList longOrderModifiableCommercialInvestorFieldGroup() {
        return longOrderModifiableCommercialInvestorFieldGroupList.wrap(buffer, offset + longOrderModifiableCommercialInvestorFieldGroupStart, longOrderModifiableCommercialInvestorFieldGroupCount, longOrderModifiableCommercialInvestorFieldGroupStride);
    }

    /**
     * NonModifiableCommercialInvestorField
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderNonModifiableCommercialInvestorFieldGroupsNumInGroup()} counts
     */
    public LongOrderNonModifiableCommercialInvestorFieldGroupList longOrderNonModifiableCommercialInvestorFieldGroup() {
        return longOrderNonModifiableCommercialInvestorFieldGroupList.wrap(buffer, offset + longOrderNonModifiableCommercialInvestorFieldGroupStart, longOrderNonModifiableCommercialInvestorFieldGroupCount, longOrderNonModifiableCommercialInvestorFieldGroupStride);
    }

    /**
     * ExtendedClearingAccount
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderExtendedClearingAccountGroupsNumInGroup()} counts
     */
    public LongOrderExtendedClearingAccountGroupList longOrderExtendedClearingAccountGroup() {
        return longOrderExtendedClearingAccountGroupList.wrap(buffer, offset + longOrderExtendedClearingAccountGroupStart, longOrderExtendedClearingAccountGroupCount, longOrderExtendedClearingAccountGroupStride);
    }

    /**
     * StrategyFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderStrategyFieldsGroupsNumInGroup()} counts
     */
    public LongOrderStrategyFieldsGroupList longOrderStrategyFieldsGroup() {
        return longOrderStrategyFieldsGroupList.wrap(buffer, offset + longOrderStrategyFieldsGroupStart, longOrderStrategyFieldsGroupCount, longOrderStrategyFieldsGroupStride);
    }

    /**
     * OptionalFieldsDerivatives
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderOptionalFieldsDerivativesGroupsNumInGroup()} counts
     */
    public LongOrderOptionalFieldsDerivativesGroupList longOrderOptionalFieldsDerivativesGroup() {
        return longOrderOptionalFieldsDerivativesGroupList.wrap(buffer, offset + longOrderOptionalFieldsDerivativesGroupStart, longOrderOptionalFieldsDerivativesGroupCount, longOrderOptionalFieldsDerivativesGroupStride);
    }

    /**
     * AdditionalInfos
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderAdditionalInfosGroupsNumInGroup()} counts
     */
    public LongOrderAdditionalInfosGroupList longOrderAdditionalInfosGroup() {
        return longOrderAdditionalInfosGroupList.wrap(buffer, offset + longOrderAdditionalInfosGroupStart, longOrderAdditionalInfosGroupCount, longOrderAdditionalInfosGroupStride);
    }

    /**
     * ShortCodesDetailsNonModifiable
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #shortCodesDetailsNonModifiableGroupsNumInGroup()} counts
     */
    public ShortCodesDetailsNonModifiableGroupList shortCodesDetailsNonModifiableGroup() {
        return shortCodesDetailsNonModifiableGroupList.wrap(buffer, offset + shortCodesDetailsNonModifiableGroupStart, shortCodesDetailsNonModifiableGroupCount, shortCodesDetailsNonModifiableGroupStride);
    }

    /**
     * ShortCodesDetailsModifiable
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #shortCodesDetailsModifiableGroupsNumInGroup()} counts
     */
    public ShortCodesDetailsModifiableGroupList shortCodesDetailsModifiableGroup() {
        return shortCodesDetailsModifiableGroupList.wrap(buffer, offset + shortCodesDetailsModifiableGroupStart, shortCodesDetailsModifiableGroupCount, shortCodesDetailsModifiableGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        OrderEventType orderEventType = orderEventType();
        if (orderEventType == null) {
            builder.append(", orderEventType=").append(orderEventTypeRaw());
        }
        else {
            builder.append(", orderEventType=").append(orderEventType.name());
        }
        AccountTypeInternal accountTypeInternal = accountTypeInternal();
        if (accountTypeInternal == null) {
            builder.append(", accountTypeInternal=").append(accountTypeInternalRaw());
        }
        else {
            builder.append(", accountTypeInternal=").append(accountTypeInternal.name());
        }
        AckPhase ackPhase = ackPhase();
        if (ackPhase == null) {
            builder.append(", ackPhase=").append(ackPhaseRaw());
        }
        else {
            builder.append(", ackPhase=").append(ackPhase.name());
        }
        builder.append(", ackQualifiers=").append(ackQualifiers());
        AckType ackType = ackType();
        if (ackType == null) {
            builder.append(", ackType=").append(ackTypeRaw());
        }
        else {
            builder.append(", ackType=").append(ackType.name());
        }
        builder.append(", bookInOptional=").append(bookInOptional());
        builder.append(", bookOutTimeOptional=").append(bookOutTimeOptional());
        builder.append(", clientOrderIdOptional=").append(clientOrderIdOptional());
        builder.append(", darkExecutionInstruction=").append(darkExecutionInstruction());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        builder.append(", executionInstruction=").append(executionInstruction());
        builder.append(", firmId=").append(firmId());
        builder.append(", indicativeAuctionPrice=").append(indicativeAuctionPrice());
        builder.append(", indicativeAuctionVolume=").append(Long.toUnsignedString(indicativeAuctionVolume()));
        builder.append(", oeSessionId=").append(Long.toUnsignedString(oeSessionId()));
        LpRoleOptional lpRoleOptional = lpRoleOptional();
        if (lpRoleOptional == null) {
            builder.append(", lpRoleOptional=").append(lpRoleOptionalRaw());
        }
        else {
            builder.append(", lpRoleOptional=").append(lpRoleOptional.name());
        }
        builder.append(", miFidIndicators=").append(miFidIndicators());
        builder.append(", oeginFromMemberOptional=").append(oeginFromMemberOptional());
        builder.append(", oegoutTimeToMeOptional=").append(oegoutTimeToMeOptional());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderPriority=").append(Long.toUnsignedString(orderPriority()));
        builder.append(", orderPx=").append(orderPx());
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", origClientOrderId=").append(origClientOrderId());
        builder.append(", stpid=").append(stpid());
        builder.append(", symbolIndex=").append(symbolIndex());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", displayedQty=").append(Long.toUnsignedString(displayedQty()));
        builder.append(", crossOrderIndicator=").append(crossOrderIndicator());
        builder.append(", counterpartFirmId=").append(counterpartFirmId());
        builder.append(", executionIdOptional=").append(executionIdOptional());
        ExecutionPhaseOptional executionPhaseOptional = executionPhaseOptional();
        if (executionPhaseOptional == null) {
            builder.append(", executionPhaseOptional=").append(executionPhaseOptionalRaw());
        }
        else {
            builder.append(", executionPhaseOptional=").append(executionPhaseOptional.name());
        }
        builder.append(", lastSharesOptional=").append(Long.toUnsignedString(lastSharesOptional()));
        builder.append(", lastTradedPxOptional=").append(lastTradedPxOptional());
        builder.append(", leavesQty=").append(Long.toUnsignedString(leavesQty()));
        builder.append(", tradeQualifierOptional=").append(tradeQualifierOptional());
        builder.append(", tradeTime=").append(tradeTime());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        KillReason killReason = killReason();
        if (killReason == null) {
            builder.append(", killReason=").append(killReasonRaw());
        }
        else {
            builder.append(", killReason=").append(killReason.name());
        }
        builder.append(", breachedCollarPrice=").append(breachedCollarPrice());
        CollarRejType collarRejType = collarRejType();
        if (collarRejType == null) {
            builder.append(", collarRejType=").append(collarRejTypeRaw());
        }
        else {
            builder.append(", collarRejType=").append(collarRejType.name());
        }
        builder.append(", rejectedMessage=").append(rejectedMessage());
        builder.append(", errorCodeOptional=").append(errorCodeOptional());
        builder.append(", stopQueuePriority=").append(Long.toUnsignedString(stopQueuePriority()));
        CounterpartyReasonType counterpartyReasonType = counterpartyReasonType();
        if (counterpartyReasonType == null) {
            builder.append(", counterpartyReasonType=").append(counterpartyReasonTypeRaw());
        }
        else {
            builder.append(", counterpartyReasonType=").append(counterpartyReasonType.name());
        }
        builder.append(", quoteIndicator=").append(quoteIndicator());
        builder.append(", lisTransactionId=").append(lisTransactionId());
        WholesaleTradeType wholesaleTradeType = wholesaleTradeType();
        if (wholesaleTradeType == null) {
            builder.append(", wholesaleTradeType=").append(wholesaleTradeTypeRaw());
        }
        else {
            builder.append(", wholesaleTradeType=").append(wholesaleTradeType.name());
        }
        builder.append(", escbMembership=").append(escbMembership());
        builder.append(", tradeUniqueIdentifier=").append(tradeUniqueIdentifier());
        builder.append(", orderTolerablePrice=").append(orderTolerablePrice());
        OrderSweepReason orderSweepReason = orderSweepReason();
        if (orderSweepReason == null) {
            builder.append(", orderSweepReason=").append(orderSweepReasonRaw());
        }
        else {
            builder.append(", orderSweepReason=").append(orderSweepReason.name());
        }
        builder.append(", orderQualifiersExtension=").append(orderQualifiersExtension());
        RejectionOrigin rejectionOrigin = rejectionOrigin();
        if (rejectionOrigin == null) {
            builder.append(", rejectionOrigin=").append(rejectionOriginRaw());
        }
        else {
            builder.append(", rejectionOrigin=").append(rejectionOrigin.name());
        }
        builder.append(", longOrderFreeTextSectionGroupsBlockLengthShort=").append(longOrderFreeTextSectionGroupsBlockLengthShort());
        builder.append(", longOrderFreeTextSectionGroupsNumInGroup=").append(longOrderFreeTextSectionGroupsNumInGroup());
        builder.append(", longOrderOptionalFieldsGroupsBlockLengthShort=").append(longOrderOptionalFieldsGroupsBlockLengthShort());
        builder.append(", longOrderOptionalFieldsGroupsNumInGroup=").append(longOrderOptionalFieldsGroupsNumInGroup());
        builder.append(", longOrderClearingFieldsGroupsBlockLengthShort=").append(longOrderClearingFieldsGroupsBlockLengthShort());
        builder.append(", longOrderClearingFieldsGroupsNumInGroup=").append(longOrderClearingFieldsGroupsNumInGroup());
        builder.append(", longOrderNonModifiableOptFieldsGroupsBlockLengthShort=").append(longOrderNonModifiableOptFieldsGroupsBlockLengthShort());
        builder.append(", longOrderNonModifiableOptFieldsGroupsNumInGroup=").append(longOrderNonModifiableOptFieldsGroupsNumInGroup());
        builder.append(", nonModifiableShortCodesGroupsBlockLengthShort=").append(nonModifiableShortCodesGroupsBlockLengthShort());
        builder.append(", nonModifiableShortCodesGroupsNumInGroup=").append(nonModifiableShortCodesGroupsNumInGroup());
        builder.append(", modifiableShortCodesGroupsBlockLengthShort=").append(modifiableShortCodesGroupsBlockLengthShort());
        builder.append(", modifiableShortCodesGroupsNumInGroup=").append(modifiableShortCodesGroupsNumInGroup());
        builder.append(", longOrderCommercialFieldsGroupsBlockLengthShort=").append(longOrderCommercialFieldsGroupsBlockLengthShort());
        builder.append(", longOrderCommercialFieldsGroupsNumInGroup=").append(longOrderCommercialFieldsGroupsNumInGroup());
        builder.append(", longOrderModifiableCommercialInvestorFieldGroupsBlockLengthShort=").append(longOrderModifiableCommercialInvestorFieldGroupsBlockLengthShort());
        builder.append(", longOrderModifiableCommercialInvestorFieldGroupsNumInGroup=").append(longOrderModifiableCommercialInvestorFieldGroupsNumInGroup());
        builder.append(", longOrderNonModifiableCommercialInvestorFieldGroupsBlockLengthShort=").append(longOrderNonModifiableCommercialInvestorFieldGroupsBlockLengthShort());
        builder.append(", longOrderNonModifiableCommercialInvestorFieldGroupsNumInGroup=").append(longOrderNonModifiableCommercialInvestorFieldGroupsNumInGroup());
        builder.append(", longOrderExtendedClearingAccountGroupsBlockLengthShort=").append(longOrderExtendedClearingAccountGroupsBlockLengthShort());
        builder.append(", longOrderExtendedClearingAccountGroupsNumInGroup=").append(longOrderExtendedClearingAccountGroupsNumInGroup());
        builder.append(", longOrderStrategyFieldsGroupsBlockLengthShort=").append(longOrderStrategyFieldsGroupsBlockLengthShort());
        builder.append(", longOrderStrategyFieldsGroupsNumInGroup=").append(longOrderStrategyFieldsGroupsNumInGroup());
        builder.append(", longOrderOptionalFieldsDerivativesGroupsBlockLengthShort=").append(longOrderOptionalFieldsDerivativesGroupsBlockLengthShort());
        builder.append(", longOrderOptionalFieldsDerivativesGroupsNumInGroup=").append(longOrderOptionalFieldsDerivativesGroupsNumInGroup());
        builder.append(", longOrderAdditionalInfosGroupsBlockLengthShort=").append(longOrderAdditionalInfosGroupsBlockLengthShort());
        builder.append(", longOrderAdditionalInfosGroupsNumInGroup=").append(longOrderAdditionalInfosGroupsNumInGroup());
        builder.append(", shortCodesDetailsNonModifiableGroupsBlockLengthShort=").append(shortCodesDetailsNonModifiableGroupsBlockLengthShort());
        builder.append(", shortCodesDetailsNonModifiableGroupsNumInGroup=").append(shortCodesDetailsNonModifiableGroupsNumInGroup());
        builder.append(", shortCodesDetailsModifiableGroupsBlockLengthShort=").append(shortCodesDetailsModifiableGroupsBlockLengthShort());
        builder.append(", shortCodesDetailsModifiableGroupsNumInGroup=").append(shortCodesDetailsModifiableGroupsNumInGroup());
        builder.append(", longOrderFreeTextSectionGroup=[");
        LongOrderFreeTextSectionGroupList entries = longOrderFreeTextSectionGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOrderOptionalFieldsGroup=[");
        LongOrderOptionalFieldsGroupList entries1 = longOrderOptionalFieldsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOrderClearingFieldsGroup=[");
        LongOrderClearingFieldsGroupList entries2 = longOrderClearingFieldsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOrderNonModifiableOptFieldsGroup=[");
        LongOrderNonModifiableOptFieldsGroupList entries3 = longOrderNonModifiableOptFieldsGroup();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", nonModifiableShortCodesGroup=[");
        NonModifiableShortCodesGroupList entries4 = nonModifiableShortCodesGroup();
        for (int index = 0; index < entries4.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries4.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", modifiableShortCodesGroup=[");
        ModifiableShortCodesGroupList entries5 = modifiableShortCodesGroup();
        for (int index = 0; index < entries5.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries5.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOrderCommercialFieldsGroup=[");
        LongOrderCommercialFieldsGroupList entries6 = longOrderCommercialFieldsGroup();
        for (int index = 0; index < entries6.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries6.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOrderModifiableCommercialInvestorFieldGroup=[");
        LongOrderModifiableCommercialInvestorFieldGroupList entries7 = longOrderModifiableCommercialInvestorFieldGroup();
        for (int index = 0; index < entries7.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries7.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOrderNonModifiableCommercialInvestorFieldGroup=[");
        LongOrderNonModifiableCommercialInvestorFieldGroupList entries8 = longOrderNonModifiableCommercialInvestorFieldGroup();
        for (int index = 0; index < entries8.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries8.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOrderExtendedClearingAccountGroup=[");
        LongOrderExtendedClearingAccountGroupList entries9 = longOrderExtendedClearingAccountGroup();
        for (int index = 0; index < entries9.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries9.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOrderStrategyFieldsGroup=[");
        LongOrderStrategyFieldsGroupList entries10 = longOrderStrategyFieldsGroup();
        for (int index = 0; index < entries10.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries10.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOrderOptionalFieldsDerivativesGroup=[");
        LongOrderOptionalFieldsDerivativesGroupList entries11 = longOrderOptionalFieldsDerivativesGroup();
        for (int index = 0; index < entries11.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries11.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOrderAdditionalInfosGroup=[");
        LongOrderAdditionalInfosGroupList entries12 = longOrderAdditionalInfosGroup();
        for (int index = 0; index < entries12.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries12.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", shortCodesDetailsNonModifiableGroup=[");
        ShortCodesDetailsNonModifiableGroupList entries13 = shortCodesDetailsNonModifiableGroup();
        for (int index = 0; index < entries13.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries13.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", shortCodesDetailsModifiableGroup=[");
        ShortCodesDetailsModifiableGroupList entries14 = shortCodesDetailsModifiableGroup();
        for (int index = 0; index < entries14.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries14.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
