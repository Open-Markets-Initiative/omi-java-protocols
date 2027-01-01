package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.ExecInst;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.OrdType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.PegMoveType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.PegOffsetType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.PegPriceType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.SelfTradePreventionMode;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.Side;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.Sor;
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
 * Represents the NewOrderSingleMessage message from the FixApi protocol.
 *
 * <p>
 * NewOrderSingleMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderSingleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Single Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 86;

    /**
     * Where {@link #priceExponent()} starts, from the message's start.
     */
    public static final int PRICE_EXPONENT_OFFSET = 0;

    /**
     * Where {@link #qtyExponent()} starts, from the message's start.
     */
    public static final int QTY_EXPONENT_OFFSET = 1;

    /**
     * Where {@link #orderQtyOptional()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 2;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 10;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 11;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * Where {@link #triggerType()} starts, from the message's start.
     */
    public static final int TRIGGER_TYPE_OFFSET = 20;

    /**
     * Where {@link #triggerAction()} starts, from the message's start.
     */
    public static final int TRIGGER_ACTION_OFFSET = 21;

    /**
     * Where {@link #triggerPrice()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_OFFSET = 22;

    /**
     * Where {@link #triggerPriceType()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_TYPE_OFFSET = 30;

    /**
     * Where {@link #triggerPriceDirection()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_DIRECTION_OFFSET = 31;

    /**
     * Where {@link #triggerTrailingDeltaBips()} starts, from the message's start.
     */
    public static final int TRIGGER_TRAILING_DELTA_BIPS_OFFSET = 32;

    /**
     * Where {@link #pegOffsetValue()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_OFFSET = 40;

    /**
     * Where {@link #pegPriceType()} starts, from the message's start.
     */
    public static final int PEG_PRICE_TYPE_OFFSET = 41;

    /**
     * Where {@link #pegMoveType()} starts, from the message's start.
     */
    public static final int PEG_MOVE_TYPE_OFFSET = 42;

    /**
     * Where {@link #pegOffsetType()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_TYPE_OFFSET = 43;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 44;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 45;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 46;

    /**
     * Where {@link #cashOrderQty()} starts, from the message's start.
     */
    public static final int CASH_ORDER_QTY_OFFSET = 54;

    /**
     * Where {@link #targetStrategy()} starts, from the message's start.
     */
    public static final int TARGET_STRATEGY_OFFSET = 62;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 66;

    /**
     * Where {@link #selfTradePreventionMode()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PREVENTION_MODE_OFFSET = 74;

    /**
     * Where {@link #sor()} starts, from the message's start.
     */
    public static final int SOR_OFFSET = 75;

    /**
     * Where {@link #quoteNotionalLimit()} starts, from the message's start.
     */
    public static final int QUOTE_NOTIONAL_LIMIT_OFFSET = 76;

    /**
     * Where {@link #clOrdIdClOrdIdLength()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_CL_ORD_ID_LENGTH_OFFSET = 84;

    /**
     * Where {@link #clOrdIdData()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_DATA_OFFSET = 85;

    private final TextView clOrdIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private int clOrdIdDataStart;

    private int clOrdIdDataEnd;

    private int symbolDataStart;

    private int symbolDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderSingleMessage() {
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

        at = CL_ORD_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = clOrdIdClOrdIdLength();
        if (count < 0) {
            throw new DecodeException("New Order Single Message states a Cl Ord Id Data of " + count + " bytes");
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
            throw new DecodeException("New Order Single Message states a Symbol Data of " + count + " bytes");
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
     * SOR
     *
     * @return the value, or null when the protocol declares none for {@link #sorRaw()}
     */
    public Sor sor() {
        return Sor.get(sorRaw());
    }

    /**
     * SOR
     *
     * @return the value as it was sent
     */
    public short sorRaw() {
        return (short) (buffer.getByte(offset + SOR_OFFSET) & 0xFF);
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
     * Cl Ord Id Length
     *
     * @return the value
     */
    public short clOrdIdClOrdIdLength() {
        return (short) (buffer.getByte(offset + CL_ORD_ID_CL_ORD_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Cl Ord Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView clOrdIdData() {
        return clOrdIdDataView.wrap(buffer, offset + CL_ORD_ID_DATA_OFFSET, clOrdIdDataEnd - clOrdIdDataStart);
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
        builder.append("priceExponent=").append(priceExponent());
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
        Sor sor = sor();
        if (sor == null) {
            builder.append(", sor=").append(sorRaw());
        }
        else {
            builder.append(", sor=").append(sor.name());
        }
        builder.append(", quoteNotionalLimit=").append(quoteNotionalLimit());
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
