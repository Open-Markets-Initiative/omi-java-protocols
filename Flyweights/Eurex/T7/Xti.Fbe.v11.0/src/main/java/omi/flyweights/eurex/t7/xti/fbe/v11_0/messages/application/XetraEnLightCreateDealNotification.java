package omi.flyweights.eurex.t7.xti.fbe.v11_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.AllocMethod;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.AutoExecType;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.MessageEventSource;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.PartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.Side;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.TradingCapacity;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.enums.TrdRptStatus;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.groups.OrderBookItemGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.groups.OrderBookItemGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.types.TextView;

/**
 * Represents the XetraEnLightCreateDealNotification message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class XetraEnLightCreateDealNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Xetra En Light Create Deal Notification";

    /**
     * The least length of the message in bytes, with no Order Book Item Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 234;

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
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 42;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 50;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 58;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 66;

    /**
     * Where {@link #partyIdClientId()} starts, from the message's start.
     */
    public static final int PARTY_ID_CLIENT_ID_OFFSET = 74;

    /**
     * Where {@link #partyIdInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 82;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 90;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 98;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 102;

    /**
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 106;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 110;

    /**
     * Where {@link #trdRptStatus()} starts, from the message's start.
     */
    public static final int TRD_RPT_STATUS_OFFSET = 111;

    /**
     * Where {@link #messageEventSource()} starts, from the message's start.
     */
    public static final int MESSAGE_EVENT_SOURCE_OFFSET = 112;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 113;

    /**
     * Where {@link #allocMethod()} starts, from the message's start.
     */
    public static final int ALLOC_METHOD_OFFSET = 114;

    /**
     * Where {@link #autoExecType()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_TYPE_OFFSET = 115;

    /**
     * Where {@link #noOrderBookItems()} starts, from the message's start.
     */
    public static final int NO_ORDER_BOOK_ITEMS_OFFSET = 116;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 117;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 118;

    /**
     * Where {@link #partyIdInvestmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 119;

    /**
     * Where {@link #rootPartyExecutingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_FIRM_OFFSET = 120;

    /**
     * Where {@link #rootPartyExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_TRADER_OFFSET = 125;

    /**
     * Where {@link #rootPartyEnteringTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ENTERING_TRADER_OFFSET = 131;

    /**
     * Where {@link #targetPartyExecutingFirm()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_EXECUTING_FIRM_OFFSET = 137;

    /**
     * Where {@link #targetPartyExecutingTrader()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_EXECUTING_TRADER_OFFSET = 142;

    /**
     * Where {@link #targetPartyEnteringTrader()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ENTERING_TRADER_OFFSET = 148;

    /**
     * Where {@link #firmTradeId()} starts, from the message's start.
     */
    public static final int FIRM_TRADE_ID_OFFSET = 154;

    /**
     * Where {@link #firmNegotiationId()} starts, from the message's start.
     */
    public static final int FIRM_NEGOTIATION_ID_OFFSET = 174;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 194;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 206;

    /**
     * Where {@link #freeText4()} starts, from the message's start.
     */
    public static final int FREE_TEXT_4_OFFSET = 218;

    /**
     * Where {@link #orderBookItemGrpComp()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ITEM_GRP_COMP_OFFSET = 234;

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

    private final TextView freeText4View = new TextView(16, (byte) ' ', false, true);

    private final OrderBookItemGrpCompList orderBookItemGrpCompList = new OrderBookItemGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public XetraEnLightCreateDealNotification() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Order Book Item Grp Comp entries as {@link #noOrderBookItems()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = ORDER_BOOK_ITEM_GRP_COMP_OFFSET + (long) noOrderBookItems() * OrderBookItemGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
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
     * Party Id Client Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyIdClientId() {
        return Codec.getLongLE(buffer, offset + PARTY_ID_CLIENT_ID_OFFSET);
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
     * Executing Trader
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executingTrader() {
        return Codec.getLongLE(buffer, offset + EXECUTING_TRADER_OFFSET);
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
     * Settl Date
     *
     * @return the value
     */
    public long settlDate() {
        return Codec.getIntLE(buffer, offset + SETTL_DATE_OFFSET) & 0xFFFFFFFFL;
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
     * Alloc Method
     *
     * @return the value, or null when the protocol declares none for {@link #allocMethodRaw()}
     */
    public AllocMethod allocMethod() {
        return AllocMethod.get(allocMethodRaw());
    }

    /**
     * Alloc Method
     *
     * @return the value as it was sent
     */
    public short allocMethodRaw() {
        return (short) (buffer.getByte(offset + ALLOC_METHOD_OFFSET) & 0xFF);
    }

    /**
     * Auto Exec Type
     *
     * @return the value, or null when the protocol declares none for {@link #autoExecTypeRaw()}
     */
    public AutoExecType autoExecType() {
        return AutoExecType.get(autoExecTypeRaw());
    }

    /**
     * Auto Exec Type
     *
     * @return the value as it was sent
     */
    public short autoExecTypeRaw() {
        return (short) (buffer.getByte(offset + AUTO_EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * No Order Book Items
     *
     * @return the value
     */
    public short noOrderBookItems() {
        return (short) (buffer.getByte(offset + NO_ORDER_BOOK_ITEMS_OFFSET) & 0xFF);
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
     * Order Book Item Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOrderBookItems()} counts
     */
    public OrderBookItemGrpCompList orderBookItemGrpComp() {
        return orderBookItemGrpCompList.wrap(buffer, offset + ORDER_BOOK_ITEM_GRP_COMP_OFFSET, (int) noOrderBookItems());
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
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", securityId=").append(securityId());
        builder.append(", partyIdClientId=").append(Long.toUnsignedString(partyIdClientId()));
        builder.append(", partyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(partyIdInvestmentDecisionMaker()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", settlDate=").append(settlDate());
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        TrdRptStatus trdRptStatus = trdRptStatus();
        if (trdRptStatus == null) {
            builder.append(", trdRptStatus=").append(trdRptStatusRaw());
        }
        else {
            builder.append(", trdRptStatus=").append(trdRptStatus.name());
        }
        MessageEventSource messageEventSource = messageEventSource();
        if (messageEventSource == null) {
            builder.append(", messageEventSource=").append(messageEventSourceRaw());
        }
        else {
            builder.append(", messageEventSource=").append(messageEventSource.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        AllocMethod allocMethod = allocMethod();
        if (allocMethod == null) {
            builder.append(", allocMethod=").append(allocMethodRaw());
        }
        else {
            builder.append(", allocMethod=").append(allocMethod.name());
        }
        AutoExecType autoExecType = autoExecType();
        if (autoExecType == null) {
            builder.append(", autoExecType=").append(autoExecTypeRaw());
        }
        else {
            builder.append(", autoExecType=").append(autoExecType.name());
        }
        builder.append(", noOrderBookItems=").append(noOrderBookItems());
        OrderAttributeLiquidityProvision orderAttributeLiquidityProvision = orderAttributeLiquidityProvision();
        if (orderAttributeLiquidityProvision == null) {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvisionRaw());
        }
        else {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvision.name());
        }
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
        builder.append(", freeText4=").append(freeText4());
        builder.append(", orderBookItemGrpComp=[");
        OrderBookItemGrpCompList entries = orderBookItemGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
