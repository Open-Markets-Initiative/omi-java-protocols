package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.AccountField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.AdditionalOrderIndicatorsField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.ClientOrderIdField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.ClientSendTimeField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.CtiCodeField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.CustomerOrderHandlingInstructionField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.DisplayRangeQtyField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.InstrumentIdField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.MaxFloorQtyField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.MinQtyField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.MpIdField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.OperatorIdField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.OperatorLocationField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.OrderExpiryDateField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.OrderInstructionsField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.OrderTypeField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.PriceField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.PurgeGroupField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.SelfTradeProtectionField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.SelfTradeProtectionGroupField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.SizeField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.StopOrderTriggerPriceField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.TextMemoField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.TimeInForceField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields.TradingCollarDollarValueField;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Field;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Message;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.types.PrintOptions;

/**
 * Represents the NewOrderRequestMessage message from the ExpressInterface protocol.
 *
 * <p>use this format to send a single New Order Request</p>
 */
public final class NewOrderRequestMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 174;

    /**
     * This message's declared name.
     */
    public static final String NAME = "New Order Request Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 150, 24 };

    /**
     * Firm’s send time
     */
    private final ClientSendTimeField clientSendTime = new ClientSendTimeField();

    /**
     * Five character MPID of the Firm whose order is sent
     */
    private final MpIdField mpId = new MpIdField();

    /**
     * This must contain a 2 to 18 character Operator.
     */
    private final OperatorIdField operatorId = new OperatorIdField();

    /**
     * The location associated with Operator ID
     */
    private final OperatorLocationField operatorLocation = new OperatorLocationField();

    /**
     * Customer ID defined by the firm
     */
    private final AccountField account = new AccountField();

    /**
     * Firm specified unique order ID
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * Instrument ID mapped to a given Instrument assigned by MIAX Futures Onyx
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Limit price of the order
     */
    private final PriceField price = new PriceField();

    /**
     * Stop Order Trigger Price. This field is ignored for order types 1 (Limit Order), 3 (Market Order), 5 (Market Order with Protection), and 6 (Market-Limit Order).
     */
    private final StopOrderTriggerPriceField stopOrderTriggerPrice = new StopOrderTriggerPriceField();

    /**
     * Number of contracts to buy/sell.
     */
    private final SizeField size = new SizeField();

    /**
     * Order Instructions
     */
    private final OrderInstructionsField orderInstructions = new OrderInstructionsField();

    /**
     * Time in Force
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Order Type
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Self Trade Protection
     */
    private final SelfTradeProtectionField selfTradeProtection = new SelfTradeProtectionField();

    /**
     * Customer specified protection group, if empty string, group is not specified
     */
    private final SelfTradeProtectionGroupField selfTradeProtectionGroup = new SelfTradeProtectionGroupField();

    /**
     * Customer specified purge group
     */
    private final PurgeGroupField purgeGroup = new PurgeGroupField();

    /**
     * Customer Order Handling Instruction:
     */
    private final CustomerOrderHandlingInstructionField customerOrderHandlingInstruction = new CustomerOrderHandlingInstructionField();

    /**
     * Additional Order Indicators Flags
     */
    private final AdditionalOrderIndicatorsField additionalOrderIndicators = new AdditionalOrderIndicatorsField();

    /**
     * Minimum fill quantity
     */
    private final MinQtyField minQty = new MinQtyField();

    /**
     * GTD Order Expiry date, set to zero for all other tifs
     */
    private final OrderExpiryDateField orderExpiryDate = new OrderExpiryDateField();

    /**
     * Custom Dollar Value Trading Collar Protection
     */
    private final TradingCollarDollarValueField tradingCollarDollarValue = new TradingCollarDollarValueField();

    /**
     * CTI Code values
     */
    private final CtiCodeField ctiCode = new CtiCodeField();

    /**
     * Clearing Text Memo
     */
    private final TextMemoField textMemo = new TextMemoField();

    /**
     * Number of shares of the order to display. The balance is reserve. Must be &gt; 0 to be a Reserve order. If not a Reserve order, must be set to zero.
     */
    private final MaxFloorQtyField maxFloorQty = new MaxFloorQtyField();

    /**
     * Used for random replenishment of Reserve orders. Must be less than MaxFloor Qty. Must be set to zero to disable random replenishment or when the order is not Reserve.
     */
    private final DisplayRangeQtyField displayRangeQty = new DisplayRangeQtyField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientSendTime, mpId, operatorId, operatorLocation, account, clientOrderId, instrumentId, price, stopOrderTriggerPrice, size, orderInstructions, timeInForce, orderType, selfTradeProtection, selfTradeProtectionGroup, purgeGroup, customerOrderHandlingInstruction, additionalOrderIndicators, minQty, orderExpiryDate, tradingCollarDollarValue, ctiCode, textMemo, maxFloorQty, displayRangeQty);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Firm’s send time
     *
     * @return the ClientSendTime field
     */
    public ClientSendTimeField clientSendTime() {
        return clientSendTime;
    }

    /**
     * Five character MPID of the Firm whose order is sent
     *
     * @return the MpId field
     */
    public MpIdField mpId() {
        return mpId;
    }

    /**
     * This must contain a 2 to 18 character Operator.
     *
     * @return the OperatorId field
     */
    public OperatorIdField operatorId() {
        return operatorId;
    }

    /**
     * The location associated with Operator ID
     *
     * @return the OperatorLocation field
     */
    public OperatorLocationField operatorLocation() {
        return operatorLocation;
    }

    /**
     * Customer ID defined by the firm
     *
     * @return the Account field
     */
    public AccountField account() {
        return account;
    }

    /**
     * Firm specified unique order ID
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * Instrument ID mapped to a given Instrument assigned by MIAX Futures Onyx
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Limit price of the order
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Stop Order Trigger Price. This field is ignored for order types 1 (Limit Order), 3 (Market Order), 5 (Market Order with Protection), and 6 (Market-Limit Order).
     *
     * @return the StopOrderTriggerPrice field
     */
    public StopOrderTriggerPriceField stopOrderTriggerPrice() {
        return stopOrderTriggerPrice;
    }

    /**
     * Number of contracts to buy/sell.
     *
     * @return the Size field
     */
    public SizeField size() {
        return size;
    }

    /**
     * Order Instructions
     *
     * @return the OrderInstructions field
     */
    public OrderInstructionsField orderInstructions() {
        return orderInstructions;
    }

    /**
     * Time in Force
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * Order Type
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * Self Trade Protection
     *
     * @return the SelfTradeProtection field
     */
    public SelfTradeProtectionField selfTradeProtection() {
        return selfTradeProtection;
    }

    /**
     * Customer specified protection group, if empty string, group is not specified
     *
     * @return the SelfTradeProtectionGroup field
     */
    public SelfTradeProtectionGroupField selfTradeProtectionGroup() {
        return selfTradeProtectionGroup;
    }

    /**
     * Customer specified purge group
     *
     * @return the PurgeGroup field
     */
    public PurgeGroupField purgeGroup() {
        return purgeGroup;
    }

    /**
     * Customer Order Handling Instruction:
     *
     * @return the CustomerOrderHandlingInstruction field
     */
    public CustomerOrderHandlingInstructionField customerOrderHandlingInstruction() {
        return customerOrderHandlingInstruction;
    }

    /**
     * Additional Order Indicators Flags
     *
     * @return the AdditionalOrderIndicators field
     */
    public AdditionalOrderIndicatorsField additionalOrderIndicators() {
        return additionalOrderIndicators;
    }

    /**
     * Minimum fill quantity
     *
     * @return the MinQty field
     */
    public MinQtyField minQty() {
        return minQty;
    }

    /**
     * GTD Order Expiry date, set to zero for all other tifs
     *
     * @return the OrderExpiryDate field
     */
    public OrderExpiryDateField orderExpiryDate() {
        return orderExpiryDate;
    }

    /**
     * Custom Dollar Value Trading Collar Protection
     *
     * @return the TradingCollarDollarValue field
     */
    public TradingCollarDollarValueField tradingCollarDollarValue() {
        return tradingCollarDollarValue;
    }

    /**
     * CTI Code values
     *
     * @return the CtiCode field
     */
    public CtiCodeField ctiCode() {
        return ctiCode;
    }

    /**
     * Clearing Text Memo
     *
     * @return the TextMemo field
     */
    public TextMemoField textMemo() {
        return textMemo;
    }

    /**
     * Number of shares of the order to display. The balance is reserve. Must be &gt; 0 to be a Reserve order. If not a Reserve order, must be set to zero.
     *
     * @return the MaxFloorQty field
     */
    public MaxFloorQtyField maxFloorQty() {
        return maxFloorQty;
    }

    /**
     * Used for random replenishment of Reserve orders. Must be less than MaxFloor Qty. Must be set to zero to disable random replenishment or when the order is not Reserve.
     *
     * @return the DisplayRangeQty field
     */
    public DisplayRangeQtyField displayRangeQty() {
        return displayRangeQty;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(clientSendTime.value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!clientSendTime.parse(data, cursor)) {
            return false;
        }
        cursor += ClientSendTimeField.BYTE_LENGTH;
        if (!mpId.parse(data, cursor)) {
            return false;
        }
        cursor += MpIdField.BYTE_LENGTH;
        if (!operatorId.parse(data, cursor)) {
            return false;
        }
        cursor += OperatorIdField.BYTE_LENGTH;
        if (!operatorLocation.parse(data, cursor)) {
            return false;
        }
        cursor += OperatorLocationField.BYTE_LENGTH;
        if (!account.parse(data, cursor)) {
            return false;
        }
        cursor += AccountField.BYTE_LENGTH;
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!stopOrderTriggerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += StopOrderTriggerPriceField.BYTE_LENGTH;
        if (!size.parse(data, cursor)) {
            return false;
        }
        cursor += SizeField.BYTE_LENGTH;
        if (!orderInstructions.parse(data, cursor)) {
            return false;
        }
        cursor += OrderInstructionsField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!selfTradeProtection.parse(data, cursor)) {
            return false;
        }
        cursor += SelfTradeProtectionField.BYTE_LENGTH;
        if (!selfTradeProtectionGroup.parse(data, cursor)) {
            return false;
        }
        cursor += SelfTradeProtectionGroupField.BYTE_LENGTH;
        if (!purgeGroup.parse(data, cursor)) {
            return false;
        }
        cursor += PurgeGroupField.BYTE_LENGTH;
        if (!customerOrderHandlingInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += CustomerOrderHandlingInstructionField.BYTE_LENGTH;
        if (!additionalOrderIndicators.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalOrderIndicatorsField.BYTE_LENGTH;
        if (!minQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinQtyField.BYTE_LENGTH;
        if (!orderExpiryDate.parse(data, cursor)) {
            return false;
        }
        cursor += OrderExpiryDateField.BYTE_LENGTH;
        if (!tradingCollarDollarValue.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCollarDollarValueField.BYTE_LENGTH;
        if (!ctiCode.parse(data, cursor)) {
            return false;
        }
        cursor += CtiCodeField.BYTE_LENGTH;
        if (!textMemo.parse(data, cursor)) {
            return false;
        }
        cursor += TextMemoField.BYTE_LENGTH;
        if (!maxFloorQty.parse(data, cursor)) {
            return false;
        }
        cursor += MaxFloorQtyField.BYTE_LENGTH;
        if (!displayRangeQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayRangeQtyField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clientSendTime.encode(data, cursor);
        cursor = mpId.encode(data, cursor);
        cursor = operatorId.encode(data, cursor);
        cursor = operatorLocation.encode(data, cursor);
        cursor = account.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = stopOrderTriggerPrice.encode(data, cursor);
        cursor = size.encode(data, cursor);
        cursor = orderInstructions.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = selfTradeProtection.encode(data, cursor);
        cursor = selfTradeProtectionGroup.encode(data, cursor);
        cursor = purgeGroup.encode(data, cursor);
        cursor = customerOrderHandlingInstruction.encode(data, cursor);
        cursor = additionalOrderIndicators.encode(data, cursor);
        cursor = minQty.encode(data, cursor);
        cursor = orderExpiryDate.encode(data, cursor);
        cursor = tradingCollarDollarValue.encode(data, cursor);
        cursor = ctiCode.encode(data, cursor);
        cursor = textMemo.encode(data, cursor);
        cursor = maxFloorQty.encode(data, cursor);
        cursor = displayRangeQty.encode(data, cursor);
        if (buffer != null && buffer.length >= 174) {
            System.arraycopy(buffer, 150, data, cursor, 24); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 24, (byte) 0); // padding
        }
        cursor += 24;
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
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
            case "ClientSendTime" -> Optional.of(clientSendTime);
            case "MpId" -> Optional.of(mpId);
            case "OperatorId" -> Optional.of(operatorId);
            case "OperatorLocation" -> Optional.of(operatorLocation);
            case "Account" -> Optional.of(account);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "Price" -> Optional.of(price);
            case "StopOrderTriggerPrice" -> Optional.of(stopOrderTriggerPrice);
            case "Size" -> Optional.of(size);
            case "OrderInstructions" -> Optional.of(orderInstructions);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "OrderType" -> Optional.of(orderType);
            case "SelfTradeProtection" -> Optional.of(selfTradeProtection);
            case "SelfTradeProtectionGroup" -> Optional.of(selfTradeProtectionGroup);
            case "PurgeGroup" -> Optional.of(purgeGroup);
            case "CustomerOrderHandlingInstruction" -> Optional.of(customerOrderHandlingInstruction);
            case "AdditionalOrderIndicators" -> Optional.of(additionalOrderIndicators);
            case "MinQty" -> Optional.of(minQty);
            case "OrderExpiryDate" -> Optional.of(orderExpiryDate);
            case "TradingCollarDollarValue" -> Optional.of(tradingCollarDollarValue);
            case "CtiCode" -> Optional.of(ctiCode);
            case "TextMemo" -> Optional.of(textMemo);
            case "MaxFloorQty" -> Optional.of(maxFloorQty);
            case "DisplayRangeQty" -> Optional.of(displayRangeQty);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NewOrderRequestMessage message)) {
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
        if (!(other instanceof NewOrderRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
