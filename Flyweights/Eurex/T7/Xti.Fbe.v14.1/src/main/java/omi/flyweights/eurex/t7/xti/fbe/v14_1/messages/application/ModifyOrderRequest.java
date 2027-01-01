package omi.flyweights.eurex.t7.xti.fbe.v14_1.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ApplSeqIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.CrossMatchInstruction;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ExecInst;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.MidPointType;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.OrdType;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.OrderOrigination;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.OwnershipIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.PartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.PriceValidityCheckType;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.Side;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.StopPxIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.TimeInForce;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.TradingCapacity;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.TradingSessionSubId;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ValueCheckTypeQuantity;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ValueCheckTypeValue;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.TextView;

/**
 * Represents the ModifyOrderRequest message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 266;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 18;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 26;

    /**
     * The decimal places of {@link #displayQty()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_QTY_DECIMALS = 4;

    /**
     * Where {@link #displayLowQty()} starts, from the message's start.
     */
    public static final int DISPLAY_LOW_QTY_OFFSET = 34;

    /**
     * The decimal places of {@link #displayLowQty()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_LOW_QTY_DECIMALS = 4;

    /**
     * Where {@link #displayHighQty()} starts, from the message's start.
     */
    public static final int DISPLAY_HIGH_QTY_OFFSET = 42;

    /**
     * The decimal places of {@link #displayHighQty()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_HIGH_QTY_DECIMALS = 4;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 50;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 58;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 66;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 8;

    /**
     * Where {@link #pegOffsetValueAbs()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_ABS_OFFSET = 74;

    /**
     * The decimal places of {@link #pegOffsetValueAbs()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_OFFSET_VALUE_ABS_DECIMALS = 8;

    /**
     * Where {@link #pegOffsetValuePct()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_PCT_OFFSET = 82;

    /**
     * The decimal places of {@link #pegOffsetValuePct()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_OFFSET_VALUE_PCT_DECIMALS = 4;

    /**
     * Where {@link #partyIdClientId()} starts, from the message's start.
     */
    public static final int PARTY_ID_CLIENT_ID_OFFSET = 90;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 98;

    /**
     * Where {@link #brokerInternalizationId()} starts, from the message's start.
     */
    public static final int BROKER_INTERNALIZATION_ID_OFFSET = 106;

    /**
     * Where {@link #matchInstCrossId()} starts, from the message's start.
     */
    public static final int MATCH_INST_CROSS_ID_OFFSET = 110;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 114;

    /**
     * Where {@link #targetPartyIdSessionId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_SESSION_ID_OFFSET = 118;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 122;

    /**
     * Where {@link #stopPxIndicator()} starts, from the message's start.
     */
    public static final int STOP_PX_INDICATOR_OFFSET = 123;

    /**
     * Where {@link #ownershipIndicator()} starts, from the message's start.
     */
    public static final int OWNERSHIP_INDICATOR_OFFSET = 124;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 125;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 130;

    /**
     * Where {@link #applSeqIndicator()} starts, from the message's start.
     */
    public static final int APPL_SEQ_INDICATOR_OFFSET = 136;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 137;

    /**
     * Where {@link #priceValidityCheckType()} starts, from the message's start.
     */
    public static final int PRICE_VALIDITY_CHECK_TYPE_OFFSET = 138;

    /**
     * Where {@link #valueCheckTypeValue()} starts, from the message's start.
     */
    public static final int VALUE_CHECK_TYPE_VALUE_OFFSET = 139;

    /**
     * Where {@link #valueCheckTypeQuantity()} starts, from the message's start.
     */
    public static final int VALUE_CHECK_TYPE_QUANTITY_OFFSET = 140;

    /**
     * Where {@link #orderOrigination()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 141;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 142;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 154;

    /**
     * Where {@link #freeText4()} starts, from the message's start.
     */
    public static final int FREE_TEXT_4_OFFSET = 166;

    /**
     * Where {@link #fixClOrdId()} starts, from the message's start.
     */
    public static final int FIX_CL_ORD_ID_OFFSET = 182;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 202;

    /**
     * Where {@link #partyIdInvestmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 203;

    /**
     * Where {@link #partyIdInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 210;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 218;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 219;

    /**
     * Where {@link #crossMatchInstruction()} starts, from the message's start.
     */
    public static final int CROSS_MATCH_INSTRUCTION_OFFSET = 220;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 222;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 226;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 234;

    /**
     * The decimal places of {@link #minQty()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_QTY_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 242;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 250;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 258;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 259;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 260;

    /**
     * Where {@link #midPointType()} starts, from the message's start.
     */
    public static final int MID_POINT_TYPE_OFFSET = 261;

    /**
     * Where {@link #checkSumCorrection()} starts, from the message's start.
     */
    public static final int CHECK_SUM_CORRECTION_OFFSET = 262;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText4View = new TextView(16, (byte) ' ', false, true);

    private final TextView fixClOrdIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderRequest() {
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
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Display Qty
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_QTY_DECIMALS
     */
    public long displayQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * Display Low Qty
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_LOW_QTY_DECIMALS
     */
    public long displayLowQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_LOW_QTY_OFFSET);
    }

    /**
     * Display High Qty
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_HIGH_QTY_DECIMALS
     */
    public long displayHighQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_HIGH_QTY_OFFSET);
    }

    /**
     * Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Orig Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Stop Px
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * Peg Offset Value Abs
     *
     * @return the raw integer, the value times ten to the power of PEG_OFFSET_VALUE_ABS_DECIMALS
     */
    public long pegOffsetValueAbs() {
        return Codec.getLongLE(buffer, offset + PEG_OFFSET_VALUE_ABS_OFFSET);
    }

    /**
     * Peg Offset Value Pct
     *
     * @return the raw integer, the value times ten to the power of PEG_OFFSET_VALUE_PCT_DECIMALS
     */
    public long pegOffsetValuePct() {
        return Codec.getLongLE(buffer, offset + PEG_OFFSET_VALUE_PCT_OFFSET);
    }

    /**
     * Party Id Client Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyIdClientId() {
        return Codec.getLongLE(buffer, offset + PARTY_ID_CLIENT_ID_OFFSET);
    }

    /**
     * Executing Trader
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executingTrader() {
        return Codec.getLongLE(buffer, offset + EXECUTING_TRADER_OFFSET);
    }

    /**
     * Broker Internalization Id
     *
     * @return the value
     */
    public long brokerInternalizationId() {
        return Codec.getIntLE(buffer, offset + BROKER_INTERNALIZATION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Match Inst Cross Id
     *
     * @return the value
     */
    public long matchInstCrossId() {
        return Codec.getIntLE(buffer, offset + MATCH_INST_CROSS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Expire Date
     *
     * @return the value
     */
    public long expireDate() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Target Party Id Session Id
     *
     * @return the value
     */
    public long targetPartyIdSessionId() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading Session Sub Id
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionSubIdRaw()}
     */
    public TradingSessionSubId tradingSessionSubId() {
        return TradingSessionSubId.get(tradingSessionSubIdRaw());
    }

    /**
     * Trading Session Sub Id
     *
     * @return the value as it was sent
     */
    public short tradingSessionSubIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * Stop Px Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #stopPxIndicatorRaw()}
     */
    public StopPxIndicator stopPxIndicator() {
        return StopPxIndicator.get(stopPxIndicatorRaw());
    }

    /**
     * Stop Px Indicator
     *
     * @return the value as it was sent
     */
    public short stopPxIndicatorRaw() {
        return (short) (buffer.getByte(offset + STOP_PX_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Ownership Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #ownershipIndicatorRaw()}
     */
    public OwnershipIndicator ownershipIndicator() {
        return OwnershipIndicator.get(ownershipIndicatorRaw());
    }

    /**
     * Ownership Indicator
     *
     * @return the value as it was sent
     */
    public short ownershipIndicatorRaw() {
        return (short) (buffer.getByte(offset + OWNERSHIP_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingFirm() {
        return partyExecutingFirmView.wrap(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingTrader() {
        return partyExecutingTraderView.wrap(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Appl Seq Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #applSeqIndicatorRaw()}
     */
    public ApplSeqIndicator applSeqIndicator() {
        return ApplSeqIndicator.get(applSeqIndicatorRaw());
    }

    /**
     * Appl Seq Indicator
     *
     * @return the value as it was sent
     */
    public short applSeqIndicatorRaw() {
        return (short) (buffer.getByte(offset + APPL_SEQ_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     */
    public short ordTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price Validity Check Type
     *
     * @return the value, or null when the protocol declares none for {@link #priceValidityCheckTypeRaw()}
     */
    public PriceValidityCheckType priceValidityCheckType() {
        return PriceValidityCheckType.get(priceValidityCheckTypeRaw());
    }

    /**
     * Price Validity Check Type
     *
     * @return the value as it was sent
     */
    public short priceValidityCheckTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_VALIDITY_CHECK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Value Check Type Value
     *
     * @return the value, or null when the protocol declares none for {@link #valueCheckTypeValueRaw()}
     */
    public ValueCheckTypeValue valueCheckTypeValue() {
        return ValueCheckTypeValue.get(valueCheckTypeValueRaw());
    }

    /**
     * Value Check Type Value
     *
     * @return the value as it was sent
     */
    public short valueCheckTypeValueRaw() {
        return (short) (buffer.getByte(offset + VALUE_CHECK_TYPE_VALUE_OFFSET) & 0xFF);
    }

    /**
     * Value Check Type Quantity
     *
     * @return the value, or null when the protocol declares none for {@link #valueCheckTypeQuantityRaw()}
     */
    public ValueCheckTypeQuantity valueCheckTypeQuantity() {
        return ValueCheckTypeQuantity.get(valueCheckTypeQuantityRaw());
    }

    /**
     * Value Check Type Quantity
     *
     * @return the value as it was sent
     */
    public short valueCheckTypeQuantityRaw() {
        return (short) (buffer.getByte(offset + VALUE_CHECK_TYPE_QUANTITY_OFFSET) & 0xFF);
    }

    /**
     * Order Origination
     *
     * @return the value, or null when the protocol declares none for {@link #orderOriginationRaw()}
     */
    public OrderOrigination orderOrigination() {
        return OrderOrigination.get(orderOriginationRaw());
    }

    /**
     * Order Origination
     *
     * @return the value as it was sent
     */
    public short orderOriginationRaw() {
        return (short) (buffer.getByte(offset + ORDER_ORIGINATION_OFFSET) & 0xFF);
    }

    /**
     * Free Text 1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText1() {
        return freeText1View.wrap(buffer, offset + FREE_TEXT_1_OFFSET);
    }

    /**
     * Free Text 2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText2() {
        return freeText2View.wrap(buffer, offset + FREE_TEXT_2_OFFSET);
    }

    /**
     * Free Text 4
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText4() {
        return freeText4View.wrap(buffer, offset + FREE_TEXT_4_OFFSET);
    }

    /**
     * Fix Cl Ord Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fixClOrdId() {
        return fixClOrdIdView.wrap(buffer, offset + FIX_CL_ORD_ID_OFFSET);
    }

    /**
     * Executing Trader Qualifier
     *
     * @return the value, or null when the protocol declares none for {@link #executingTraderQualifierRaw()}
     */
    public ExecutingTraderQualifier executingTraderQualifier() {
        return ExecutingTraderQualifier.get(executingTraderQualifierRaw());
    }

    /**
     * Executing Trader Qualifier
     *
     * @return the value as it was sent
     */
    public short executingTraderQualifierRaw() {
        return (short) (buffer.getByte(offset + EXECUTING_TRADER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Party Id Investment Decision Maker Qualifier
     *
     * @return the value, or null when the protocol declares none for {@link #partyIdInvestmentDecisionMakerQualifierRaw()}
     */
    public PartyIdInvestmentDecisionMakerQualifier partyIdInvestmentDecisionMakerQualifier() {
        return PartyIdInvestmentDecisionMakerQualifier.get(partyIdInvestmentDecisionMakerQualifierRaw());
    }

    /**
     * Party Id Investment Decision Maker Qualifier
     *
     * @return the value as it was sent
     */
    public short partyIdInvestmentDecisionMakerQualifierRaw() {
        return (short) (buffer.getByte(offset + PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Party Id Investment Decision Maker
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyIdInvestmentDecisionMaker() {
        return Codec.getLongLE(buffer, offset + PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET);
    }

    /**
     * Order Attribute Liquidity Provision
     *
     * @return the value, or null when the protocol declares none for {@link #orderAttributeLiquidityProvisionRaw()}
     */
    public OrderAttributeLiquidityProvision orderAttributeLiquidityProvision() {
        return OrderAttributeLiquidityProvision.get(orderAttributeLiquidityProvisionRaw());
    }

    /**
     * Order Attribute Liquidity Provision
     *
     * @return the value as it was sent
     */
    public short orderAttributeLiquidityProvisionRaw() {
        return (short) (buffer.getByte(offset + ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET) & 0xFF);
    }

    /**
     * Trading Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * Trading Capacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Cross Match Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #crossMatchInstructionRaw()}
     */
    public CrossMatchInstruction crossMatchInstruction() {
        return CrossMatchInstruction.get(crossMatchInstructionRaw());
    }

    /**
     * Cross Match Instruction
     *
     * @return the value as it was sent
     */
    public short crossMatchInstructionRaw() {
        return (short) (buffer.getByte(offset + CROSS_MATCH_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Min Qty
     *
     * @return the raw integer, the value times ten to the power of MIN_QTY_DECIMALS
     */
    public long minQty() {
        return Codec.getLongLE(buffer, offset + MIN_QTY_OFFSET);
    }

    /**
     * Order Qty
     *
     * @return the raw integer, the value times ten to the power of ORDER_QTY_DECIMALS
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Exec Inst
     *
     * @return the value as it was sent
     */
    public short execInstRaw() {
        return (short) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Time In Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time In Force
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Mid Point Type
     *
     * @return the value, or null when the protocol declares none for {@link #midPointTypeRaw()}
     */
    public MidPointType midPointType() {
        return MidPointType.get(midPointTypeRaw());
    }

    /**
     * Mid Point Type
     *
     * @return the value as it was sent
     */
    public short midPointTypeRaw() {
        return (short) (buffer.getByte(offset + MID_POINT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Check Sum Correction
     *
     * @return the value
     */
    public int checkSumCorrection() {
        return Codec.getShortLE(buffer, offset + CHECK_SUM_CORRECTION_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", displayQty=").append(displayQty());
        builder.append(", displayLowQty=").append(displayLowQty());
        builder.append(", displayHighQty=").append(displayHighQty());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", origClOrdId=").append(Long.toUnsignedString(origClOrdId()));
        builder.append(", stopPx=").append(stopPx());
        builder.append(", pegOffsetValueAbs=").append(pegOffsetValueAbs());
        builder.append(", pegOffsetValuePct=").append(pegOffsetValuePct());
        builder.append(", partyIdClientId=").append(Long.toUnsignedString(partyIdClientId()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", brokerInternalizationId=").append(brokerInternalizationId());
        builder.append(", matchInstCrossId=").append(matchInstCrossId());
        builder.append(", expireDate=").append(expireDate());
        builder.append(", targetPartyIdSessionId=").append(targetPartyIdSessionId());
        TradingSessionSubId tradingSessionSubId = tradingSessionSubId();
        if (tradingSessionSubId == null) {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubIdRaw());
        }
        else {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubId.name());
        }
        StopPxIndicator stopPxIndicator = stopPxIndicator();
        if (stopPxIndicator == null) {
            builder.append(", stopPxIndicator=").append(stopPxIndicatorRaw());
        }
        else {
            builder.append(", stopPxIndicator=").append(stopPxIndicator.name());
        }
        OwnershipIndicator ownershipIndicator = ownershipIndicator();
        if (ownershipIndicator == null) {
            builder.append(", ownershipIndicator=").append(ownershipIndicatorRaw());
        }
        else {
            builder.append(", ownershipIndicator=").append(ownershipIndicator.name());
        }
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        ApplSeqIndicator applSeqIndicator = applSeqIndicator();
        if (applSeqIndicator == null) {
            builder.append(", applSeqIndicator=").append(applSeqIndicatorRaw());
        }
        else {
            builder.append(", applSeqIndicator=").append(applSeqIndicator.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        PriceValidityCheckType priceValidityCheckType = priceValidityCheckType();
        if (priceValidityCheckType == null) {
            builder.append(", priceValidityCheckType=").append(priceValidityCheckTypeRaw());
        }
        else {
            builder.append(", priceValidityCheckType=").append(priceValidityCheckType.name());
        }
        ValueCheckTypeValue valueCheckTypeValue = valueCheckTypeValue();
        if (valueCheckTypeValue == null) {
            builder.append(", valueCheckTypeValue=").append(valueCheckTypeValueRaw());
        }
        else {
            builder.append(", valueCheckTypeValue=").append(valueCheckTypeValue.name());
        }
        ValueCheckTypeQuantity valueCheckTypeQuantity = valueCheckTypeQuantity();
        if (valueCheckTypeQuantity == null) {
            builder.append(", valueCheckTypeQuantity=").append(valueCheckTypeQuantityRaw());
        }
        else {
            builder.append(", valueCheckTypeQuantity=").append(valueCheckTypeQuantity.name());
        }
        OrderOrigination orderOrigination = orderOrigination();
        if (orderOrigination == null) {
            builder.append(", orderOrigination=").append(orderOriginationRaw());
        }
        else {
            builder.append(", orderOrigination=").append(orderOrigination.name());
        }
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText4=").append(freeText4());
        builder.append(", fixClOrdId=").append(fixClOrdId());
        ExecutingTraderQualifier executingTraderQualifier = executingTraderQualifier();
        if (executingTraderQualifier == null) {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifierRaw());
        }
        else {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifier.name());
        }
        PartyIdInvestmentDecisionMakerQualifier partyIdInvestmentDecisionMakerQualifier = partyIdInvestmentDecisionMakerQualifier();
        if (partyIdInvestmentDecisionMakerQualifier == null) {
            builder.append(", partyIdInvestmentDecisionMakerQualifier=").append(partyIdInvestmentDecisionMakerQualifierRaw());
        }
        else {
            builder.append(", partyIdInvestmentDecisionMakerQualifier=").append(partyIdInvestmentDecisionMakerQualifier.name());
        }
        builder.append(", partyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(partyIdInvestmentDecisionMaker()));
        OrderAttributeLiquidityProvision orderAttributeLiquidityProvision = orderAttributeLiquidityProvision();
        if (orderAttributeLiquidityProvision == null) {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvisionRaw());
        }
        else {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvision.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        CrossMatchInstruction crossMatchInstruction = crossMatchInstruction();
        if (crossMatchInstruction == null) {
            builder.append(", crossMatchInstruction=").append(crossMatchInstructionRaw());
        }
        else {
            builder.append(", crossMatchInstruction=").append(crossMatchInstruction.name());
        }
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", securityId=").append(securityId());
        builder.append(", minQty=").append(minQty());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", price=").append(price());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        MidPointType midPointType = midPointType();
        if (midPointType == null) {
            builder.append(", midPointType=").append(midPointTypeRaw());
        }
        else {
            builder.append(", midPointType=").append(midPointType.name());
        }
        builder.append(", checkSumCorrection=").append(checkSumCorrection());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
