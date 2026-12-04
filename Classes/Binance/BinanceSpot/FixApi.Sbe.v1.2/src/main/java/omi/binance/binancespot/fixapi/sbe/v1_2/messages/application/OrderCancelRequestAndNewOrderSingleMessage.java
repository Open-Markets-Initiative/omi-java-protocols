package omi.binance.binancespot.fixapi.sbe.v1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.CancelRestrictionsField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.CashOrderQtyField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.ExecInstField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.MaxFloorField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.OrdTypeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.OrderCancelRequestAndNewOrderSingleModeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.OrderIdField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.OrderQtyOptionalField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.OrderRateLimitExceededModeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.PegMoveTypeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.PegOffsetTypeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.PegOffsetValueField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.PegPriceTypeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.PriceExponentField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.PriceField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.QtyExponentField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.QuoteNotionalLimitField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.SelfTradePreventionModeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.SideField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.StrategyIdField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.TargetStrategyField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.TimeInForceField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.TriggerActionField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.TriggerPriceDirectionField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.TriggerPriceField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.TriggerPriceTypeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.TriggerTrailingDeltaBipsField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.TriggerTypeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.CancelClOrdId;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.ClOrdId;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.OrigClOrdId;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.Symbol;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Field;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Message;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.PrintOptions;

/**
 * Represents the OrderCancelRequestAndNewOrderSingleMessage message from the FixApi protocol.
 *
 * <p>OrderCancelRequestAndNewOrderSingleMessage</p>
 */
