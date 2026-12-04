package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.AppId;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.Capacity;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.ExecType;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.ExecutionReportOrderStatus;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.ExecutionReportPeggedExecInst;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.LastMarket;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.OwnerType;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.Side;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.TradeLiquidityIndicator;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.TypeOfTrade;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.TextView;

/**
 * Represents the ExecutionReportMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Indicates order accepted, rejected, executed, expired, cancelled, cancel/replaced, restated or suspended, or a trade cancel.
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
    public static final int BYTE_LENGTH = 151;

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
     * Where {@link #executionReportOrderStatus()} starts, from the message's start.
     */
    public static final int EXECUTION_REPORT_ORDER_STATUS_OFFSET = 62;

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
     * Where {@link #waiverFlagsPostTradeFlags()} starts, from the message's start.
     */
    public static final int WAIVER_FLAGS_POST_TRADE_FLAGS_OFFSET = 83;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 84;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 88;

    /**
     * Where {@link #restatementReason()} starts, from the message's start.
     */
    public static final int RESTATEMENT_REASON_OFFSET = 92;

    /**
     * Where {@link #executionReportPeggedExecInst()} starts, from the message's start.
     */
    public static final int EXECUTION_REPORT_PEGGED_EXEC_INST_OFFSET = 93;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 94;

    /**
     * Where {@link #ownerType()} starts, from the message's start.
     */
    public static final int OWNER_TYPE_OFFSET = 95;

    /**
     * Where {@link #counterparty()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_OFFSET = 103;

    /**
     * Where {@link #tradeLiquidityIndicator()} starts, from the message's start.
     */
    public static final int TRADE_LIQUIDITY_INDICATOR_OFFSET = 114;

    /**
     * Where {@link #tradeMatchId()} starts, from the message's start.
     */
    public static final int TRADE_MATCH_ID_OFFSET = 115;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 123;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 127;

    /**
     * Where {@link #lastMarket()} starts, from the message's start.
     */
    public static final int LAST_MARKET_OFFSET = 131;

    /**
     * Where {@link #typeOfTrade()} starts, from the message's start.
     */
    public static final int TYPE_OF_TRADE_OFFSET = 132;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 133;

    /**
     * Where {@link #publicOrderId()} starts, from the message's start.
     */
    public static final int PUBLIC_ORDER_ID_OFFSET = 135;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 147;

    private final TextView executionIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView orderIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView executionReportRefIdView = new TextView(12, (byte) '\u0000', false, true);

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
     * App ID this message relates to.
     *
     * @return the value, or null when the protocol declares none for {@link #appIdRaw()}
     */
    public AppId appId() {
        return AppId.get(appIdRaw());
    }

    /**
     * App ID this message relates to.
     *
     * @return the value as it was sent
     */
    public short appIdRaw() {
        return (short) (buffer.getByte(offset + APP_ID_OFFSET) & 0xFF);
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
     * Unique ID of the Execution Report.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionId() {
        return executionIdView.wrap(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Client specified identifier of the rejected message if it is available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order assigned by the matching system.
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
     * Reference to the trade being cancelled or corrected.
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
     * @return the value, or null when the protocol declares none for {@link #executionReportOrderStatusRaw()}
     */
    public ExecutionReportOrderStatus executionReportOrderStatus() {
        return ExecutionReportOrderStatus.get(executionReportOrderStatusRaw());
    }

    /**
     * The status of the order.
     *
     * @return the value as it was sent
     */
    public short executionReportOrderStatusRaw() {
        return (short) (buffer.getByte(offset + EXECUTION_REPORT_ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Code specifying the reason for the reject or the expiry.
     *
     * @return the value
     */
    public int orderRejectCode() {
        return Codec.getIntLE(buffer, offset + ORDER_REJECT_CODE_OFFSET);
    }

    /**
     * Value of this fill.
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
     * Pre-trade waiver and post trade flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte waiverFlagsPostTradeFlags() {
        return buffer.getByte(offset + WAIVER_FLAGS_POST_TRADE_FLAGS_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return bit 0 of {@link #waiverFlagsPostTradeFlags()}
     */
    public boolean waiverFlagsPostTradeFlagsReservedBit0() {
        return (waiverFlagsPostTradeFlags() & 1L) != 0L;
    }

    /**
     * Post trade flag: trade executed during the CPX session at closing price
     *
     * @return bit 1 of {@link #waiverFlagsPostTradeFlags()}
     */
    public boolean waiverFlagsPostTradeFlagsClse() {
        return ((waiverFlagsPostTradeFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bit 2 of {@link #waiverFlagsPostTradeFlags()}
     */
    public boolean waiverFlagsPostTradeFlagsReservedBit2() {
        return ((waiverFlagsPostTradeFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Waiver flag: illiquid instrument
     *
     * @return bit 3 of {@link #waiverFlagsPostTradeFlags()}
     */
    public boolean waiverFlagsPostTradeFlagsIlqd() {
        return ((waiverFlagsPostTradeFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bit 4 of {@link #waiverFlagsPostTradeFlags()}
     */
    public boolean waiverFlagsPostTradeFlagsReservedBit4() {
        return ((waiverFlagsPostTradeFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Waiver flag: reference price
     *
     * @return bit 5 of {@link #waiverFlagsPostTradeFlags()}
     */
    public boolean waiverFlagsPostTradeFlagsRfpt() {
        return ((waiverFlagsPostTradeFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 6 through 7 of {@link #waiverFlagsPostTradeFlags()}
     */
    public int waiverFlagsPostTradeFlagsReserved() {
        return (int) ((waiverFlagsPostTradeFlags() >>> 6) & 0x3L);
    }

    /**
     * Current visible quantity.
     *
     * @return the value
     */
    public int displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * Identifier of the instrument the Execution Report is sent for.
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Reason order was restated or cancelled.
     *
     * @return the value
     */
    public short restatementReason() {
        return (short) (buffer.getByte(offset + RESTATEMENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * The instruction for permissioning to trade against mid-priced pegged orders.
     *
     * @return the value, or null when the protocol declares none for {@link #executionReportPeggedExecInstRaw()}
     */
    public ExecutionReportPeggedExecInst executionReportPeggedExecInst() {
        return ExecutionReportPeggedExecInst.get(executionReportPeggedExecInstRaw());
    }

    /**
     * The instruction for permissioning to trade against mid-priced pegged orders.
     *
     * @return the value as it was sent
     */
    public short executionReportPeggedExecInstRaw() {
        return (short) (buffer.getByte(offset + EXECUTION_REPORT_PEGGED_EXEC_INST_OFFSET) & 0xFF);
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
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Not applicable for Quotes.
     *
     * @return the value, or null when the protocol declares none for {@link #ownerTypeRaw()}
     */
    public OwnerType ownerType() {
        return OwnerType.get(ownerTypeRaw());
    }

    /**
     * Not applicable for Quotes.
     *
     * @return the value as it was sent
     */
    public short ownerTypeRaw() {
        return (short) (buffer.getByte(offset + OWNER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Counterparty Firm.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterparty() {
        return counterpartyView.wrap(buffer, offset + COUNTERPARTY_OFFSET);
    }

    /**
     * Whether the order added or removed liquidity.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeLiquidityIndicatorRaw()}
     */
    public TradeLiquidityIndicator tradeLiquidityIndicator() {
        return TradeLiquidityIndicator.get(tradeLiquidityIndicatorRaw());
    }

    /**
     * Whether the order added or removed liquidity.
     *
     * @return the value as it was sent
     */
    public char tradeLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the trade.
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
     * Indicates whether the executed portion of a passive order during continuous trading session is visible or hidden.
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfTradeRaw()}
     */
    public TypeOfTrade typeOfTrade() {
        return TypeOfTrade.get(typeOfTradeRaw());
    }

    /**
     * Indicates whether the executed portion of a passive order during continuous trading session is visible or hidden.
     *
     * @return the value as it was sent
     */
    public short typeOfTradeRaw() {
        return (short) (buffer.getByte(offset + TYPE_OF_TRADE_OFFSET) & 0xFF);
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
    public short capacityRaw() {
        return (short) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Maintained by matching engine, will be unique for each replenishment of a particular iceberg order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView publicOrderId() {
        return publicOrderIdView.wrap(buffer, offset + PUBLIC_ORDER_ID_OFFSET);
    }

    /**
     * Minimum Execution Size (MES) specified on a pegged order.
     *
     * @return the value
     */
    public int minimumQuantity() {
        return Codec.getIntLE(buffer, offset + MINIMUM_QUANTITY_OFFSET);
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
        ExecutionReportOrderStatus executionReportOrderStatus = executionReportOrderStatus();
        if (executionReportOrderStatus == null) {
            builder.append(", executionReportOrderStatus=").append(executionReportOrderStatusRaw());
        }
        else {
            builder.append(", executionReportOrderStatus=").append(executionReportOrderStatus.name());
        }
        builder.append(", orderRejectCode=").append(orderRejectCode());
        builder.append(", executedPrice=").append(executedPrice());
        builder.append(", executedQty=").append(executedQty());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", waiverFlagsPostTradeFlags=").append(waiverFlagsPostTradeFlags());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", restatementReason=").append(restatementReason());
        ExecutionReportPeggedExecInst executionReportPeggedExecInst = executionReportPeggedExecInst();
        if (executionReportPeggedExecInst == null) {
            builder.append(", executionReportPeggedExecInst=").append(executionReportPeggedExecInstRaw());
        }
        else {
            builder.append(", executionReportPeggedExecInst=").append(executionReportPeggedExecInst.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OwnerType ownerType = ownerType();
        if (ownerType == null) {
            builder.append(", ownerType=").append(ownerTypeRaw());
        }
        else {
            builder.append(", ownerType=").append(ownerType.name());
        }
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
        LastMarket lastMarket = lastMarket();
        if (lastMarket == null) {
            builder.append(", lastMarket=").append(lastMarketRaw());
        }
        else {
            builder.append(", lastMarket=").append(lastMarket.name());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
