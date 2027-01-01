package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application;

import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.BrokerPreferencing;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.Capacity;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.DirectedWholesaleIndicator;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.DisplayIndicator;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.ExecInst;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.Meqse;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.NoTradeFeat;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.OrdType;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.RemoveCrossingFromClearing;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.RoutingInst;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.Side;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.TimeInForce;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.Undisclosed;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Codec;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Flyweight;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Message;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.TextView;

/**
 * Represents the OrderAcknowledgementAuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Acknowledgement messages are sent in response to a New Order message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAcknowledgementAuEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Acknowledgement Au Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 192;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 8;

    /**
     * Where {@link #tradingParticipantId()} starts, from the message's start.
     */
    public static final int TRADING_PARTICIPANT_ID_OFFSET = 18;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 40;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 41;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 49;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 53;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 62;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 63;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 64;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 70;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 71;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 75;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 79;

    /**
     * Where {@link #clearingParticipantId()} starts, from the message's start.
     */
    public static final int CLEARING_PARTICIPANT_ID_OFFSET = 87;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 91;

    /**
     * Where {@link #undisclosed()} starts, from the message's start.
     */
    public static final int UNDISCLOSED_OFFSET = 101;

    /**
     * Where {@link #clientCrossRef()} starts, from the message's start.
     */
    public static final int CLIENT_CROSS_REF_OFFSET = 102;

    /**
     * Where {@link #shortSellNakedQty()} starts, from the message's start.
     */
    public static final int SHORT_SELL_NAKED_QTY_OFFSET = 117;

    /**
     * Where {@link #shortSellCoveredQty()} starts, from the message's start.
     */
    public static final int SHORT_SELL_COVERED_QTY_OFFSET = 121;

    /**
     * Where {@link #shortSellLongQty()} starts, from the message's start.
     */
    public static final int SHORT_SELL_LONG_QTY_OFFSET = 125;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 129;

    /**
     * Where {@link #noTradeFeat()} starts, from the message's start.
     */
    public static final int NO_TRADE_FEAT_OFFSET = 131;

    /**
     * Where {@link #noTradeKey()} starts, from the message's start.
     */
    public static final int NO_TRADE_KEY_OFFSET = 132;

    /**
     * Where {@link #meqse()} starts, from the message's start.
     */
    public static final int MEQSE_OFFSET = 142;

    /**
     * Where {@link #originOfTrans()} starts, from the message's start.
     */
    public static final int ORIGIN_OF_TRANS_OFFSET = 143;

    /**
     * Where {@link #intermediaryId()} starts, from the message's start.
     */
    public static final int INTERMEDIARY_ID_OFFSET = 163;

    /**
     * Where {@link #directedWholesaleIndicator()} starts, from the message's start.
     */
    public static final int DIRECTED_WHOLESALE_INDICATOR_OFFSET = 173;

    /**
     * Where {@link #removeCrossingFromClearing()} starts, from the message's start.
     */
    public static final int REMOVE_CROSSING_FROM_CLEARING_OFFSET = 174;

    /**
     * Where {@link #brokerPreferencing()} starts, from the message's start.
     */
    public static final int BROKER_PREFERENCING_OFFSET = 175;

    /**
     * Where {@link #workingPrice()} starts, from the message's start.
     */
    public static final int WORKING_PRICE_OFFSET = 176;

    /**
     * The decimal places of {@link #workingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int WORKING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 184;

    /**
     * Where {@link #subLiquidityIndicator()} starts, from the message's start.
     */
    public static final int SUB_LIQUIDITY_INDICATOR_OFFSET = 185;

    /**
     * Where {@link #routingInst()} starts, from the message's start.
     */
    public static final int ROUTING_INST_OFFSET = 186;

    /**
     * Where {@link #displayIndicator()} starts, from the message's start.
     */
    public static final int DISPLAY_INDICATOR_OFFSET = 187;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 188;

    private final TextView accountView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView clientCrossRefView = new TextView(15, (byte) '\u0000', false, true);

    private final TextView noTradeKeyView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView originOfTransView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView intermediaryIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAcknowledgementAuEquitiesV() {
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
     * The time the event occurred in the Matching Engine (not the time the message was sent)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Used by a trading participant to provide a broker cross reference
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * The (4 digit) trading participant identifier
     *
     * @return the value
     */
    public int tradingParticipantId() {
        return Codec.getShortLE(buffer, offset + TRADING_PARTICIPANT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Unique Id chosen by the participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * All values not defined below are rejected. Ignored if blank (0x00)
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * All values not defined below are rejected. Ignored if blank (0x00)
     *
     * @return the value as it was sent
     */
    public char execInstRaw() {
        return (char) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Order identifier supplied by Cboe Australia
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Order quantity. System limit is 999,999,999
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Order type
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The capacity for the order. Required on all orders
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * The capacity for the order. Required on all orders
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Instrument symbol (upper case alphanumeric)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Instrument symbol (upper case alphanumeric)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Time in force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in force
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Minimum fill quantity for orders
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Portion of OrderQty to display. Used for iceberg orders and hidden orders
     *
     * @return the value
     */
    public long maxFloor() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Required for GTD order (TimeInForce = 6), ExpireTime specifies the date-time (in UTC) when the order expires
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * The CHESS clearing participant identifier. Must be a valid 5-digit CHESS PID
     *
     * @return the value
     */
    public long clearingParticipantId() {
        return Codec.getIntLE(buffer, offset + CLEARING_PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Supplemental identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * If true, indicates an undisclosed order
     *
     * @return the value, or null when the protocol declares none for {@link #undisclosedRaw()}
     */
    public Undisclosed undisclosed() {
        return Undisclosed.get(undisclosedRaw());
    }

    /**
     * If true, indicates an undisclosed order
     *
     * @return the value as it was sent
     */
    public char undisclosedRaw() {
        return (char) (buffer.getByte(offset + UNDISCLOSED_OFFSET) & 0xFF);
    }

    /**
     * Can be used to provide additional participant-side cross reference information
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientCrossRef() {
        return clientCrossRefView.wrap(buffer, offset + CLIENT_CROSS_REF_OFFSET);
    }

    /**
     * Defines the portion of OrderQty (38) that is naked
     *
     * @return the value
     */
    public long shortSellNakedQty() {
        return Codec.getIntLE(buffer, offset + SHORT_SELL_NAKED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defines the portion of OrderQty (38) that is covered
     *
     * @return the value
     */
    public long shortSellCoveredQty() {
        return Codec.getIntLE(buffer, offset + SHORT_SELL_COVERED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defines the portion of OrderQty (38) that is owned by the participant who placed the order
     *
     * @return the value
     */
    public long shortSellLongQty() {
        return Codec.getIntLE(buffer, offset + SHORT_SELL_LONG_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used to group orders for use in order purges where multiple orders can be cancelled by specifying a list of RiskGroupIDs
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortLE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Ignored if NoTradeKey is not set. Declares the handling of self-trading
     *
     * @return the value, or null when the protocol declares none for {@link #noTradeFeatRaw()}
     */
    public NoTradeFeat noTradeFeat() {
        return NoTradeFeat.get(noTradeFeatRaw());
    }

    /**
     * Ignored if NoTradeKey is not set. Declares the handling of self-trading
     *
     * @return the value as it was sent
     */
    public char noTradeFeatRaw() {
        return (char) (buffer.getByte(offset + NO_TRADE_FEAT_OFFSET) & 0xFF);
    }

    /**
     * Interactions of orders from the same participant with the same NoTradeKey value will be managed by the newer order's NoTradeFeat instruction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView noTradeKey() {
        return noTradeKeyView.wrap(buffer, offset + NO_TRADE_KEY_OFFSET);
    }

    /**
     * If true, then any single fill will be for at least MinQty shares
     *
     * @return the value, or null when the protocol declares none for {@link #meqseRaw()}
     */
    public Meqse meqse() {
        return Meqse.get(meqseRaw());
    }

    /**
     * If true, then any single fill will be for at least MinQty shares
     *
     * @return the value as it was sent
     */
    public char meqseRaw() {
        return (char) (buffer.getByte(offset + MEQSE_OFFSET) & 0xFF);
    }

    /**
     * Market Integrity Rule defined field for Origin of Order (ex. ACN, ABN, CHESS HIN)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originOfTrans() {
        return originOfTransView.wrap(buffer, offset + ORIGIN_OF_TRANS_OFFSET);
    }

    /**
     * Market Integrity Rule defined field for Intermediary Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView intermediaryId() {
        return intermediaryIdView.wrap(buffer, offset + INTERMEDIARY_ID_OFFSET);
    }

    /**
     * Market Integrity Rule defined field to identify wholesale participant
     *
     * @return the value, or null when the protocol declares none for {@link #directedWholesaleIndicatorRaw()}
     */
    public DirectedWholesaleIndicator directedWholesaleIndicator() {
        return DirectedWholesaleIndicator.get(directedWholesaleIndicatorRaw());
    }

    /**
     * Market Integrity Rule defined field to identify wholesale participant
     *
     * @return the value as it was sent
     */
    public char directedWholesaleIndicatorRaw() {
        return (char) (buffer.getByte(offset + DIRECTED_WHOLESALE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * If Y, instructs Cboe Australia on how to process crossed trades with CHESS
     *
     * @return the value, or null when the protocol declares none for {@link #removeCrossingFromClearingRaw()}
     */
    public RemoveCrossingFromClearing removeCrossingFromClearing() {
        return RemoveCrossingFromClearing.get(removeCrossingFromClearingRaw());
    }

    /**
     * If Y, instructs Cboe Australia on how to process crossed trades with CHESS
     *
     * @return the value as it was sent
     */
    public char removeCrossingFromClearingRaw() {
        return (char) (buffer.getByte(offset + REMOVE_CROSSING_FROM_CLEARING_OFFSET) & 0xFF);
    }

    /**
     * Broker preferencing instruction
     *
     * @return the value, or null when the protocol declares none for {@link #brokerPreferencingRaw()}
     */
    public BrokerPreferencing brokerPreferencing() {
        return BrokerPreferencing.get(brokerPreferencingRaw());
    }

    /**
     * Broker preferencing instruction
     *
     * @return the value as it was sent
     */
    public char brokerPreferencingRaw() {
        return (char) (buffer.getByte(offset + BROKER_PREFERENCING_OFFSET) & 0xFF);
    }

    /**
     * The Price at which an order is effectively working in the book
     *
     * @return the raw integer, the value times ten to the power of WORKING_PRICE_DECIMALS
     */
    public long workingPrice() {
        return Codec.getLongLE(buffer, offset + WORKING_PRICE_OFFSET);
    }

    /**
     * Indicates whether the trade added or removed liquidity
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Indicates whether the trade added or removed liquidity
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Additional information about the liquidity of an order
     *
     * @return the value, or null when the protocol declares none for {@link #subLiquidityIndicatorRaw()}
     */
    public SubLiquidityIndicator subLiquidityIndicator() {
        return SubLiquidityIndicator.get(subLiquidityIndicatorRaw());
    }

    /**
     * Additional information about the liquidity of an order
     *
     * @return the value as it was sent
     */
    public char subLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + SUB_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates the order is a Post Only order
     *
     * @return the value, or null when the protocol declares none for {@link #routingInstRaw()}
     */
    public RoutingInst routingInst() {
        return RoutingInst.get(routingInstRaw());
    }

    /**
     * Indicates the order is a Post Only order
     *
     * @return the value as it was sent
     */
    public char routingInstRaw() {
        return (char) (buffer.getByte(offset + ROUTING_INST_OFFSET) & 0xFF);
    }

    /**
     * Treatment of Post Only orders on entry if creating a locked NBBO
     *
     * @return the value, or null when the protocol declares none for {@link #displayIndicatorRaw()}
     */
    public DisplayIndicator displayIndicator() {
        return DisplayIndicator.get(displayIndicatorRaw());
    }

    /**
     * Treatment of Post Only orders on entry if creating a locked NBBO
     *
     * @return the value as it was sent
     */
    public char displayIndicatorRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Only applicable for TimeInForce (59) = 6 (GTD) orders. Specifies the date on which a GTD order will expire
     *
     * @return the value
     */
    public long expireDate() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", account=").append(account());
        builder.append(", tradingParticipantId=").append(tradingParticipantId());
        builder.append(", clOrdId=").append(clOrdId());
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderQty=").append(orderQty());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        builder.append(", price=").append(price());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", symbol=").append(symbol());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", minQty=").append(minQty());
        builder.append(", maxFloor=").append(maxFloor());
        builder.append(", expireTime=").append(expireTime());
        builder.append(", clearingParticipantId=").append(clearingParticipantId());
        builder.append(", clearingAccount=").append(clearingAccount());
        Undisclosed undisclosed = undisclosed();
        if (undisclosed == null) {
            builder.append(", undisclosed=").append(undisclosedRaw());
        }
        else {
            builder.append(", undisclosed=").append(undisclosed.name());
        }
        builder.append(", clientCrossRef=").append(clientCrossRef());
        builder.append(", shortSellNakedQty=").append(shortSellNakedQty());
        builder.append(", shortSellCoveredQty=").append(shortSellCoveredQty());
        builder.append(", shortSellLongQty=").append(shortSellLongQty());
        builder.append(", riskGroupId=").append(riskGroupId());
        NoTradeFeat noTradeFeat = noTradeFeat();
        if (noTradeFeat == null) {
            builder.append(", noTradeFeat=").append(noTradeFeatRaw());
        }
        else {
            builder.append(", noTradeFeat=").append(noTradeFeat.name());
        }
        builder.append(", noTradeKey=").append(noTradeKey());
        Meqse meqse = meqse();
        if (meqse == null) {
            builder.append(", meqse=").append(meqseRaw());
        }
        else {
            builder.append(", meqse=").append(meqse.name());
        }
        builder.append(", originOfTrans=").append(originOfTrans());
        builder.append(", intermediaryId=").append(intermediaryId());
        DirectedWholesaleIndicator directedWholesaleIndicator = directedWholesaleIndicator();
        if (directedWholesaleIndicator == null) {
            builder.append(", directedWholesaleIndicator=").append(directedWholesaleIndicatorRaw());
        }
        else {
            builder.append(", directedWholesaleIndicator=").append(directedWholesaleIndicator.name());
        }
        RemoveCrossingFromClearing removeCrossingFromClearing = removeCrossingFromClearing();
        if (removeCrossingFromClearing == null) {
            builder.append(", removeCrossingFromClearing=").append(removeCrossingFromClearingRaw());
        }
        else {
            builder.append(", removeCrossingFromClearing=").append(removeCrossingFromClearing.name());
        }
        BrokerPreferencing brokerPreferencing = brokerPreferencing();
        if (brokerPreferencing == null) {
            builder.append(", brokerPreferencing=").append(brokerPreferencingRaw());
        }
        else {
            builder.append(", brokerPreferencing=").append(brokerPreferencing.name());
        }
        builder.append(", workingPrice=").append(workingPrice());
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        SubLiquidityIndicator subLiquidityIndicator = subLiquidityIndicator();
        if (subLiquidityIndicator == null) {
            builder.append(", subLiquidityIndicator=").append(subLiquidityIndicatorRaw());
        }
        else {
            builder.append(", subLiquidityIndicator=").append(subLiquidityIndicator.name());
        }
        RoutingInst routingInst = routingInst();
        if (routingInst == null) {
            builder.append(", routingInst=").append(routingInstRaw());
        }
        else {
            builder.append(", routingInst=").append(routingInst.name());
        }
        DisplayIndicator displayIndicator = displayIndicator();
        if (displayIndicator == null) {
            builder.append(", displayIndicator=").append(displayIndicatorRaw());
        }
        else {
            builder.append(", displayIndicator=").append(displayIndicator.name());
        }
        builder.append(", expireDate=").append(expireDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
