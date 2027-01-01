package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application;

import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.ExDestination;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.IsSelfTrade;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.MatchingPriority;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.NoTradeFeat;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.PrincipalTrade;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.ShortMarkingExempt;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.Side;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.WashTrade;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Codec;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Flyweight;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Message;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.TextView;

/**
 * Represents the OrderExecutionCaEquitiesV message from the OrderEntry protocol.
 *
 * <p>
 * Order Execution message sent for each fill on an order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutionCaEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execution Ca Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 99;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 28;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 36;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 44;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 48;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 56;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 57;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 71;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 75;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 79;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 81;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 82;

    /**
     * Where {@link #principalTrade()} starts, from the message's start.
     */
    public static final int PRINCIPAL_TRADE_OFFSET = 84;

    /**
     * Where {@link #washTrade()} starts, from the message's start.
     */
    public static final int WASH_TRADE_OFFSET = 85;

    /**
     * Where {@link #noTradeFeat()} starts, from the message's start.
     */
    public static final int NO_TRADE_FEAT_OFFSET = 86;

    /**
     * Where {@link #noTradeKey()} starts, from the message's start.
     */
    public static final int NO_TRADE_KEY_OFFSET = 87;

    /**
     * Where {@link #shortMarkingExempt()} starts, from the message's start.
     */
    public static final int SHORT_MARKING_EXEMPT_OFFSET = 93;

    /**
     * Where {@link #matchingPriority()} starts, from the message's start.
     */
    public static final int MATCHING_PRIORITY_OFFSET = 94;

    /**
     * Where {@link #isSelfTrade()} starts, from the message's start.
     */
    public static final int IS_SELF_TRADE_OFFSET = 95;

    /**
     * Where {@link #feeCode()} starts, from the message's start.
     */
    public static final int FEE_CODE_OFFSET = 96;

    /**
     * Where {@link #exDestination()} starts, from the message's start.
     */
    public static final int EX_DESTINATION_OFFSET = 98;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView noTradeKeyView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionCaEquitiesV() {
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
     * Time of the transaction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Client order identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Day-unique id of execution message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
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
     * Quantity of shares on this fill
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * OrderID supplied by Cboe Canada on the order acknowledgement
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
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
     * Symbol (upper case)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Business date for the trade
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity of shares still open for further execution
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Broker ID of the contra party on this fill
     *
     * @return the value
     */
    public int contraBroker() {
        return Codec.getShortLE(buffer, offset + CONTRA_BROKER_OFFSET) & 0xFFFF;
    }

    /**
     * Trade added or removed liquidity indicator
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Trade added or removed liquidity indicator
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the broker
     *
     * @return the value
     */
    public int brokerId() {
        return Codec.getShortLE(buffer, offset + BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Broker executed a Principal trade indicator
     *
     * @return the value, or null when the protocol declares none for {@link #principalTradeRaw()}
     */
    public PrincipalTrade principalTrade() {
        return PrincipalTrade.get(principalTradeRaw());
    }

    /**
     * Broker executed a Principal trade indicator
     *
     * @return the value as it was sent
     */
    public char principalTradeRaw() {
        return (char) (buffer.getByte(offset + PRINCIPAL_TRADE_OFFSET) & 0xFF);
    }

    /**
     * Broker executed a Wash trade indicator
     *
     * @return the value, or null when the protocol declares none for {@link #washTradeRaw()}
     */
    public WashTrade washTrade() {
        return WashTrade.get(washTradeRaw());
    }

    /**
     * Broker executed a Wash trade indicator
     *
     * @return the value as it was sent
     */
    public char washTradeRaw() {
        return (char) (buffer.getByte(offset + WASH_TRADE_OFFSET) & 0xFF);
    }

    /**
     * Defines how to prevent a self-trade
     *
     * @return the value, or null when the protocol declares none for {@link #noTradeFeatRaw()}
     */
    public NoTradeFeat noTradeFeat() {
        return NoTradeFeat.get(noTradeFeatRaw());
    }

    /**
     * Defines how to prevent a self-trade
     *
     * @return the value as it was sent
     */
    public char noTradeFeatRaw() {
        return (char) (buffer.getByte(offset + NO_TRADE_FEAT_OFFSET) & 0xFF);
    }

    /**
     * Identifier for self-trade prevention
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView noTradeKey() {
        return noTradeKeyView.wrap(buffer, offset + NO_TRADE_KEY_OFFSET);
    }

    /**
     * Identifier for self-trade prevention
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long noTradeKeyRaw() {
        return Codec.getUnsigned6BE(buffer, offset + NO_TRADE_KEY_OFFSET);
    }

    /**
     * Used by regulators to identify directional neutral accounts
     *
     * @return the value, or null when the protocol declares none for {@link #shortMarkingExemptRaw()}
     */
    public ShortMarkingExempt shortMarkingExempt() {
        return ShortMarkingExempt.get(shortMarkingExemptRaw());
    }

    /**
     * Used by regulators to identify directional neutral accounts
     *
     * @return the value as it was sent
     */
    public char shortMarkingExemptRaw() {
        return (char) (buffer.getByte(offset + SHORT_MARKING_EXEMPT_OFFSET) & 0xFF);
    }

    /**
     * The type of priority used to match an order in a trade
     *
     * @return the value, or null when the protocol declares none for {@link #matchingPriorityRaw()}
     */
    public MatchingPriority matchingPriority() {
        return MatchingPriority.get(matchingPriorityRaw());
    }

    /**
     * The type of priority used to match an order in a trade
     *
     * @return the value as it was sent
     */
    public short matchingPriorityRaw() {
        return (short) (buffer.getByte(offset + MATCHING_PRIORITY_OFFSET) & 0xFF);
    }

    /**
     * Self-trade indicator
     *
     * @return the value, or null when the protocol declares none for {@link #isSelfTradeRaw()}
     */
    public IsSelfTrade isSelfTrade() {
        return IsSelfTrade.get(isSelfTradeRaw());
    }

    /**
     * Self-trade indicator
     *
     * @return the value as it was sent
     */
    public char isSelfTradeRaw() {
        return (char) (buffer.getByte(offset + IS_SELF_TRADE_OFFSET) & 0xFF);
    }

    /**
     * Fee code of the transaction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feeCode() {
        return feeCodeView.wrap(buffer, offset + FEE_CODE_OFFSET);
    }

    /**
     * Fee code of the transaction
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long feeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + FEE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Destination book of the order
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationRaw()}
     */
    public ExDestination exDestination() {
        return ExDestination.get(exDestinationRaw());
    }

    /**
     * Destination book of the order
     *
     * @return the value as it was sent
     */
    public char exDestinationRaw() {
        return (char) (buffer.getByte(offset + EX_DESTINATION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastShares=").append(lastShares());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", contraBroker=").append(contraBroker());
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        builder.append(", brokerId=").append(brokerId());
        PrincipalTrade principalTrade = principalTrade();
        if (principalTrade == null) {
            builder.append(", principalTrade=").append(principalTradeRaw());
        }
        else {
            builder.append(", principalTrade=").append(principalTrade.name());
        }
        WashTrade washTrade = washTrade();
        if (washTrade == null) {
            builder.append(", washTrade=").append(washTradeRaw());
        }
        else {
            builder.append(", washTrade=").append(washTrade.name());
        }
        NoTradeFeat noTradeFeat = noTradeFeat();
        if (noTradeFeat == null) {
            builder.append(", noTradeFeat=").append(noTradeFeatRaw());
        }
        else {
            builder.append(", noTradeFeat=").append(noTradeFeat.name());
        }
        builder.append(", noTradeKey=").append(noTradeKey());
        ShortMarkingExempt shortMarkingExempt = shortMarkingExempt();
        if (shortMarkingExempt == null) {
            builder.append(", shortMarkingExempt=").append(shortMarkingExemptRaw());
        }
        else {
            builder.append(", shortMarkingExempt=").append(shortMarkingExempt.name());
        }
        MatchingPriority matchingPriority = matchingPriority();
        if (matchingPriority == null) {
            builder.append(", matchingPriority=").append(matchingPriorityRaw());
        }
        else {
            builder.append(", matchingPriority=").append(matchingPriority.name());
        }
        IsSelfTrade isSelfTrade = isSelfTrade();
        if (isSelfTrade == null) {
            builder.append(", isSelfTrade=").append(isSelfTradeRaw());
        }
        else {
            builder.append(", isSelfTrade=").append(isSelfTrade.name());
        }
        builder.append(", feeCode=").append(feeCode());
        ExDestination exDestination = exDestination();
        if (exDestination == null) {
            builder.append(", exDestination=").append(exDestinationRaw());
        }
        else {
            builder.append(", exDestination=").append(exDestination.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
