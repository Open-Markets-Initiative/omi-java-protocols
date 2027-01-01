package omi.flyweights.eurex.t7.eti.fbe.v9_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v9_1.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.enums.CustOrderHandlingInst;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.enums.MessageEventSource;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.enums.PositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.enums.RequestingPartySubIdType;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.enums.TradeRequestResult;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.enums.TradingCapacity;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.enums.TrdRptStatus;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v9_1.types.TextView;

/**
 * Represents the SrqsDealNotification message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SrqsDealNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Srqs Deal Notification";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 418;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applSeqNum()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 18;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 22;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 24;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 25;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 26;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 34;

    /**
     * Where {@link #underlyingPriceStipValue()} starts, from the message's start.
     */
    public static final int UNDERLYING_PRICE_STIP_VALUE_OFFSET = 42;

    /**
     * The decimal places of {@link #underlyingPriceStipValue()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_PRICE_STIP_VALUE_DECIMALS = 8;

    /**
     * Where {@link #underlyingPx()} starts, from the message's start.
     */
    public static final int UNDERLYING_PX_OFFSET = 50;

    /**
     * The decimal places of {@link #underlyingPx()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_PX_DECIMALS = 8;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 58;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 66;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 74;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 78;

    /**
     * Where {@link #targetPartyIdExecutingTrader()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_EXECUTING_TRADER_OFFSET = 82;

    /**
     * Where {@link #requestingPartySubIdType()} starts, from the message's start.
     */
    public static final int REQUESTING_PARTY_SUB_ID_TYPE_OFFSET = 86;

    /**
     * Where {@link #trdRptStatus()} starts, from the message's start.
     */
    public static final int TRD_RPT_STATUS_OFFSET = 88;

    /**
     * Where {@link #tradeRequestResult()} starts, from the message's start.
     */
    public static final int TRADE_REQUEST_RESULT_OFFSET = 89;

    /**
     * Where {@link #messageEventSource()} starts, from the message's start.
     */
    public static final int MESSAGE_EVENT_SOURCE_OFFSET = 90;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 91;

    /**
     * Where {@link #rootPartyExecutingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_FIRM_OFFSET = 92;

    /**
     * Where {@link #rootPartyExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_TRADER_OFFSET = 97;

    /**
     * Where {@link #rootPartyEnteringTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ENTERING_TRADER_OFFSET = 103;

    /**
     * Where {@link #targetPartyExecutingFirm()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_EXECUTING_FIRM_OFFSET = 109;

    /**
     * Where {@link #targetPartyExecutingTrader()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_EXECUTING_TRADER_OFFSET = 114;

    /**
     * Where {@link #targetPartyEnteringTrader()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ENTERING_TRADER_OFFSET = 120;

    /**
     * Where {@link #firmTradeId()} starts, from the message's start.
     */
    public static final int FIRM_TRADE_ID_OFFSET = 126;

    /**
     * Where {@link #firmNegotiationId()} starts, from the message's start.
     */
    public static final int FIRM_NEGOTIATION_ID_OFFSET = 146;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 166;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 178;

    /**
     * Where {@link #freeText3()} starts, from the message's start.
     */
    public static final int FREE_TEXT_3_OFFSET = 190;

    /**
     * Where {@link #freeText5()} starts, from the message's start.
     */
    public static final int FREE_TEXT_5_OFFSET = 202;

    /**
     * Where {@link #positionEffect()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 334;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 335;

    /**
     * Where {@link #partyIdBeneficiary()} starts, from the message's start.
     */
    public static final int PARTY_ID_BENEFICIARY_OFFSET = 337;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 346;

    /**
     * Where {@link #partyIdOrderOriginationFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 347;

    /**
     * Where {@link #partyIdPositionAccount()} starts, from the message's start.
     */
    public static final int PARTY_ID_POSITION_ACCOUNT_OFFSET = 354;

    /**
     * Where {@link #partyIdLocationId()} starts, from the message's start.
     */
    public static final int PARTY_ID_LOCATION_ID_OFFSET = 386;

    /**
     * Where {@link #complianceText()} starts, from the message's start.
     */
    public static final int COMPLIANCE_TEXT_OFFSET = 388;

    /**
     * Where {@link #partyIdTakeUpTradingFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 408;

    private final TextView rootPartyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView rootPartyEnteringTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView targetPartyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView targetPartyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView targetPartyEnteringTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView firmTradeIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView firmNegotiationIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText3View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText5View = new TextView(132, (byte) ' ', false, true);

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView partyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView partyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView partyIdPositionAccountView = new TextView(32, (byte) ' ', false, true);

    private final TextView partyIdLocationIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView complianceTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView partyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SrqsDealNotification() {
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
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Appl Seq Num
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applSeqNum() {
        return Codec.getLongLE(buffer, offset + APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Appl Sub Id
     *
     * @return the value
     */
    public long applSubId() {
        return Codec.getIntLE(buffer, offset + APPL_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appl Resend Flag
     *
     * @return the value, or null when the protocol declares none for {@link #applResendFlagRaw()}
     */
    public ApplResendFlag applResendFlag() {
        return ApplResendFlag.get(applResendFlagRaw());
    }

    /**
     * Appl Resend Flag
     *
     * @return the value as it was sent
     */
    public short applResendFlagRaw() {
        return (short) (buffer.getByte(offset + APPL_RESEND_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #applIdRaw()}
     */
    public ApplId applId() {
        return ApplId.get(applIdRaw());
    }

    /**
     * Appl Id
     *
     * @return the value as it was sent
     */
    public short applIdRaw() {
        return (short) (buffer.getByte(offset + APPL_ID_OFFSET) & 0xFF);
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Underlying Price Stip Value
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_PRICE_STIP_VALUE_DECIMALS
     */
    public long underlyingPriceStipValue() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_PRICE_STIP_VALUE_OFFSET);
    }

    /**
     * Underlying Px
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_PX_DECIMALS
     */
    public long underlyingPx() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_PX_OFFSET);
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Last Qty
     *
     * @return the raw integer, the value times ten to the power of LAST_QTY_DECIMALS
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Negotiation Id
     *
     * @return the value
     */
    public long negotiationId() {
        return Codec.getIntLE(buffer, offset + NEGOTIATION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Id
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Target Party Id Executing Trader
     *
     * @return the value
     */
    public long targetPartyIdExecutingTrader() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Requesting Party Sub Id Type
     *
     * @return the value, or null when the protocol declares none for {@link #requestingPartySubIdTypeRaw()}
     */
    public RequestingPartySubIdType requestingPartySubIdType() {
        return RequestingPartySubIdType.get(requestingPartySubIdTypeRaw());
    }

    /**
     * Requesting Party Sub Id Type
     *
     * @return the value as it was sent
     */
    public int requestingPartySubIdTypeRaw() {
        return Codec.getShortLE(buffer, offset + REQUESTING_PARTY_SUB_ID_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Trd Rpt Status
     *
     * @return the value, or null when the protocol declares none for {@link #trdRptStatusRaw()}
     */
    public TrdRptStatus trdRptStatus() {
        return TrdRptStatus.get(trdRptStatusRaw());
    }

    /**
     * Trd Rpt Status
     *
     * @return the value as it was sent
     */
    public short trdRptStatusRaw() {
        return (short) (buffer.getByte(offset + TRD_RPT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Trade Request Result
     *
     * @return the value, or null when the protocol declares none for {@link #tradeRequestResultRaw()}
     */
    public TradeRequestResult tradeRequestResult() {
        return TradeRequestResult.get(tradeRequestResultRaw());
    }

    /**
     * Trade Request Result
     *
     * @return the value as it was sent
     */
    public short tradeRequestResultRaw() {
        return (short) (buffer.getByte(offset + TRADE_REQUEST_RESULT_OFFSET) & 0xFF);
    }

    /**
     * Message Event Source
     *
     * @return the value, or null when the protocol declares none for {@link #messageEventSourceRaw()}
     */
    public MessageEventSource messageEventSource() {
        return MessageEventSource.get(messageEventSourceRaw());
    }

    /**
     * Message Event Source
     *
     * @return the value as it was sent
     */
    public char messageEventSourceRaw() {
        return (char) (buffer.getByte(offset + MESSAGE_EVENT_SOURCE_OFFSET) & 0xFF);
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
     * Root Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyExecutingFirm() {
        return rootPartyExecutingFirmView.wrap(buffer, offset + ROOT_PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Root Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ROOT_PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Root Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyExecutingTrader() {
        return rootPartyExecutingTraderView.wrap(buffer, offset + ROOT_PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Root Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Root Party Entering Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyEnteringTrader() {
        return rootPartyEnteringTraderView.wrap(buffer, offset + ROOT_PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Root Party Entering Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyEnteringTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Target Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyExecutingFirm() {
        return targetPartyExecutingFirmView.wrap(buffer, offset + TARGET_PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Target Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + TARGET_PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Target Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyExecutingTrader() {
        return targetPartyExecutingTraderView.wrap(buffer, offset + TARGET_PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Target Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + TARGET_PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Target Party Entering Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyEnteringTrader() {
        return targetPartyEnteringTraderView.wrap(buffer, offset + TARGET_PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Target Party Entering Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyEnteringTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + TARGET_PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Firm Trade Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmTradeId() {
        return firmTradeIdView.wrap(buffer, offset + FIRM_TRADE_ID_OFFSET);
    }

    /**
     * Firm Negotiation Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmNegotiationId() {
        return firmNegotiationIdView.wrap(buffer, offset + FIRM_NEGOTIATION_ID_OFFSET);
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
     * Free Text 3
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText3() {
        return freeText3View.wrap(buffer, offset + FREE_TEXT_3_OFFSET);
    }

    /**
     * Free Text 5
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText5() {
        return freeText5View.wrap(buffer, offset + FREE_TEXT_5_OFFSET);
    }

    /**
     * Position Effect
     *
     * @return the value, or null when the protocol declares none for {@link #positionEffectRaw()}
     */
    public PositionEffect positionEffect() {
        return PositionEffect.get(positionEffectRaw());
    }

    /**
     * Position Effect
     *
     * @return the value as it was sent
     */
    public char positionEffectRaw() {
        return (char) (buffer.getByte(offset + POSITION_EFFECT_OFFSET) & 0xFF);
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
        return (Codec.getShortBE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFFL);
    }

    /**
     * Party Id Beneficiary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdBeneficiary() {
        return partyIdBeneficiaryView.wrap(buffer, offset + PARTY_ID_BENEFICIARY_OFFSET);
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderHandlingInstRaw()}
     */
    public CustOrderHandlingInst custOrderHandlingInst() {
        return CustOrderHandlingInst.get(custOrderHandlingInstRaw());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value as it was sent
     */
    public char custOrderHandlingInstRaw() {
        return (char) (buffer.getByte(offset + CUST_ORDER_HANDLING_INST_OFFSET) & 0xFF);
    }

    /**
     * Party Id Order Origination Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdOrderOriginationFirm() {
        return partyIdOrderOriginationFirmView.wrap(buffer, offset + PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Party Id Order Origination Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdOrderOriginationFirmRaw() {
        return Codec.getUnsigned7BE(buffer, offset + PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Party Id Position Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdPositionAccount() {
        return partyIdPositionAccountView.wrap(buffer, offset + PARTY_ID_POSITION_ACCOUNT_OFFSET);
    }

    /**
     * Party Id Location Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdLocationId() {
        return partyIdLocationIdView.wrap(buffer, offset + PARTY_ID_LOCATION_ID_OFFSET);
    }

    /**
     * Party Id Location Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdLocationIdRaw() {
        return (Codec.getShortBE(buffer, offset + PARTY_ID_LOCATION_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Compliance Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complianceText() {
        return complianceTextView.wrap(buffer, offset + COMPLIANCE_TEXT_OFFSET);
    }

    /**
     * Party Id Take Up Trading Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdTakeUpTradingFirm() {
        return partyIdTakeUpTradingFirmView.wrap(buffer, offset + PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Party Id Take Up Trading Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdTakeUpTradingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", applSeqNum=").append(Long.toUnsignedString(applSeqNum()));
        builder.append(", applSubId=").append(applSubId());
        builder.append(", partitionId=").append(partitionId());
        ApplResendFlag applResendFlag = applResendFlag();
        if (applResendFlag == null) {
            builder.append(", applResendFlag=").append(applResendFlagRaw());
        }
        else {
            builder.append(", applResendFlag=").append(applResendFlag.name());
        }
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", transactTime=").append(transactTime());
        builder.append(", underlyingPriceStipValue=").append(underlyingPriceStipValue());
        builder.append(", underlyingPx=").append(underlyingPx());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", targetPartyIdExecutingTrader=").append(targetPartyIdExecutingTrader());
        RequestingPartySubIdType requestingPartySubIdType = requestingPartySubIdType();
        if (requestingPartySubIdType == null) {
            builder.append(", requestingPartySubIdType=").append(requestingPartySubIdTypeRaw());
        }
        else {
            builder.append(", requestingPartySubIdType=").append(requestingPartySubIdType.name());
        }
        TrdRptStatus trdRptStatus = trdRptStatus();
        if (trdRptStatus == null) {
            builder.append(", trdRptStatus=").append(trdRptStatusRaw());
        }
        else {
            builder.append(", trdRptStatus=").append(trdRptStatus.name());
        }
        TradeRequestResult tradeRequestResult = tradeRequestResult();
        if (tradeRequestResult == null) {
            builder.append(", tradeRequestResult=").append(tradeRequestResultRaw());
        }
        else {
            builder.append(", tradeRequestResult=").append(tradeRequestResult.name());
        }
        MessageEventSource messageEventSource = messageEventSource();
        if (messageEventSource == null) {
            builder.append(", messageEventSource=").append(messageEventSourceRaw());
        }
        else {
            builder.append(", messageEventSource=").append(messageEventSource.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        builder.append(", rootPartyExecutingFirm=").append(rootPartyExecutingFirm());
        builder.append(", rootPartyExecutingTrader=").append(rootPartyExecutingTrader());
        builder.append(", rootPartyEnteringTrader=").append(rootPartyEnteringTrader());
        builder.append(", targetPartyExecutingFirm=").append(targetPartyExecutingFirm());
        builder.append(", targetPartyExecutingTrader=").append(targetPartyExecutingTrader());
        builder.append(", targetPartyEnteringTrader=").append(targetPartyEnteringTrader());
        builder.append(", firmTradeId=").append(firmTradeId());
        builder.append(", firmNegotiationId=").append(firmNegotiationId());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText3=").append(freeText3());
        builder.append(", freeText5=").append(freeText5());
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
        }
        builder.append(", account=").append(account());
        builder.append(", partyIdBeneficiary=").append(partyIdBeneficiary());
        CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
        if (custOrderHandlingInst == null) {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
        }
        else {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
        }
        builder.append(", partyIdOrderOriginationFirm=").append(partyIdOrderOriginationFirm());
        builder.append(", partyIdPositionAccount=").append(partyIdPositionAccount());
        builder.append(", partyIdLocationId=").append(partyIdLocationId());
        builder.append(", complianceText=").append(complianceText());
        builder.append(", partyIdTakeUpTradingFirm=").append(partyIdTakeUpTradingFirm());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
