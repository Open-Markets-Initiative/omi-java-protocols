package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.AccountType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.ClearingInstructionOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.ExecutionPhase;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.LpRoleOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.OrderSide;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.OrderType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.TechnicalOrigin;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.TimeInForceOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.TradingCapacity;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups.ShortCodesDetailsModifiableGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups.ShortCodesDetailsModifiableGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups.ShortCodesDetailsNonModifiableGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups.ShortCodesDetailsNonModifiableGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.DecodeException;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.Message;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.TextView;

/**
 * Represents the TradeBustNotificationMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCTradeBustNotificationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBustNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Bust Notification Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 241;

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
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 20;

    /**
     * Where {@link #oeSessionId()} starts, from the message's start.
     */
    public static final int OE_SESSION_ID_OFFSET = 28;

    /**
     * Where {@link #orderSide()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OFFSET = 36;

    /**
     * Where {@link #bookOutTime()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OFFSET = 37;

    /**
     * Where {@link #bookInTime()} starts, from the message's start.
     */
    public static final int BOOK_IN_TIME_OFFSET = 45;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 53;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 57;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 58;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 62;

    /**
     * Where {@link #lastTradedPx()} starts, from the message's start.
     */
    public static final int LAST_TRADED_PX_OFFSET = 70;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 78;

    /**
     * Where {@link #miFidIndicators()} starts, from the message's start.
     */
    public static final int MI_FID_INDICATORS_OFFSET = 86;

    /**
     * Where {@link #clearingFirmId()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_ID_OFFSET = 87;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 95;

    /**
     * Where {@link #oeginFromMember()} starts, from the message's start.
     */
    public static final int OEGIN_FROM_MEMBER_OFFSET = 96;

    /**
     * Where {@link #executionPhase()} starts, from the message's start.
     */
    public static final int EXECUTION_PHASE_OFFSET = 104;

    /**
     * Where {@link #tradeQualifier()} starts, from the message's start.
     */
    public static final int TRADE_QUALIFIER_OFFSET = 105;

    /**
     * Where {@link #counterpartFirmId()} starts, from the message's start.
     */
    public static final int COUNTERPART_FIRM_ID_OFFSET = 106;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 114;

    /**
     * Where {@link #timeInForceOptional()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OPTIONAL_OFFSET = 115;

    /**
     * Where {@link #clearingInstructionOptional()} starts, from the message's start.
     */
    public static final int CLEARING_INSTRUCTION_OPTIONAL_OFFSET = 116;

    /**
     * Where {@link #technicalOrigin()} starts, from the message's start.
     */
    public static final int TECHNICAL_ORIGIN_OFFSET = 118;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 119;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 137;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 149;

    /**
     * Where {@link #lpRoleOptional()} starts, from the message's start.
     */
    public static final int LP_ROLE_OPTIONAL_OFFSET = 150;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 151;

    /**
     * Where {@link #originalInvestDecisWFirmShortCode()} starts, from the message's start.
     */
    public static final int ORIGINAL_INVEST_DECIS_W_FIRM_SHORT_CODE_OFFSET = 153;

    /**
     * Where {@link #originalNonExecBrokerShortCode()} starts, from the message's start.
     */
    public static final int ORIGINAL_NON_EXEC_BROKER_SHORT_CODE_OFFSET = 157;

    /**
     * Where {@link #eventClientIdShortCode()} starts, from the message's start.
     */
    public static final int EVENT_CLIENT_ID_SHORT_CODE_OFFSET = 161;

    /**
     * Where {@link #eventExecWFirmShortCode()} starts, from the message's start.
     */
    public static final int EVENT_EXEC_W_FIRM_SHORT_CODE_OFFSET = 165;

    /**
     * Where {@link #originalClientIdShortCode()} starts, from the message's start.
     */
    public static final int ORIGINAL_CLIENT_ID_SHORT_CODE_OFFSET = 169;

    /**
     * Where {@link #originalExecWFirmShortCode()} starts, from the message's start.
     */
    public static final int ORIGINAL_EXEC_W_FIRM_SHORT_CODE_OFFSET = 173;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 177;

    /**
     * Where {@link #lisTransactionId()} starts, from the message's start.
     */
    public static final int LIS_TRANSACTION_ID_OFFSET = 193;

    /**
     * Where {@link #parentExecId()} starts, from the message's start.
     */
    public static final int PARENT_EXEC_ID_OFFSET = 197;

    /**
     * Where {@link #parentSymbolIndex()} starts, from the message's start.
     */
    public static final int PARENT_SYMBOL_INDEX_OFFSET = 201;

    /**
     * Where {@link #tradeUniqueIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_UNIQUE_IDENTIFIER_OFFSET = 205;

    /**
     * Where {@link #parentTradeUniqueIdentifier()} starts, from the message's start.
     */
    public static final int PARENT_TRADE_UNIQUE_IDENTIFIER_OFFSET = 221;

    /**
     * Where {@link #shortCodesDetailsNonModifiableGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int SHORT_CODES_DETAILS_NON_MODIFIABLE_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 237;

    /**
     * Where {@link #shortCodesDetailsNonModifiableGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SHORT_CODES_DETAILS_NON_MODIFIABLE_GROUPS_NUM_IN_GROUP_OFFSET = 238;

    /**
     * Where {@link #shortCodesDetailsNonModifiableGroup()} starts, from the message's start.
     */
    public static final int SHORT_CODES_DETAILS_NON_MODIFIABLE_GROUP_OFFSET = 239;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingFirmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView counterpartFirmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView freeTextView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView accountNumberView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView tradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView parentTradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    private final ShortCodesDetailsNonModifiableGroupList shortCodesDetailsNonModifiableGroupList = new ShortCodesDetailsNonModifiableGroupList();

    private final ShortCodesDetailsModifiableGroupList shortCodesDetailsModifiableGroupList = new ShortCodesDetailsModifiableGroupList();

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
    public TradeBustNotificationMessage() {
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

        at = SHORT_CODES_DETAILS_NON_MODIFIABLE_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = shortCodesDetailsNonModifiableGroupsNumInGroup();
        stride = shortCodesDetailsNonModifiableGroupsBlockLengthShort();
        if (stride < ShortCodesDetailsNonModifiableGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Trade Bust Notification Message states its Short Codes Details Non Modifiable Group entries are " + stride + " bytes, fewer than the " + ShortCodesDetailsNonModifiableGroupEntry.BYTE_LENGTH + " this library reads");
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
            throw new DecodeException("Trade Bust Notification Message states its Short Codes Details Modifiable Group entries are " + stride + " bytes, fewer than the " + ShortCodesDetailsModifiableGroupEntry.BYTE_LENGTH + " this library reads");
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
     * oESessionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oeSessionId() {
        return Codec.getLongLE(buffer, offset + OE_SESSION_ID_OFFSET);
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
     * bookOUTTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookOutTime() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OFFSET);
    }

    /**
     * bookINTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookInTime() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_TIME_OFFSET);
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
     * executionID
     *
     * @return the value
     */
    public long executionId() {
        return Codec.getIntLE(buffer, offset + EXECUTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * lastShares
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastShares() {
        return Codec.getLongLE(buffer, offset + LAST_SHARES_OFFSET);
    }

    /**
     * lastTradedPx
     *
     * @return the value
     */
    public long lastTradedPx() {
        return Codec.getLongLE(buffer, offset + LAST_TRADED_PX_OFFSET);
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
     * clearingFirmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirmId() {
        return clearingFirmIdView.wrap(buffer, offset + CLEARING_FIRM_ID_OFFSET);
    }

    /**
     * clearingFirmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmIdRaw() {
        return Codec.getLongBE(buffer, offset + CLEARING_FIRM_ID_OFFSET);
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
     * oEGINFromMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oeginFromMember() {
        return Codec.getLongLE(buffer, offset + OEGIN_FROM_MEMBER_OFFSET);
    }

    /**
     * executionPhase
     *
     * @return the value, or null when the protocol declares none for {@link #executionPhaseRaw()}
     */
    public ExecutionPhase executionPhase() {
        return ExecutionPhase.get(executionPhaseRaw());
    }

    /**
     * executionPhase
     *
     * @return the value as it was sent
     */
    public short executionPhaseRaw() {
        return (short) (buffer.getByte(offset + EXECUTION_PHASE_OFFSET) & 0xFF);
    }

    /**
     * TradeQualifier_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeQualifier() {
        return buffer.getByte(offset + TRADE_QUALIFIER_OFFSET);
    }

    /**
     * UncrossingTrade
     *
     * @return bit 0 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierUncrossingTrade() {
        return (tradeQualifier() & 1L) != 0L;
    }

    /**
     * FirstTradePrice
     *
     * @return bit 1 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierFirstTradePrice() {
        return ((tradeQualifier() >>> 1) & 1L) != 0L;
    }

    /**
     * PassiveOrder
     *
     * @return bit 2 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierPassiveOrder() {
        return ((tradeQualifier() >>> 2) & 1L) != 0L;
    }

    /**
     * AggressiveOrder
     *
     * @return bit 3 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierAggressiveOrder() {
        return ((tradeQualifier() >>> 3) & 1L) != 0L;
    }

    /**
     * TradeCreationByMarketOperations
     *
     * @return bit 4 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierTradeCreationByMarketOperations() {
        return ((tradeQualifier() >>> 4) & 1L) != 0L;
    }

    /**
     * NAVTradeExpressedInBps
     *
     * @return bit 5 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierNavTradeExpressedInBps() {
        return ((tradeQualifier() >>> 5) & 1L) != 0L;
    }

    /**
     * NAVTradeExpressedInPriceCurrency
     *
     * @return bit 6 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierNavTradeExpressedInPriceCurrency() {
        return ((tradeQualifier() >>> 6) & 1L) != 0L;
    }

    /**
     * DeferredPublication
     *
     * @return bit 7 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierDeferredPublication() {
        return ((tradeQualifier() >>> 7) & 1L) != 0L;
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
     * @return the value, or null when the protocol declares none for {@link #timeInForceOptionalRaw()}
     */
    public TimeInForceOptional timeInForceOptional() {
        return TimeInForceOptional.get(timeInForceOptionalRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public short timeInForceOptionalRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * clearingInstruction
     *
     * @return the value, or null when the protocol declares none for {@link #clearingInstructionOptionalRaw()}
     */
    public ClearingInstructionOptional clearingInstructionOptional() {
        return ClearingInstructionOptional.get(clearingInstructionOptionalRaw());
    }

    /**
     * clearingInstruction
     *
     * @return the value as it was sent
     */
    public int clearingInstructionOptionalRaw() {
        return Codec.getShortLE(buffer, offset + CLEARING_INSTRUCTION_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * technicalOrigin
     *
     * @return the value, or null when the protocol declares none for {@link #technicalOriginRaw()}
     */
    public TechnicalOrigin technicalOrigin() {
        return TechnicalOrigin.get(technicalOriginRaw());
    }

    /**
     * technicalOrigin
     *
     * @return the value as it was sent
     */
    public short technicalOriginRaw() {
        return (short) (buffer.getByte(offset + TECHNICAL_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * freeText
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText() {
        return freeTextView.wrap(buffer, offset + FREE_TEXT_OFFSET);
    }

    /**
     * accountNumber
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNumber() {
        return accountNumberView.wrap(buffer, offset + ACCOUNT_NUMBER_OFFSET);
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
     * OpenClose_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short openClose() {
        return Codec.getShortLE(buffer, offset + OPEN_CLOSE_OFFSET);
    }

    /**
     * FieldActivelyUsed
     *
     * @return bit 0 of {@link #openClose()}
     */
    public boolean openCloseFieldActivelyUsed() {
        return (openClose() & 1L) != 0L;
    }

    /**
     * Leg1
     *
     * @return bit 1 of {@link #openClose()}
     */
    public boolean openCloseLeg1() {
        return ((openClose() >>> 1) & 1L) != 0L;
    }

    /**
     * Leg2
     *
     * @return bit 2 of {@link #openClose()}
     */
    public boolean openCloseLeg2() {
        return ((openClose() >>> 2) & 1L) != 0L;
    }

    /**
     * Leg3
     *
     * @return bit 3 of {@link #openClose()}
     */
    public boolean openCloseLeg3() {
        return ((openClose() >>> 3) & 1L) != 0L;
    }

    /**
     * Leg4
     *
     * @return bit 4 of {@link #openClose()}
     */
    public boolean openCloseLeg4() {
        return ((openClose() >>> 4) & 1L) != 0L;
    }

    /**
     * Leg5
     *
     * @return bit 5 of {@link #openClose()}
     */
    public boolean openCloseLeg5() {
        return ((openClose() >>> 5) & 1L) != 0L;
    }

    /**
     * Leg6
     *
     * @return bit 6 of {@link #openClose()}
     */
    public boolean openCloseLeg6() {
        return ((openClose() >>> 6) & 1L) != 0L;
    }

    /**
     * Leg7
     *
     * @return bit 7 of {@link #openClose()}
     */
    public boolean openCloseLeg7() {
        return ((openClose() >>> 7) & 1L) != 0L;
    }

    /**
     * Leg8
     *
     * @return bit 8 of {@link #openClose()}
     */
    public boolean openCloseLeg8() {
        return ((openClose() >>> 8) & 1L) != 0L;
    }

    /**
     * Leg9
     *
     * @return bit 9 of {@link #openClose()}
     */
    public boolean openCloseLeg9() {
        return ((openClose() >>> 9) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 10 through 15 of {@link #openClose()}
     */
    public int openCloseReserved11To() {
        return (int) ((openClose() >>> 10) & 0x3FL);
    }

    /**
     * originalInvestDecisWFirmShortCode
     *
     * @return the value
     */
    public int originalInvestDecisWFirmShortCode() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_INVEST_DECIS_W_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * originalNonExecBrokerShortCode
     *
     * @return the value
     */
    public int originalNonExecBrokerShortCode() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_NON_EXEC_BROKER_SHORT_CODE_OFFSET);
    }

    /**
     * eventClientIDShortCode
     *
     * @return the value
     */
    public int eventClientIdShortCode() {
        return Codec.getIntLE(buffer, offset + EVENT_CLIENT_ID_SHORT_CODE_OFFSET);
    }

    /**
     * eventExecWFirmShortCode
     *
     * @return the value
     */
    public int eventExecWFirmShortCode() {
        return Codec.getIntLE(buffer, offset + EVENT_EXEC_W_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * originalClientIDShortCode
     *
     * @return the value
     */
    public int originalClientIdShortCode() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_CLIENT_ID_SHORT_CODE_OFFSET);
    }

    /**
     * originalExecWFirmShortCode
     *
     * @return the value
     */
    public int originalExecWFirmShortCode() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_EXEC_W_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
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
     * parentExecID
     *
     * @return the value
     */
    public long parentExecId() {
        return Codec.getIntLE(buffer, offset + PARENT_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * parentSymbolIndex
     *
     * @return the value
     */
    public long parentSymbolIndex() {
        return Codec.getIntLE(buffer, offset + PARENT_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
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
     * parentTradeUniqueIdentifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView parentTradeUniqueIdentifier() {
        return parentTradeUniqueIdentifierView.wrap(buffer, offset + PARENT_TRADE_UNIQUE_IDENTIFIER_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short shortCodesDetailsNonModifiableGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + SHORT_CODES_DETAILS_NON_MODIFIABLE_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short shortCodesDetailsNonModifiableGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + SHORT_CODES_DETAILS_NON_MODIFIABLE_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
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
        builder.append(", firmId=").append(firmId());
        builder.append(", oeSessionId=").append(Long.toUnsignedString(oeSessionId()));
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        builder.append(", bookOutTime=").append(bookOutTime());
        builder.append(", bookInTime=").append(bookInTime());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", executionId=").append(executionId());
        builder.append(", lastShares=").append(Long.toUnsignedString(lastShares()));
        builder.append(", lastTradedPx=").append(lastTradedPx());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", miFidIndicators=").append(miFidIndicators());
        builder.append(", clearingFirmId=").append(clearingFirmId());
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        builder.append(", oeginFromMember=").append(oeginFromMember());
        ExecutionPhase executionPhase = executionPhase();
        if (executionPhase == null) {
            builder.append(", executionPhase=").append(executionPhaseRaw());
        }
        else {
            builder.append(", executionPhase=").append(executionPhase.name());
        }
        builder.append(", tradeQualifier=").append(tradeQualifier());
        builder.append(", counterpartFirmId=").append(counterpartFirmId());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        TimeInForceOptional timeInForceOptional = timeInForceOptional();
        if (timeInForceOptional == null) {
            builder.append(", timeInForceOptional=").append(timeInForceOptionalRaw());
        }
        else {
            builder.append(", timeInForceOptional=").append(timeInForceOptional.name());
        }
        ClearingInstructionOptional clearingInstructionOptional = clearingInstructionOptional();
        if (clearingInstructionOptional == null) {
            builder.append(", clearingInstructionOptional=").append(clearingInstructionOptionalRaw());
        }
        else {
            builder.append(", clearingInstructionOptional=").append(clearingInstructionOptional.name());
        }
        TechnicalOrigin technicalOrigin = technicalOrigin();
        if (technicalOrigin == null) {
            builder.append(", technicalOrigin=").append(technicalOriginRaw());
        }
        else {
            builder.append(", technicalOrigin=").append(technicalOrigin.name());
        }
        builder.append(", freeText=").append(freeText());
        builder.append(", accountNumber=").append(accountNumber());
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
        builder.append(", openClose=").append(openClose());
        builder.append(", originalInvestDecisWFirmShortCode=").append(originalInvestDecisWFirmShortCode());
        builder.append(", originalNonExecBrokerShortCode=").append(originalNonExecBrokerShortCode());
        builder.append(", eventClientIdShortCode=").append(eventClientIdShortCode());
        builder.append(", eventExecWFirmShortCode=").append(eventExecWFirmShortCode());
        builder.append(", originalClientIdShortCode=").append(originalClientIdShortCode());
        builder.append(", originalExecWFirmShortCode=").append(originalExecWFirmShortCode());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", lisTransactionId=").append(lisTransactionId());
        builder.append(", parentExecId=").append(parentExecId());
        builder.append(", parentSymbolIndex=").append(parentSymbolIndex());
        builder.append(", tradeUniqueIdentifier=").append(tradeUniqueIdentifier());
        builder.append(", parentTradeUniqueIdentifier=").append(parentTradeUniqueIdentifier());
        builder.append(", shortCodesDetailsNonModifiableGroupsBlockLengthShort=").append(shortCodesDetailsNonModifiableGroupsBlockLengthShort());
        builder.append(", shortCodesDetailsNonModifiableGroupsNumInGroup=").append(shortCodesDetailsNonModifiableGroupsNumInGroup());
        builder.append(", shortCodesDetailsModifiableGroupsBlockLengthShort=").append(shortCodesDetailsModifiableGroupsBlockLengthShort());
        builder.append(", shortCodesDetailsModifiableGroupsNumInGroup=").append(shortCodesDetailsModifiableGroupsNumInGroup());
        builder.append(", shortCodesDetailsNonModifiableGroup=[");
        ShortCodesDetailsNonModifiableGroupList entries = shortCodesDetailsNonModifiableGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", shortCodesDetailsModifiableGroup=[");
        ShortCodesDetailsModifiableGroupList entries1 = shortCodesDetailsModifiableGroup();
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
