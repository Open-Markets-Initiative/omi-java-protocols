package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.messages.application;

import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.CallOrPut;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.ClassFeeType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.ContraFixLiquidityRole;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.ContraLiquidityType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.ContraMemberType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.ContraOrderCapacity;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.ContraOrigin;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.ContraTimeInForce;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.CorrectionType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.ExecutionExchange;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.FixLiquidityRole;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.FreeTradingCondition;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.LiquidityIndicator;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.LiquidityType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.MarketState;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.MemberType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.OpenCloseIndicator;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.OrderCapacity;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.Origin;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.SapphireBboPostingIncrementIndicator;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.Side;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.StockExecutionDestination;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.StockShortSellIndicator;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.TimeInForce;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.TradeAction;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.TradeCondition;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.TradeType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums.UnderlyingType;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Message;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.TextView;

/**
 * Represents the TradeMessage message from the ClearingTradeDrop protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate all Sapphire trade related content for entitled parties. Sapphire sends trades, trade corrections and trade cancels using this message. This is a sequenced message.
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
    public static final int BYTE_LENGTH = 318;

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
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 53;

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
     * Where {@link #sapphireBboPostingIncrementIndicator()} starts, from the message's start.
     */
    public static final int SAPPHIRE_BBO_POSTING_INCREMENT_INDICATOR_OFFSET = 131;

    /**
     * Where {@link #executionExchange()} starts, from the message's start.
     */
    public static final int EXECUTION_EXCHANGE_OFFSET = 132;

    /**
     * Where {@link #routedOrderQuantity()} starts, from the message's start.
     */
    public static final int ROUTED_ORDER_QUANTITY_OFFSET = 133;

    /**
     * Where {@link #marketState()} starts, from the message's start.
     */
    public static final int MARKET_STATE_OFFSET = 137;

    /**
     * Where {@link #freeTradingCondition()} starts, from the message's start.
     */
    public static final int FREE_TRADING_CONDITION_OFFSET = 138;

    /**
     * Where {@link #stockExecutionDestination()} starts, from the message's start.
     */
    public static final int STOCK_EXECUTION_DESTINATION_OFFSET = 139;

    /**
     * Where {@link #fixLiquidityRole()} starts, from the message's start.
     */
    public static final int FIX_LIQUIDITY_ROLE_OFFSET = 140;

    /**
     * Where {@link #contraLiquidityType()} starts, from the message's start.
     */
    public static final int CONTRA_LIQUIDITY_TYPE_OFFSET = 141;

    /**
     * Where {@link #contraFixLiquidityRole()} starts, from the message's start.
     */
    public static final int CONTRA_FIX_LIQUIDITY_ROLE_OFFSET = 142;

    /**
     * Where {@link #executingMpid()} starts, from the message's start.
     */
    public static final int EXECUTING_MPID_OFFSET = 159;

    /**
     * Where {@link #orderDate()} starts, from the message's start.
     */
    public static final int ORDER_DATE_OFFSET = 163;

    /**
     * Where {@link #fixOrderId()} starts, from the message's start.
     */
    public static final int FIX_ORDER_ID_OFFSET = 167;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 197;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 201;

    /**
     * Where {@link #bulkLiquidityIndex()} starts, from the message's start.
     */
    public static final int BULK_LIQUIDITY_INDEX_OFFSET = 205;

    /**
     * Where {@link #openCloseIndicator()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_INDICATOR_OFFSET = 206;

    /**
     * Where {@link #liquidityType()} starts, from the message's start.
     */
    public static final int LIQUIDITY_TYPE_OFFSET = 207;

    /**
     * Where {@link #liquidityIndicator()} starts, from the message's start.
     */
    public static final int LIQUIDITY_INDICATOR_OFFSET = 208;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 209;

    /**
     * Where {@link #legReferenceId()} starts, from the message's start.
     */
    public static final int LEG_REFERENCE_ID_OFFSET = 210;

    /**
     * Where {@link #stockShortSellIndicator()} starts, from the message's start.
     */
    public static final int STOCK_SHORT_SELL_INDICATOR_OFFSET = 215;

    /**
     * Where {@link #clearingMpid()} starts, from the message's start.
     */
    public static final int CLEARING_MPID_OFFSET = 230;

    /**
     * Where {@link #memberType()} starts, from the message's start.
     */
    public static final int MEMBER_TYPE_OFFSET = 234;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 235;

    /**
     * Where {@link #clearingNumber()} starts, from the message's start.
     */
    public static final int CLEARING_NUMBER_OFFSET = 236;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 240;

    /**
     * Where {@link #multiAccount()} starts, from the message's start.
     */
    public static final int MULTI_ACCOUNT_OFFSET = 244;

    /**
     * Where {@link #accountId()} starts, from the message's start.
     */
    public static final int ACCOUNT_ID_OFFSET = 249;

    /**
     * Where {@link #supplementaryId()} starts, from the message's start.
     */
    public static final int SUPPLEMENTARY_ID_OFFSET = 259;

    /**
     * Where {@link #allocationId()} starts, from the message's start.
     */
    public static final int ALLOCATION_ID_OFFSET = 272;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 276;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 288;

    /**
     * Where {@link #contraMemberType()} starts, from the message's start.
     */
    public static final int CONTRA_MEMBER_TYPE_OFFSET = 292;

    /**
     * Where {@link #contraOrigin()} starts, from the message's start.
     */
    public static final int CONTRA_ORIGIN_OFFSET = 293;

    /**
     * Where {@link #contraClearingNumber()} starts, from the message's start.
     */
    public static final int CONTRA_CLEARING_NUMBER_OFFSET = 294;

    /**
     * Where {@link #contraCmta()} starts, from the message's start.
     */
    public static final int CONTRA_CMTA_OFFSET = 298;

    /**
     * Where {@link #contraTimeInForce()} starts, from the message's start.
     */
    public static final int CONTRA_TIME_IN_FORCE_OFFSET = 302;

    /**
     * Where {@link #contraOrderCapacity()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_CAPACITY_OFFSET = 303;

    private final TextView underlyingSymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView securitySymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView executingMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView fixOrderIdView = new TextView(30, (byte) ' ', false, true);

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
     * Time at which Sapphire system (Matching Engine) processed this trade.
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
     * Sapphire assigned unique Trade ID for the day. For corrections and cancels, this is the trade ID of the original trade. When used in conjunction with Correction Number, Side and Trade Action, this is a unique identifier for each clearing trade.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sapphire assigned unique Execution ID. Each side of the Clearing trade will have a unique Execution ID.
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
     * Sapphire assigned unique Complex Strategy ID for the day. Populated only for complex trades, otherwise set to zero.
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option leg: Sapphire Product ID mapped to a given option. It is assigned per trading session and is valid for that session. Stock leg: 0 (zero)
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
     * Trade price. This is the corrected trade price if that price changed in a trade correction.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of option contracts or stock shares traded in this clearing trade. This is the corrected trade size if that size changed in a trade correction.
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * See Appendix A for list of possible values. This is the corrected trade condition if that condition changed in a trade correction.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * See Appendix A for list of possible values. This is the corrected trade condition if that condition changed in a trade correction.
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
     * Option leg: This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Sapphire
     *
     * @return the value, or null when the protocol declares none for {@link #sapphireBboPostingIncrementIndicatorRaw()}
     */
    public SapphireBboPostingIncrementIndicator sapphireBboPostingIncrementIndicator() {
        return SapphireBboPostingIncrementIndicator.get(sapphireBboPostingIncrementIndicatorRaw());
    }

    /**
     * Option leg: This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Sapphire
     *
     * @return the value as it was sent
     */
    public char sapphireBboPostingIncrementIndicatorRaw() {
        return (char) (buffer.getByte(offset + SAPPHIRE_BBO_POSTING_INCREMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Option leg: Market where a customer order was traded after routing from Sapphire
     *
     * @return the value, or null when the protocol declares none for {@link #executionExchangeRaw()}
     */
    public ExecutionExchange executionExchange() {
        return ExecutionExchange.get(executionExchangeRaw());
    }

    /**
     * Option leg: Market where a customer order was traded after routing from Sapphire
     *
     * @return the value as it was sent
     */
    public char executionExchangeRaw() {
        return (char) (buffer.getByte(offset + EXECUTION_EXCHANGE_OFFSET) & 0xFF);
    }

    /**
     * This contains 0 (zero) for trades at Sapphire. For trades resulting from Orders routed to other exchanges, this contains total routed quantity that will be useful in calculating away-exchange block size billing rate.
     *
     * @return the value
     */
    public long routedOrderQuantity() {
        return Codec.getIntLE(buffer, offset + ROUTED_ORDER_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market State
     *
     * @return the value, or null when the protocol declares none for {@link #marketStateRaw()}
     */
    public MarketState marketState() {
        return MarketState.get(marketStateRaw());
    }

    /**
     * Market State
     *
     * @return the value as it was sent
     */
    public char marketStateRaw() {
        return (char) (buffer.getByte(offset + MARKET_STATE_OFFSET) & 0xFF);
    }

    /**
     * Free Trading Condition
     *
     * @return the value, or null when the protocol declares none for {@link #freeTradingConditionRaw()}
     */
    public FreeTradingCondition freeTradingCondition() {
        return FreeTradingCondition.get(freeTradingConditionRaw());
    }

    /**
     * Free Trading Condition
     *
     * @return the value as it was sent
     */
    public char freeTradingConditionRaw() {
        return (char) (buffer.getByte(offset + FREE_TRADING_CONDITION_OFFSET) & 0xFF);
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
     * FIX Liquidity Role
     *
     * @return the value, or null when the protocol declares none for {@link #fixLiquidityRoleRaw()}
     */
    public FixLiquidityRole fixLiquidityRole() {
        return FixLiquidityRole.get(fixLiquidityRoleRaw());
    }

    /**
     * FIX Liquidity Role
     *
     * @return the value as it was sent
     */
    public char fixLiquidityRoleRaw() {
        return (char) (buffer.getByte(offset + FIX_LIQUIDITY_ROLE_OFFSET) & 0xFF);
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
     * Contra FIX Liquidity Role
     *
     * @return the value, or null when the protocol declares none for {@link #contraFixLiquidityRoleRaw()}
     */
    public ContraFixLiquidityRole contraFixLiquidityRole() {
        return ContraFixLiquidityRole.get(contraFixLiquidityRoleRaw());
    }

    /**
     * Contra FIX Liquidity Role
     *
     * @return the value as it was sent
     */
    public char contraFixLiquidityRoleRaw() {
        return (char) (buffer.getByte(offset + CONTRA_FIX_LIQUIDITY_ROLE_OFFSET) & 0xFF);
    }

    /**
     * For Trades due to FIX Orders: MPID of the EEM/OFP (SenderSubID field in FIX order; Note that this will be different than Clearing MPID for MM FIX orders). For Trades due to Binary Orders: MM MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executingMpid() {
        return executingMpidView.wrap(buffer, offset + EXECUTING_MPID_OFFSET);
    }

    /**
     * For Trades due to FIX Orders: MPID of the EEM/OFP (SenderSubID field in FIX order; Note that this will be different than Clearing MPID for MM FIX orders). For Trades due to Binary Orders: MM MPID.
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
     * For Trades due to FIX Orders: Format: YYYYMMDD. For Binary orders: zero.
     *
     * @return the value
     */
    public long orderDate() {
        return Codec.getIntLE(buffer, offset + ORDER_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Trades due to FIX Orders: Firm assigned Order ID sent via the ClOrdID FIX field. For Trades due to Binary Orders: Spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fixOrderId() {
        return fixOrderIdView.wrap(buffer, offset + FIX_ORDER_ID_OFFSET);
    }

    /**
     * For Trades due to Binary Orders: Firm assigned Client Order ID. For Trades due to FIX Orders: zero.
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getIntLE(buffer, offset + CLIENT_ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Trades due to Binary Orders: Firm assigned Client Message ID of the bulk liquidity message. For Trades due to FIX Orders: zero.
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Trades due to Binary orders: Index assigned by Sapphire to each liquidity unit in bulk liquidity message (Index = liquidity unit position in the bulk liquidity message). For Trades due to FIX Orders: zero.
     *
     * @return the value
     */
    public short bulkLiquidityIndex() {
        return (short) (buffer.getByte(offset + BULK_LIQUIDITY_INDEX_OFFSET) & 0xFF);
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
     * Client specified ID in FIX Complex order for the leg corresponding to the option in this trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legReferenceId() {
        return legReferenceIdView.wrap(buffer, offset + LEG_REFERENCE_ID_OFFSET);
    }

    /**
     * Client specified ID in FIX Complex order for the leg corresponding to the option in this trade.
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
     * Option leg: MPID of the member. Stock leg: Underlying MPID or the DTC Account number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingMpid() {
        return clearingMpidView.wrap(buffer, offset + CLEARING_MPID_OFFSET);
    }

    /**
     * Option leg: MPID of the member. Stock leg: Underlying MPID or the DTC Account number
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
     * Sub or multi account ID specified in order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView multiAccount() {
        return multiAccountView.wrap(buffer, offset + MULTI_ACCOUNT_OFFSET);
    }

    /**
     * Sub or multi account ID specified in order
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
     * Account ID that is supplied in the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountId() {
        return accountIdView.wrap(buffer, offset + ACCOUNT_ID_OFFSET);
    }

    /**
     * Supplementary ID supplied in the Text field of the FIX order and Additional Text field of MEO orders
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView supplementaryId() {
        return supplementaryIdView.wrap(buffer, offset + SUPPLEMENTARY_ID_OFFSET);
    }

    /**
     * Individual Allocation ID (Tag 467) for each Cross Order participant supplied in the FIX New Order Cross or New Order Cross - Multileg. If not applicable, filled with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView allocationId() {
        return allocationIdView.wrap(buffer, offset + ALLOCATION_ID_OFFSET);
    }

    /**
     * Individual Allocation ID (Tag 467) for each Cross Order participant supplied in the FIX New Order Cross or New Order Cross - Multileg. If not applicable, filled with spaces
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
        SapphireBboPostingIncrementIndicator sapphireBboPostingIncrementIndicator = sapphireBboPostingIncrementIndicator();
        if (sapphireBboPostingIncrementIndicator == null) {
            builder.append(", sapphireBboPostingIncrementIndicator=").append(sapphireBboPostingIncrementIndicatorRaw());
        }
        else {
            builder.append(", sapphireBboPostingIncrementIndicator=").append(sapphireBboPostingIncrementIndicator.name());
        }
        ExecutionExchange executionExchange = executionExchange();
        if (executionExchange == null) {
            builder.append(", executionExchange=").append(executionExchangeRaw());
        }
        else {
            builder.append(", executionExchange=").append(executionExchange.name());
        }
        builder.append(", routedOrderQuantity=").append(routedOrderQuantity());
        MarketState marketState = marketState();
        if (marketState == null) {
            builder.append(", marketState=").append(marketStateRaw());
        }
        else {
            builder.append(", marketState=").append(marketState.name());
        }
        FreeTradingCondition freeTradingCondition = freeTradingCondition();
        if (freeTradingCondition == null) {
            builder.append(", freeTradingCondition=").append(freeTradingConditionRaw());
        }
        else {
            builder.append(", freeTradingCondition=").append(freeTradingCondition.name());
        }
        StockExecutionDestination stockExecutionDestination = stockExecutionDestination();
        if (stockExecutionDestination == null) {
            builder.append(", stockExecutionDestination=").append(stockExecutionDestinationRaw());
        }
        else {
            builder.append(", stockExecutionDestination=").append(stockExecutionDestination.name());
        }
        FixLiquidityRole fixLiquidityRole = fixLiquidityRole();
        if (fixLiquidityRole == null) {
            builder.append(", fixLiquidityRole=").append(fixLiquidityRoleRaw());
        }
        else {
            builder.append(", fixLiquidityRole=").append(fixLiquidityRole.name());
        }
        ContraLiquidityType contraLiquidityType = contraLiquidityType();
        if (contraLiquidityType == null) {
            builder.append(", contraLiquidityType=").append(contraLiquidityTypeRaw());
        }
        else {
            builder.append(", contraLiquidityType=").append(contraLiquidityType.name());
        }
        ContraFixLiquidityRole contraFixLiquidityRole = contraFixLiquidityRole();
        if (contraFixLiquidityRole == null) {
            builder.append(", contraFixLiquidityRole=").append(contraFixLiquidityRoleRaw());
        }
        else {
            builder.append(", contraFixLiquidityRole=").append(contraFixLiquidityRole.name());
        }
        builder.append(", executingMpid=").append(executingMpid());
        builder.append(", orderDate=").append(orderDate());
        builder.append(", fixOrderId=").append(fixOrderId());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", clientMessageId=").append(clientMessageId());
        builder.append(", bulkLiquidityIndex=").append(bulkLiquidityIndex());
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
        LiquidityIndicator liquidityIndicator = liquidityIndicator();
        if (liquidityIndicator == null) {
            builder.append(", liquidityIndicator=").append(liquidityIndicatorRaw());
        }
        else {
            builder.append(", liquidityIndicator=").append(liquidityIndicator.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", legReferenceId=").append(legReferenceId());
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