public final class OrderCancelRequestAndNewOrderSingleMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 98;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Cancel Request And New Order Single Message";

    /**
     * OrderCancelRequestAndNewOrderSingleMode
     */
    private final OrderCancelRequestAndNewOrderSingleModeField orderCancelRequestAndNewOrderSingleMode = new OrderCancelRequestAndNewOrderSingleModeField();

    /**
     * OrderRateLimitExceededMode
     */
    private final OrderRateLimitExceededModeField orderRateLimitExceededMode = new OrderRateLimitExceededModeField();

    /**
     * OrderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * CancelRestrictions
     */
    private final CancelRestrictionsField cancelRestrictions = new CancelRestrictionsField();

    /**
     * PriceExponent
     */
    private final PriceExponentField priceExponent = new PriceExponentField();

    /**
     * QtyExponent
     */
    private final QtyExponentField qtyExponent = new QtyExponentField();

    /**
     * OrderQty
     */
    private final OrderQtyOptionalField orderQtyOptional = new OrderQtyOptionalField();

    /**
     * OrdType
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * ExecInst
     */
    private final ExecInstField execInst = new ExecInstField();

    /**
     * Price
     */
    private final PriceField price = new PriceField();

    /**
     * TriggerType
     */
    private final TriggerTypeField triggerType = new TriggerTypeField();

    /**
     * TriggerAction
     */
    private final TriggerActionField triggerAction = new TriggerActionField();

    /**
     * TriggerPrice
     */
    private final TriggerPriceField triggerPrice = new TriggerPriceField();

    /**
     * TriggerPriceType
     */
    private final TriggerPriceTypeField triggerPriceType = new TriggerPriceTypeField();

    /**
     * TriggerPriceDirection
     */
    private final TriggerPriceDirectionField triggerPriceDirection = new TriggerPriceDirectionField();

    /**
     * TriggerTrailingDeltaBips
     */
    private final TriggerTrailingDeltaBipsField triggerTrailingDeltaBips = new TriggerTrailingDeltaBipsField();

    /**
     * PegOffsetValue
     */
    private final PegOffsetValueField pegOffsetValue = new PegOffsetValueField();

    /**
     * PegPriceType
     */
    private final PegPriceTypeField pegPriceType = new PegPriceTypeField();

    /**
     * PegMoveType
     */
    private final PegMoveTypeField pegMoveType = new PegMoveTypeField();

    /**
     * PegOffsetType
     */
    private final PegOffsetTypeField pegOffsetType = new PegOffsetTypeField();

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * TimeInForce
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * MaxFloor
     */
    private final MaxFloorField maxFloor = new MaxFloorField();

    /**
     * CashOrderQty
     */
    private final CashOrderQtyField cashOrderQty = new CashOrderQtyField();

    /**
     * TargetStrategy
     */
    private final TargetStrategyField targetStrategy = new TargetStrategyField();

    /**
     * StrategyID
     */
    private final StrategyIdField strategyId = new StrategyIdField();

    /**
     * SelfTradePreventionMode
     */
    private final SelfTradePreventionModeField selfTradePreventionMode = new SelfTradePreventionModeField();

    /**
     * QuoteNotionalLimit
     */
    private final QuoteNotionalLimitField quoteNotionalLimit = new QuoteNotionalLimitField();

    /**
     * CancelClOrdID data struct
     */
    private final CancelClOrdId cancelClOrdId = new CancelClOrdId();

    /**
     * OrigClOrdID data struct
     */
    private final OrigClOrdId origClOrdId = new OrigClOrdId();

    /**
     * ClOrdID data struct
     */
    private final ClOrdId clOrdId = new ClOrdId();

    /**
     * Symbol data struct
     */
    private final Symbol symbol = new Symbol();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(orderCancelRequestAndNewOrderSingleMode), List.<Field>of(orderRateLimitExceededMode), List.<Field>of(orderId), List.<Field>of(cancelRestrictions), List.<Field>of(priceExponent), List.<Field>of(qtyExponent), List.<Field>of(orderQtyOptional), List.<Field>of(ordType), List.<Field>of(execInst), List.<Field>of(price), List.<Field>of(triggerType), List.<Field>of(triggerAction), List.<Field>of(triggerPrice), List.<Field>of(triggerPriceType), List.<Field>of(triggerPriceDirection), List.<Field>of(triggerTrailingDeltaBips), List.<Field>of(pegOffsetValue), List.<Field>of(pegPriceType), List.<Field>of(pegMoveType), List.<Field>of(pegOffsetType), List.<Field>of(side), List.<Field>of(timeInForce), List.<Field>of(maxFloor), List.<Field>of(cashOrderQty), List.<Field>of(targetStrategy), List.<Field>of(strategyId), List.<Field>of(selfTradePreventionMode), List.<Field>of(quoteNotionalLimit), cancelClOrdId.fields(), origClOrdId.fields(), clOrdId.fields(), symbol.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * OrderCancelRequestAndNewOrderSingleMode
     *
     * @return the OrderCancelRequestAndNewOrderSingleMode field
     */
    public OrderCancelRequestAndNewOrderSingleModeField orderCancelRequestAndNewOrderSingleMode() {
        return orderCancelRequestAndNewOrderSingleMode;
    }

    /**
     * OrderRateLimitExceededMode
     *
     * @return the OrderRateLimitExceededMode field
     */
    public OrderRateLimitExceededModeField orderRateLimitExceededMode() {
        return orderRateLimitExceededMode;
    }

    /**
     * OrderID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * CancelRestrictions
     *
     * @return the CancelRestrictions field
     */
    public CancelRestrictionsField cancelRestrictions() {
        return cancelRestrictions;
    }

    /**
     * PriceExponent
     *
     * @return the PriceExponent field
     */
    public PriceExponentField priceExponent() {
        return priceExponent;
    }

    /**
     * QtyExponent
     *
     * @return the QtyExponent field
     */
    public QtyExponentField qtyExponent() {
        return qtyExponent;
    }

    /**
     * OrderQty
     *
     * @return the OrderQtyOptional field
     */
    public OrderQtyOptionalField orderQtyOptional() {
        return orderQtyOptional;
    }

    /**
     * OrdType
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
    }

    /**
     * ExecInst
     *
     * @return the ExecInst field
     */
    public ExecInstField execInst() {
        return execInst;
    }

    /**
     * Price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * TriggerType
     *
     * @return the TriggerType field
     */
    public TriggerTypeField triggerType() {
        return triggerType;
    }

    /**
     * TriggerAction
     *
     * @return the TriggerAction field
     */
    public TriggerActionField triggerAction() {
        return triggerAction;
    }

    /**
     * TriggerPrice
     *
     * @return the TriggerPrice field
     */
    public TriggerPriceField triggerPrice() {
        return triggerPrice;
    }

    /**
     * TriggerPriceType
     *
     * @return the TriggerPriceType field
     */
    public TriggerPriceTypeField triggerPriceType() {
        return triggerPriceType;
    }

    /**
     * TriggerPriceDirection
     *
     * @return the TriggerPriceDirection field
     */
    public TriggerPriceDirectionField triggerPriceDirection() {
        return triggerPriceDirection;
    }

    /**
     * TriggerTrailingDeltaBips
     *
     * @return the TriggerTrailingDeltaBips field
     */
    public TriggerTrailingDeltaBipsField triggerTrailingDeltaBips() {
        return triggerTrailingDeltaBips;
    }

    /**
     * PegOffsetValue
     *
     * @return the PegOffsetValue field
     */
    public PegOffsetValueField pegOffsetValue() {
        return pegOffsetValue;
    }

    /**
     * PegPriceType
     *
     * @return the PegPriceType field
     */
    public PegPriceTypeField pegPriceType() {
        return pegPriceType;
    }

    /**
     * PegMoveType
     *
     * @return the PegMoveType field
     */
    public PegMoveTypeField pegMoveType() {
        return pegMoveType;
    }

    /**
     * PegOffsetType
     *
     * @return the PegOffsetType field
     */
    public PegOffsetTypeField pegOffsetType() {
        return pegOffsetType;
    }

    /**
     * Side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * TimeInForce
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * MaxFloor
     *
     * @return the MaxFloor field
     */
    public MaxFloorField maxFloor() {
        return maxFloor;
    }

    /**
     * CashOrderQty
     *
     * @return the CashOrderQty field
     */
    public CashOrderQtyField cashOrderQty() {
        return cashOrderQty;
    }

    /**
     * TargetStrategy
     *
     * @return the TargetStrategy field
     */
    public TargetStrategyField targetStrategy() {
        return targetStrategy;
    }

    /**
     * StrategyID
     *
     * @return the StrategyId field
     */
    public StrategyIdField strategyId() {
        return strategyId;
    }

    /**
     * SelfTradePreventionMode
     *
     * @return the SelfTradePreventionMode field
     */
    public SelfTradePreventionModeField selfTradePreventionMode() {
        return selfTradePreventionMode;
    }

    /**
     * QuoteNotionalLimit
     *
     * @return the QuoteNotionalLimit field
     */
    public QuoteNotionalLimitField quoteNotionalLimit() {
        return quoteNotionalLimit;
    }

    /**
     * CancelClOrdID data struct
     *
     * @return the CancelClOrdId record
     */
    public CancelClOrdId cancelClOrdId() {
        return cancelClOrdId;
    }

    /**
     * OrigClOrdID data struct
     *
     * @return the OrigClOrdId record
     */
    public OrigClOrdId origClOrdId() {
        return origClOrdId;
    }

    /**
     * ClOrdID data struct
     *
     * @return the ClOrdId record
     */
    public ClOrdId clOrdId() {
        return clOrdId;
    }

    /**
     * Symbol data struct
     *
     * @return the Symbol record
     */
    public Symbol symbol() {
        return symbol;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + cancelClOrdId.byteLength() - CancelClOrdId.MINIMUM_BYTE_LENGTH + origClOrdId.byteLength() - OrigClOrdId.MINIMUM_BYTE_LENGTH + clOrdId.byteLength() - ClOrdId.MINIMUM_BYTE_LENGTH + symbol.byteLength() - Symbol.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!orderCancelRequestAndNewOrderSingleMode.parse(data, cursor)) {
            return false;
        }
        cursor += OrderCancelRequestAndNewOrderSingleModeField.BYTE_LENGTH;
        if (!orderRateLimitExceededMode.parse(data, cursor)) {
            return false;
        }
        cursor += OrderRateLimitExceededModeField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!cancelRestrictions.parse(data, cursor)) {
            return false;
        }
        cursor += CancelRestrictionsField.BYTE_LENGTH;
        if (!priceExponent.parse(data, cursor)) {
            return false;
        }
        cursor += PriceExponentField.BYTE_LENGTH;
        if (!qtyExponent.parse(data, cursor)) {
            return false;
        }
        cursor += QtyExponentField.BYTE_LENGTH;
        if (!orderQtyOptional.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyOptionalField.BYTE_LENGTH;
        if (!ordType.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeField.BYTE_LENGTH;
        if (!execInst.parse(data, cursor)) {
            return false;
        }
        cursor += ExecInstField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!triggerType.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerTypeField.BYTE_LENGTH;
        if (!triggerAction.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerActionField.BYTE_LENGTH;
        if (!triggerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerPriceField.BYTE_LENGTH;
        if (!triggerPriceType.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerPriceTypeField.BYTE_LENGTH;
        if (!triggerPriceDirection.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerPriceDirectionField.BYTE_LENGTH;
        if (!triggerTrailingDeltaBips.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerTrailingDeltaBipsField.BYTE_LENGTH;
        if (!pegOffsetValue.parse(data, cursor)) {
            return false;
        }
        cursor += PegOffsetValueField.BYTE_LENGTH;
        if (!pegPriceType.parse(data, cursor)) {
            return false;
        }
        cursor += PegPriceTypeField.BYTE_LENGTH;
        if (!pegMoveType.parse(data, cursor)) {
            return false;
        }
        cursor += PegMoveTypeField.BYTE_LENGTH;
        if (!pegOffsetType.parse(data, cursor)) {
            return false;
        }
        cursor += PegOffsetTypeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!maxFloor.parse(data, cursor)) {
            return false;
        }
        cursor += MaxFloorField.BYTE_LENGTH;
        if (!cashOrderQty.parse(data, cursor)) {
            return false;
        }
        cursor += CashOrderQtyField.BYTE_LENGTH;
        if (!targetStrategy.parse(data, cursor)) {
            return false;
        }
        cursor += TargetStrategyField.BYTE_LENGTH;
        if (!strategyId.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyIdField.BYTE_LENGTH;
        if (!selfTradePreventionMode.parse(data, cursor)) {
            return false;
        }
        cursor += SelfTradePreventionModeField.BYTE_LENGTH;
        if (!quoteNotionalLimit.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteNotionalLimitField.BYTE_LENGTH;
        if (!cancelClOrdId.parseFrom(data, cursor, end - 3)) {
            return false;
        }
        cursor += cancelClOrdId.byteLength();
        if (end - cursor < 3) {
            return false;
        }
        if (!origClOrdId.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += origClOrdId.byteLength();
        if (end - cursor < 2) {
            return false;
        }
        if (!clOrdId.parseFrom(data, cursor, end - 1)) {
            return false;
        }
        cursor += clOrdId.byteLength();
        if (end - cursor < 1) {
            return false;
        }
        if (!symbol.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += symbol.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = orderCancelRequestAndNewOrderSingleMode.encode(data, cursor);
        cursor = orderRateLimitExceededMode.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = cancelRestrictions.encode(data, cursor);
        cursor = priceExponent.encode(data, cursor);
        cursor = qtyExponent.encode(data, cursor);
        cursor = orderQtyOptional.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = execInst.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = triggerType.encode(data, cursor);
        cursor = triggerAction.encode(data, cursor);
        cursor = triggerPrice.encode(data, cursor);
        cursor = triggerPriceType.encode(data, cursor);
        cursor = triggerPriceDirection.encode(data, cursor);
        cursor = triggerTrailingDeltaBips.encode(data, cursor);
        cursor = pegOffsetValue.encode(data, cursor);
        cursor = pegPriceType.encode(data, cursor);
        cursor = pegMoveType.encode(data, cursor);
        cursor = pegOffsetType.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = maxFloor.encode(data, cursor);
        cursor = cashOrderQty.encode(data, cursor);
        cursor = targetStrategy.encode(data, cursor);
        cursor = strategyId.encode(data, cursor);
        cursor = selfTradePreventionMode.encode(data, cursor);
        cursor = quoteNotionalLimit.encode(data, cursor);
        cursor = cancelClOrdId.encode(data, cursor);
        cursor = origClOrdId.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        cancelClOrdId.clear();
        origClOrdId.clear();
        clOrdId.clear();
        symbol.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (field != cancelClOrdId.cancelClOrdIdLength() && field != origClOrdId.origClOrdIdLength() && field != clOrdId.clOrdIdLength() && field != symbol.symbolLength() && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != cancelClOrdId.cancelClOrdIdLength() && field != origClOrdId.origClOrdIdLength() && field != clOrdId.clOrdIdLength() && field != symbol.symbolLength() && !field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "OrderCancelRequestAndNewOrderSingleMode" -> Optional.of(orderCancelRequestAndNewOrderSingleMode);
            case "OrderRateLimitExceededMode" -> Optional.of(orderRateLimitExceededMode);
            case "OrderId" -> Optional.of(orderId);
            case "CancelRestrictions" -> Optional.of(cancelRestrictions);
            case "PriceExponent" -> Optional.of(priceExponent);
            case "QtyExponent" -> Optional.of(qtyExponent);
            case "OrderQtyOptional" -> Optional.of(orderQtyOptional);
            case "OrdType" -> Optional.of(ordType);
            case "ExecInst" -> Optional.of(execInst);
            case "Price" -> Optional.of(price);
            case "TriggerType" -> Optional.of(triggerType);
            case "TriggerAction" -> Optional.of(triggerAction);
            case "TriggerPrice" -> Optional.of(triggerPrice);
            case "TriggerPriceType" -> Optional.of(triggerPriceType);
            case "TriggerPriceDirection" -> Optional.of(triggerPriceDirection);
            case "TriggerTrailingDeltaBips" -> Optional.of(triggerTrailingDeltaBips);
            case "PegOffsetValue" -> Optional.of(pegOffsetValue);
            case "PegPriceType" -> Optional.of(pegPriceType);
            case "PegMoveType" -> Optional.of(pegMoveType);
            case "PegOffsetType" -> Optional.of(pegOffsetType);
            case "Side" -> Optional.of(side);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "MaxFloor" -> Optional.of(maxFloor);
            case "CashOrderQty" -> Optional.of(cashOrderQty);
            case "TargetStrategy" -> Optional.of(targetStrategy);
            case "StrategyId" -> Optional.of(strategyId);
            case "SelfTradePreventionMode" -> Optional.of(selfTradePreventionMode);
            case "QuoteNotionalLimit" -> Optional.of(quoteNotionalLimit);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderCancelRequestAndNewOrderSingleMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderCancelRequestAndNewOrderSingleMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
