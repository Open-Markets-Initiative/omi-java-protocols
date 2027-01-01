package omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.messages.application;

import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.MultilegReportingType;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.Side;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.Codec;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.Flyweight;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.Message;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.TextView;

/**
 * Represents the ComplexQuoteExecutionMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Complex Quote Execution message is used to indicate an execution has occurred on a resting complex quote
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexQuoteExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Quote Execution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 93;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 10;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 26;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 34;

    /**
     * Where {@link #quoteSymbol()} starts, from the message's start.
     */
    public static final int QUOTE_SYMBOL_OFFSET = 42;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 48;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 52;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 56;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 64;

    /**
     * Where {@link #contraTrader()} starts, from the message's start.
     */
    public static final int CONTRA_TRADER_OFFSET = 68;

    /**
     * Where {@link #contraCapacity()} starts, from the message's start.
     */
    public static final int CONTRA_CAPACITY_OFFSET = 72;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 73;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 74;

    /**
     * Where {@link #subLiquidityIndicator()} starts, from the message's start.
     */
    public static final int SUB_LIQUIDITY_INDICATOR_OFFSET = 75;

    /**
     * Where {@link #feeCode()} starts, from the message's start.
     */
    public static final int FEE_CODE_OFFSET = 76;

    /**
     * Where {@link #marketingFeeCode()} starts, from the message's start.
     */
    public static final int MARKETING_FEE_CODE_OFFSET = 78;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 80;

    /**
     * Where {@link #multilegReportingType()} starts, from the message's start.
     */
    public static final int MULTILEG_REPORTING_TYPE_OFFSET = 84;

    /**
     * Where {@link #secondaryExecId()} starts, from the message's start.
     */
    public static final int SECONDARY_EXEC_ID_OFFSET = 85;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView quoteSymbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView contraTraderView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView marketingFeeCodeView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexQuoteExecutionMessage() {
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
     * Total number of messages "in-flight" from the port
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The exchange timestamp of the transaction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * Order identifier supplied by Cboe
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Execution ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Entire Cboe format symbol for a quote update
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteSymbol() {
        return quoteSymbolView.wrap(buffer, offset + QUOTE_SYMBOL_OFFSET);
    }

    /**
     * Entire Cboe format symbol for a quote update
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quoteSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + QUOTE_SYMBOL_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Executed share quantity
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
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
     * Quantity still open for further execution
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Only present on local book trades, not present on routed trades
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraTrader() {
        return contraTraderView.wrap(buffer, offset + CONTRA_TRADER_OFFSET);
    }

    /**
     * Only present on local book trades, not present on routed trades
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraTraderRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_TRADER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Capacity of the contra for this execution
     *
     * @return the character
     */
    public char contraCapacity() {
        return (char) (buffer.getByte(offset + CONTRA_CAPACITY_OFFSET) & 0xFF);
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
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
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
     * Additional information about an execution
     *
     * @return the value, or null when the protocol declares none for {@link #subLiquidityIndicatorRaw()}
     */
    public SubLiquidityIndicator subLiquidityIndicator() {
        return SubLiquidityIndicator.get(subLiquidityIndicatorRaw());
    }

    /**
     * Additional information about an execution
     *
     * @return the value as it was sent
     */
    public char subLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + SUB_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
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

    /**
     * MarketingFeeCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketingFeeCode() {
        return marketingFeeCodeView.wrap(buffer, offset + MARKETING_FEE_CODE_OFFSET);
    }

    /**
     * MarketingFeeCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketingFeeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + MARKETING_FEE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * TradeDate
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the type of Order Execution message
     *
     * @return the value, or null when the protocol declares none for {@link #multilegReportingTypeRaw()}
     */
    public MultilegReportingType multilegReportingType() {
        return MultilegReportingType.get(multilegReportingTypeRaw());
    }

    /**
     * Indicates the type of Order Execution message
     *
     * @return the value as it was sent
     */
    public char multilegReportingTypeRaw() {
        return (char) (buffer.getByte(offset + MULTILEG_REPORTING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether a fill or partial fill is a complex instrument fill or a single leg fill that comprises a complex execution
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryExecId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_EXEC_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", quoteUpdateId=").append(quoteUpdateId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", quoteSymbol=").append(quoteSymbol());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", lastShares=").append(lastShares());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", contraTrader=").append(contraTrader());
        builder.append(", contraCapacity=").append(contraCapacity());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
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
        builder.append(", feeCode=").append(feeCode());
        builder.append(", marketingFeeCode=").append(marketingFeeCode());
        builder.append(", tradeDate=").append(tradeDate());
        MultilegReportingType multilegReportingType = multilegReportingType();
        if (multilegReportingType == null) {
            builder.append(", multilegReportingType=").append(multilegReportingTypeRaw());
        }
        else {
            builder.append(", multilegReportingType=").append(multilegReportingType.name());
        }
        builder.append(", secondaryExecId=").append(Long.toUnsignedString(secondaryExecId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
