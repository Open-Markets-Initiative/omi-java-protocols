package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.messages.application;

import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.AuctionType;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.CallOrPut;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.ClassFeeType;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.ContraLiquidityTimerRole;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.ContraLiquidityType;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.ContraMemberType;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.ContraOrderCapacity;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.ContraOrigin;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.ContraStrategyTimerRole;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.ContraTimeInForce;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.CorrectionType;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.DirectedStatus;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.EmeraldBboPostingIncrementIndicator;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.ExecutionExchange;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.LiquidityIndicator;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.LiquidityTimerRole;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.LiquidityType;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.MarketMakerRole;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.MarketState;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.MemberType;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.MmPriorityIndicator;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.OpenCloseIndicator;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.OrderCapacity;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.Origin;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.Side;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.StockExecutionDestination;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.StockShortSellIndicator;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.StrategyAuctionType;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.StrategyState;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.StrategyTimerRole;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.TimeInForce;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.TradeAction;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.TradeCondition;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.TradeType;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.TradedWithDirectedMm;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums.UnderlyingType;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.types.Codec;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.types.Message;
import omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.types.TextView;

/**
 * Represents the TradeMessage message from the ClearingTradeDrop protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate all Emerald trade-related content for entitled parties. Emerald sends trades, trade corrections and trade cancels using this message. This is a sequenced message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 310;

    /**
     * Where {@link #processingTime()} starts, from the message's start.
     */
    public static final int PROCESSING_TIME_OFFSET = 0;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 8;

    /**
     * Where {@link #tradeAsOfDate()} starts, from the message's start.
     */
    public static final int TRADE_AS_OF_DATE_OFFSET = 16;

    /**
     * Where {@link #tradeAction()} starts, from the message's start.
     */
    public static final int TRADE_ACTION_OFFSET = 20;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 21;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 22;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 26;

    /**
     * Where {@link #correctionNumber()} starts, from the message's start.
     */
    public static final int CORRECTION_NUMBER_OFFSET = 34;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 35;

    /**
     * Where {@link #referenceTradeTime()} starts, from the message's start.
     */
    public static final int REFERENCE_TRADE_TIME_OFFSET = 39;

    /**
     * Where {@link #referenceTradeId()} starts, from the message's start.
     */
    public static final int REFERENCE_TRADE_ID_OFFSET = 47;

    /**
     * Where {@link #referenceCorrectionNumber()} starts, from the message's start.
     */
    public static final int REFERENCE_CORRECTION_NUMBER_OFFSET = 51;

    /**
     * Where {@link #correctionType()} starts, from the message's start.
     */
    public static final int CORRECTION_TYPE_OFFSET = 52;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 53;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 57;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 73;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 77;

    /**
     * Where {@link #underlyingType()} starts, from the message's start.
     */
    public static final int UNDERLYING_TYPE_OFFSET = 88;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 89;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 95;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 99;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #callOrPut()} starts, from the message's start.
     */
    public static final int CALL_OR_PUT_OFFSET = 103;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 112;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 113;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 117;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 121;

    /**
     * Where {@link #classFeeType()} starts, from the message's start.
     */
    public static final int CLASS_FEE_TYPE_OFFSET = 130;

    /**
     * Where {@link #emeraldBboPostingIncrementIndicator()} starts, from the message's start.
     */
    public static final int EMERALD_BBO_POSTING_INCREMENT_INDICATOR_OFFSET = 131;

    /**
     * Where {@link #executionExchange()} starts, from the message's start.
     */
    public static final int EXECUTION_EXCHANGE_OFFSET = 132;

    /**
     * Where {@link #routedOrderQuantity()} starts, from the message's start.
     */
    public static final int ROUTED_ORDER_QUANTITY_OFFSET = 133;

    /**
     * Where {@link #marketMakerRole()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_ROLE_OFFSET = 137;

    /**
     * Where {@link #tradedWithDirectedMm()} starts, from the message's start.
     */
    public static final int TRADED_WITH_DIRECTED_MM_OFFSET = 138;

    /**
     * Where {@link #marketState()} starts, from the message's start.
     */
    public static final int MARKET_STATE_OFFSET = 139;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 140;

    /**
     * Where {@link #directedStatus()} starts, from the message's start.
     */
    public static final int DIRECTED_STATUS_OFFSET = 141;

    /**
     * Where {@link #strategyState()} starts, from the message's start.
     */
    public static final int STRATEGY_STATE_OFFSET = 142;

    /**
     * Where {@link #strategyAuctionType()} starts, from the message's start.
     */
    public static final int STRATEGY_AUCTION_TYPE_OFFSET = 143;

    /**
     * Where {@link #stockExecutionDestination()} starts, from the message's start.
     */
    public static final int STOCK_EXECUTION_DESTINATION_OFFSET = 144;

    /**
     * Where {@link #contraLiquidityType()} starts, from the message's start.
     */
    public static final int CONTRA_LIQUIDITY_TYPE_OFFSET = 145;

    /**
     * Where {@link #executingMpid()} starts, from the message's start.
     */
    public static final int EXECUTING_MPID_OFFSET = 158;

    /**
     * Where {@link #orderDate()} starts, from the message's start.
     */
    public static final int ORDER_DATE_OFFSET = 162;

    /**
     * Where {@link #fixOrderId()} starts, from the message's start.
     */
    public static final int FIX_ORDER_ID_OFFSET = 166;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 196;

    /**
     * Where {@link #bulkQuoteIndex()} starts, from the message's start.
     */
    public static final int BULK_QUOTE_INDEX_OFFSET = 200;

    /**
     * Where {@link #openCloseIndicator()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_INDICATOR_OFFSET = 201;

    /**
     * Where {@link #liquidityType()} starts, from the message's start.
     */
    public static final int LIQUIDITY_TYPE_OFFSET = 202;

    /**
     * Where {@link #mmPriorityIndicator()} starts, from the message's start.
     */
    public static final int MM_PRIORITY_INDICATOR_OFFSET = 203;

    /**
     * Where {@link #liquidityIndicator()} starts, from the message's start.
     */
    public static final int LIQUIDITY_INDICATOR_OFFSET = 204;

    /**
     * Where {@link #liquidityTimerRole()} starts, from the message's start.
     */
    public static final int LIQUIDITY_TIMER_ROLE_OFFSET = 205;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 206;

    /**
     * Where {@link #billingMpid()} starts, from the message's start.
     */
    public static final int BILLING_MPID_OFFSET = 207;

    /**
     * Where {@link #legReferenceId()} starts, from the message's start.
     */
    public static final int LEG_REFERENCE_ID_OFFSET = 211;

    /**
     * Where {@link #strategyTimerRole()} starts, from the message's start.
     */
    public static final int STRATEGY_TIMER_ROLE_OFFSET = 216;

    /**
     * Where {@link #stockShortSellIndicator()} starts, from the message's start.
     */
    public static final int STOCK_SHORT_SELL_INDICATOR_OFFSET = 217;

    /**
     * Where {@link #clearingMpid()} starts, from the message's start.
     */
    public static final int CLEARING_MPID_OFFSET = 222;

    /**
     * Where {@link #memberType()} starts, from the message's start.
     */
    public static final int MEMBER_TYPE_OFFSET = 226;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 227;

    /**
     * Where {@link #clearingNumber()} starts, from the message's start.
     */
    public static final int CLEARING_NUMBER_OFFSET = 228;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 232;

    /**
     * Where {@link #multiAccount()} starts, from the message's start.
     */
    public static final int MULTI_ACCOUNT_OFFSET = 236;

    /**
     * Where {@link #accountId()} starts, from the message's start.
     */
    public static final int ACCOUNT_ID_OFFSET = 241;

    /**
     * Where {@link #supplementaryId()} starts, from the message's start.
     */
    public static final int SUPPLEMENTARY_ID_OFFSET = 251;

    /**
     * Where {@link #allocationId()} starts, from the message's start.
     */
    public static final int ALLOCATION_ID_OFFSET = 264;

    /**
     * Where {@link #billingClearingNumber()} starts, from the message's start.
     */
    public static final int BILLING_CLEARING_NUMBER_OFFSET = 268;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 272;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 280;

    /**
     * Where {@link #contraMemberType()} starts, from the message's start.
     */
    public static final int CONTRA_MEMBER_TYPE_OFFSET = 284;

    /**
     * Where {@link #contraOrigin()} starts, from the message's start.
     */
    public static final int CONTRA_ORIGIN_OFFSET = 285;

    /**
     * Where {@link #contraClearingNumber()} starts, from the message's start.
     */
    public static final int CONTRA_CLEARING_NUMBER_OFFSET = 286;

    /**
     * Where {@link #contraCmta()} starts, from the message's start.
     */
    public static final int CONTRA_CMTA_OFFSET = 290;

    /**
     * Where {@link #contraTimeInForce()} starts, from the message's start.
     */
    public static final int CONTRA_TIME_IN_FORCE_OFFSET = 294;

    /**
     * Where {@link #contraLiquidityTimerRole()} starts, from the message's start.
     */
    public static final int CONTRA_LIQUIDITY_TIMER_ROLE_OFFSET = 295;

    /**
     * Where {@link #contraStrategyTimerRole()} starts, from the message's start.
     */
    public static final int CONTRA_STRATEGY_TIMER_ROLE_OFFSET = 296;

    /**
     * Where {@link #contraOrderCapacity()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_CAPACITY_OFFSET = 297;

    private final TextView underlyingSymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView securitySymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView executingMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView fixOrderIdView = new TextView(30, (byte) ' ', false, true);

    private final TextView billingMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView legReferenceIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView clearingMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView multiAccountView = new TextView(5, (byte) ' ', false, true);

    private final TextView accountIdView = new TextView(10, (byte) ' ', false, true);

    private final TextView supplementaryIdView = new TextView(13, (byte) ' ', false, true);

    private final TextView allocationIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Time at which Emerald system (Matching Engine) processed this trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long processingTime() {
        return Codec.getLongLE(buffer, offset + PROCESSING_TIME_OFFSET);
    }

    /**
     * Automatic Trades: Time at which the Matching Engine created this trade. Will be same as Processing Time. Manual Trades: Trade Time of the new manual trade. Trades cancels, corrections: Trade Time of the original trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeTime() {
        return Codec.getLongLE(buffer, offset + TRADE_TIME_OFFSET);
    }

    /**
     * As-of Date for As-of Trades. Format: YYYYMMDD. Zero for non As-of Trades.
     *
     * @return the value
     */
    public long tradeAsOfDate() {
        return Codec.getIntLE(buffer, offset + TRADE_AS_OF_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Note that New trades and Trade Cancel messages can also be generated due to a Clearing changing correction. See Correction Type field for details.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeActionRaw()}
     */
    public TradeAction tradeAction() {
        return TradeAction.get(tradeActionRaw());
    }

    /**
     * Note that New trades and Trade Cancel messages can also be generated due to a Clearing changing correction. See Correction Type field for details.
     *
     * @return the value as it was sent
     */
    public char tradeActionRaw() {
        return (char) (buffer.getByte(offset + TRADE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Trade Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Trade Type
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Emerald- assigned unique Trade ID for the day. For corrections and cancels, this is the trade ID of the original trade. When used in conjunction with Correction Number, Side and Trade Action, this is a unique identifier for each clearing trade.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald- assigned unique Execution ID. Each side of the Clearing trade will have a unique Execution ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Trade correction number. Used to identify version of the trade being corrected or canceled. Increments by 1 for each subsequent correction. While this is 0 for new trades, new trades resulting from corrections may have a non-zero number.
     *
     * @return the value
     */
    public short correctionNumber() {
        return (short) (buffer.getByte(offset + CORRECTION_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * All clearing trades generated from a single Engine transaction will have the same transaction ID
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntLE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of the parent trade (version of this trade that was active prior to this correction) in case of a correction or a new trade generated due to correction. 0 otherwise.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long referenceTradeTime() {
        return Codec.getLongLE(buffer, offset + REFERENCE_TRADE_TIME_OFFSET);
    }

    /**
     * Trade ID of the parent trade in case of a correction or a new trade generated due to correction. 0 otherwise.
     *
     * @return the value
     */
    public long referenceTradeId() {
        return Codec.getIntLE(buffer, offset + REFERENCE_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Correction Number of the parent trade in case of a correction or a new trade generated due to correction. 0 otherwise.
     *
     * @return the value
     */
    public short referenceCorrectionNumber() {
        return (short) (buffer.getByte(offset + REFERENCE_CORRECTION_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Gives more information to the user when this is a correction.
     *
     * @return the value, or null when the protocol declares none for {@link #correctionTypeRaw()}
     */
    public CorrectionType correctionType() {
        return CorrectionType.get(correctionTypeRaw());
    }

    /**
     * Gives more information to the user when this is a correction.
     *
     * @return the value as it was sent
     */
    public char correctionTypeRaw() {
        return (char) (buffer.getByte(offset + CORRECTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Unique ID assigned by Emerald for this event. Can be used to order events. Event Type S Event ID will equal zero
     *
     * @return the value
     */
    public long eventId() {
        return Codec.getIntLE(buffer, offset + EVENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald- assigned unique Complex Strategy ID for the day. Populated only for complex trades, otherwise set to zero.
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option leg: Emerald Product ID mapped to a given option. It is assigned per trading session and is valid for that session. Stock leg: 0 (zero)
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying Symbol for the option or stock leg. Format for Stock Leg: OCC Options Underlying Symbol (default) or Stock Ticker Symbol (configurable)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Underlying Type
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingTypeRaw()}
     */
    public UnderlyingType underlyingType() {
        return UnderlyingType.get(underlyingTypeRaw());
    }

    /**
     * Underlying Type
     *
     * @return the value as it was sent
     */
    public char underlyingTypeRaw() {
        return (char) (buffer.getByte(offset + UNDERLYING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Option leg: Option Security Symbol. Stock leg: Filled with spaces = N/A (Not Applicable)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Option leg: Option Security Symbol. Stock leg: Filled with spaces = N/A (Not Applicable)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Option leg: Expiration date of the option in YYYYMMDD format. Stock leg: 0 (zero)
     *
     * @return the value
     */
    public long expirationDate() {
        return Codec.getIntLE(buffer, offset + EXPIRATION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option leg: Explicit strike price of the option. Refer to data types for field processing notes. Stock leg: 0 (zero)
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getIntLE(buffer, offset + STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option leg: Option Type
     *
     * @return the value, or null when the protocol declares none for {@link #callOrPutRaw()}
     */
    public CallOrPut callOrPut() {
        return CallOrPut.get(callOrPutRaw());
    }

    /**
     * Option leg: Option Type
     *
     * @return the value as it was sent
     */
    public char callOrPutRaw() {
        return (char) (buffer.getByte(offset + CALL_OR_PUT_OFFSET) & 0xFF);
    }

    /**
     * The side of the trade on which this receiver was involved in.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The side of the trade on which this receiver was involved in.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Trade price. In case of a corrected trade, this is the corrected trade price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of option contracts or stock shares traded in this clearing trade. In case of a corrected trade, this is the corrected trade size.
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * See Appendix A: Trade Conditions for list of possible values. CTD Version 1.0 will always have a Regular trade condition (= ‘ ‘ / space) for all system generated automatic trades. In case of a corrected trade, this is the corrected trade condition.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * See Appendix A: Trade Conditions for list of possible values. CTD Version 1.0 will always have a Regular trade condition (= ‘ ‘ / space) for all system generated automatic trades. In case of a corrected trade, this is the corrected trade condition.
     *
     * @return the value as it was sent
     */
    public char tradeConditionRaw() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Class Fee Type
     *
     * @return the value, or null when the protocol declares none for {@link #classFeeTypeRaw()}
     */
    public ClassFeeType classFeeType() {
        return ClassFeeType.get(classFeeTypeRaw());
    }

    /**
     * Class Fee Type
     *
     * @return the value as it was sent
     */
    public char classFeeTypeRaw() {
        return (char) (buffer.getByte(offset + CLASS_FEE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Option leg: This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Emerald
     *
     * @return the value, or null when the protocol declares none for {@link #emeraldBboPostingIncrementIndicatorRaw()}
     */
    public EmeraldBboPostingIncrementIndicator emeraldBboPostingIncrementIndicator() {
        return EmeraldBboPostingIncrementIndicator.get(emeraldBboPostingIncrementIndicatorRaw());
    }

    /**
     * Option leg: This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Emerald
     *
     * @return the value as it was sent
     */
    public char emeraldBboPostingIncrementIndicatorRaw() {
        return (char) (buffer.getByte(offset + EMERALD_BBO_POSTING_INCREMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Option leg: Market where a customer option order was traded after routing from Emerald
     *
     * @return the value, or null when the protocol declares none for {@link #executionExchangeRaw()}
     */
    public ExecutionExchange executionExchange() {
        return ExecutionExchange.get(executionExchangeRaw());
    }

    /**
     * Option leg: Market where a customer option order was traded after routing from Emerald
     *
     * @return the value as it was sent
     */
    public char executionExchangeRaw() {
        return (char) (buffer.getByte(offset + EXECUTION_EXCHANGE_OFFSET) & 0xFF);
    }

    /**
     * This contains 0 (zero) for trades at Emerald. For trades resulting from Orders routed to other exchanges, this contains total routed quantity that will be useful in calculating away-exchange block size billing rate.
     *
     * @return the value
     */
    public long routedOrderQuantity() {
        return Codec.getIntLE(buffer, offset + ROUTED_ORDER_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Pertains to this side.
     *
     * @return the value, or null when the protocol declares none for {@link #marketMakerRoleRaw()}
     */
    public MarketMakerRole marketMakerRole() {
        return MarketMakerRole.get(marketMakerRoleRaw());
    }

    /**
     * Pertains to this side.
     *
     * @return the value as it was sent
     */
    public char marketMakerRoleRaw() {
        return (char) (buffer.getByte(offset + MARKET_MAKER_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the trade occurred with the MM to which the order was Directed
     *
     * @return the value, or null when the protocol declares none for {@link #tradedWithDirectedMmRaw()}
     */
    public TradedWithDirectedMm tradedWithDirectedMm() {
        return TradedWithDirectedMm.get(tradedWithDirectedMmRaw());
    }

    /**
     * Indicates if the trade occurred with the MM to which the order was Directed
     *
     * @return the value as it was sent
     */
    public char tradedWithDirectedMmRaw() {
        return (char) (buffer.getByte(offset + TRADED_WITH_DIRECTED_MM_OFFSET) & 0xFF);
    }

    /**
     * Simple Market State
     *
     * @return the value, or null when the protocol declares none for {@link #marketStateRaw()}
     */
    public MarketState marketState() {
        return MarketState.get(marketStateRaw());
    }

    /**
     * Simple Market State
     *
     * @return the value as it was sent
     */
    public char marketStateRaw() {
        return (char) (buffer.getByte(offset + MARKET_STATE_OFFSET) & 0xFF);
    }

    /**
     * Simple Market Auction Type. Only applicable when Market State is Auction.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Simple Market Auction Type. Only applicable when Market State is Auction.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Status of directed order flow.
     *
     * @return the value, or null when the protocol declares none for {@link #directedStatusRaw()}
     */
    public DirectedStatus directedStatus() {
        return DirectedStatus.get(directedStatusRaw());
    }

    /**
     * Status of directed order flow.
     *
     * @return the value as it was sent
     */
    public char directedStatusRaw() {
        return (char) (buffer.getByte(offset + DIRECTED_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Strategy State
     *
     * @return the value, or null when the protocol declares none for {@link #strategyStateRaw()}
     */
    public StrategyState strategyState() {
        return StrategyState.get(strategyStateRaw());
    }

    /**
     * Strategy State
     *
     * @return the value as it was sent
     */
    public char strategyStateRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_STATE_OFFSET) & 0xFF);
    }

    /**
     * Only applicable when Strategy State is Standard Auction.
     *
     * @return the value, or null when the protocol declares none for {@link #strategyAuctionTypeRaw()}
     */
    public StrategyAuctionType strategyAuctionType() {
        return StrategyAuctionType.get(strategyAuctionTypeRaw());
    }

    /**
     * Only applicable when Strategy State is Standard Auction.
     *
     * @return the value as it was sent
     */
    public char strategyAuctionTypeRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Stock leg: Stock trading/reporting venue that will report and clear the stock leg trade.
     *
     * @return the value, or null when the protocol declares none for {@link #stockExecutionDestinationRaw()}
     */
    public StockExecutionDestination stockExecutionDestination() {
        return StockExecutionDestination.get(stockExecutionDestinationRaw());
    }

    /**
     * Stock leg: Stock trading/reporting venue that will report and clear the stock leg trade.
     *
     * @return the value as it was sent
     */
    public char stockExecutionDestinationRaw() {
        return (char) (buffer.getByte(offset + STOCK_EXECUTION_DESTINATION_OFFSET) & 0xFF);
    }

    /**
     * Contra Liquidity Type
     *
     * @return the value, or null when the protocol declares none for {@link #contraLiquidityTypeRaw()}
     */
    public ContraLiquidityType contraLiquidityType() {
        return ContraLiquidityType.get(contraLiquidityTypeRaw());
    }

    /**
     * Contra Liquidity Type
     *
     * @return the value as it was sent
     */
    public char contraLiquidityTypeRaw() {
        return (char) (buffer.getByte(offset + CONTRA_LIQUIDITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * For Trades due to Orders: MPID of the EEM/OFP (SenderSubID field in FIX order or FirmMPID for Emerald PRIME/cPRIME Order; Note that this will be different than Clearing MPID for MM FIX orders). For Trades due to Quotes, eQuotes: MM MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executingMpid() {
        return executingMpidView.wrap(buffer, offset + EXECUTING_MPID_OFFSET);
    }

    /**
     * For Trades due to Orders: MPID of the EEM/OFP (SenderSubID field in FIX order or FirmMPID for Emerald PRIME/cPRIME Order; Note that this will be different than Clearing MPID for MM FIX orders). For Trades due to Quotes, eQuotes: MM MPID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executingMpidRaw() {
        return (Codec.getIntBE(buffer, offset + EXECUTING_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * For Trades due to Orders: Format: YYYYMMDD. For Trades due to Quotes, eQuotes: zero.
     *
     * @return the value
     */
    public long orderDate() {
        return Codec.getIntLE(buffer, offset + ORDER_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Trades due to Orders: Firm assigned Order ID sent via the CLOrderID FIX field. For Trades due to Quotes, eQuotes: Spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fixOrderId() {
        return fixOrderIdView.wrap(buffer, offset + FIX_ORDER_ID_OFFSET);
    }

    /**
     * For Trades due to Quotes, eQuotes: Firm assigned ID of the Quote or eQuote. For Trades due to Orders: zero.
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Trades due to Quotes: Index assigned by Emerald to each quote in bulk quote (Index = quote position in the bulk quote). For Trades due to Orders, eQuotes: zero.
     *
     * @return the value
     */
    public short bulkQuoteIndex() {
        return (short) (buffer.getByte(offset + BULK_QUOTE_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Option leg: Open/Close Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseIndicatorRaw()}
     */
    public OpenCloseIndicator openCloseIndicator() {
        return OpenCloseIndicator.get(openCloseIndicatorRaw());
    }

    /**
     * Option leg: Open/Close Indicator
     *
     * @return the value as it was sent
     */
    public char openCloseIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Pertains to this side.
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityTypeRaw()}
     */
    public LiquidityType liquidityType() {
        return LiquidityType.get(liquidityTypeRaw());
    }

    /**
     * Pertains to this side.
     *
     * @return the value as it was sent
     */
    public char liquidityTypeRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Pertains to this side only if this side belongs to a market maker.
     *
     * @return the value, or null when the protocol declares none for {@link #mmPriorityIndicatorRaw()}
     */
    public MmPriorityIndicator mmPriorityIndicator() {
        return MmPriorityIndicator.get(mmPriorityIndicatorRaw());
    }

    /**
     * Pertains to this side only if this side belongs to a market maker.
     *
     * @return the value as it was sent
     */
    public char mmPriorityIndicatorRaw() {
        return (char) (buffer.getByte(offset + MM_PRIORITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Pertains to this side.
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityIndicatorRaw()}
     */
    public LiquidityIndicator liquidityIndicator() {
        return LiquidityIndicator.get(liquidityIndicatorRaw());
    }

    /**
     * Pertains to this side.
     *
     * @return the value as it was sent
     */
    public char liquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * When the liquidity is involved in a trade occurring in a Emerald PRIME Auction or Timer Event, this field contains the role of the liquidity.
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityTimerRoleRaw()}
     */
    public LiquidityTimerRole liquidityTimerRole() {
        return LiquidityTimerRole.get(liquidityTimerRoleRaw());
    }

    /**
     * When the liquidity is involved in a trade occurring in a Emerald PRIME Auction or Timer Event, this field contains the role of the liquidity.
     *
     * @return the value as it was sent
     */
    public char liquidityTimerRoleRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_TIMER_ROLE_OFFSET) & 0xFF);
    }

    /**
     * TimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * TimeInForce
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * For Trades due to Orders: specifies the MPID that is being Billed. This defaults to the same as the Executing MPID unless an alternative MPID is specified on order entry. For Trades due to Quotes, eQuotes: MM MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView billingMpid() {
        return billingMpidView.wrap(buffer, offset + BILLING_MPID_OFFSET);
    }

    /**
     * For Trades due to Orders: specifies the MPID that is being Billed. This defaults to the same as the Executing MPID unless an alternative MPID is specified on order entry. For Trades due to Quotes, eQuotes: MM MPID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long billingMpidRaw() {
        return (Codec.getIntBE(buffer, offset + BILLING_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client specified ID in FIX complex order for the leg corresponding to the option in this trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legReferenceId() {
        return legReferenceIdView.wrap(buffer, offset + LEG_REFERENCE_ID_OFFSET);
    }

    /**
     * Client specified ID in FIX complex order for the leg corresponding to the option in this trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long legReferenceIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + LEG_REFERENCE_ID_OFFSET);
    }

    /**
     * When the liquidity is involved in a trade occurring in a Complex Standard Auction as defined in field Strategy Auction Type, or a cPRIME auction or cC2C or cQCC crossing, this field contains the role of the liquidity.
     *
     * @return the value, or null when the protocol declares none for {@link #strategyTimerRoleRaw()}
     */
    public StrategyTimerRole strategyTimerRole() {
        return StrategyTimerRole.get(strategyTimerRoleRaw());
    }

    /**
     * When the liquidity is involved in a trade occurring in a Complex Standard Auction as defined in field Strategy Auction Type, or a cPRIME auction or cC2C or cQCC crossing, this field contains the role of the liquidity.
     *
     * @return the value as it was sent
     */
    public char strategyTimerRoleRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_TIMER_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Stock Short Sell indicator
     *
     * @return the value, or null when the protocol declares none for {@link #stockShortSellIndicatorRaw()}
     */
    public StockShortSellIndicator stockShortSellIndicator() {
        return StockShortSellIndicator.get(stockShortSellIndicatorRaw());
    }

    /**
     * Stock Short Sell indicator
     *
     * @return the value as it was sent
     */
    public char stockShortSellIndicatorRaw() {
        return (char) (buffer.getByte(offset + STOCK_SHORT_SELL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Option leg: Clearing MPID of the member. Stock leg: Underlying MPID or the DTC Account number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingMpid() {
        return clearingMpidView.wrap(buffer, offset + CLEARING_MPID_OFFSET);
    }

    /**
     * Option leg: Clearing MPID of the member. Stock leg: Underlying MPID or the DTC Account number
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingMpidRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Member Type
     *
     * @return the value, or null when the protocol declares none for {@link #memberTypeRaw()}
     */
    public MemberType memberType() {
        return MemberType.get(memberTypeRaw());
    }

    /**
     * Member Type
     *
     * @return the value as it was sent
     */
    public char memberTypeRaw() {
        return (char) (buffer.getByte(offset + MEMBER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Origin
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * Origin
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Option leg: OCC Clearing number. Stock leg: 0 (zero)
     *
     * @return the value
     */
    public long clearingNumber() {
        return Codec.getIntLE(buffer, offset + CLEARING_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option leg: CMTA in case of a give-up trade. Stock leg: 0 (zero)
     *
     * @return the value
     */
    public long cmta() {
        return Codec.getIntLE(buffer, offset + CMTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sub or multi account ID specified in FIX order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView multiAccount() {
        return multiAccountView.wrap(buffer, offset + MULTI_ACCOUNT_OFFSET);
    }

    /**
     * Sub or multi account ID specified in FIX order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long multiAccountRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MULTI_ACCOUNT_OFFSET);
    }

    /**
     * Account ID that is supplied in the FIX order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountId() {
        return accountIdView.wrap(buffer, offset + ACCOUNT_ID_OFFSET);
    }

    /**
     * Supplementary ID supplied in the Text field of the FIX order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView supplementaryId() {
        return supplementaryIdView.wrap(buffer, offset + SUPPLEMENTARY_ID_OFFSET);
    }

    /**
     * Individual Allocation ID (Tag 467) for each Emerald PRIME/cPRIME Order participant supplied in the FIX New Order Cross. If not applicable, filled with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView allocationId() {
        return allocationIdView.wrap(buffer, offset + ALLOCATION_ID_OFFSET);
    }

    /**
     * Individual Allocation ID (Tag 467) for each Emerald PRIME/cPRIME Order participant supplied in the FIX New Order Cross. If not applicable, filled with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long allocationIdRaw() {
        return (Codec.getIntBE(buffer, offset + ALLOCATION_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * OCC Clearing number to be billed. This defaults to the same as the Clearing Number unless an alternative Billing MPID is specified on order entry. For Trades due to Quotes, eQuotes: MM Clearing Number.
     *
     * @return the value
     */
    public long billingClearingNumber() {
        return Codec.getIntLE(buffer, offset + BILLING_CLEARING_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Order Capacity
     *
     * @return the value as it was sent
     */
    public char orderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Contra side: Option leg: MPID of the member. Stock leg: Underlying MPID or the DTC Account number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Contra side: Option leg: MPID of the member. Stock leg: Underlying MPID or the DTC Account number
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Member Type
     *
     * @return the value, or null when the protocol declares none for {@link #contraMemberTypeRaw()}
     */
    public ContraMemberType contraMemberType() {
        return ContraMemberType.get(contraMemberTypeRaw());
    }

    /**
     * Member Type
     *
     * @return the value as it was sent
     */
    public char contraMemberTypeRaw() {
        return (char) (buffer.getByte(offset + CONTRA_MEMBER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Origin
     *
     * @return the value, or null when the protocol declares none for {@link #contraOriginRaw()}
     */
    public ContraOrigin contraOrigin() {
        return ContraOrigin.get(contraOriginRaw());
    }

    /**
     * Origin
     *
     * @return the value as it was sent
     */
    public char contraOriginRaw() {
        return (char) (buffer.getByte(offset + CONTRA_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Option leg: OCC Clearing number. Stock leg: 0 (zero)
     *
     * @return the value
     */
    public long contraClearingNumber() {
        return Codec.getIntLE(buffer, offset + CONTRA_CLEARING_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option leg: CMTA in case of a give-up trade. Stock leg: 0 (zero)
     *
     * @return the value
     */
    public long contraCmta() {
        return Codec.getIntLE(buffer, offset + CONTRA_CMTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ContraTimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #contraTimeInForceRaw()}
     */
    public ContraTimeInForce contraTimeInForce() {
        return ContraTimeInForce.get(contraTimeInForceRaw());
    }

    /**
     * ContraTimeInForce
     *
     * @return the value as it was sent
     */
    public char contraTimeInForceRaw() {
        return (char) (buffer.getByte(offset + CONTRA_TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * When the liquidity is involved in a trade occurring in a Emerald PRIME Auction or Timer Event, this field contains the role of the contra liquidity.
     *
     * @return the value, or null when the protocol declares none for {@link #contraLiquidityTimerRoleRaw()}
     */
    public ContraLiquidityTimerRole contraLiquidityTimerRole() {
        return ContraLiquidityTimerRole.get(contraLiquidityTimerRoleRaw());
    }

    /**
     * When the liquidity is involved in a trade occurring in a Emerald PRIME Auction or Timer Event, this field contains the role of the contra liquidity.
     *
     * @return the value as it was sent
     */
    public char contraLiquidityTimerRoleRaw() {
        return (char) (buffer.getByte(offset + CONTRA_LIQUIDITY_TIMER_ROLE_OFFSET) & 0xFF);
    }

    /**
     * When the liquidity is involved in a trade occurring in a Complex Standard Auction as defined in field Strategy Auction Type, or a cPRIME auction or cC2C or cQCC crossing, this field contains the role of the liquidity.
     *
     * @return the value, or null when the protocol declares none for {@link #contraStrategyTimerRoleRaw()}
     */
    public ContraStrategyTimerRole contraStrategyTimerRole() {
        return ContraStrategyTimerRole.get(contraStrategyTimerRoleRaw());
    }

    /**
     * When the liquidity is involved in a trade occurring in a Complex Standard Auction as defined in field Strategy Auction Type, or a cPRIME auction or cC2C or cQCC crossing, this field contains the role of the liquidity.
     *
     * @return the value as it was sent
     */
    public char contraStrategyTimerRoleRaw() {
        return (char) (buffer.getByte(offset + CONTRA_STRATEGY_TIMER_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Order Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #contraOrderCapacityRaw()}
     */
    public ContraOrderCapacity contraOrderCapacity() {
        return ContraOrderCapacity.get(contraOrderCapacityRaw());
    }

    /**
     * Order Capacity
     *
     * @return the value as it was sent
     */
    public char contraOrderCapacityRaw() {
        return (char) (buffer.getByte(offset + CONTRA_ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("processingTime=").append(Long.toUnsignedString(processingTime()));
        builder.append(", tradeTime=").append(Long.toUnsignedString(tradeTime()));
        builder.append(", tradeAsOfDate=").append(tradeAsOfDate());
        TradeAction tradeAction = tradeAction();
        if (tradeAction == null) {
            builder.append(", tradeAction=").append(tradeActionRaw());
        }
        else {
            builder.append(", tradeAction=").append(tradeAction.name());
        }
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", tradeId=").append(tradeId());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", correctionNumber=").append(correctionNumber());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", referenceTradeTime=").append(Long.toUnsignedString(referenceTradeTime()));
        builder.append(", referenceTradeId=").append(referenceTradeId());
        builder.append(", referenceCorrectionNumber=").append(referenceCorrectionNumber());
        CorrectionType correctionType = correctionType();
        if (correctionType == null) {
            builder.append(", correctionType=").append(correctionTypeRaw());
        }
        else {
            builder.append(", correctionType=").append(correctionType.name());
        }
        builder.append(", eventId=").append(eventId());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", productId=").append(productId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        UnderlyingType underlyingType = underlyingType();
        if (underlyingType == null) {
            builder.append(", underlyingType=").append(underlyingTypeRaw());
        }
        else {
            builder.append(", underlyingType=").append(underlyingType.name());
        }
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expirationDate=").append(expirationDate());
        builder.append(", strikePrice=").append(strikePrice());
        CallOrPut callOrPut = callOrPut();
        if (callOrPut == null) {
            builder.append(", callOrPut=").append(callOrPutRaw());
        }
        else {
            builder.append(", callOrPut=").append(callOrPut.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", size=").append(size());
        TradeCondition tradeCondition = tradeCondition();
        if (tradeCondition == null) {
            builder.append(", tradeCondition=").append(tradeConditionRaw());
        }
        else {
            builder.append(", tradeCondition=").append(tradeCondition.name());
        }
        ClassFeeType classFeeType = classFeeType();
        if (classFeeType == null) {
            builder.append(", classFeeType=").append(classFeeTypeRaw());
        }
        else {
            builder.append(", classFeeType=").append(classFeeType.name());
        }
        EmeraldBboPostingIncrementIndicator emeraldBboPostingIncrementIndicator = emeraldBboPostingIncrementIndicator();
        if (emeraldBboPostingIncrementIndicator == null) {
            builder.append(", emeraldBboPostingIncrementIndicator=").append(emeraldBboPostingIncrementIndicatorRaw());
        }
        else {
            builder.append(", emeraldBboPostingIncrementIndicator=").append(emeraldBboPostingIncrementIndicator.name());
        }
        ExecutionExchange executionExchange = executionExchange();
        if (executionExchange == null) {
            builder.append(", executionExchange=").append(executionExchangeRaw());
        }
        else {
            builder.append(", executionExchange=").append(executionExchange.name());
        }
        builder.append(", routedOrderQuantity=").append(routedOrderQuantity());
        MarketMakerRole marketMakerRole = marketMakerRole();
        if (marketMakerRole == null) {
            builder.append(", marketMakerRole=").append(marketMakerRoleRaw());
        }
        else {
            builder.append(", marketMakerRole=").append(marketMakerRole.name());
        }
        TradedWithDirectedMm tradedWithDirectedMm = tradedWithDirectedMm();
        if (tradedWithDirectedMm == null) {
            builder.append(", tradedWithDirectedMm=").append(tradedWithDirectedMmRaw());
        }
        else {
            builder.append(", tradedWithDirectedMm=").append(tradedWithDirectedMm.name());
        }
        MarketState marketState = marketState();
        if (marketState == null) {
            builder.append(", marketState=").append(marketStateRaw());
        }
        else {
            builder.append(", marketState=").append(marketState.name());
        }
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        DirectedStatus directedStatus = directedStatus();
        if (directedStatus == null) {
            builder.append(", directedStatus=").append(directedStatusRaw());
        }
        else {
            builder.append(", directedStatus=").append(directedStatus.name());
        }
        StrategyState strategyState = strategyState();
        if (strategyState == null) {
            builder.append(", strategyState=").append(strategyStateRaw());
        }
        else {
            builder.append(", strategyState=").append(strategyState.name());
        }
        StrategyAuctionType strategyAuctionType = strategyAuctionType();
        if (strategyAuctionType == null) {
            builder.append(", strategyAuctionType=").append(strategyAuctionTypeRaw());
        }
        else {
            builder.append(", strategyAuctionType=").append(strategyAuctionType.name());
        }
        StockExecutionDestination stockExecutionDestination = stockExecutionDestination();
        if (stockExecutionDestination == null) {
            builder.append(", stockExecutionDestination=").append(stockExecutionDestinationRaw());
        }
        else {
            builder.append(", stockExecutionDestination=").append(stockExecutionDestination.name());
        }
        ContraLiquidityType contraLiquidityType = contraLiquidityType();
        if (contraLiquidityType == null) {
            builder.append(", contraLiquidityType=").append(contraLiquidityTypeRaw());
        }
        else {
            builder.append(", contraLiquidityType=").append(contraLiquidityType.name());
        }
        builder.append(", executingMpid=").append(executingMpid());
        builder.append(", orderDate=").append(orderDate());
        builder.append(", fixOrderId=").append(fixOrderId());
        builder.append(", clientMessageId=").append(clientMessageId());
        builder.append(", bulkQuoteIndex=").append(bulkQuoteIndex());
        OpenCloseIndicator openCloseIndicator = openCloseIndicator();
        if (openCloseIndicator == null) {
            builder.append(", openCloseIndicator=").append(openCloseIndicatorRaw());
        }
        else {
            builder.append(", openCloseIndicator=").append(openCloseIndicator.name());
        }
        LiquidityType liquidityType = liquidityType();
        if (liquidityType == null) {
            builder.append(", liquidityType=").append(liquidityTypeRaw());
        }
        else {
            builder.append(", liquidityType=").append(liquidityType.name());
        }
        MmPriorityIndicator mmPriorityIndicator = mmPriorityIndicator();
        if (mmPriorityIndicator == null) {
            builder.append(", mmPriorityIndicator=").append(mmPriorityIndicatorRaw());
        }
        else {
            builder.append(", mmPriorityIndicator=").append(mmPriorityIndicator.name());
        }
        LiquidityIndicator liquidityIndicator = liquidityIndicator();
        if (liquidityIndicator == null) {
            builder.append(", liquidityIndicator=").append(liquidityIndicatorRaw());
        }
        else {
            builder.append(", liquidityIndicator=").append(liquidityIndicator.name());
        }
        LiquidityTimerRole liquidityTimerRole = liquidityTimerRole();
        if (liquidityTimerRole == null) {
            builder.append(", liquidityTimerRole=").append(liquidityTimerRoleRaw());
        }
        else {
            builder.append(", liquidityTimerRole=").append(liquidityTimerRole.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", billingMpid=").append(billingMpid());
        builder.append(", legReferenceId=").append(legReferenceId());
        StrategyTimerRole strategyTimerRole = strategyTimerRole();
        if (strategyTimerRole == null) {
            builder.append(", strategyTimerRole=").append(strategyTimerRoleRaw());
        }
        else {
            builder.append(", strategyTimerRole=").append(strategyTimerRole.name());
        }
        StockShortSellIndicator stockShortSellIndicator = stockShortSellIndicator();
        if (stockShortSellIndicator == null) {
            builder.append(", stockShortSellIndicator=").append(stockShortSellIndicatorRaw());
        }
        else {
            builder.append(", stockShortSellIndicator=").append(stockShortSellIndicator.name());
        }
        builder.append(", clearingMpid=").append(clearingMpid());
        MemberType memberType = memberType();
        if (memberType == null) {
            builder.append(", memberType=").append(memberTypeRaw());
        }
        else {
            builder.append(", memberType=").append(memberType.name());
        }
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", clearingNumber=").append(clearingNumber());
        builder.append(", cmta=").append(cmta());
        builder.append(", multiAccount=").append(multiAccount());
        builder.append(", accountId=").append(accountId());
        builder.append(", supplementaryId=").append(supplementaryId());
        builder.append(", allocationId=").append(allocationId());
        builder.append(", billingClearingNumber=").append(billingClearingNumber());
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        builder.append(", mpid=").append(mpid());
        ContraMemberType contraMemberType = contraMemberType();
        if (contraMemberType == null) {
            builder.append(", contraMemberType=").append(contraMemberTypeRaw());
        }
        else {
            builder.append(", contraMemberType=").append(contraMemberType.name());
        }
        ContraOrigin contraOrigin = contraOrigin();
        if (contraOrigin == null) {
            builder.append(", contraOrigin=").append(contraOriginRaw());
        }
        else {
            builder.append(", contraOrigin=").append(contraOrigin.name());
        }
        builder.append(", contraClearingNumber=").append(contraClearingNumber());
        builder.append(", contraCmta=").append(contraCmta());
        ContraTimeInForce contraTimeInForce = contraTimeInForce();
        if (contraTimeInForce == null) {
            builder.append(", contraTimeInForce=").append(contraTimeInForceRaw());
        }
        else {
            builder.append(", contraTimeInForce=").append(contraTimeInForce.name());
        }
        ContraLiquidityTimerRole contraLiquidityTimerRole = contraLiquidityTimerRole();
        if (contraLiquidityTimerRole == null) {
            builder.append(", contraLiquidityTimerRole=").append(contraLiquidityTimerRoleRaw());
        }
        else {
            builder.append(", contraLiquidityTimerRole=").append(contraLiquidityTimerRole.name());
        }
        ContraStrategyTimerRole contraStrategyTimerRole = contraStrategyTimerRole();
        if (contraStrategyTimerRole == null) {
            builder.append(", contraStrategyTimerRole=").append(contraStrategyTimerRoleRaw());
        }
        else {
            builder.append(", contraStrategyTimerRole=").append(contraStrategyTimerRole.name());
        }
        ContraOrderCapacity contraOrderCapacity = contraOrderCapacity();
        if (contraOrderCapacity == null) {
            builder.append(", contraOrderCapacity=").append(contraOrderCapacityRaw());
        }
        else {
            builder.append(", contraOrderCapacity=").append(contraOrderCapacity.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
