package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.AppId;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.Capacity;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.ExecType;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.LastMarket;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.OrderStatus;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.OwnerType;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.PegPriceType;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.Side;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.TargetBook;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.TradeLiquidityIndicator;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.TypeOfTrade;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Codec;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Message;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.TextView;

/**
 * Represents the ExecutionReportMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Indicates order accepted, rejected, executed, expired, cancelled, cancel/replaced, trade cancel, BI triggered or pending cancel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 179;

    /**
     * Where {@link #appId()} starts, from the message's start.
     */
    public static final int APP_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNo()} starts, from the message's start.
     */
    public static final int SEQUENCE_NO_OFFSET = 1;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 5;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 17;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 37;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 49;

    /**
     * Where {@link #executionReportRefId()} starts, from the message's start.
     */
    public static final int EXECUTION_REPORT_REF_ID_OFFSET = 50;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 62;

    /**
     * Where {@link #orderRejectCode()} starts, from the message's start.
     */
    public static final int ORDER_REJECT_CODE_OFFSET = 63;

    /**
     * Where {@link #executedPrice()} starts, from the message's start.
     */
    public static final int EXECUTED_PRICE_OFFSET = 67;

    /**
     * The decimal places of {@link #executedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTED_PRICE_DECIMALS = 8;

    /**
     * Where {@link #executedQty()} starts, from the message's start.
     */
    public static final int EXECUTED_QTY_OFFSET = 75;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 79;

    /**
     * Where {@link #waiverFlags()} starts, from the message's start.
     */
    public static final int WAIVER_FLAGS_OFFSET = 83;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 84;

    /**
     * Where {@link #commonSymbol()} starts, from the message's start.
     */
    public static final int COMMON_SYMBOL_OFFSET = 88;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 96;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 97;

    /**
     * Where {@link #counterparty()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_OFFSET = 105;

    /**
     * Where {@link #tradeLiquidityIndicator()} starts, from the message's start.
     */
    public static final int TRADE_LIQUIDITY_INDICATOR_OFFSET = 116;

    /**
     * Where {@link #tradeMatchId()} starts, from the message's start.
     */
    public static final int TRADE_MATCH_ID_OFFSET = 117;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 125;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 129;

    /**
     * Where {@link #targetBook()} starts, from the message's start.
     */
    public static final int TARGET_BOOK_OFFSET = 133;

    /**
     * Where {@link #typeOfTrade()} starts, from the message's start.
     */
    public static final int TYPE_OF_TRADE_OFFSET = 134;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 135;

    /**
     * Where {@link #publicOrderId()} starts, from the message's start.
     */
    public static final int PUBLIC_ORDER_ID_OFFSET = 137;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 149;

    /**
     * Where {@link #reputationalScore()} starts, from the message's start.
     */
    public static final int REPUTATIONAL_SCORE_OFFSET = 153;

    /**
     * Where {@link #lastMarket()} starts, from the message's start.
     */
    public static final int LAST_MARKET_OFFSET = 154;

    /**
     * Where {@link #pegPriceType()} starts, from the message's start.
     */
    public static final int PEG_PRICE_TYPE_OFFSET = 155;

    /**
     * Where {@link #ownerType()} starts, from the message's start.
     */
    public static final int OWNER_TYPE_OFFSET = 156;

    /**
     * Where {@link #waiverFlags2()} starts, from the message's start.
     */
    public static final int WAIVER_FLAGS_2_OFFSET = 157;

    private final TextView executionIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView orderIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView executionReportRefIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView commonSymbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView counterpartyView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView publicOrderIdView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportMessage() {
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
     * Partition ID.
     *
     * @return the value, or null when the protocol declares none for {@link #appIdRaw()}
     */
    public AppId appId() {
        return AppId.get(appIdRaw());
    }

    /**
     * Partition ID.
     *
     * @return the value as it was sent
     */
    public byte appIdRaw() {
        return buffer.getByte(offset + APP_ID_OFFSET);
    }

    /**
     * Sequence number of the message.
     *
     * @return the value
     */
    public int sequenceNo() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NO_OFFSET);
    }

    /**
     * Unique ID of the Execution Report. Unique across all partitions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionId() {
        return executionIdView.wrap(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Participant specified identifier of the rejected message if it is available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order assigned by the matching system: 11 character base 62 with an O prefix.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * The reason the Execution Report is being sent.
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * The reason the Execution Report is being sent.
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Execution ID of the trade being cancelled or corrected. Populated if ExecType is Trade Cancel.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionReportRefId() {
        return executionReportRefIdView.wrap(buffer, offset + EXECUTION_REPORT_REF_ID_OFFSET);
    }

    /**
     * The status of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #orderStatusRaw()}
     */
    public OrderStatus orderStatus() {
        return OrderStatus.get(orderStatusRaw());
    }

    /**
     * The status of the order.
     *
     * @return the value as it was sent
     */
    public byte orderStatusRaw() {
        return buffer.getByte(offset + ORDER_STATUS_OFFSET);
    }

    /**
     * Code specifying the reason for the reject. See TQ801.
     *
     * @return the value
     */
    public int orderRejectCode() {
        return Codec.getIntLE(buffer, offset + ORDER_REJECT_CODE_OFFSET);
    }

    /**
     * Value of this fill. Required if ExecType is Trade.
     *
     * @return the raw integer, the value times ten to the power of EXECUTED_PRICE_DECIMALS
     */
    public long executedPrice() {
        return Codec.getLongLE(buffer, offset + EXECUTED_PRICE_OFFSET);
    }

    /**
     * Quantity that was executed in this fill.
     *
     * @return the value
     */
    public int executedQty() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QTY_OFFSET);
    }

    /**
     * Quantity available for further execution.
     *
     * @return the value
     */
    public int leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * Pre-trade waiver flag. Populated when Execution Type is F or H.
     *
     * @return the value
     */
    public short waiverFlags() {
        return (short) (buffer.getByte(offset + WAIVER_FLAGS_OFFSET) & 0xFF);
    }

    /**
     * Maximum quantity that may be displayed.
     *
     * @return the value
     */
    public int displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView commonSymbol() {
        return commonSymbolView.wrap(buffer, offset + COMMON_SYMBOL_OFFSET);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long commonSymbolRaw() {
        return Codec.getLongBE(buffer, offset + COMMON_SYMBOL_OFFSET);
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * GTP Order ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
    }

    /**
     * Own Firm ID if internalised, Contra Party Firm ID if not cleared, else the CCP (ECCP, LCH, X-Clear).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterparty() {
        return counterpartyView.wrap(buffer, offset + COUNTERPARTY_OFFSET);
    }

    /**
     * Whether the order added or removed liquidity. Only considered if Exec Type is Trade (F) or Trade Cancel (H).
     *
     * @return the value, or null when the protocol declares none for {@link #tradeLiquidityIndicatorRaw()}
     */
    public TradeLiquidityIndicator tradeLiquidityIndicator() {
        return TradeLiquidityIndicator.get(tradeLiquidityIndicatorRaw());
    }

    /**
     * Whether the order added or removed liquidity. Only considered if Exec Type is Trade (F) or Trade Cancel (H).
     *
     * @return the value as it was sent
     */
    public char tradeLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Contains the trade identifier sent on the GTP market data feed.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeMatchId() {
        return Codec.getLongLE(buffer, offset + TRADE_MATCH_ID_OFFSET);
    }

    /**
     * Seconds elapsed since midnight 1 January 1970 UTC, not counting leap seconds
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntLE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the Transact Time
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the order book that generated the execution report.
     *
     * @return the value, or null when the protocol declares none for {@link #targetBookRaw()}
     */
    public TargetBook targetBook() {
        return TargetBook.get(targetBookRaw());
    }

    /**
     * Indicates the order book that generated the execution report.
     *
     * @return the value as it was sent
     */
    public short targetBookRaw() {
        return (short) (buffer.getByte(offset + TARGET_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the executed portion of a passive order is visible or hidden.
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfTradeRaw()}
     */
    public TypeOfTrade typeOfTrade() {
        return TypeOfTrade.get(typeOfTradeRaw());
    }

    /**
     * Indicates whether the executed portion of a passive order is visible or hidden.
     *
     * @return the value as it was sent
     */
    public byte typeOfTradeRaw() {
        return buffer.getByte(offset + TYPE_OF_TRADE_OFFSET);
    }

    /**
     * Capacity of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity of the order.
     *
     * @return the value as it was sent
     */
    public byte capacityRaw() {
        return buffer.getByte(offset + CAPACITY_OFFSET);
    }

    /**
     * Unique for each replenishment of a particular iceberg order. Base 62 in ASCII.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView publicOrderId() {
        return publicOrderIdView.wrap(buffer, offset + PUBLIC_ORDER_ID_OFFSET);
    }

    /**
     * Minimum Fill size. Set to zero if there is no minimum fill size.
     *
     * @return the value
     */
    public int minimumQuantity() {
        return Codec.getIntLE(buffer, offset + MINIMUM_QUANTITY_OFFSET);
    }

    /**
     * Reputational Score for a BI Participant at the time of the Turquoise Block Discovery match.
     *
     * @return the value
     */
    public byte reputationalScore() {
        return buffer.getByte(offset + REPUTATIONAL_SCORE_OFFSET);
    }

    /**
     * Market (Segment MIC) where execution took place.
     *
     * @return the value, or null when the protocol declares none for {@link #lastMarketRaw()}
     */
    public LastMarket lastMarket() {
        return LastMarket.get(lastMarketRaw());
    }

    /**
     * Market (Segment MIC) where execution took place.
     *
     * @return the value as it was sent
     */
    public short lastMarketRaw() {
        return (short) (buffer.getByte(offset + LAST_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Pegged Price Type of the order or trade.
     *
     * @return the value, or null when the protocol declares none for {@link #pegPriceTypeRaw()}
     */
    public PegPriceType pegPriceType() {
        return PegPriceType.get(pegPriceTypeRaw());
    }

    /**
     * Pegged Price Type of the order or trade.
     *
     * @return the value as it was sent
     */
    public short pegPriceTypeRaw() {
        return (short) (buffer.getByte(offset + PEG_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes whether the order is originated from a retail investor, retail liquidity provider or not.
     *
     * @return the value, or null when the protocol declares none for {@link #ownerTypeRaw()}
     */
    public OwnerType ownerType() {
        return OwnerType.get(ownerTypeRaw());
    }

    /**
     * Denotes whether the order is originated from a retail investor, retail liquidity provider or not.
     *
     * @return the value as it was sent
     */
    public short ownerTypeRaw() {
        return (short) (buffer.getByte(offset + OWNER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The pre-trade waiver flag introduced in MiFID II. Populated when ExecType is F and H.
     *
     * @return the value
     */
    public short waiverFlags2() {
        return (short) (buffer.getByte(offset + WAIVER_FLAGS_2_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        AppId appId = appId();
        if (appId == null) {
            builder.append("appId=").append(appIdRaw());
        }
        else {
            builder.append("appId=").append(appId.name());
        }
        builder.append(", sequenceNo=").append(sequenceNo());
        builder.append(", executionId=").append(executionId());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", orderId=").append(orderId());
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        builder.append(", executionReportRefId=").append(executionReportRefId());
        OrderStatus orderStatus = orderStatus();
        if (orderStatus == null) {
            builder.append(", orderStatus=").append(orderStatusRaw());
        }
        else {
            builder.append(", orderStatus=").append(orderStatus.name());
        }
        builder.append(", orderRejectCode=").append(orderRejectCode());
        builder.append(", executedPrice=").append(executedPrice());
        builder.append(", executedQty=").append(executedQty());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", waiverFlags=").append(waiverFlags());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", commonSymbol=").append(commonSymbol());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", counterparty=").append(counterparty());
        TradeLiquidityIndicator tradeLiquidityIndicator = tradeLiquidityIndicator();
        if (tradeLiquidityIndicator == null) {
            builder.append(", tradeLiquidityIndicator=").append(tradeLiquidityIndicatorRaw());
        }
        else {
            builder.append(", tradeLiquidityIndicator=").append(tradeLiquidityIndicator.name());
        }
        builder.append(", tradeMatchId=").append(Long.toUnsignedString(tradeMatchId()));
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        TargetBook targetBook = targetBook();
        if (targetBook == null) {
            builder.append(", targetBook=").append(targetBookRaw());
        }
        else {
            builder.append(", targetBook=").append(targetBook.name());
        }
        TypeOfTrade typeOfTrade = typeOfTrade();
        if (typeOfTrade == null) {
            builder.append(", typeOfTrade=").append(typeOfTradeRaw());
        }
        else {
            builder.append(", typeOfTrade=").append(typeOfTrade.name());
        }
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        builder.append(", publicOrderId=").append(publicOrderId());
        builder.append(", minimumQuantity=").append(minimumQuantity());
        builder.append(", reputationalScore=").append(reputationalScore());
        LastMarket lastMarket = lastMarket();
        if (lastMarket == null) {
            builder.append(", lastMarket=").append(lastMarketRaw());
        }
        else {
            builder.append(", lastMarket=").append(lastMarket.name());
        }
        PegPriceType pegPriceType = pegPriceType();
        if (pegPriceType == null) {
            builder.append(", pegPriceType=").append(pegPriceTypeRaw());
        }
        else {
            builder.append(", pegPriceType=").append(pegPriceType.name());
        }
        OwnerType ownerType = ownerType();
        if (ownerType == null) {
            builder.append(", ownerType=").append(ownerTypeRaw());
        }
        else {
            builder.append(", ownerType=").append(ownerType.name());
        }
        builder.append(", waiverFlags2=").append(waiverFlags2());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
