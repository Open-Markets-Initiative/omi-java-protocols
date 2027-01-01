package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.messages.application;

import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums.CustomerOrderHandlingInstruction;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Codec;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Flyweight;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Message;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.TextView;

/**
 * Represents the ModifyOrderNotification message from the ExpressInterface protocol.
 *
 * <p>
 * published whenever a Modify Order Request is accepted by MIAX Futures Onyx
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Notification";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 160;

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
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 29;

    /**
     * Where {@link #operatorId()} starts, from the message's start.
     */
    public static final int OPERATOR_ID_OFFSET = 33;

    /**
     * Where {@link #operatorLocation()} starts, from the message's start.
     */
    public static final int OPERATOR_LOCATION_OFFSET = 51;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 57;

    /**
     * Where {@link #originalClientOrderId()} starts, from the message's start.
     */
    public static final int ORIGINAL_CLIENT_ORDER_ID_OFFSET = 77;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 97;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 101;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #stopOrderTriggerPrice()} starts, from the message's start.
     */
    public static final int STOP_ORDER_TRIGGER_PRICE_OFFSET = 109;

    /**
     * The decimal places of {@link #stopOrderTriggerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_ORDER_TRIGGER_PRICE_DECIMALS = 9;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 117;

    /**
     * Where {@link #orderExpiryDate()} starts, from the message's start.
     */
    public static final int ORDER_EXPIRY_DATE_OFFSET = 121;

    /**
     * Where {@link #selfTradeProtectionGroup()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PROTECTION_GROUP_OFFSET = 123;

    /**
     * Where {@link #purgeGroup()} starts, from the message's start.
     */
    public static final int PURGE_GROUP_OFFSET = 125;

    /**
     * Where {@link #customerOrderHandlingInstruction()} starts, from the message's start.
     */
    public static final int CUSTOMER_ORDER_HANDLING_INSTRUCTION_OFFSET = 126;

    /**
     * Where {@link #additionalOrderIndicators()} starts, from the message's start.
     */
    public static final int ADDITIONAL_ORDER_INDICATORS_OFFSET = 127;

    /**
     * Where {@link #maxFloorQty()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_QTY_OFFSET = 128;

    private final TextView mpIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView operatorIdView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView operatorLocationView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView originalClientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView selfTradeProtectionGroupView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderNotification() {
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
     * Size of the order that is still open
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * Target Client Order ID that is being modified
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalClientOrderId() {
        return originalClientOrderIdView.wrap(buffer, offset + ORIGINAL_CLIENT_ORDER_ID_OFFSET);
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
     * GTD Order Expiry date, set to zero for all other tifs
     *
     * @return the value
     */
    public int orderExpiryDate() {
        return Codec.getShortLE(buffer, offset + ORDER_EXPIRY_DATE_OFFSET) & 0xFFFF;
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
     * Number of shares of the order to display. The balance is reserve. Must be &gt; 0 to be a Reserve order. If not a Reserve order, must be set to zero.
     *
     * @return the value
     */
    public long maxFloorQty() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchingEngineTime=").append(matchingEngineTime());
        builder.append(", mpId=").append(mpId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clientSendTime=").append(clientSendTime());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", operatorId=").append(operatorId());
        builder.append(", operatorLocation=").append(operatorLocation());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", originalClientOrderId=").append(originalClientOrderId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", price=").append(price());
        builder.append(", stopOrderTriggerPrice=").append(stopOrderTriggerPrice());
        builder.append(", size=").append(size());
        builder.append(", orderExpiryDate=").append(orderExpiryDate());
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
        builder.append(", maxFloorQty=").append(maxFloorQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
