package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.AggressorIndicator;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.AggressorIndicator2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.AlgoFlag;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.AlgorithmicTradeIndicator;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.AlgorithmicTradeIndicator2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.AmendedTradeType;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.BencRfptFlag;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.CancelPreAmendment;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.CcpCode;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.CcpCode2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.DeaFlag;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.DeaFlag2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.DeferralWaiver;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.Designation;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LastCapacity;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LastCapacity2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LastChangeFlag;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LiquidityProvisionActivity;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LiquidityProvisionActivity2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.MarketMechanism;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.OrdStatus;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.OrdStatus2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.Persistence;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.Persistence2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.PostDeferralPublicationType;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.PreTradeTransparencyWaiver;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.RiskReduction;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.RiskReduction2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.SelfMatchPreventionType;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.SelfMatchPreventionType2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.TradePriceCondition;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.TradeType;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.TradingSessionId;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.TransactionCategory;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Sent by the server to inform about a trade produced due to any reason other than order matching, also to inform about trades produced due to order matching in a Dark pool. The user is involved in the trade both as Buyer and Seller
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Trade Amendment Or Cancellation 2 Legs Private Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 398;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 4;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 8;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 16;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 20;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 21;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 25;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 26;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 6;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 34;

    /**
     * Where {@link #grossTradeAmt()} starts, from the message's start.
     */
    public static final int GROSS_TRADE_AMT_OFFSET = 38;

    /**
     * The decimal places of {@link #grossTradeAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int GROSS_TRADE_AMT_DECIMALS = 4;

    /**
     * Where {@link #designation()} starts, from the message's start.
     */
    public static final int DESIGNATION_OFFSET = 46;

    /**
     * Where {@link #marketMechanism()} starts, from the message's start.
     */
    public static final int MARKET_MECHANISM_OFFSET = 47;

    /**
     * Where {@link #algoFlag()} starts, from the message's start.
     */
    public static final int ALGO_FLAG_OFFSET = 48;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 49;

    /**
     * Where {@link #strategyTrdMatchId()} starts, from the message's start.
     */
    public static final int STRATEGY_TRD_MATCH_ID_OFFSET = 50;

    /**
     * Where {@link #lastChangeFlag()} starts, from the message's start.
     */
    public static final int LAST_CHANGE_FLAG_OFFSET = 54;

    /**
     * Where {@link #bencRfptFlag()} starts, from the message's start.
     */
    public static final int BENC_RFPT_FLAG_OFFSET = 55;

    /**
     * Where {@link #tradePriceCondition()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_CONDITION_OFFSET = 56;

    /**
     * Where {@link #preTradeTransparencyWaiver()} starts, from the message's start.
     */
    public static final int PRE_TRADE_TRANSPARENCY_WAIVER_OFFSET = 57;

    /**
     * Where {@link #deferralWaiver()} starts, from the message's start.
     */
    public static final int DEFERRAL_WAIVER_OFFSET = 58;

    /**
     * Where {@link #postDeferralPublicationType()} starts, from the message's start.
     */
    public static final int POST_DEFERRAL_PUBLICATION_TYPE_OFFSET = 59;

    /**
     * Where {@link #publishDateAndTime()} starts, from the message's start.
     */
    public static final int PUBLISH_DATE_AND_TIME_OFFSET = 60;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 68;

    /**
     * Where {@link #tradeSessionDate()} starts, from the message's start.
     */
    public static final int TRADE_SESSION_DATE_OFFSET = 76;

    /**
     * Where {@link #amendedTradeType()} starts, from the message's start.
     */
    public static final int AMENDED_TRADE_TYPE_OFFSET = 80;

    /**
     * Where {@link #execRefId()} starts, from the message's start.
     */
    public static final int EXEC_REF_ID_OFFSET = 81;

    /**
     * Where {@link #amendedTradeDate()} starts, from the message's start.
     */
    public static final int AMENDED_TRADE_DATE_OFFSET = 85;

    /**
     * Where {@link #broker()} starts, from the message's start.
     */
    public static final int BROKER_OFFSET = 89;

    /**
     * Where {@link #brokerTrader()} starts, from the message's start.
     */
    public static final int BROKER_TRADER_OFFSET = 93;

    /**
     * Where {@link #brokerText()} starts, from the message's start.
     */
    public static final int BROKER_TEXT_OFFSET = 96;

    /**
     * Where {@link #cancelPreAmendment()} starts, from the message's start.
     */
    public static final int CANCEL_PRE_AMENDMENT_OFFSET = 111;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 112;

    /**
     * Where {@link #entryDate()} starts, from the message's start.
     */
    public static final int ENTRY_DATE_OFFSET = 116;

    /**
     * Where {@link #priority()} starts, from the message's start.
     */
    public static final int PRIORITY_OFFSET = 120;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 124;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 132;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 136;

    /**
     * Where {@link #secondaryExecId()} starts, from the message's start.
     */
    public static final int SECONDARY_EXEC_ID_OFFSET = 140;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 144;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 148;

    /**
     * Where {@link #ccpCode()} starts, from the message's start.
     */
    public static final int CCP_CODE_OFFSET = 149;

    /**
     * Where {@link #aggressorIndicator()} starts, from the message's start.
     */
    public static final int AGGRESSOR_INDICATOR_OFFSET = 150;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 151;

    /**
     * Where {@link #clientDataId()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_ID_OFFSET = 155;

    /**
     * Where {@link #algorithmicTradeIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_INDICATOR_OFFSET = 157;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 158;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 162;

    /**
     * Where {@link #deaFlag()} starts, from the message's start.
     */
    public static final int DEA_FLAG_OFFSET = 167;

    /**
     * Where {@link #decisorId()} starts, from the message's start.
     */
    public static final int DECISOR_ID_OFFSET = 168;

    /**
     * Where {@link #executorId()} starts, from the message's start.
     */
    public static final int EXECUTOR_ID_OFFSET = 172;

    /**
     * Where {@link #liquidityProvisionActivity()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVISION_ACTIVITY_OFFSET = 176;

    /**
     * Where {@link #giveInMember()} starts, from the message's start.
     */
    public static final int GIVE_IN_MEMBER_OFFSET = 177;

    /**
     * Where {@link #firmMnemonic()} starts, from the message's start.
     */
    public static final int FIRM_MNEMONIC_OFFSET = 181;

    /**
     * Where {@link #allocText()} starts, from the message's start.
     */
    public static final int ALLOC_TEXT_OFFSET = 191;

    /**
     * Where {@link #lastCapacity()} starts, from the message's start.
     */
    public static final int LAST_CAPACITY_OFFSET = 209;

    /**
     * Where {@link #selfMatchPreventionId()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_ID_OFFSET = 210;

    /**
     * Where {@link #persistence()} starts, from the message's start.
     */
    public static final int PERSISTENCE_OFFSET = 212;

    /**
     * Where {@link #selfMatchPreventionType()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_TYPE_OFFSET = 213;

    /**
     * Where {@link #member()} starts, from the message's start.
     */
    public static final int MEMBER_OFFSET = 214;

    /**
     * Where {@link #trader()} starts, from the message's start.
     */
    public static final int TRADER_OFFSET = 218;

    /**
     * Where {@link #subMember()} starts, from the message's start.
     */
    public static final int SUB_MEMBER_OFFSET = 221;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 222;

    /**
     * Where {@link #ccv()} starts, from the message's start.
     */
    public static final int CCV_OFFSET = 226;

    /**
     * Where {@link #orderSecurityCode()} starts, from the message's start.
     */
    public static final int ORDER_SECURITY_CODE_OFFSET = 246;

    /**
     * Where {@link #externalMember()} starts, from the message's start.
     */
    public static final int EXTERNAL_MEMBER_OFFSET = 250;

    /**
     * Where {@link #riskReduction()} starts, from the message's start.
     */
    public static final int RISK_REDUCTION_OFFSET = 254;

    /**
     * Where {@link #secondaryOrderId2()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_2_OFFSET = 255;

    /**
     * Where {@link #entryDate2()} starts, from the message's start.
     */
    public static final int ENTRY_DATE_2_OFFSET = 259;

    /**
     * Where {@link #priority2()} starts, from the message's start.
     */
    public static final int PRIORITY_2_OFFSET = 263;

    /**
     * Where {@link #price2()} starts, from the message's start.
     */
    public static final int PRICE_2_OFFSET = 267;

    /**
     * The decimal places of {@link #price2()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_2_DECIMALS = 6;

    /**
     * Where {@link #displayQty2()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_2_OFFSET = 275;

    /**
     * Where {@link #orderId2()} starts, from the message's start.
     */
    public static final int ORDER_ID_2_OFFSET = 279;

    /**
     * Where {@link #secondaryExecId2()} starts, from the message's start.
     */
    public static final int SECONDARY_EXEC_ID_2_OFFSET = 283;

    /**
     * Where {@link #orderQty2()} starts, from the message's start.
     */
    public static final int ORDER_QTY_2_OFFSET = 287;

    /**
     * Where {@link #ordStatus2()} starts, from the message's start.
     */
    public static final int ORD_STATUS_2_OFFSET = 291;

    /**
     * Where {@link #ccpCode2()} starts, from the message's start.
     */
    public static final int CCP_CODE_2_OFFSET = 292;

    /**
     * Where {@link #aggressorIndicator2()} starts, from the message's start.
     */
    public static final int AGGRESSOR_INDICATOR_2_OFFSET = 293;

    /**
     * Where {@link #requestId2()} starts, from the message's start.
     */
    public static final int REQUEST_ID_2_OFFSET = 294;

    /**
     * Where {@link #clientDataId2()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_ID_2_OFFSET = 298;

    /**
     * Where {@link #algorithmicTradeIndicator2()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_INDICATOR_2_OFFSET = 300;

    /**
     * Where {@link #clientId2()} starts, from the message's start.
     */
    public static final int CLIENT_ID_2_OFFSET = 301;

    /**
     * Where {@link #account2()} starts, from the message's start.
     */
    public static final int ACCOUNT_2_OFFSET = 305;

    /**
     * Where {@link #deaFlag2()} starts, from the message's start.
     */
    public static final int DEA_FLAG_2_OFFSET = 310;

    /**
     * Where {@link #decisorId2()} starts, from the message's start.
     */
    public static final int DECISOR_ID_2_OFFSET = 311;

    /**
     * Where {@link #executorId2()} starts, from the message's start.
     */
    public static final int EXECUTOR_ID_2_OFFSET = 315;

    /**
     * Where {@link #liquidityProvisionActivity2()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVISION_ACTIVITY_2_OFFSET = 319;

    /**
     * Where {@link #giveInMember2()} starts, from the message's start.
     */
    public static final int GIVE_IN_MEMBER_2_OFFSET = 320;

    /**
     * Where {@link #firmMnemonic2()} starts, from the message's start.
     */
    public static final int FIRM_MNEMONIC_2_OFFSET = 324;

    /**
     * Where {@link #allocText2()} starts, from the message's start.
     */
    public static final int ALLOC_TEXT_2_OFFSET = 334;

    /**
     * Where {@link #lastCapacity2()} starts, from the message's start.
     */
    public static final int LAST_CAPACITY_2_OFFSET = 352;

    /**
     * Where {@link #selfMatchPreventionId2()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_ID_2_OFFSET = 353;

    /**
     * Where {@link #persistence2()} starts, from the message's start.
     */
    public static final int PERSISTENCE_2_OFFSET = 355;

    /**
     * Where {@link #selfMatchPreventionType2()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_TYPE_2_OFFSET = 356;

    /**
     * Where {@link #member2()} starts, from the message's start.
     */
    public static final int MEMBER_2_OFFSET = 357;

    /**
     * Where {@link #trader2()} starts, from the message's start.
     */
    public static final int TRADER_2_OFFSET = 361;

    /**
     * Where {@link #subMember2()} starts, from the message's start.
     */
    public static final int SUB_MEMBER_2_OFFSET = 364;

    /**
     * Where {@link #crossId2()} starts, from the message's start.
     */
    public static final int CROSS_ID_2_OFFSET = 365;

    /**
     * Where {@link #ccv2()} starts, from the message's start.
     */
    public static final int CCV_2_OFFSET = 369;

    /**
     * Where {@link #orderSecurityCode2()} starts, from the message's start.
     */
    public static final int ORDER_SECURITY_CODE_2_OFFSET = 389;

    /**
     * Where {@link #externalMember2()} starts, from the message's start.
     */
    public static final int EXTERNAL_MEMBER_2_OFFSET = 393;

    /**
     * Where {@link #riskReduction2()} starts, from the message's start.
     */
    public static final int RISK_REDUCTION_2_OFFSET = 397;

    private final TextView marketSegmentIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView brokerView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView brokerTraderView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView brokerTextView = new TextView(15, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView giveInMemberView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView firmMnemonicView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView allocTextView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView memberView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView traderView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView ccvView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView externalMemberView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView account2View = new TextView(5, (byte) '\u0000', false, true);

    private final TextView giveInMember2View = new TextView(4, (byte) '\u0000', false, true);

    private final TextView firmMnemonic2View = new TextView(10, (byte) '\u0000', false, true);

    private final TextView allocText2View = new TextView(18, (byte) '\u0000', false, true);

    private final TextView member2View = new TextView(4, (byte) '\u0000', false, true);

    private final TextView trader2View = new TextView(3, (byte) '\u0000', false, true);

    private final TextView ccv2View = new TextView(20, (byte) '\u0000', false, true);

    private final TextView externalMember2View = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * Segment MIC Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketSegmentId() {
        return marketSegmentIdView.wrap(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Segment MIC Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketSegmentIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_SEGMENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trading mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * Trading mode
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * System Trade Number
     *
     * @return the value
     */
    public long trdMatchId() {
        return Codec.getIntLE(buffer, offset + TRD_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Trade type
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade price
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Current trade volume
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Premium / Trade amount
     *
     * @return the raw integer, the value times ten to the power of GROSS_TRADE_AMT_DECIMALS
     */
    public long grossTradeAmt() {
        return Codec.getLongLE(buffer, offset + GROSS_TRADE_AMT_OFFSET);
    }

    /**
     * Trade situation
     *
     * @return the value, or null when the protocol declares none for {@link #designationRaw()}
     */
    public Designation designation() {
        return Designation.get(designationRaw());
    }

    /**
     * Trade situation
     *
     * @return the value as it was sent
     */
    public char designationRaw() {
        return (char) (buffer.getByte(offset + DESIGNATION_OFFSET) & 0xFF);
    }

    /**
     * Market Mechanism
     *
     * @return the value, or null when the protocol declares none for {@link #marketMechanismRaw()}
     */
    public MarketMechanism marketMechanism() {
        return MarketMechanism.get(marketMechanismRaw());
    }

    /**
     * Market Mechanism
     *
     * @return the value as it was sent
     */
    public char marketMechanismRaw() {
        return (char) (buffer.getByte(offset + MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algoFlagRaw()}
     */
    public AlgoFlag algoFlag() {
        return AlgoFlag.get(algoFlagRaw());
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the value as it was sent
     */
    public short algoFlagRaw() {
        return (short) (buffer.getByte(offset + ALGO_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Transaction Category
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCategoryRaw()}
     */
    public TransactionCategory transactionCategory() {
        return TransactionCategory.get(transactionCategoryRaw());
    }

    /**
     * Transaction Category
     *
     * @return the value as it was sent
     */
    public char transactionCategoryRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * System Trade Number of the time-spread or strategy
     *
     * @return the value
     */
    public long strategyTrdMatchId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_TRD_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates if this trade changes the instrument Last price
     *
     * @return the value, or null when the protocol declares none for {@link #lastChangeFlagRaw()}
     */
    public LastChangeFlag lastChangeFlag() {
        return LastChangeFlag.get(lastChangeFlagRaw());
    }

    /**
     * Indicates if this trade changes the instrument Last price
     *
     * @return the value as it was sent
     */
    public short lastChangeFlagRaw() {
        return (short) (buffer.getByte(offset + LAST_CHANGE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Benchmark or Reference Price Indicator MMT
     *
     * @return the value, or null when the protocol declares none for {@link #bencRfptFlagRaw()}
     */
    public BencRfptFlag bencRfptFlag() {
        return BencRfptFlag.get(bencRfptFlagRaw());
    }

    /**
     * Benchmark or Reference Price Indicator MMT
     *
     * @return the value as it was sent
     */
    public char bencRfptFlagRaw() {
        return (char) (buffer.getByte(offset + BENC_RFPT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * MMT 3.8
     *
     * @return the value, or null when the protocol declares none for {@link #tradePriceConditionRaw()}
     */
    public TradePriceCondition tradePriceCondition() {
        return TradePriceCondition.get(tradePriceConditionRaw());
    }

    /**
     * MMT 3.8
     *
     * @return the value as it was sent
     */
    public char tradePriceConditionRaw() {
        return (char) (buffer.getByte(offset + TRADE_PRICE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Pre-trade transparency waiver
     *
     * @return the value, or null when the protocol declares none for {@link #preTradeTransparencyWaiverRaw()}
     */
    public PreTradeTransparencyWaiver preTradeTransparencyWaiver() {
        return PreTradeTransparencyWaiver.get(preTradeTransparencyWaiverRaw());
    }

    /**
     * Pre-trade transparency waiver
     *
     * @return the value as it was sent
     */
    public char preTradeTransparencyWaiverRaw() {
        return (char) (buffer.getByte(offset + PRE_TRADE_TRANSPARENCY_WAIVER_OFFSET) & 0xFF);
    }

    /**
     * Deferral Waiver
     *
     * @return the value, or null when the protocol declares none for {@link #deferralWaiverRaw()}
     */
    public DeferralWaiver deferralWaiver() {
        return DeferralWaiver.get(deferralWaiverRaw());
    }

    /**
     * Deferral Waiver
     *
     * @return the value as it was sent
     */
    public char deferralWaiverRaw() {
        return (char) (buffer.getByte(offset + DEFERRAL_WAIVER_OFFSET) & 0xFF);
    }

    /**
     * Post-deferral publication type
     *
     * @return the value, or null when the protocol declares none for {@link #postDeferralPublicationTypeRaw()}
     */
    public PostDeferralPublicationType postDeferralPublicationType() {
        return PostDeferralPublicationType.get(postDeferralPublicationTypeRaw());
    }

    /**
     * Post-deferral publication type
     *
     * @return the value as it was sent
     */
    public char postDeferralPublicationTypeRaw() {
        return (char) (buffer.getByte(offset + POST_DEFERRAL_PUBLICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Publication Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long publishDateAndTime() {
        return Codec.getLongLE(buffer, offset + PUBLISH_DATE_AND_TIME_OFFSET);
    }

    /**
     * Trade date and time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeDate() {
        return Codec.getLongLE(buffer, offset + TRADE_DATE_OFFSET);
    }

    /**
     * Trade Session Date
     *
     * @return the value
     */
    public int tradeSessionDate() {
        return Codec.getIntLE(buffer, offset + TRADE_SESSION_DATE_OFFSET);
    }

    /**
     * Trade type of the amended/cancelled trade
     *
     * @return the value, or null when the protocol declares none for {@link #amendedTradeTypeRaw()}
     */
    public AmendedTradeType amendedTradeType() {
        return AmendedTradeType.get(amendedTradeTypeRaw());
    }

    /**
     * Trade type of the amended/cancelled trade
     *
     * @return the value as it was sent
     */
    public char amendedTradeTypeRaw() {
        return (char) (buffer.getByte(offset + AMENDED_TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * System Trade Number of the amended/cancelled trade
     *
     * @return the value
     */
    public long execRefId() {
        return Codec.getIntLE(buffer, offset + EXEC_REF_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Date of the amended/cancelled trade
     *
     * @return the value
     */
    public int amendedTradeDate() {
        return Codec.getIntLE(buffer, offset + AMENDED_TRADE_DATE_OFFSET);
    }

    /**
     * Broker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView broker() {
        return brokerView.wrap(buffer, offset + BROKER_OFFSET);
    }

    /**
     * Broker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerRaw() {
        return (Codec.getIntBE(buffer, offset + BROKER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Broker Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerTrader() {
        return brokerTraderView.wrap(buffer, offset + BROKER_TRADER_OFFSET);
    }

    /**
     * Broker Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerTraderRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BROKER_TRADER_OFFSET);
    }

    /**
     * Broker Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerText() {
        return brokerTextView.wrap(buffer, offset + BROKER_TEXT_OFFSET);
    }

    /**
     * CancelPreAmendment flag indicator
     *
     * @return the value, or null when the protocol declares none for {@link #cancelPreAmendmentRaw()}
     */
    public CancelPreAmendment cancelPreAmendment() {
        return CancelPreAmendment.get(cancelPreAmendmentRaw());
    }

    /**
     * CancelPreAmendment flag indicator
     *
     * @return the value as it was sent
     */
    public short cancelPreAmendmentRaw() {
        return (short) (buffer.getByte(offset + CANCEL_PRE_AMENDMENT_OFFSET) & 0xFF);
    }

    /**
     * System Order Number
     *
     * @return the value
     */
    public long secondaryOrderId() {
        return Codec.getIntLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * System order entry date (when System Order Number was assigned)
     *
     * @return the value
     */
    public int entryDate() {
        return Codec.getIntLE(buffer, offset + ENTRY_DATE_OFFSET);
    }

    /**
     * Priority
     *
     * @return the value
     */
    public long priority() {
        return Codec.getIntLE(buffer, offset + PRIORITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Visible pending volume
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * History number
     *
     * @return the value
     */
    public long secondaryExecId() {
        return Codec.getIntLE(buffer, offset + SECONDARY_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total order volume
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Status
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * Order Status
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * CCP Code
     *
     * @return the value, or null when the protocol declares none for {@link #ccpCodeRaw()}
     */
    public CcpCode ccpCode() {
        return CcpCode.get(ccpCodeRaw());
    }

    /**
     * CCP Code
     *
     * @return the value as it was sent
     */
    public char ccpCodeRaw() {
        return (char) (buffer.getByte(offset + CCP_CODE_OFFSET) & 0xFF);
    }

    /**
     * Passive or aggressive indicator
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorIndicatorRaw()}
     */
    public AggressorIndicator aggressorIndicator() {
        return AggressorIndicator.get(aggressorIndicatorRaw());
    }

    /**
     * Passive or aggressive indicator
     *
     * @return the value as it was sent
     */
    public char aggressorIndicatorRaw() {
        return (char) (buffer.getByte(offset + AGGRESSOR_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     *
     * @return the value
     */
    public int clientDataId() {
        return Codec.getShortLE(buffer, offset + CLIENT_DATA_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicTradeIndicatorRaw()}
     */
    public AlgorithmicTradeIndicator algorithmicTradeIndicator() {
        return AlgorithmicTradeIndicator.get(algorithmicTradeIndicatorRaw());
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the value as it was sent
     */
    public short algorithmicTradeIndicatorRaw() {
        return (short) (buffer.getByte(offset + ALGORITHMIC_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Mifid II ClientID
     *
     * @return the value
     */
    public long clientId() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long accountRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Direct Electronic Access indicator
     *
     * @return the value, or null when the protocol declares none for {@link #deaFlagRaw()}
     */
    public DeaFlag deaFlag() {
        return DeaFlag.get(deaFlagRaw());
    }

    /**
     * Direct Electronic Access indicator
     *
     * @return the value as it was sent
     */
    public short deaFlagRaw() {
        return (short) (buffer.getByte(offset + DEA_FLAG_OFFSET) & 0xFF);
    }

    /**
     * MIFID II DecisorID
     *
     * @return the value
     */
    public long decisorId() {
        return Codec.getIntLE(buffer, offset + DECISOR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Mifid II ExecutorID
     *
     * @return the value
     */
    public long executorId() {
        return Codec.getIntLE(buffer, offset + EXECUTOR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Liquidity Provision Activity Flag
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionActivityRaw()}
     */
    public LiquidityProvisionActivity liquidityProvisionActivity() {
        return LiquidityProvisionActivity.get(liquidityProvisionActivityRaw());
    }

    /**
     * Liquidity Provision Activity Flag
     *
     * @return the value as it was sent
     */
    public short liquidityProvisionActivityRaw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_PROVISION_ACTIVITY_OFFSET) & 0xFF);
    }

    /**
     * Give-in member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveInMember() {
        return giveInMemberView.wrap(buffer, offset + GIVE_IN_MEMBER_OFFSET);
    }

    /**
     * Give-in member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long giveInMemberRaw() {
        return (Codec.getIntBE(buffer, offset + GIVE_IN_MEMBER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Firm Mnemonic
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmMnemonic() {
        return firmMnemonicView.wrap(buffer, offset + FIRM_MNEMONIC_OFFSET);
    }

    /**
     * Alloc Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView allocText() {
        return allocTextView.wrap(buffer, offset + ALLOC_TEXT_OFFSET);
    }

    /**
     * Last Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #lastCapacityRaw()}
     */
    public LastCapacity lastCapacity() {
        return LastCapacity.get(lastCapacityRaw());
    }

    /**
     * Last Capacity
     *
     * @return the value as it was sent
     */
    public char lastCapacityRaw() {
        return (char) (buffer.getByte(offset + LAST_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Self Match Prevention Id
     *
     * @return the value
     */
    public int selfMatchPreventionId() {
        return Codec.getShortLE(buffer, offset + SELF_MATCH_PREVENTION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Persistence type
     *
     * @return the value, or null when the protocol declares none for {@link #persistenceRaw()}
     */
    public Persistence persistence() {
        return Persistence.get(persistenceRaw());
    }

    /**
     * Persistence type
     *
     * @return the value as it was sent
     */
    public char persistenceRaw() {
        return (char) (buffer.getByte(offset + PERSISTENCE_OFFSET) & 0xFF);
    }

    /**
     * Self Match Prevention Type
     *
     * @return the value, or null when the protocol declares none for {@link #selfMatchPreventionTypeRaw()}
     */
    public SelfMatchPreventionType selfMatchPreventionType() {
        return SelfMatchPreventionType.get(selfMatchPreventionTypeRaw());
    }

    /**
     * Self Match Prevention Type
     *
     * @return the value as it was sent
     */
    public char selfMatchPreventionTypeRaw() {
        return (char) (buffer.getByte(offset + SELF_MATCH_PREVENTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView member() {
        return memberView.wrap(buffer, offset + MEMBER_OFFSET);
    }

    /**
     * Member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberRaw() {
        return (Codec.getIntBE(buffer, offset + MEMBER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView trader() {
        return traderView.wrap(buffer, offset + TRADER_OFFSET);
    }

    /**
     * Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADER_OFFSET);
    }

    /**
     * Submember code
     *
     * @return the character
     */
    public char subMember() {
        return (char) (buffer.getByte(offset + SUB_MEMBER_OFFSET) & 0xFF);
    }

    /**
     * Cross Trade Unique Identifier
     *
     * @return the value
     */
    public long crossId() {
        return Codec.getIntLE(buffer, offset + CROSS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Securities Account code in CSD
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ccv() {
        return ccvView.wrap(buffer, offset + CCV_OFFSET);
    }

    /**
     * Order instrument (or Book) code
     *
     * @return the value
     */
    public long orderSecurityCode() {
        return Codec.getIntLE(buffer, offset + ORDER_SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * External Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView externalMember() {
        return externalMemberView.wrap(buffer, offset + EXTERNAL_MEMBER_OFFSET);
    }

    /**
     * External Member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long externalMemberRaw() {
        return (Codec.getIntBE(buffer, offset + EXTERNAL_MEMBER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * “Risk reducing” indicator for Commodity derivatives
     *
     * @return the value, or null when the protocol declares none for {@link #riskReductionRaw()}
     */
    public RiskReduction riskReduction() {
        return RiskReduction.get(riskReductionRaw());
    }

    /**
     * “Risk reducing” indicator for Commodity derivatives
     *
     * @return the value as it was sent
     */
    public short riskReductionRaw() {
        return (short) (buffer.getByte(offset + RISK_REDUCTION_OFFSET) & 0xFF);
    }

    /**
     * System Order Number
     *
     * @return the value
     */
    public long secondaryOrderId2() {
        return Codec.getIntLE(buffer, offset + SECONDARY_ORDER_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * System order entry date (when System Order Number was assigned)
     *
     * @return the value
     */
    public int entryDate2() {
        return Codec.getIntLE(buffer, offset + ENTRY_DATE_2_OFFSET);
    }

    /**
     * Priority
     *
     * @return the value
     */
    public long priority2() {
        return Codec.getIntLE(buffer, offset + PRIORITY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_2_DECIMALS
     */
    public long price2() {
        return Codec.getLongLE(buffer, offset + PRICE_2_OFFSET);
    }

    /**
     * Visible pending volume
     *
     * @return the value
     */
    public long displayQty2() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the value
     */
    public long orderId2() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * History number
     *
     * @return the value
     */
    public long secondaryExecId2() {
        return Codec.getIntLE(buffer, offset + SECONDARY_EXEC_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total order volume
     *
     * @return the value
     */
    public long orderQty2() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Status
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatus2Raw()}
     */
    public OrdStatus2 ordStatus2() {
        return OrdStatus2.get(ordStatus2Raw());
    }

    /**
     * Order Status
     *
     * @return the value as it was sent
     */
    public char ordStatus2Raw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_2_OFFSET) & 0xFF);
    }

    /**
     * CCP Code
     *
     * @return the value, or null when the protocol declares none for {@link #ccpCode2Raw()}
     */
    public CcpCode2 ccpCode2() {
        return CcpCode2.get(ccpCode2Raw());
    }

    /**
     * CCP Code
     *
     * @return the value as it was sent
     */
    public char ccpCode2Raw() {
        return (char) (buffer.getByte(offset + CCP_CODE_2_OFFSET) & 0xFF);
    }

    /**
     * Passive or aggressive indicator
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorIndicator2Raw()}
     */
    public AggressorIndicator2 aggressorIndicator2() {
        return AggressorIndicator2.get(aggressorIndicator2Raw());
    }

    /**
     * Passive or aggressive indicator
     *
     * @return the value as it was sent
     */
    public char aggressorIndicator2Raw() {
        return (char) (buffer.getByte(offset + AGGRESSOR_INDICATOR_2_OFFSET) & 0xFF);
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId2() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     *
     * @return the value
     */
    public int clientDataId2() {
        return Codec.getShortLE(buffer, offset + CLIENT_DATA_ID_2_OFFSET) & 0xFFFF;
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicTradeIndicator2Raw()}
     */
    public AlgorithmicTradeIndicator2 algorithmicTradeIndicator2() {
        return AlgorithmicTradeIndicator2.get(algorithmicTradeIndicator2Raw());
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the value as it was sent
     */
    public short algorithmicTradeIndicator2Raw() {
        return (short) (buffer.getByte(offset + ALGORITHMIC_TRADE_INDICATOR_2_OFFSET) & 0xFF);
    }

    /**
     * Mifid II ClientID
     *
     * @return the value
     */
    public long clientId2() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account2() {
        return account2View.wrap(buffer, offset + ACCOUNT_2_OFFSET);
    }

    /**
     * Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long account2Raw() {
        return Codec.getUnsigned5BE(buffer, offset + ACCOUNT_2_OFFSET);
    }

    /**
     * Direct Electronic Access indicator
     *
     * @return the value, or null when the protocol declares none for {@link #deaFlag2Raw()}
     */
    public DeaFlag2 deaFlag2() {
        return DeaFlag2.get(deaFlag2Raw());
    }

    /**
     * Direct Electronic Access indicator
     *
     * @return the value as it was sent
     */
    public short deaFlag2Raw() {
        return (short) (buffer.getByte(offset + DEA_FLAG_2_OFFSET) & 0xFF);
    }

    /**
     * MIFID II DecisorID
     *
     * @return the value
     */
    public long decisorId2() {
        return Codec.getIntLE(buffer, offset + DECISOR_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Mifid II ExecutorID
     *
     * @return the value
     */
    public long executorId2() {
        return Codec.getIntLE(buffer, offset + EXECUTOR_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Liquidity Provision Activity Flag
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionActivity2Raw()}
     */
    public LiquidityProvisionActivity2 liquidityProvisionActivity2() {
        return LiquidityProvisionActivity2.get(liquidityProvisionActivity2Raw());
    }

    /**
     * Liquidity Provision Activity Flag
     *
     * @return the value as it was sent
     */
    public short liquidityProvisionActivity2Raw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_PROVISION_ACTIVITY_2_OFFSET) & 0xFF);
    }

    /**
     * Give-in member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveInMember2() {
        return giveInMember2View.wrap(buffer, offset + GIVE_IN_MEMBER_2_OFFSET);
    }

    /**
     * Give-in member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long giveInMember2Raw() {
        return (Codec.getIntBE(buffer, offset + GIVE_IN_MEMBER_2_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Firm Mnemonic 2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmMnemonic2() {
        return firmMnemonic2View.wrap(buffer, offset + FIRM_MNEMONIC_2_OFFSET);
    }

    /**
     * Alloc Text 2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView allocText2() {
        return allocText2View.wrap(buffer, offset + ALLOC_TEXT_2_OFFSET);
    }

    /**
     * Last Capacity 2
     *
     * @return the value, or null when the protocol declares none for {@link #lastCapacity2Raw()}
     */
    public LastCapacity2 lastCapacity2() {
        return LastCapacity2.get(lastCapacity2Raw());
    }

    /**
     * Last Capacity 2
     *
     * @return the value as it was sent
     */
    public char lastCapacity2Raw() {
        return (char) (buffer.getByte(offset + LAST_CAPACITY_2_OFFSET) & 0xFF);
    }

    /**
     * Self Match Prevention Id 2
     *
     * @return the value
     */
    public int selfMatchPreventionId2() {
        return Codec.getShortLE(buffer, offset + SELF_MATCH_PREVENTION_ID_2_OFFSET) & 0xFFFF;
    }

    /**
     * Persistence type
     *
     * @return the value, or null when the protocol declares none for {@link #persistence2Raw()}
     */
    public Persistence2 persistence2() {
        return Persistence2.get(persistence2Raw());
    }

    /**
     * Persistence type
     *
     * @return the value as it was sent
     */
    public char persistence2Raw() {
        return (char) (buffer.getByte(offset + PERSISTENCE_2_OFFSET) & 0xFF);
    }

    /**
     * Self Match Prevention Type 2
     *
     * @return the value, or null when the protocol declares none for {@link #selfMatchPreventionType2Raw()}
     */
    public SelfMatchPreventionType2 selfMatchPreventionType2() {
        return SelfMatchPreventionType2.get(selfMatchPreventionType2Raw());
    }

    /**
     * Self Match Prevention Type 2
     *
     * @return the value as it was sent
     */
    public char selfMatchPreventionType2Raw() {
        return (char) (buffer.getByte(offset + SELF_MATCH_PREVENTION_TYPE_2_OFFSET) & 0xFF);
    }

    /**
     * Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView member2() {
        return member2View.wrap(buffer, offset + MEMBER_2_OFFSET);
    }

    /**
     * Member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long member2Raw() {
        return (Codec.getIntBE(buffer, offset + MEMBER_2_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView trader2() {
        return trader2View.wrap(buffer, offset + TRADER_2_OFFSET);
    }

    /**
     * Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long trader2Raw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADER_2_OFFSET);
    }

    /**
     * Submember code
     *
     * @return the character
     */
    public char subMember2() {
        return (char) (buffer.getByte(offset + SUB_MEMBER_2_OFFSET) & 0xFF);
    }

    /**
     * Cross Trade Unique Identifier
     *
     * @return the value
     */
    public long crossId2() {
        return Codec.getIntLE(buffer, offset + CROSS_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Securities Account code in CSD
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ccv2() {
        return ccv2View.wrap(buffer, offset + CCV_2_OFFSET);
    }

    /**
     * Order instrument (or Book) code
     *
     * @return the value
     */
    public long orderSecurityCode2() {
        return Codec.getIntLE(buffer, offset + ORDER_SECURITY_CODE_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * External Member 2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView externalMember2() {
        return externalMember2View.wrap(buffer, offset + EXTERNAL_MEMBER_2_OFFSET);
    }

    /**
     * External Member 2
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long externalMember2Raw() {
        return (Codec.getIntBE(buffer, offset + EXTERNAL_MEMBER_2_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * “Risk reducing” indicator for Commodity derivatives
     *
     * @return the value, or null when the protocol declares none for {@link #riskReduction2Raw()}
     */
    public RiskReduction2 riskReduction2() {
        return RiskReduction2.get(riskReduction2Raw());
    }

    /**
     * “Risk reducing” indicator for Commodity derivatives
     *
     * @return the value as it was sent
     */
    public short riskReduction2Raw() {
        return (short) (buffer.getByte(offset + RISK_REDUCTION_2_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        builder.append(", trdMatchId=").append(trdMatchId());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", grossTradeAmt=").append(grossTradeAmt());
        Designation designation = designation();
        if (designation == null) {
            builder.append(", designation=").append(designationRaw());
        }
        else {
            builder.append(", designation=").append(designation.name());
        }
        MarketMechanism marketMechanism = marketMechanism();
        if (marketMechanism == null) {
            builder.append(", marketMechanism=").append(marketMechanismRaw());
        }
        else {
            builder.append(", marketMechanism=").append(marketMechanism.name());
        }
        AlgoFlag algoFlag = algoFlag();
        if (algoFlag == null) {
            builder.append(", algoFlag=").append(algoFlagRaw());
        }
        else {
            builder.append(", algoFlag=").append(algoFlag.name());
        }
        TransactionCategory transactionCategory = transactionCategory();
        if (transactionCategory == null) {
            builder.append(", transactionCategory=").append(transactionCategoryRaw());
        }
        else {
            builder.append(", transactionCategory=").append(transactionCategory.name());
        }
        builder.append(", strategyTrdMatchId=").append(strategyTrdMatchId());
        LastChangeFlag lastChangeFlag = lastChangeFlag();
        if (lastChangeFlag == null) {
            builder.append(", lastChangeFlag=").append(lastChangeFlagRaw());
        }
        else {
            builder.append(", lastChangeFlag=").append(lastChangeFlag.name());
        }
        BencRfptFlag bencRfptFlag = bencRfptFlag();
        if (bencRfptFlag == null) {
            builder.append(", bencRfptFlag=").append(bencRfptFlagRaw());
        }
        else {
            builder.append(", bencRfptFlag=").append(bencRfptFlag.name());
        }
        TradePriceCondition tradePriceCondition = tradePriceCondition();
        if (tradePriceCondition == null) {
            builder.append(", tradePriceCondition=").append(tradePriceConditionRaw());
        }
        else {
            builder.append(", tradePriceCondition=").append(tradePriceCondition.name());
        }
        PreTradeTransparencyWaiver preTradeTransparencyWaiver = preTradeTransparencyWaiver();
        if (preTradeTransparencyWaiver == null) {
            builder.append(", preTradeTransparencyWaiver=").append(preTradeTransparencyWaiverRaw());
        }
        else {
            builder.append(", preTradeTransparencyWaiver=").append(preTradeTransparencyWaiver.name());
        }
        DeferralWaiver deferralWaiver = deferralWaiver();
        if (deferralWaiver == null) {
            builder.append(", deferralWaiver=").append(deferralWaiverRaw());
        }
        else {
            builder.append(", deferralWaiver=").append(deferralWaiver.name());
        }
        PostDeferralPublicationType postDeferralPublicationType = postDeferralPublicationType();
        if (postDeferralPublicationType == null) {
            builder.append(", postDeferralPublicationType=").append(postDeferralPublicationTypeRaw());
        }
        else {
            builder.append(", postDeferralPublicationType=").append(postDeferralPublicationType.name());
        }
        builder.append(", publishDateAndTime=").append(publishDateAndTime());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradeSessionDate=").append(tradeSessionDate());
        AmendedTradeType amendedTradeType = amendedTradeType();
        if (amendedTradeType == null) {
            builder.append(", amendedTradeType=").append(amendedTradeTypeRaw());
        }
        else {
            builder.append(", amendedTradeType=").append(amendedTradeType.name());
        }
        builder.append(", execRefId=").append(execRefId());
        builder.append(", amendedTradeDate=").append(amendedTradeDate());
        builder.append(", broker=").append(broker());
        builder.append(", brokerTrader=").append(brokerTrader());
        builder.append(", brokerText=").append(brokerText());
        CancelPreAmendment cancelPreAmendment = cancelPreAmendment();
        if (cancelPreAmendment == null) {
            builder.append(", cancelPreAmendment=").append(cancelPreAmendmentRaw());
        }
        else {
            builder.append(", cancelPreAmendment=").append(cancelPreAmendment.name());
        }
        builder.append(", secondaryOrderId=").append(secondaryOrderId());
        builder.append(", entryDate=").append(entryDate());
        builder.append(", priority=").append(priority());
        builder.append(", price=").append(price());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", orderId=").append(orderId());
        builder.append(", secondaryExecId=").append(secondaryExecId());
        builder.append(", orderQty=").append(orderQty());
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        CcpCode ccpCode = ccpCode();
        if (ccpCode == null) {
            builder.append(", ccpCode=").append(ccpCodeRaw());
        }
        else {
            builder.append(", ccpCode=").append(ccpCode.name());
        }
        AggressorIndicator aggressorIndicator = aggressorIndicator();
        if (aggressorIndicator == null) {
            builder.append(", aggressorIndicator=").append(aggressorIndicatorRaw());
        }
        else {
            builder.append(", aggressorIndicator=").append(aggressorIndicator.name());
        }
        builder.append(", requestId=").append(requestId());
        builder.append(", clientDataId=").append(clientDataId());
        AlgorithmicTradeIndicator algorithmicTradeIndicator = algorithmicTradeIndicator();
        if (algorithmicTradeIndicator == null) {
            builder.append(", algorithmicTradeIndicator=").append(algorithmicTradeIndicatorRaw());
        }
        else {
            builder.append(", algorithmicTradeIndicator=").append(algorithmicTradeIndicator.name());
        }
        builder.append(", clientId=").append(clientId());
        builder.append(", account=").append(account());
        DeaFlag deaFlag = deaFlag();
        if (deaFlag == null) {
            builder.append(", deaFlag=").append(deaFlagRaw());
        }
        else {
            builder.append(", deaFlag=").append(deaFlag.name());
        }
        builder.append(", decisorId=").append(decisorId());
        builder.append(", executorId=").append(executorId());
        LiquidityProvisionActivity liquidityProvisionActivity = liquidityProvisionActivity();
        if (liquidityProvisionActivity == null) {
            builder.append(", liquidityProvisionActivity=").append(liquidityProvisionActivityRaw());
        }
        else {
            builder.append(", liquidityProvisionActivity=").append(liquidityProvisionActivity.name());
        }
        builder.append(", giveInMember=").append(giveInMember());
        builder.append(", firmMnemonic=").append(firmMnemonic());
        builder.append(", allocText=").append(allocText());
        LastCapacity lastCapacity = lastCapacity();
        if (lastCapacity == null) {
            builder.append(", lastCapacity=").append(lastCapacityRaw());
        }
        else {
            builder.append(", lastCapacity=").append(lastCapacity.name());
        }
        builder.append(", selfMatchPreventionId=").append(selfMatchPreventionId());
        Persistence persistence = persistence();
        if (persistence == null) {
            builder.append(", persistence=").append(persistenceRaw());
        }
        else {
            builder.append(", persistence=").append(persistence.name());
        }
        SelfMatchPreventionType selfMatchPreventionType = selfMatchPreventionType();
        if (selfMatchPreventionType == null) {
            builder.append(", selfMatchPreventionType=").append(selfMatchPreventionTypeRaw());
        }
        else {
            builder.append(", selfMatchPreventionType=").append(selfMatchPreventionType.name());
        }
        builder.append(", member=").append(member());
        builder.append(", trader=").append(trader());
        builder.append(", subMember=").append(subMember());
        builder.append(", crossId=").append(crossId());
        builder.append(", ccv=").append(ccv());
        builder.append(", orderSecurityCode=").append(orderSecurityCode());
        builder.append(", externalMember=").append(externalMember());
        RiskReduction riskReduction = riskReduction();
        if (riskReduction == null) {
            builder.append(", riskReduction=").append(riskReductionRaw());
        }
        else {
            builder.append(", riskReduction=").append(riskReduction.name());
        }
        builder.append(", secondaryOrderId2=").append(secondaryOrderId2());
        builder.append(", entryDate2=").append(entryDate2());
        builder.append(", priority2=").append(priority2());
        builder.append(", price2=").append(price2());
        builder.append(", displayQty2=").append(displayQty2());
        builder.append(", orderId2=").append(orderId2());
        builder.append(", secondaryExecId2=").append(secondaryExecId2());
        builder.append(", orderQty2=").append(orderQty2());
        OrdStatus2 ordStatus2 = ordStatus2();
        if (ordStatus2 == null) {
            builder.append(", ordStatus2=").append(ordStatus2Raw());
        }
        else {
            builder.append(", ordStatus2=").append(ordStatus2.name());
        }
        CcpCode2 ccpCode2 = ccpCode2();
        if (ccpCode2 == null) {
            builder.append(", ccpCode2=").append(ccpCode2Raw());
        }
        else {
            builder.append(", ccpCode2=").append(ccpCode2.name());
        }
        AggressorIndicator2 aggressorIndicator2 = aggressorIndicator2();
        if (aggressorIndicator2 == null) {
            builder.append(", aggressorIndicator2=").append(aggressorIndicator2Raw());
        }
        else {
            builder.append(", aggressorIndicator2=").append(aggressorIndicator2.name());
        }
        builder.append(", requestId2=").append(requestId2());
        builder.append(", clientDataId2=").append(clientDataId2());
        AlgorithmicTradeIndicator2 algorithmicTradeIndicator2 = algorithmicTradeIndicator2();
        if (algorithmicTradeIndicator2 == null) {
            builder.append(", algorithmicTradeIndicator2=").append(algorithmicTradeIndicator2Raw());
        }
        else {
            builder.append(", algorithmicTradeIndicator2=").append(algorithmicTradeIndicator2.name());
        }
        builder.append(", clientId2=").append(clientId2());
        builder.append(", account2=").append(account2());
        DeaFlag2 deaFlag2 = deaFlag2();
        if (deaFlag2 == null) {
            builder.append(", deaFlag2=").append(deaFlag2Raw());
        }
        else {
            builder.append(", deaFlag2=").append(deaFlag2.name());
        }
        builder.append(", decisorId2=").append(decisorId2());
        builder.append(", executorId2=").append(executorId2());
        LiquidityProvisionActivity2 liquidityProvisionActivity2 = liquidityProvisionActivity2();
        if (liquidityProvisionActivity2 == null) {
            builder.append(", liquidityProvisionActivity2=").append(liquidityProvisionActivity2Raw());
        }
        else {
            builder.append(", liquidityProvisionActivity2=").append(liquidityProvisionActivity2.name());
        }
        builder.append(", giveInMember2=").append(giveInMember2());
        builder.append(", firmMnemonic2=").append(firmMnemonic2());
        builder.append(", allocText2=").append(allocText2());
        LastCapacity2 lastCapacity2 = lastCapacity2();
        if (lastCapacity2 == null) {
            builder.append(", lastCapacity2=").append(lastCapacity2Raw());
        }
        else {
            builder.append(", lastCapacity2=").append(lastCapacity2.name());
        }
        builder.append(", selfMatchPreventionId2=").append(selfMatchPreventionId2());
        Persistence2 persistence2 = persistence2();
        if (persistence2 == null) {
            builder.append(", persistence2=").append(persistence2Raw());
        }
        else {
            builder.append(", persistence2=").append(persistence2.name());
        }
        SelfMatchPreventionType2 selfMatchPreventionType2 = selfMatchPreventionType2();
        if (selfMatchPreventionType2 == null) {
            builder.append(", selfMatchPreventionType2=").append(selfMatchPreventionType2Raw());
        }
        else {
            builder.append(", selfMatchPreventionType2=").append(selfMatchPreventionType2.name());
        }
        builder.append(", member2=").append(member2());
        builder.append(", trader2=").append(trader2());
        builder.append(", subMember2=").append(subMember2());
        builder.append(", crossId2=").append(crossId2());
        builder.append(", ccv2=").append(ccv2());
        builder.append(", orderSecurityCode2=").append(orderSecurityCode2());
        builder.append(", externalMember2=").append(externalMember2());
        RiskReduction2 riskReduction2 = riskReduction2();
        if (riskReduction2 == null) {
            builder.append(", riskReduction2=").append(riskReduction2Raw());
        }
        else {
            builder.append(", riskReduction2=").append(riskReduction2.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
