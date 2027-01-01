package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.messages.application;

import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.ExecutingTradingCenter;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.OriginalOrderCapacity;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.TradeStatus;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.Codec;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.Flyweight;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.Message;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.TextView;

/**
 * Represents the ExecutionNotificationMessage message from the ExpressOrders protocol.
 *
 * <p>
 * This message format will be used to notify the firms of their order executions, trade corrections and cancellations
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 103;

    /**
     * Where {@link #matchingEngineTime()} starts, from the message's start.
     */
    public static final int MATCHING_ENGINE_TIME_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 8;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 12;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 36;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 44;

    /**
     * Where {@link #correctionNumber()} starts, from the message's start.
     */
    public static final int CORRECTION_NUMBER_OFFSET = 52;

    /**
     * Where {@link #tradeStatus()} starts, from the message's start.
     */
    public static final int TRADE_STATUS_OFFSET = 53;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #lastSize()} starts, from the message's start.
     */
    public static final int LAST_SIZE_OFFSET = 62;

    /**
     * Where {@link #executionOrderInstructions()} starts, from the message's start.
     */
    public static final int EXECUTION_ORDER_INSTRUCTIONS_OFFSET = 66;

    /**
     * Where {@link #executingTradingCenter()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADING_CENTER_OFFSET = 69;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 70;

    /**
     * Where {@link #liquidityIndicator()} starts, from the message's start.
     */
    public static final int LIQUIDITY_INDICATOR_OFFSET = 78;

    /**
     * Where {@link #locateAccount()} starts, from the message's start.
     */
    public static final int LOCATE_ACCOUNT_OFFSET = 81;

    /**
     * Where {@link #originalOrderCapacity()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_CAPACITY_OFFSET = 85;

    /**
     * Where {@link #additionalLiquidityIndicator()} starts, from the message's start.
     */
    public static final int ADDITIONAL_LIQUIDITY_INDICATOR_OFFSET = 86;

    /**
     * Where {@link #executingTradingCenterMpid()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADING_CENTER_MPID_OFFSET = 87;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView liquidityIndicatorView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView locateAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView executingTradingCenterMpidView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionNotificationMessage() {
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
     * Time at which this message was generated by the Matching Engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long matchingEngineTime() {
        return Codec.getLongLE(buffer, offset + MATCHING_ENGINE_TIME_OFFSET);
    }

    /**
     * Four character NSCC MPID of the Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Four character NSCC MPID of the Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Symbol ID mapped to a given symbol
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm specified unique order Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Exchange assigned unique Trade ID See notes
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Exchange assigned unique Execution ID See notes
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Trade correction number
     *
     * @return the value
     */
    public short correctionNumber() {
        return (short) (buffer.getByte(offset + CORRECTION_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Possible values:
     *
     * @return the value, or null when the protocol declares none for {@link #tradeStatusRaw()}
     */
    public TradeStatus tradeStatus() {
        return TradeStatus.get(tradeStatusRaw());
    }

    /**
     * Possible values:
     *
     * @return the value as it was sent
     */
    public char tradeStatusRaw() {
        return (char) (buffer.getByte(offset + TRADE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Match price if the order had not been prevented
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongLE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Number of shares that would have matched if the
     *
     * @return the value
     */
    public long lastSize() {
        return Codec.getIntLE(buffer, offset + LAST_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Execution Order Instructions
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short executionOrderInstructions() {
        return Codec.getShortLE(buffer, offset + EXECUTION_ORDER_INSTRUCTIONS_OFFSET);
    }

    /**
     * Side
     *
     * @return bit 0 of {@link #executionOrderInstructions()}
     */
    public boolean executionOrderInstructionsSide() {
        return (executionOrderInstructions() & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 1 through 15 of {@link #executionOrderInstructions()}
     */
    public int executionOrderInstructionsUnused() {
        return (int) ((executionOrderInstructions() >>> 1) & 0x7FFFL);
    }

    /**
     * Exchange at which trade was executed
     *
     * @return the value, or null when the protocol declares none for {@link #executingTradingCenterRaw()}
     */
    public ExecutingTradingCenter executingTradingCenter() {
        return ExecutingTradingCenter.get(executingTradingCenterRaw());
    }

    /**
     * Exchange at which trade was executed
     *
     * @return the value as it was sent
     */
    public char executingTradingCenterRaw() {
        return (char) (buffer.getByte(offset + EXECUTING_TRADING_CENTER_OFFSET) & 0xFF);
    }

    /**
     * Secondary Order ID used to publish the display
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
    }

    /**
     * Please refer to MIAX Pearl Equities Liquidity Indicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView liquidityIndicator() {
        return liquidityIndicatorView.wrap(buffer, offset + LIQUIDITY_INDICATOR_OFFSET);
    }

    /**
     * Please refer to MIAX Pearl Equities Liquidity Indicator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long liquidityIndicatorRaw() {
        return Codec.getUnsigned3BE(buffer, offset + LIQUIDITY_INDICATOR_OFFSET);
    }

    /**
     * Optional information provided by Firm for Sell
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView locateAccount() {
        return locateAccountView.wrap(buffer, offset + LOCATE_ACCOUNT_OFFSET);
    }

    /**
     * Optional information provided by Firm for Sell
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locateAccountRaw() {
        return (Codec.getIntBE(buffer, offset + LOCATE_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * As specified in the New Order Request
     *
     * @return the value, or null when the protocol declares none for {@link #originalOrderCapacityRaw()}
     */
    public OriginalOrderCapacity originalOrderCapacity() {
        return OriginalOrderCapacity.get(originalOrderCapacityRaw());
    }

    /**
     * As specified in the New Order Request
     *
     * @return the value as it was sent
     */
    public char originalOrderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORIGINAL_ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Additional liquidity flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte additionalLiquidityIndicator() {
        return buffer.getByte(offset + ADDITIONAL_LIQUIDITY_INDICATOR_OFFSET);
    }

    /**
     * NBBO Setter/Joiner/First Joiner
     *
     * @return bits 0 through 2 of {@link #additionalLiquidityIndicator()}
     */
    public int additionalLiquidityIndicatorNbboSetterJoiner() {
        return (int) (additionalLiquidityIndicator() & 0x7L);
    }

    /**
     * Reserved for future use
     *
     * @return bits 3 through 7 of {@link #additionalLiquidityIndicator()}
     */
    public int additionalLiquidityIndicatorUnused() {
        return (int) ((additionalLiquidityIndicator() >>> 3) & 0x1FL);
    }

    /**
     * Reserved for future use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executingTradingCenterMpid() {
        return executingTradingCenterMpidView.wrap(buffer, offset + EXECUTING_TRADING_CENTER_MPID_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executingTradingCenterMpidRaw() {
        return (Codec.getIntBE(buffer, offset + EXECUTING_TRADING_CENTER_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchingEngineTime=").append(matchingEngineTime());
        builder.append(", mpid=").append(mpid());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", correctionNumber=").append(correctionNumber());
        TradeStatus tradeStatus = tradeStatus();
        if (tradeStatus == null) {
            builder.append(", tradeStatus=").append(tradeStatusRaw());
        }
        else {
            builder.append(", tradeStatus=").append(tradeStatus.name());
        }
        builder.append(", lastPrice=").append(Long.toUnsignedString(lastPrice()));
        builder.append(", lastSize=").append(lastSize());
        builder.append(", executionOrderInstructions=").append(executionOrderInstructions());
        ExecutingTradingCenter executingTradingCenter = executingTradingCenter();
        if (executingTradingCenter == null) {
            builder.append(", executingTradingCenter=").append(executingTradingCenterRaw());
        }
        else {
            builder.append(", executingTradingCenter=").append(executingTradingCenter.name());
        }
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", liquidityIndicator=").append(liquidityIndicator());
        builder.append(", locateAccount=").append(locateAccount());
        OriginalOrderCapacity originalOrderCapacity = originalOrderCapacity();
        if (originalOrderCapacity == null) {
            builder.append(", originalOrderCapacity=").append(originalOrderCapacityRaw());
        }
        else {
            builder.append(", originalOrderCapacity=").append(originalOrderCapacity.name());
        }
        builder.append(", additionalLiquidityIndicator=").append(additionalLiquidityIndicator());
        builder.append(", executingTradingCenterMpid=").append(executingTradingCenterMpid());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
