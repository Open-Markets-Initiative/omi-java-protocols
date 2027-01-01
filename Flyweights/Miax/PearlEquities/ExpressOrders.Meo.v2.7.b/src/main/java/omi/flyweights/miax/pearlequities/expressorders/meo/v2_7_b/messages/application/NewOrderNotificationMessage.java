package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.messages.application;

import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.Capacity;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.OrderType;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.OriginalOrderCapacity;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.PriceSlidingAndRepriceFrequency;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.TimeInForce;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.Codec;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.Flyweight;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.Message;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.TextView;

/**
 * Represents the NewOrderNotificationMessage message from the ExpressOrders protocol.
 *
 * <p>
 * This message is published whenever New Order Request is accepted by MIAX Pearl Equities exchange
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 137;

    /**
     * Where {@link #matchingEngineTime()} starts, from the message's start.
     */
    public static final int MATCHING_ENGINE_TIME_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 40;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 44;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 52;

    /**
     * Where {@link #newOrderInstructions()} starts, from the message's start.
     */
    public static final int NEW_ORDER_INSTRUCTIONS_OFFSET = 56;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 58;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 59;

    /**
     * Where {@link #priceSlidingAndRepriceFrequency()} starts, from the message's start.
     */
    public static final int PRICE_SLIDING_AND_REPRICE_FREQUENCY_OFFSET = 60;

    /**
     * Where {@link #selfTradeProtection()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PROTECTION_OFFSET = 61;

    /**
     * Where {@link #selfTradeProtectionGroup()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PROTECTION_GROUP_OFFSET = 62;

    /**
     * Where {@link #routing()} starts, from the message's start.
     */
    public static final int ROUTING_OFFSET = 63;

    /**
     * Where {@link #tradingCollarDollarValue()} starts, from the message's start.
     */
    public static final int TRADING_COLLAR_DOLLAR_VALUE_OFFSET = 64;

    /**
     * The decimal places of {@link #tradingCollarDollarValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADING_COLLAR_DOLLAR_VALUE_DECIMALS = 6;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 72;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 73;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 89;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 93;

    /**
     * Where {@link #maxFloorQty()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_QTY_OFFSET = 97;

    /**
     * Where {@link #displayRangeQty()} starts, from the message's start.
     */
    public static final int DISPLAY_RANGE_QTY_OFFSET = 101;

    /**
     * Where {@link #pegOffset()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_OFFSET = 105;

    /**
     * The decimal places of {@link #pegOffset()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_OFFSET_DECIMALS = 6;

    /**
     * Where {@link #locateAccount()} starts, from the message's start.
     */
    public static final int LOCATE_ACCOUNT_OFFSET = 113;

    /**
     * Where {@link #purgeGroup()} starts, from the message's start.
     */
    public static final int PURGE_GROUP_OFFSET = 117;

    /**
     * Where {@link #originalOrderCapacity()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_CAPACITY_OFFSET = 118;

    /**
     * Where {@link #orderExpiryTime()} starts, from the message's start.
     */
    public static final int ORDER_EXPIRY_TIME_OFFSET = 119;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView locateAccountView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderNotificationMessage() {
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
     * Exchanged assigned unique order ID when order is accepted
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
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
     * Symbol ID mapped to a given symbol
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Number of shares to buy/sell
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * New Order Instructions
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short newOrderInstructions() {
        return Codec.getShortLE(buffer, offset + NEW_ORDER_INSTRUCTIONS_OFFSET);
    }

    /**
     * Side
     *
     * @return bit 0 of {@link #newOrderInstructions()}
     */
    public boolean newOrderInstructionsSide() {
        return (newOrderInstructions() & 1L) != 0L;
    }

    /**
     * Short Sale Indicator
     *
     * @return bits 1 through 2 of {@link #newOrderInstructions()}
     */
    public int newOrderInstructionsShortSaleIndicator() {
        return (int) ((newOrderInstructions() >>> 1) & 0x3L);
    }

    /**
     * Displayed
     *
     * @return bit 3 of {@link #newOrderInstructions()}
     */
    public boolean newOrderInstructionsDisplayed() {
        return ((newOrderInstructions() >>> 3) & 1L) != 0L;
    }

    /**
     * PostOnly
     *
     * @return bit 4 of {@link #newOrderInstructions()}
     */
    public boolean newOrderInstructionsPostOnly() {
        return ((newOrderInstructions() >>> 4) & 1L) != 0L;
    }

    /**
     * Locate Required
     *
     * @return bit 5 of {@link #newOrderInstructions()}
     */
    public boolean newOrderInstructionsLocateRequired() {
        return ((newOrderInstructions() >>> 5) & 1L) != 0L;
    }

    /**
     * ISO
     *
     * @return bit 6 of {@link #newOrderInstructions()}
     */
    public boolean newOrderInstructionsIso() {
        return ((newOrderInstructions() >>> 6) & 1L) != 0L;
    }

    /**
     * Retail Order
     *
     * @return bit 7 of {@link #newOrderInstructions()}
     */
    public boolean newOrderInstructionsRetailOrder() {
        return ((newOrderInstructions() >>> 7) & 1L) != 0L;
    }

    /**
     * Attributable Order
     *
     * @return bits 8 through 9 of {@link #newOrderInstructions()}
     */
    public int newOrderInstructionsAttributableOrder() {
        return (int) ((newOrderInstructions() >>> 8) & 0x3L);
    }

    /**
     * MinQty Exec Type
     *
     * @return bits 10 through 11 of {@link #newOrderInstructions()}
     */
    public int newOrderInstructionsMinQtyExecType() {
        return (int) ((newOrderInstructions() >>> 10) & 0x3L);
    }

    /**
     * Cancel Order if not a NBBO Setter
     *
     * @return bit 12 of {@link #newOrderInstructions()}
     */
    public boolean newOrderInstructionsCancelOrderIfNotANbboSetter() {
        return ((newOrderInstructions() >>> 12) & 1L) != 0L;
    }

    /**
     * Cancel Order if not a NBBO Setter with Size
     *
     * @return bit 13 of {@link #newOrderInstructions()}
     */
    public boolean newOrderInstructionsCancelOrderIfNotANbboSetterWithSize() {
        return ((newOrderInstructions() >>> 13) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 14 through 15 of {@link #newOrderInstructions()}
     */
    public int newOrderInstructionsUnused() {
        return (int) ((newOrderInstructions() >>> 14) & 0x3L);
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
     * Price Sliding and Reprice Frequency
     *
     * @return the value, or null when the protocol declares none for {@link #priceSlidingAndRepriceFrequencyRaw()}
     */
    public PriceSlidingAndRepriceFrequency priceSlidingAndRepriceFrequency() {
        return PriceSlidingAndRepriceFrequency.get(priceSlidingAndRepriceFrequencyRaw());
    }

    /**
     * Price Sliding and Reprice Frequency
     *
     * @return the value as it was sent
     */
    public char priceSlidingAndRepriceFrequencyRaw() {
        return (char) (buffer.getByte(offset + PRICE_SLIDING_AND_REPRICE_FREQUENCY_OFFSET) & 0xFF);
    }

    /**
     * Self-Trade Protection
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
     * Customer specified protection group
     *
     * @return the character
     */
    public char selfTradeProtectionGroup() {
        return (char) (buffer.getByte(offset + SELF_TRADE_PROTECTION_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Routing Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte routing() {
        return buffer.getByte(offset + ROUTING_OFFSET);
    }

    /**
     * Routing Instruction
     *
     * @return bits 0 through 2 of {@link #routing()}
     */
    public int routingRoutingInstruction() {
        return (int) (routing() & 0x7L);
    }

    /**
     * Routing Strategy
     *
     * @return bits 3 through 7 of {@link #routing()}
     */
    public int routingRoutingStrategy() {
        return (int) ((routing() >>> 3) & 0x1FL);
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
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Optional customer ID provided by the Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Optional supplemental order identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Optional supplemental order identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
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
     * Number of shares of the order to display
     *
     * @return the value
     */
    public long maxFloorQty() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used for random replenishment of Reserve orders
     *
     * @return the value
     */
    public long displayRangeQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_RANGE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Signed dollar value up to four decimal places for a pegged order
     *
     * @return the raw integer, the value times ten to the power of PEG_OFFSET_DECIMALS
     */
    public long pegOffset() {
        return Codec.getLongLE(buffer, offset + PEG_OFFSET_OFFSET);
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
     * Customer specified purge group
     *
     * @return the character
     */
    public char purgeGroup() {
        return (char) (buffer.getByte(offset + PURGE_GROUP_OFFSET) & 0xFF);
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
     * Expiration time of order with a TIF of GTT
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderExpiryTime() {
        return Codec.getLongLE(buffer, offset + ORDER_EXPIRY_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchingEngineTime=").append(matchingEngineTime());
        builder.append(", mpid=").append(mpid());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", size=").append(size());
        builder.append(", newOrderInstructions=").append(newOrderInstructions());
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
        PriceSlidingAndRepriceFrequency priceSlidingAndRepriceFrequency = priceSlidingAndRepriceFrequency();
        if (priceSlidingAndRepriceFrequency == null) {
            builder.append(", priceSlidingAndRepriceFrequency=").append(priceSlidingAndRepriceFrequencyRaw());
        }
        else {
            builder.append(", priceSlidingAndRepriceFrequency=").append(priceSlidingAndRepriceFrequency.name());
        }
        builder.append(", selfTradeProtection=").append(selfTradeProtection());
        builder.append(", selfTradeProtectionGroup=").append(selfTradeProtectionGroup());
        builder.append(", routing=").append(routing());
        builder.append(", tradingCollarDollarValue=").append(tradingCollarDollarValue());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        builder.append(", account=").append(account());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", minQty=").append(minQty());
        builder.append(", maxFloorQty=").append(maxFloorQty());
        builder.append(", displayRangeQty=").append(displayRangeQty());
        builder.append(", pegOffset=").append(pegOffset());
        builder.append(", locateAccount=").append(locateAccount());
        builder.append(", purgeGroup=").append(purgeGroup());
        OriginalOrderCapacity originalOrderCapacity = originalOrderCapacity();
        if (originalOrderCapacity == null) {
            builder.append(", originalOrderCapacity=").append(originalOrderCapacityRaw());
        }
        else {
            builder.append(", originalOrderCapacity=").append(originalOrderCapacity.name());
        }
        builder.append(", orderExpiryTime=").append(Long.toUnsignedString(orderExpiryTime()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
