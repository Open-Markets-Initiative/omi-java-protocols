package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application;

import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.LastCapacity;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.OnMarketCrossType;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.Side;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.TradeReportType;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Codec;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Flyweight;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Message;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.TextView;

/**
 * Represents the OrderExecutionAuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * An Order Execution is sent for each fill on an order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutionAuEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execution Au Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 104;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #tradingParticipantId()} starts, from the message's start.
     */
    public static final int TRADING_PARTICIPANT_ID_OFFSET = 8;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 30;

    /**
     * Where {@link #lastCapacity()} starts, from the message's start.
     */
    public static final int LAST_CAPACITY_OFFSET = 38;

    /**
     * Where {@link #lastMkt()} starts, from the message's start.
     */
    public static final int LAST_MKT_OFFSET = 39;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 43;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 51;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 55;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 56;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 62;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 66;

    /**
     * Where {@link #clearingParticipantId()} starts, from the message's start.
     */
    public static final int CLEARING_PARTICIPANT_ID_OFFSET = 74;

    /**
     * Where {@link #priceImprovement()} starts, from the message's start.
     */
    public static final int PRICE_IMPROVEMENT_OFFSET = 78;

    /**
     * The decimal places of {@link #priceImprovement()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_IMPROVEMENT_DECIMALS = 4;

    /**
     * Where {@link #transactId()} starts, from the message's start.
     */
    public static final int TRANSACT_ID_OFFSET = 86;

    /**
     * Where {@link #onMarketCrossType()} starts, from the message's start.
     */
    public static final int ON_MARKET_CROSS_TYPE_OFFSET = 96;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 97;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 98;

    /**
     * Where {@link #subLiquidityIndicator()} starts, from the message's start.
     */
    public static final int SUB_LIQUIDITY_INDICATOR_OFFSET = 99;

    /**
     * Where {@link #contraParticipantId()} starts, from the message's start.
     */
    public static final int CONTRA_PARTICIPANT_ID_OFFSET = 100;

    /**
     * Where {@link #feeCode()} starts, from the message's start.
     */
    public static final int FEE_CODE_OFFSET = 102;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView lastMktView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView transactIdView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionAuEquitiesV() {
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
     * Execution Id. Unique across all matching units on a given day
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Capacity of the order
     *
     * @return the value, or null when the protocol declares none for {@link #lastCapacityRaw()}
     */
    public LastCapacity lastCapacity() {
        return LastCapacity.get(lastCapacityRaw());
    }

    /**
     * Capacity of the order
     *
     * @return the value as it was sent
     */
    public char lastCapacityRaw() {
        return (char) (buffer.getByte(offset + LAST_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Supported MIC code values
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lastMkt() {
        return lastMktView.wrap(buffer, offset + LAST_MKT_OFFSET);
    }

    /**
     * Supported MIC code values
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long lastMktRaw() {
        return (Codec.getIntBE(buffer, offset + LAST_MKT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Price of this fill
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Executed quantity
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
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
     * Quantity still open for further execution. If zero, the order is complete
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Alternative Cboe OrderId: contra side of a prevented match, or the displayed portion of an iceberg order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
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
     * Amount of price improvement against the primary best bid/offer at the time of execution
     *
     * @return the raw integer, the value times ten to the power of PRICE_IMPROVEMENT_DECIMALS
     */
    public long priceImprovement() {
        return Codec.getLongLE(buffer, offset + PRICE_IMPROVEMENT_OFFSET);
    }

    /**
     * Transaction Identifier as sent to CHESS for this order execution
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactId() {
        return transactIdView.wrap(buffer, offset + TRANSACT_ID_OFFSET);
    }

    /**
     * Type of on-market crossing
     *
     * @return the value, or null when the protocol declares none for {@link #onMarketCrossTypeRaw()}
     */
    public OnMarketCrossType onMarketCrossType() {
        return OnMarketCrossType.get(onMarketCrossTypeRaw());
    }

    /**
     * Type of on-market crossing
     *
     * @return the value as it was sent
     */
    public char onMarketCrossTypeRaw() {
        return (char) (buffer.getByte(offset + ON_MARKET_CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Booking purpose or normal trade
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTypeRaw()}
     */
    public TradeReportType tradeReportType() {
        return TradeReportType.get(tradeReportTypeRaw());
    }

    /**
     * Booking purpose or normal trade
     *
     * @return the value as it was sent
     */
    public char tradeReportTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_REPORT_TYPE_OFFSET) & 0xFF);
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
     * Trading Participant Identifier (PID) of the counter party on a trade. 0 If unattributed
     *
     * @return the value
     */
    public int contraParticipantId() {
        return Codec.getShortLE(buffer, offset + CONTRA_PARTICIPANT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates fee associated with an execution
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feeCode() {
        return feeCodeView.wrap(buffer, offset + FEE_CODE_OFFSET);
    }

    /**
     * Indicates fee associated with an execution
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long feeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + FEE_CODE_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", tradingParticipantId=").append(tradingParticipantId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        LastCapacity lastCapacity = lastCapacity();
        if (lastCapacity == null) {
            builder.append(", lastCapacity=").append(lastCapacityRaw());
        }
        else {
            builder.append(", lastCapacity=").append(lastCapacity.name());
        }
        builder.append(", lastMkt=").append(lastMkt());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastShares=").append(lastShares());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", clearingParticipantId=").append(clearingParticipantId());
        builder.append(", priceImprovement=").append(priceImprovement());
        builder.append(", transactId=").append(transactId());
        OnMarketCrossType onMarketCrossType = onMarketCrossType();
        if (onMarketCrossType == null) {
            builder.append(", onMarketCrossType=").append(onMarketCrossTypeRaw());
        }
        else {
            builder.append(", onMarketCrossType=").append(onMarketCrossType.name());
        }
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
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
        builder.append(", contraParticipantId=").append(contraParticipantId());
        builder.append(", feeCode=").append(feeCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
