package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.OrderReplacedPriceSlideInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.OrderReplacedSelfMatchInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.OrderReplacedSelfMatchScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the OrderReplacedMessage message from the Seed protocol.
 *
 * <p>
 * Replace an existing order with a new order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderReplacedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Replaced Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 40;

    /**
     * Where {@link #orderReplacedPresenceBits()} starts, from the message's start.
     */
    public static final int ORDER_REPLACED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 2;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 10;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 18;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 26;

    /**
     * Where {@link #orderReplacedBitFields()} starts, from the message's start.
     */
    public static final int ORDER_REPLACED_BIT_FIELDS_OFFSET = 34;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 36;

    /**
     * Where {@link #orderReplacedPrice()} starts, from the message's start.
     */
    public static final int ORDER_REPLACED_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #orderReplacedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_REPLACED_PRICE_DECIMALS = 8;

    /**
     * The decimal places of {@link #orderReplacedRankPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_REPLACED_RANK_PRICE_DECIMALS = 8;

    /**
     * The decimal places of {@link #orderReplacedDisplayPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_REPLACED_DISPLAY_PRICE_DECIMALS = 8;

    private final TextView orderReplacedLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderReplacedMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedOrderQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedMaxFloorQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedSelfMatchScope()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedSelfMatchInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedPriceSlideInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedReferencePriceTarget()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedLocateBroker()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedRankPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedDisplayPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderReplacedMinQty()) {
            length += 4;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Presence bit flags for optional fields in the enclosing message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderReplacedPresenceBits() {
        return Codec.getShortLE(buffer, offset + ORDER_REPLACED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when orderReplacedPrice is present.
     *
     * @return bit 0 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedPrice() {
        return (orderReplacedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when orderReplacedOrderQty is present.
     *
     * @return bit 1 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedOrderQty() {
        return ((orderReplacedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedMaxFloorQty is present.
     *
     * @return bit 2 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedMaxFloorQty() {
        return ((orderReplacedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedSelfMatchScope is present.
     *
     * @return bit 3 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedSelfMatchScope() {
        return ((orderReplacedPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedSelfMatchInstruction is present.
     *
     * @return bit 4 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedSelfMatchInstruction() {
        return ((orderReplacedPresenceBits() >>> 4) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedPriceSlideInstruction is present.
     *
     * @return bit 5 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedPriceSlideInstruction() {
        return ((orderReplacedPresenceBits() >>> 5) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedReferencePriceTarget is present.
     *
     * @return bit 6 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedReferencePriceTarget() {
        return ((orderReplacedPresenceBits() >>> 6) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedLocateBroker is present.
     *
     * @return bit 7 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedLocateBroker() {
        return ((orderReplacedPresenceBits() >>> 7) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedRankPrice is present.
     *
     * @return bit 8 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedRankPrice() {
        return ((orderReplacedPresenceBits() >>> 8) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedDisplayPrice is present.
     *
     * @return bit 9 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedDisplayPrice() {
        return ((orderReplacedPresenceBits() >>> 9) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedMinQty is present.
     *
     * @return bit 10 of {@link #orderReplacedPresenceBits()}
     */
    public boolean orderReplacedPresenceBitsHasOrderReplacedMinQty() {
        return ((orderReplacedPresenceBits() >>> 10) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 11 through 15 of {@link #orderReplacedPresenceBits()}
     */
    public int orderReplacedPresenceBitsReserved() {
        return (int) ((orderReplacedPresenceBits() >>> 11) & 0x1FL);
    }

    /**
     * Transaction time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Exchange-assigned order identifier.
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Client-specified order identifier that must increase with each new order.
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * The ClOrdId of the order to be canceled.
     *
     * @return the value
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Bitfield used in ReplaceOrder, OrderReplaced, and ReplaceRejected messages.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderReplacedBitFields() {
        return Codec.getShortLE(buffer, offset + ORDER_REPLACED_BIT_FIELDS_OFFSET);
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #orderReplacedBitFields()}
     */
    public int orderReplacedBitFieldsSide() {
        return (int) (orderReplacedBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #orderReplacedBitFields()}
     */
    public boolean orderReplacedBitFieldsIsLocateRequired() {
        return ((orderReplacedBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * True for Reg NMS Intermarket sweep orders, false otherwise.
     *
     * @return bit 4 of {@link #orderReplacedBitFields()}
     */
    public boolean orderReplacedBitFieldsOrderReplacedIsIso() {
        return ((orderReplacedBitFields() >>> 4) & 1L) != 0L;
    }

    /**
     * True to only add the order to the book if it would be added as a resting order with no quantity executed.
     *
     * @return bit 5 of {@link #orderReplacedBitFields()}
     */
    public boolean orderReplacedBitFieldsOrderReplacedIsPostOnly() {
        return ((orderReplacedBitFields() >>> 5) & 1L) != 0L;
    }

    /**
     * True to cancel the order at entry if market conditions are crossed.
     *
     * @return bit 6 of {@link #orderReplacedBitFields()}
     */
    public boolean orderReplacedBitFieldsOrderReplacedCancelAtEntryIfCrossed() {
        return ((orderReplacedBitFields() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 7 through 15 of {@link #orderReplacedBitFields()}
     */
    public int orderReplacedBitFieldsReserved() {
        return (int) ((orderReplacedBitFields() >>> 7) & 0x1FFL);
    }

    /**
     * Number of shares that were still available to execute after the modify.
     *
     * @return the value
     */
    public int leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * Gets whether {@link #orderReplacedPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedPrice() {
        return orderReplacedPresenceBitsHasOrderReplacedPrice();
    }

    /**
     * Limit price. Must be greater than 0. Maximum price is $999,999.99.
     *
     * @return the raw integer, the value times ten to the power of ORDER_REPLACED_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasOrderReplacedPrice()} says it is not on the wire
     */
    public long orderReplacedPrice() {
        if (!hasOrderReplacedPrice()) {
            throw new IllegalStateException("Order Replaced Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + ORDER_REPLACED_PRICE_OFFSET);
    }

    /**
     * Gets whether {@link #orderReplacedOrderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedOrderQty() {
        return orderReplacedPresenceBitsHasOrderReplacedOrderQty();
    }

    /**
     * Quantity can remain the same, decrease or increase.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderReplacedOrderQty()} says it is not on the wire
     */
    public int orderReplacedOrderQty() {
        if (!hasOrderReplacedOrderQty()) {
            throw new IllegalStateException("Order Replaced Order Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOrderReplacedOrderQty());
    }

    private int offsetOfOrderReplacedOrderQty() {
        return 40 + (hasOrderReplacedPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #orderReplacedMaxFloorQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedMaxFloorQty() {
        return orderReplacedPresenceBitsHasOrderReplacedMaxFloorQty();
    }

    /**
     * Quantity to be displayed at one time.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderReplacedMaxFloorQty()} says it is not on the wire
     */
    public int orderReplacedMaxFloorQty() {
        if (!hasOrderReplacedMaxFloorQty()) {
            throw new IllegalStateException("Order Replaced Max Floor Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOrderReplacedMaxFloorQty());
    }

    private int offsetOfOrderReplacedMaxFloorQty() {
        return 40 + (hasOrderReplacedPrice() ? 8 : 0) + (hasOrderReplacedOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderReplacedSelfMatchScope()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedSelfMatchScope() {
        return orderReplacedPresenceBitsHasOrderReplacedSelfMatchScope();
    }

    /**
     * Enum OrderReplacedSelfMatchScope.
     *
     * @return the value, or null when the protocol declares none for {@link #orderReplacedSelfMatchScopeRaw()}
     * @throws IllegalStateException when {@link #hasOrderReplacedSelfMatchScope()} says it is not on the wire
     */
    public OrderReplacedSelfMatchScope orderReplacedSelfMatchScope() {
        return OrderReplacedSelfMatchScope.get(orderReplacedSelfMatchScopeRaw());
    }

    /**
     * Enum OrderReplacedSelfMatchScope.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrderReplacedSelfMatchScope()} says it is not on the wire
     */
    public byte orderReplacedSelfMatchScopeRaw() {
        if (!hasOrderReplacedSelfMatchScope()) {
            throw new IllegalStateException("Order Replaced Self Match Scope is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderReplacedSelfMatchScope());
    }

    private int offsetOfOrderReplacedSelfMatchScope() {
        return 40 + (hasOrderReplacedPrice() ? 8 : 0) + (hasOrderReplacedOrderQty() ? 4 : 0) + (hasOrderReplacedMaxFloorQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderReplacedSelfMatchInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedSelfMatchInstruction() {
        return orderReplacedPresenceBitsHasOrderReplacedSelfMatchInstruction();
    }

    /**
     * Enum OrderReplacedSelfMatchInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #orderReplacedSelfMatchInstructionRaw()}
     * @throws IllegalStateException when {@link #hasOrderReplacedSelfMatchInstruction()} says it is not on the wire
     */
    public OrderReplacedSelfMatchInstruction orderReplacedSelfMatchInstruction() {
        return OrderReplacedSelfMatchInstruction.get(orderReplacedSelfMatchInstructionRaw());
    }

    /**
     * Enum OrderReplacedSelfMatchInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrderReplacedSelfMatchInstruction()} says it is not on the wire
     */
    public byte orderReplacedSelfMatchInstructionRaw() {
        if (!hasOrderReplacedSelfMatchInstruction()) {
            throw new IllegalStateException("Order Replaced Self Match Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderReplacedSelfMatchInstruction());
    }

    private int offsetOfOrderReplacedSelfMatchInstruction() {
        return 40 + (hasOrderReplacedPrice() ? 8 : 0) + (hasOrderReplacedOrderQty() ? 4 : 0) + (hasOrderReplacedMaxFloorQty() ? 4 : 0) + (hasOrderReplacedSelfMatchScope() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderReplacedPriceSlideInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedPriceSlideInstruction() {
        return orderReplacedPresenceBitsHasOrderReplacedPriceSlideInstruction();
    }

    /**
     * Enum OrderReplacedPriceSlideInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #orderReplacedPriceSlideInstructionRaw()}
     * @throws IllegalStateException when {@link #hasOrderReplacedPriceSlideInstruction()} says it is not on the wire
     */
    public OrderReplacedPriceSlideInstruction orderReplacedPriceSlideInstruction() {
        return OrderReplacedPriceSlideInstruction.get(orderReplacedPriceSlideInstructionRaw());
    }

    /**
     * Enum OrderReplacedPriceSlideInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrderReplacedPriceSlideInstruction()} says it is not on the wire
     */
    public byte orderReplacedPriceSlideInstructionRaw() {
        if (!hasOrderReplacedPriceSlideInstruction()) {
            throw new IllegalStateException("Order Replaced Price Slide Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderReplacedPriceSlideInstruction());
    }

    private int offsetOfOrderReplacedPriceSlideInstruction() {
        return 40 + (hasOrderReplacedPrice() ? 8 : 0) + (hasOrderReplacedOrderQty() ? 4 : 0) + (hasOrderReplacedMaxFloorQty() ? 4 : 0) + (hasOrderReplacedSelfMatchScope() ? 1 : 0) + (hasOrderReplacedSelfMatchInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderReplacedReferencePriceTarget()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedReferencePriceTarget() {
        return orderReplacedPresenceBitsHasOrderReplacedReferencePriceTarget();
    }

    /**
     * Basis points relative to the NBBO spread.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderReplacedReferencePriceTarget()} says it is not on the wire
     */
    public short orderReplacedReferencePriceTarget() {
        if (!hasOrderReplacedReferencePriceTarget()) {
            throw new IllegalStateException("Order Replaced Reference Price Target is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfOrderReplacedReferencePriceTarget());
    }

    private int offsetOfOrderReplacedReferencePriceTarget() {
        return 40 + (hasOrderReplacedPrice() ? 8 : 0) + (hasOrderReplacedOrderQty() ? 4 : 0) + (hasOrderReplacedMaxFloorQty() ? 4 : 0) + (hasOrderReplacedSelfMatchScope() ? 1 : 0) + (hasOrderReplacedSelfMatchInstruction() ? 1 : 0) + (hasOrderReplacedPriceSlideInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderReplacedLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedLocateBroker() {
        return orderReplacedPresenceBitsHasOrderReplacedLocateBroker();
    }

    /**
     * Locate broker.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasOrderReplacedLocateBroker()} says it is not on the wire
     */
    public TextView orderReplacedLocateBroker() {
        if (!hasOrderReplacedLocateBroker()) {
            throw new IllegalStateException("Order Replaced Locate Broker is not on the wire");
        }
        return orderReplacedLocateBrokerView.wrap(buffer, offset + offsetOfOrderReplacedLocateBroker());
    }

    /**
     * Locate broker.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasOrderReplacedLocateBroker()} says it is not on the wire
     */
    public long orderReplacedLocateBrokerRaw() {
        if (!hasOrderReplacedLocateBroker()) {
            throw new IllegalStateException("Order Replaced Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfOrderReplacedLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfOrderReplacedLocateBroker() {
        return 40 + (hasOrderReplacedPrice() ? 8 : 0) + (hasOrderReplacedOrderQty() ? 4 : 0) + (hasOrderReplacedMaxFloorQty() ? 4 : 0) + (hasOrderReplacedSelfMatchScope() ? 1 : 0) + (hasOrderReplacedSelfMatchInstruction() ? 1 : 0) + (hasOrderReplacedPriceSlideInstruction() ? 1 : 0) + (hasOrderReplacedReferencePriceTarget() ? 2 : 0);
    }

    /**
     * Gets whether {@link #orderReplacedRankPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedRankPrice() {
        return orderReplacedPresenceBitsHasOrderReplacedRankPrice();
    }

    /**
     * Optional rank price, when different from limit price.
     *
     * @return the raw integer, the value times ten to the power of ORDER_REPLACED_RANK_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasOrderReplacedRankPrice()} says it is not on the wire
     */
    public long orderReplacedRankPrice() {
        if (!hasOrderReplacedRankPrice()) {
            throw new IllegalStateException("Order Replaced Rank Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfOrderReplacedRankPrice());
    }

    private int offsetOfOrderReplacedRankPrice() {
        return 40 + (hasOrderReplacedPrice() ? 8 : 0) + (hasOrderReplacedOrderQty() ? 4 : 0) + (hasOrderReplacedMaxFloorQty() ? 4 : 0) + (hasOrderReplacedSelfMatchScope() ? 1 : 0) + (hasOrderReplacedSelfMatchInstruction() ? 1 : 0) + (hasOrderReplacedPriceSlideInstruction() ? 1 : 0) + (hasOrderReplacedReferencePriceTarget() ? 2 : 0) + (hasOrderReplacedLocateBroker() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderReplacedDisplayPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedDisplayPrice() {
        return orderReplacedPresenceBitsHasOrderReplacedDisplayPrice();
    }

    /**
     * Optional display price, when different from limit price.
     *
     * @return the raw integer, the value times ten to the power of ORDER_REPLACED_DISPLAY_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasOrderReplacedDisplayPrice()} says it is not on the wire
     */
    public long orderReplacedDisplayPrice() {
        if (!hasOrderReplacedDisplayPrice()) {
            throw new IllegalStateException("Order Replaced Display Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfOrderReplacedDisplayPrice());
    }

    private int offsetOfOrderReplacedDisplayPrice() {
        return 40 + (hasOrderReplacedPrice() ? 8 : 0) + (hasOrderReplacedOrderQty() ? 4 : 0) + (hasOrderReplacedMaxFloorQty() ? 4 : 0) + (hasOrderReplacedSelfMatchScope() ? 1 : 0) + (hasOrderReplacedSelfMatchInstruction() ? 1 : 0) + (hasOrderReplacedPriceSlideInstruction() ? 1 : 0) + (hasOrderReplacedReferencePriceTarget() ? 2 : 0) + (hasOrderReplacedLocateBroker() ? 4 : 0) + (hasOrderReplacedRankPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #orderReplacedMinQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderReplacedMinQty() {
        return orderReplacedPresenceBitsHasOrderReplacedMinQty();
    }

    /**
     * Smallest number of shares the order will execute.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderReplacedMinQty()} says it is not on the wire
     */
    public int orderReplacedMinQty() {
        if (!hasOrderReplacedMinQty()) {
            throw new IllegalStateException("Order Replaced Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOrderReplacedMinQty());
    }

    private int offsetOfOrderReplacedMinQty() {
        return 40 + (hasOrderReplacedPrice() ? 8 : 0) + (hasOrderReplacedOrderQty() ? 4 : 0) + (hasOrderReplacedMaxFloorQty() ? 4 : 0) + (hasOrderReplacedSelfMatchScope() ? 1 : 0) + (hasOrderReplacedSelfMatchInstruction() ? 1 : 0) + (hasOrderReplacedPriceSlideInstruction() ? 1 : 0) + (hasOrderReplacedReferencePriceTarget() ? 2 : 0) + (hasOrderReplacedLocateBroker() ? 4 : 0) + (hasOrderReplacedRankPrice() ? 8 : 0) + (hasOrderReplacedDisplayPrice() ? 8 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderReplacedPresenceBits=").append(orderReplacedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", orderId=").append(orderId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", origClOrdId=").append(origClOrdId());
        builder.append(", orderReplacedBitFields=").append(orderReplacedBitFields());
        builder.append(", leavesQty=").append(leavesQty());
        if (hasOrderReplacedPrice()) {
            builder.append(", orderReplacedPrice=").append(orderReplacedPrice());
        }
        if (hasOrderReplacedOrderQty()) {
            builder.append(", orderReplacedOrderQty=").append(orderReplacedOrderQty());
        }
        if (hasOrderReplacedMaxFloorQty()) {
            builder.append(", orderReplacedMaxFloorQty=").append(orderReplacedMaxFloorQty());
        }
        if (hasOrderReplacedSelfMatchScope()) {
            OrderReplacedSelfMatchScope orderReplacedSelfMatchScope = orderReplacedSelfMatchScope();
            if (orderReplacedSelfMatchScope == null) {
                builder.append(", orderReplacedSelfMatchScope=").append(orderReplacedSelfMatchScopeRaw());
            }
            else {
                builder.append(", orderReplacedSelfMatchScope=").append(orderReplacedSelfMatchScope.name());
            }
        }
        if (hasOrderReplacedSelfMatchInstruction()) {
            OrderReplacedSelfMatchInstruction orderReplacedSelfMatchInstruction = orderReplacedSelfMatchInstruction();
            if (orderReplacedSelfMatchInstruction == null) {
                builder.append(", orderReplacedSelfMatchInstruction=").append(orderReplacedSelfMatchInstructionRaw());
            }
            else {
                builder.append(", orderReplacedSelfMatchInstruction=").append(orderReplacedSelfMatchInstruction.name());
            }
        }
        if (hasOrderReplacedPriceSlideInstruction()) {
            OrderReplacedPriceSlideInstruction orderReplacedPriceSlideInstruction = orderReplacedPriceSlideInstruction();
            if (orderReplacedPriceSlideInstruction == null) {
                builder.append(", orderReplacedPriceSlideInstruction=").append(orderReplacedPriceSlideInstructionRaw());
            }
            else {
                builder.append(", orderReplacedPriceSlideInstruction=").append(orderReplacedPriceSlideInstruction.name());
            }
        }
        if (hasOrderReplacedReferencePriceTarget()) {
            builder.append(", orderReplacedReferencePriceTarget=").append(orderReplacedReferencePriceTarget());
        }
        if (hasOrderReplacedLocateBroker()) {
            builder.append(", orderReplacedLocateBroker=").append(orderReplacedLocateBroker());
        }
        if (hasOrderReplacedRankPrice()) {
            builder.append(", orderReplacedRankPrice=").append(orderReplacedRankPrice());
        }
        if (hasOrderReplacedDisplayPrice()) {
            builder.append(", orderReplacedDisplayPrice=").append(orderReplacedDisplayPrice());
        }
        if (hasOrderReplacedMinQty()) {
            builder.append(", orderReplacedMinQty=").append(orderReplacedMinQty());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
