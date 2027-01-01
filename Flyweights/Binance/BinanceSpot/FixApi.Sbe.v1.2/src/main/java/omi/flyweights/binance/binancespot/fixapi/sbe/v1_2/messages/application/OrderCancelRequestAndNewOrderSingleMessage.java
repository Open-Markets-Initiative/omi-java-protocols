package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.CancelRestrictions;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.ExecInst;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.OrdType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.OrderCancelRequestAndNewOrderSingleMode;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.OrderRateLimitExceededMode;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.PegMoveType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.PegOffsetType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.PegPriceType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.SelfTradePreventionMode;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.Side;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.TimeInForce;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.TriggerAction;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.TriggerPriceDirection;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.TriggerPriceType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.TriggerType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.TextView;

/**
 * Represents the OrderCancelRequestAndNewOrderSingleMessage message from the FixApi protocol.
 *
 * <p>
 * OrderCancelRequestAndNewOrderSingleMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelRequestAndNewOrderSingleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Request And New Order Single Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 98;

    /**
     * Where {@link #orderCancelRequestAndNewOrderSingleMode()} starts, from the message's start.
     */
    public static final int ORDER_CANCEL_REQUEST_AND_NEW_ORDER_SINGLE_MODE_OFFSET = 0;

    /**
     * Where {@link #orderRateLimitExceededMode()} starts, from the message's start.
     */
    public static final int ORDER_RATE_LIMIT_EXCEEDED_MODE_OFFSET = 1;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 2;

    /**
     * Where {@link #cancelRestrictions()} starts, from the message's start.
     */
    public static final int CANCEL_RESTRICTIONS_OFFSET = 10;

    /**
     * Where {@link #priceExponent()} starts, from the message's start.
     */
    public static final int PRICE_EXPONENT_OFFSET = 11;

    /**
     * Where {@link #qtyExponent()} starts, from the message's start.
     */
    public static final int QTY_EXPONENT_OFFSET = 12;

    /**
     * Where {@link #orderQtyOptional()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 13;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 21;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 22;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 23;

    /**
     * Where {@link #triggerType()} starts, from the message's start.
     */
    public static final int TRIGGER_TYPE_OFFSET = 31;

    /**
     * Where {@link #triggerAction()} starts, from the message's start.
     */
    public static final int TRIGGER_ACTION_OFFSET = 32;

    /**
     * Where {@link #triggerPrice()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_OFFSET = 33;

    /**
     * Where {@link #triggerPriceType()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_TYPE_OFFSET = 41;

    /**
     * Where {@link #triggerPriceDirection()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_DIRECTION_OFFSET = 42;

    /**
     * Where {@link #triggerTrailingDeltaBips()} starts, from the message's start.
     */
    public static final int TRIGGER_TRAILING_DELTA_BIPS_OFFSET = 43;

    /**
     * Where {@link #pegOffsetValue()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_OFFSET = 51;

    /**
     * Where {@link #pegPriceType()} starts, from the message's start.
     */
    public static final int PEG_PRICE_TYPE_OFFSET = 52;

    /**
     * Where {@link #pegMoveType()} starts, from the message's start.
     */
    public static final int PEG_MOVE_TYPE_OFFSET = 53;

    /**
     * Where {@link #pegOffsetType()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_TYPE_OFFSET = 54;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 55;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 56;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 57;

    /**
     * Where {@link #cashOrderQty()} starts, from the message's start.
     */
    public static final int CASH_ORDER_QTY_OFFSET = 65;

    /**
     * Where {@link #targetStrategy()} starts, from the message's start.
     */
    public static final int TARGET_STRATEGY_OFFSET = 73;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 77;

    /**
     * Where {@link #selfTradePreventionMode()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PREVENTION_MODE_OFFSET = 85;

    /**
     * Where {@link #quoteNotionalLimit()} starts, from the message's start.
     */
    public static final int QUOTE_NOTIONAL_LIMIT_OFFSET = 86;

    /**
     * Where {@link #cancelClOrdIdCancelClOrdIdLength()} starts, from the message's start.
     */
    public static final int CANCEL_CL_ORD_ID_CANCEL_CL_ORD_ID_LENGTH_OFFSET = 94;

    /**
     * Where {@link #cancelClOrdIdData()} starts, from the message's start.
     */
    public static final int CANCEL_CL_ORD_ID_DATA_OFFSET = 95;

    private final TextView cancelClOrdIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView origClOrdIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView clOrdIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private int cancelClOrdIdDataStart;

    private int cancelClOrdIdDataEnd;

    private int origClOrdIdDataStart;

    private int origClOrdIdDataEnd;

    private int clOrdIdDataStart;

    private int clOrdIdDataEnd;

    private int symbolDataStart;

    private int symbolDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelRequestAndNewOrderSingleMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = CANCEL_CL_ORD_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = cancelClOrdIdCancelClOrdIdLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Request And New Order Single Message states a Cancel Cl Ord Id Data of " + count + " bytes");
        }
        cancelClOrdIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        cancelClOrdIdDataEnd = (int) at;

        at = cancelClOrdIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = origClOrdIdOrigClOrdIdLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Request And New Order Single Message states a Orig Cl Ord Id Data of " + count + " bytes");
        }
        origClOrdIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        origClOrdIdDataEnd = (int) at;

        at = origClOrdIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = clOrdIdClOrdIdLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Request And New Order Single Message states a Cl Ord Id Data of " + count + " bytes");
        }
        clOrdIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        clOrdIdDataEnd = (int) at;

        at = clOrdIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Request And New Order Single Message states a Symbol Data of " + count + " bytes");
        }
        symbolDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * OrderCancelRequestAndNewOrderSingleMode
     *
     * @return the value, or null when the protocol declares none for {@link #orderCancelRequestAndNewOrderSingleModeRaw()}
     */
    public OrderCancelRequestAndNewOrderSingleMode orderCancelRequestAndNewOrderSingleMode() {
        return OrderCancelRequestAndNewOrderSingleMode.get(orderCancelRequestAndNewOrderSingleModeRaw());
    }

    /**
     * OrderCancelRequestAndNewOrderSingleMode
     *
     * @return the value as it was sent
     */
    public short orderCancelRequestAndNewOrderSingleModeRaw() {
        return (short) (buffer.getByte(offset + ORDER_CANCEL_REQUEST_AND_NEW_ORDER_SINGLE_MODE_OFFSET) & 0xFF);
    }

    /**
     * OrderRateLimitExceededMode
     *
     * @return the value, or null when the protocol declares none for {@link #orderRateLimitExceededModeRaw()}
     */
    public OrderRateLimitExceededMode orderRateLimitExceededMode() {
        return OrderRateLimitExceededMode.get(orderRateLimitExceededModeRaw());
    }

    /**
     * OrderRateLimitExceededMode
     *
     * @return the value as it was sent
     */
    public short orderRateLimitExceededModeRaw() {
        return (short) (buffer.getByte(offset + ORDER_RATE_LIMIT_EXCEEDED_MODE_OFFSET) & 0xFF);
    }

    /**
     * OrderID
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * CancelRestrictions
     *
     * @return the value, or null when the protocol declares none for {@link #cancelRestrictionsRaw()}
     */
    public CancelRestrictions cancelRestrictions() {
        return CancelRestrictions.get(cancelRestrictionsRaw());
    }

    /**
     * CancelRestrictions
     *
     * @return the value as it was sent
     */
    public short cancelRestrictionsRaw() {
        return (short) (buffer.getByte(offset + CANCEL_RESTRICTIONS_OFFSET) & 0xFF);
    }

    /**
     * PriceExponent
     *
     * @return the value
     */
    public byte priceExponent() {
        return buffer.getByte(offset + PRICE_EXPONENT_OFFSET);
    }

    /**
     * QtyExponent
     *
     * @return the value
     */
    public byte qtyExponent() {
        return buffer.getByte(offset + QTY_EXPONENT_OFFSET);
    }

    /**
     * OrderQty
     *
     * @return the value
     */
    public long orderQtyOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OPTIONAL_OFFSET);
    }

    /**
     * OrdType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * OrdType
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * ExecInst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * ExecInst
     *
     * @return the value as it was sent
     */
    public char execInstRaw() {
        return (char) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Price
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * TriggerType
     *
     * @return the value, or null when the protocol declares none for {@link #triggerTypeRaw()}
     */
    public TriggerType triggerType() {
        return TriggerType.get(triggerTypeRaw());
    }

    /**
     * TriggerType
     *
     * @return the value as it was sent
     */
    public char triggerTypeRaw() {
        return (char) (buffer.getByte(offset + TRIGGER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * TriggerAction
     *
     * @return the value, or null when the protocol declares none for {@link #triggerActionRaw()}
     */
    public TriggerAction triggerAction() {
        return TriggerAction.get(triggerActionRaw());
    }

    /**
     * TriggerAction
     *
     * @return the value as it was sent
     */
    public char triggerActionRaw() {
        return (char) (buffer.getByte(offset + TRIGGER_ACTION_OFFSET) & 0xFF);
    }

    /**
     * TriggerPrice
     *
     * @return the value
     */
    public long triggerPrice() {
        return Codec.getLongLE(buffer, offset + TRIGGER_PRICE_OFFSET);
    }

    /**
     * TriggerPriceType
     *
     * @return the value, or null when the protocol declares none for {@link #triggerPriceTypeRaw()}
     */
    public TriggerPriceType triggerPriceType() {
        return TriggerPriceType.get(triggerPriceTypeRaw());
    }

    /**
     * TriggerPriceType
     *
     * @return the value as it was sent
     */
    public char triggerPriceTypeRaw() {
        return (char) (buffer.getByte(offset + TRIGGER_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * TriggerPriceDirection
     *
     * @return the value, or null when the protocol declares none for {@link #triggerPriceDirectionRaw()}
     */
    public TriggerPriceDirection triggerPriceDirection() {
        return TriggerPriceDirection.get(triggerPriceDirectionRaw());
    }

    /**
     * TriggerPriceDirection
     *
     * @return the value as it was sent
     */
    public char triggerPriceDirectionRaw() {
        return (char) (buffer.getByte(offset + TRIGGER_PRICE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * TriggerTrailingDeltaBips
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long triggerTrailingDeltaBips() {
        return Codec.getLongLE(buffer, offset + TRIGGER_TRAILING_DELTA_BIPS_OFFSET);
    }

    /**
     * PegOffsetValue
     *
     * @return the value
     */
    public short pegOffsetValue() {
        return (short) (buffer.getByte(offset + PEG_OFFSET_VALUE_OFFSET) & 0xFF);
    }

    /**
     * PegPriceType
     *
     * @return the value, or null when the protocol declares none for {@link #pegPriceTypeRaw()}
     */
    public PegPriceType pegPriceType() {
        return PegPriceType.get(pegPriceTypeRaw());
    }

    /**
     * PegPriceType
     *
     * @return the value as it was sent
     */
    public char pegPriceTypeRaw() {
        return (char) (buffer.getByte(offset + PEG_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * PegMoveType
     *
     * @return the value, or null when the protocol declares none for {@link #pegMoveTypeRaw()}
     */
    public PegMoveType pegMoveType() {
        return PegMoveType.get(pegMoveTypeRaw());
    }

    /**
     * PegMoveType
     *
     * @return the value as it was sent
     */
    public short pegMoveTypeRaw() {
        return (short) (buffer.getByte(offset + PEG_MOVE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * PegOffsetType
     *
     * @return the value, or null when the protocol declares none for {@link #pegOffsetTypeRaw()}
     */
    public PegOffsetType pegOffsetType() {
        return PegOffsetType.get(pegOffsetTypeRaw());
    }

    /**
     * PegOffsetType
     *
     * @return the value as it was sent
     */
    public char pegOffsetTypeRaw() {
        return (char) (buffer.getByte(offset + PEG_OFFSET_TYPE_OFFSET) & 0xFF);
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
     * TimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * TimeInForce
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * MaxFloor
     *
     * @return the value
     */
    public long maxFloor() {
        return Codec.getLongLE(buffer, offset + MAX_FLOOR_OFFSET);
    }

    /**
     * CashOrderQty
     *
     * @return the value
     */
    public long cashOrderQty() {
        return Codec.getLongLE(buffer, offset + CASH_ORDER_QTY_OFFSET);
    }

    /**
     * TargetStrategy
     *
     * @return the value
     */
    public int targetStrategy() {
        return Codec.getIntLE(buffer, offset + TARGET_STRATEGY_OFFSET);
    }

    /**
     * StrategyID
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getLongLE(buffer, offset + STRATEGY_ID_OFFSET);
    }

    /**
     * SelfTradePreventionMode
     *
     * @return the value, or null when the protocol declares none for {@link #selfTradePreventionModeRaw()}
     */
    public SelfTradePreventionMode selfTradePreventionMode() {
        return SelfTradePreventionMode.get(selfTradePreventionModeRaw());
    }

    /**
     * SelfTradePreventionMode
     *
     * @return the value as it was sent
     */
    public char selfTradePreventionModeRaw() {
        return (char) (buffer.getByte(offset + SELF_TRADE_PREVENTION_MODE_OFFSET) & 0xFF);
    }

    /**
     * QuoteNotionalLimit
     *
     * @return the value
     */
    public long quoteNotionalLimit() {
        return Codec.getLongLE(buffer, offset + QUOTE_NOTIONAL_LIMIT_OFFSET);
    }

    /**
     * Cancel Cl Ord Id Length
     *
     * @return the value
     */
    public short cancelClOrdIdCancelClOrdIdLength() {
        return (short) (buffer.getByte(offset + CANCEL_CL_ORD_ID_CANCEL_CL_ORD_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Cancel Cl Ord Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView cancelClOrdIdData() {
        return cancelClOrdIdDataView.wrap(buffer, offset + CANCEL_CL_ORD_ID_DATA_OFFSET, cancelClOrdIdDataEnd - cancelClOrdIdDataStart);
    }

    /**
     * Orig Cl Ord Id Length
     *
     * @return the value
     */
    public short origClOrdIdOrigClOrdIdLength() {
        return (short) (buffer.getByte(offset + offsetOfOrigClOrdIdOrigClOrdIdLength()) & 0xFF);
    }

    private int offsetOfOrigClOrdIdOrigClOrdIdLength() {
        return cancelClOrdIdDataEnd;
    }

    /**
     * Orig Cl Ord Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView origClOrdIdData() {
        return origClOrdIdDataView.wrap(buffer, offset + offsetOfOrigClOrdIdData(), origClOrdIdDataEnd - origClOrdIdDataStart);
    }

    private int offsetOfOrigClOrdIdData() {
        return cancelClOrdIdDataEnd + 1;
    }

    /**
     * Cl Ord Id Length
     *
     * @return the value
     */
    public short clOrdIdClOrdIdLength() {
        return (short) (buffer.getByte(offset + offsetOfClOrdIdClOrdIdLength()) & 0xFF);
    }

    private int offsetOfClOrdIdClOrdIdLength() {
        return origClOrdIdDataEnd;
    }

    /**
     * Cl Ord Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView clOrdIdData() {
        return clOrdIdDataView.wrap(buffer, offset + offsetOfClOrdIdData(), clOrdIdDataEnd - clOrdIdDataStart);
    }

    private int offsetOfClOrdIdData() {
        return origClOrdIdDataEnd + 1;
    }

    /**
     * Symbol Length
     *
     * @return the value
     */
    public short symbolSymbolLength() {
        return (short) (buffer.getByte(offset + offsetOfSymbolSymbolLength()) & 0xFF);
    }

    private int offsetOfSymbolSymbolLength() {
        return clOrdIdDataEnd;
    }

    /**
     * Symbol Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolData() {
        return symbolDataView.wrap(buffer, offset + offsetOfSymbolData(), symbolDataEnd - symbolDataStart);
    }

    private int offsetOfSymbolData() {
        return clOrdIdDataEnd + 1;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        OrderCancelRequestAndNewOrderSingleMode orderCancelRequestAndNewOrderSingleMode = orderCancelRequestAndNewOrderSingleMode();
        if (orderCancelRequestAndNewOrderSingleMode == null) {
            builder.append("orderCancelRequestAndNewOrderSingleMode=").append(orderCancelRequestAndNewOrderSingleModeRaw());
        }
        else {
            builder.append("orderCancelRequestAndNewOrderSingleMode=").append(orderCancelRequestAndNewOrderSingleMode.name());
        }
        OrderRateLimitExceededMode orderRateLimitExceededMode = orderRateLimitExceededMode();
        if (orderRateLimitExceededMode == null) {
            builder.append(", orderRateLimitExceededMode=").append(orderRateLimitExceededModeRaw());
        }
        else {
            builder.append(", orderRateLimitExceededMode=").append(orderRateLimitExceededMode.name());
        }
        builder.append(", orderId=").append(orderId());
        CancelRestrictions cancelRestrictions = cancelRestrictions();
        if (cancelRestrictions == null) {
            builder.append(", cancelRestrictions=").append(cancelRestrictionsRaw());
        }
        else {
            builder.append(", cancelRestrictions=").append(cancelRestrictions.name());
        }
        builder.append(", priceExponent=").append(priceExponent());
        builder.append(", qtyExponent=").append(qtyExponent());
        builder.append(", orderQtyOptional=").append(orderQtyOptional());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        builder.append(", price=").append(price());
        TriggerType triggerType = triggerType();
        if (triggerType == null) {
            builder.append(", triggerType=").append(triggerTypeRaw());
        }
        else {
            builder.append(", triggerType=").append(triggerType.name());
        }
        TriggerAction triggerAction = triggerAction();
        if (triggerAction == null) {
            builder.append(", triggerAction=").append(triggerActionRaw());
        }
        else {
            builder.append(", triggerAction=").append(triggerAction.name());
        }
        builder.append(", triggerPrice=").append(triggerPrice());
        TriggerPriceType triggerPriceType = triggerPriceType();
        if (triggerPriceType == null) {
            builder.append(", triggerPriceType=").append(triggerPriceTypeRaw());
        }
        else {
            builder.append(", triggerPriceType=").append(triggerPriceType.name());
        }
        TriggerPriceDirection triggerPriceDirection = triggerPriceDirection();
        if (triggerPriceDirection == null) {
            builder.append(", triggerPriceDirection=").append(triggerPriceDirectionRaw());
        }
        else {
            builder.append(", triggerPriceDirection=").append(triggerPriceDirection.name());
        }
        builder.append(", triggerTrailingDeltaBips=").append(Long.toUnsignedString(triggerTrailingDeltaBips()));
        builder.append(", pegOffsetValue=").append(pegOffsetValue());
        PegPriceType pegPriceType = pegPriceType();
        if (pegPriceType == null) {
            builder.append(", pegPriceType=").append(pegPriceTypeRaw());
        }
        else {
            builder.append(", pegPriceType=").append(pegPriceType.name());
        }
        PegMoveType pegMoveType = pegMoveType();
        if (pegMoveType == null) {
            builder.append(", pegMoveType=").append(pegMoveTypeRaw());
        }
        else {
            builder.append(", pegMoveType=").append(pegMoveType.name());
        }
        PegOffsetType pegOffsetType = pegOffsetType();
        if (pegOffsetType == null) {
            builder.append(", pegOffsetType=").append(pegOffsetTypeRaw());
        }
        else {
            builder.append(", pegOffsetType=").append(pegOffsetType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", maxFloor=").append(maxFloor());
        builder.append(", cashOrderQty=").append(cashOrderQty());
        builder.append(", targetStrategy=").append(targetStrategy());
        builder.append(", strategyId=").append(strategyId());
        SelfTradePreventionMode selfTradePreventionMode = selfTradePreventionMode();
        if (selfTradePreventionMode == null) {
            builder.append(", selfTradePreventionMode=").append(selfTradePreventionModeRaw());
        }
        else {
            builder.append(", selfTradePreventionMode=").append(selfTradePreventionMode.name());
        }
        builder.append(", quoteNotionalLimit=").append(quoteNotionalLimit());
        builder.append(", cancelClOrdIdCancelClOrdIdLength=").append(cancelClOrdIdCancelClOrdIdLength());
        builder.append(", cancelClOrdIdData=").append(cancelClOrdIdData());
        builder.append(", origClOrdIdOrigClOrdIdLength=").append(origClOrdIdOrigClOrdIdLength());
        builder.append(", origClOrdIdData=").append(origClOrdIdData());
        builder.append(", clOrdIdClOrdIdLength=").append(clOrdIdClOrdIdLength());
        builder.append(", clOrdIdData=").append(clOrdIdData());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
