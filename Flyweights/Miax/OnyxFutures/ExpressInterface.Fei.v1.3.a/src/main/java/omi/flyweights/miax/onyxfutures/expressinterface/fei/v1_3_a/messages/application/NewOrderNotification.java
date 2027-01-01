package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.messages.application;

import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums.CtiCode;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums.CustomerOrderHandlingInstruction;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums.OrderType;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums.TimeInForce;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Codec;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Flyweight;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Message;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.TextView;

/**
 * Represents the NewOrderNotification message from the ExpressInterface protocol.
 *
 * <p>
 * published whenever New Order Request is accepted by MIAX Futures Onyx
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Notification";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 190;

    /**
     * Where {@link #matchingEngineTime()} starts, from the message's start.
     */
    public static final int MATCHING_ENGINE_TIME_OFFSET = 0;

    /**
     * Where {@link #mpId()} starts, from the message's start.
     */
    public static final int MP_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 13;

    /**
     * Where {@link #clientSendTime()} starts, from the message's start.
     */
    public static final int CLIENT_SEND_TIME_OFFSET = 21;

    /**
     * Where {@link #operatorId()} starts, from the message's start.
     */
    public static final int OPERATOR_ID_OFFSET = 29;

    /**
     * Where {@link #operatorLocation()} starts, from the message's start.
     */
    public static final int OPERATOR_LOCATION_OFFSET = 47;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 53;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 69;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 89;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 93;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #stopOrderTriggerPrice()} starts, from the message's start.
     */
    public static final int STOP_ORDER_TRIGGER_PRICE_OFFSET = 101;

    /**
     * The decimal places of {@link #stopOrderTriggerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_ORDER_TRIGGER_PRICE_DECIMALS = 9;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 109;

    /**
     * Where {@link #orderInstructions()} starts, from the message's start.
     */
    public static final int ORDER_INSTRUCTIONS_OFFSET = 113;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 115;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 116;

    /**
     * Where {@link #selfTradeProtection()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PROTECTION_OFFSET = 117;

    /**
     * Where {@link #selfTradeProtectionGroup()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PROTECTION_GROUP_OFFSET = 118;

    /**
     * Where {@link #purgeGroup()} starts, from the message's start.
     */
    public static final int PURGE_GROUP_OFFSET = 120;

    /**
     * Where {@link #customerOrderHandlingInstruction()} starts, from the message's start.
     */
    public static final int CUSTOMER_ORDER_HANDLING_INSTRUCTION_OFFSET = 121;

    /**
     * Where {@link #additionalOrderIndicators()} starts, from the message's start.
     */
    public static final int ADDITIONAL_ORDER_INDICATORS_OFFSET = 122;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 123;

    /**
     * Where {@link #orderExpiryDate()} starts, from the message's start.
     */
    public static final int ORDER_EXPIRY_DATE_OFFSET = 127;

    /**
     * Where {@link #tradingCollarDollarValue()} starts, from the message's start.
     */
    public static final int TRADING_COLLAR_DOLLAR_VALUE_OFFSET = 129;

    /**
     * The decimal places of {@link #tradingCollarDollarValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADING_COLLAR_DOLLAR_VALUE_DECIMALS = 9;

    /**
     * Where {@link #ctiCode()} starts, from the message's start.
     */
    public static final int CTI_CODE_OFFSET = 137;

    /**
     * Where {@link #textMemo()} starts, from the message's start.
     */
    public static final int TEXT_MEMO_OFFSET = 138;

    /**
     * Where {@link #maxFloorQty()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_QTY_OFFSET = 158;

    /**
     * Where {@link #displayRangeQty()} starts, from the message's start.
     */
    public static final int DISPLAY_RANGE_QTY_OFFSET = 162;

    private final TextView mpIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView operatorIdView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView operatorLocationView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView selfTradeProtectionGroupView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView textMemoView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderNotification() {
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
     * Five character MPID of the Firm whose order is sent
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpId() {
        return mpIdView.wrap(buffer, offset + MP_ID_OFFSET);
    }

    /**
     * Five character MPID of the Firm whose order is sent
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MP_ID_OFFSET);
    }

    /**
     * Exchange assigned unique order ID when order is accepted.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Firm’s send time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long clientSendTime() {
        return Codec.getLongLE(buffer, offset + CLIENT_SEND_TIME_OFFSET);
    }

    /**
     * This must contain a 2 to 18 character Operator.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView operatorId() {
        return operatorIdView.wrap(buffer, offset + OPERATOR_ID_OFFSET);
    }

    /**
     * The location associated with Operator ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView operatorLocation() {
        return operatorLocationView.wrap(buffer, offset + OPERATOR_LOCATION_OFFSET);
    }

    /**
     * The location associated with Operator ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long operatorLocationRaw() {
        return Codec.getUnsigned6BE(buffer, offset + OPERATOR_LOCATION_OFFSET);
    }

    /**
     * Customer ID defined by the firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Firm specified unique order ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Instrument ID mapped to a given Instrument assigned by MIAX Futures Onyx
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Stop Order Trigger Price. This field is ignored for order types 1 (Limit Order), 3 (Market Order), 5 (Market Order with Protection), and 6 (Market-Limit Order).
     *
     * @return the raw integer, the value times ten to the power of STOP_ORDER_TRIGGER_PRICE_DECIMALS
     */
    public long stopOrderTriggerPrice() {
        return Codec.getLongLE(buffer, offset + STOP_ORDER_TRIGGER_PRICE_OFFSET);
    }

    /**
     * Number of contracts to buy/sell.
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Instructions
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderInstructions() {
        return Codec.getShortLE(buffer, offset + ORDER_INSTRUCTIONS_OFFSET);
    }

    /**
     * Side
     *
     * @return bit 0 of {@link #orderInstructions()}
     */
    public boolean orderInstructionsSide() {
        return (orderInstructions() & 1L) != 0L;
    }

    /**
     * Reserve Order Replenishment Timing Instruction. This field must be set to 0 if order is not a Reserve Order.
     *
     * @return bit 1 of {@link #orderInstructions()}
     */
    public boolean orderInstructionsReserveOrderReplenishmentTimingInstruction() {
        return ((orderInstructions() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 2 through 15 of {@link #orderInstructions()}
     */
    public int orderInstructionsUnused() {
        return (int) ((orderInstructions() >>> 2) & 0x3FFFL);
    }

    /**
     * Time in Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in Force
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Order Type
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Order Type
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Self Trade Protection
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte selfTradeProtection() {
        return buffer.getByte(offset + SELF_TRADE_PROTECTION_OFFSET);
    }

    /**
     * Self Trade Protection Level
     *
     * @return bits 0 through 2 of {@link #selfTradeProtection()}
     */
    public int selfTradeProtectionSelfTradeProtectionLevel() {
        return (int) (selfTradeProtection() & 0x7L);
    }

    /**
     * Self Trade Protection Instruction
     *
     * @return bits 3 through 5 of {@link #selfTradeProtection()}
     */
    public int selfTradeProtectionSelfTradeProtectionInstruction() {
        return (int) ((selfTradeProtection() >>> 3) & 0x7L);
    }

    /**
     * Reserved for future use
     *
     * @return bits 6 through 7 of {@link #selfTradeProtection()}
     */
    public int selfTradeProtectionUnused() {
        return (int) ((selfTradeProtection() >>> 6) & 0x3L);
    }

    /**
     * Customer specified protection group, if empty string, group is not specified
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView selfTradeProtectionGroup() {
        return selfTradeProtectionGroupView.wrap(buffer, offset + SELF_TRADE_PROTECTION_GROUP_OFFSET);
    }

    /**
     * Customer specified protection group, if empty string, group is not specified
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long selfTradeProtectionGroupRaw() {
        return (Codec.getShortBE(buffer, offset + SELF_TRADE_PROTECTION_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Customer specified purge group
     *
     * @return the character
     */
    public char purgeGroup() {
        return (char) (buffer.getByte(offset + PURGE_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Customer Order Handling Instruction:
     *
     * @return the value, or null when the protocol declares none for {@link #customerOrderHandlingInstructionRaw()}
     */
    public CustomerOrderHandlingInstruction customerOrderHandlingInstruction() {
        return CustomerOrderHandlingInstruction.get(customerOrderHandlingInstructionRaw());
    }

    /**
     * Customer Order Handling Instruction:
     *
     * @return the value as it was sent
     */
    public char customerOrderHandlingInstructionRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_ORDER_HANDLING_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Additional Order Indicators Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte additionalOrderIndicators() {
        return buffer.getByte(offset + ADDITIONAL_ORDER_INDICATORS_OFFSET);
    }

    /**
     * Customer of Firm Designation
     *
     * @return bit 0 of {@link #additionalOrderIndicators()}
     */
    public boolean additionalOrderIndicatorsCustomerOfFirmDesignation() {
        return (additionalOrderIndicators() & 1L) != 0L;
    }

    /**
     * Manual Order Indicator
     *
     * @return bit 1 of {@link #additionalOrderIndicators()}
     */
    public boolean additionalOrderIndicatorsManualOrderIndicator() {
        return ((additionalOrderIndicators() >>> 1) & 1L) != 0L;
    }

    /**
     * Open Close position Indicator
     *
     * @return bit 2 of {@link #additionalOrderIndicators()}
     */
    public boolean additionalOrderIndicatorsOpenClosePositionIndicator() {
        return ((additionalOrderIndicators() >>> 2) & 1L) != 0L;
    }

    /**
     * Side Clearing Trade Price Type
     *
     * @return bit 3 of {@link #additionalOrderIndicators()}
     */
    public boolean additionalOrderIndicatorsSideClearingTradePriceType() {
        return ((additionalOrderIndicators() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 4 through 7 of {@link #additionalOrderIndicators()}
     */
    public int additionalOrderIndicatorsUnused() {
        return (int) ((additionalOrderIndicators() >>> 4) & 0xFL);
    }

    /**
     * Minimum fill quantity
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * GTD Order Expiry date, set to zero for all other tifs
     *
     * @return the value
     */
    public int orderExpiryDate() {
        return Codec.getShortLE(buffer, offset + ORDER_EXPIRY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Custom Dollar Value Trading Collar Protection
     *
     * @return the raw integer, the value times ten to the power of TRADING_COLLAR_DOLLAR_VALUE_DECIMALS
     */
    public long tradingCollarDollarValue() {
        return Codec.getLongLE(buffer, offset + TRADING_COLLAR_DOLLAR_VALUE_OFFSET);
    }

    /**
     * CTI Code values
     *
     * @return the value, or null when the protocol declares none for {@link #ctiCodeRaw()}
     */
    public CtiCode ctiCode() {
        return CtiCode.get(ctiCodeRaw());
    }

    /**
     * CTI Code values
     *
     * @return the value as it was sent
     */
    public char ctiCodeRaw() {
        return (char) (buffer.getByte(offset + CTI_CODE_OFFSET) & 0xFF);
    }

    /**
     * Clearing Text Memo
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView textMemo() {
        return textMemoView.wrap(buffer, offset + TEXT_MEMO_OFFSET);
    }

    /**
     * Number of shares of the order to display. The balance is reserve. Must be &gt; 0 to be a Reserve order. If not a Reserve order, must be set to zero.
     *
     * @return the value
     */
    public long maxFloorQty() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used for random replenishment of Reserve orders. Must be less than MaxFloor Qty. Must be set to zero to disable random replenishment or when the order is not Reserve.
     *
     * @return the value
     */
    public long displayRangeQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_RANGE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchingEngineTime=").append(matchingEngineTime());
        builder.append(", mpId=").append(mpId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clientSendTime=").append(clientSendTime());
        builder.append(", operatorId=").append(operatorId());
        builder.append(", operatorLocation=").append(operatorLocation());
        builder.append(", account=").append(account());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", price=").append(price());
        builder.append(", stopOrderTriggerPrice=").append(stopOrderTriggerPrice());
        builder.append(", size=").append(size());
        builder.append(", orderInstructions=").append(orderInstructions());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", selfTradeProtection=").append(selfTradeProtection());
        builder.append(", selfTradeProtectionGroup=").append(selfTradeProtectionGroup());
        builder.append(", purgeGroup=").append(purgeGroup());
        CustomerOrderHandlingInstruction customerOrderHandlingInstruction = customerOrderHandlingInstruction();
        if (customerOrderHandlingInstruction == null) {
            builder.append(", customerOrderHandlingInstruction=").append(customerOrderHandlingInstructionRaw());
        }
        else {
            builder.append(", customerOrderHandlingInstruction=").append(customerOrderHandlingInstruction.name());
        }
        builder.append(", additionalOrderIndicators=").append(additionalOrderIndicators());
        builder.append(", minQty=").append(minQty());
        builder.append(", orderExpiryDate=").append(orderExpiryDate());
        builder.append(", tradingCollarDollarValue=").append(tradingCollarDollarValue());
        CtiCode ctiCode = ctiCode();
        if (ctiCode == null) {
            builder.append(", ctiCode=").append(ctiCodeRaw());
        }
        else {
            builder.append(", ctiCode=").append(ctiCode.name());
        }
        builder.append(", textMemo=").append(textMemo());
        builder.append(", maxFloorQty=").append(maxFloorQty());
        builder.append(", displayRangeQty=").append(displayRangeQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
