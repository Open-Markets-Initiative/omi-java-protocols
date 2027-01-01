package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application;

import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.LastCapacity;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.Side;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Codec;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Flyweight;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Message;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.TextView;

/**
 * Represents the OrderExecutionJpEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * An Order Execution is sent for each fill on an order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutionJpEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execution Jp Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #tradingFirm()} starts, from the message's start.
     */
    public static final int TRADING_FIRM_OFFSET = 8;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 12;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 32;

    /**
     * Where {@link #lastCapacity()} starts, from the message's start.
     */
    public static final int LAST_CAPACITY_OFFSET = 40;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 41;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 49;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 53;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 54;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 62;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 66;

    private final TextView tradingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionJpEquitiesV() {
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
     * The four-character identifier of the trading firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingFirm() {
        return tradingFirmView.wrap(buffer, offset + TRADING_FIRM_OFFSET);
    }

    /**
     * The four-character identifier of the trading firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + TRADING_FIRM_OFFSET) & 0xFFFFFFFFL);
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
     * Instrument symbol (QUICK symbology)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Instrument symbol (QUICK symbology)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", tradingFirm=").append(tradingFirm());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        LastCapacity lastCapacity = lastCapacity();
        if (lastCapacity == null) {
            builder.append(", lastCapacity=").append(lastCapacityRaw());
        }
        else {
            builder.append(", lastCapacity=").append(lastCapacity.name());
        }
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
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
