package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderMinQtyInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderPriceSlideInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderSelfMatchInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderSelfMatchScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the LimitOrderMessage message from the Seed protocol.
 *
 * <p>
 * Client-specified limit order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LimitOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Limit Order Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 30;

    /**
     * Where {@link #limitOrderPresenceBits()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 12;

    /**
     * Where {@link #limitOrderBitFields()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_BIT_FIELDS_OFFSET = 16;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 20;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #limitOrderSelfMatchScope()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_SELF_MATCH_SCOPE_OFFSET = 30;

    private final TextView limitOrderMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView limitOrderMemberGroupView = new TextView(2, (byte) ' ', false, true);

    private final TextView limitOrderLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LimitOrderMessage() {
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
        if (hasLimitOrderSelfMatchScope()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderSelfMatchInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderPriceSlideInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderMinQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderMaxFloorQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderMaxReplenishQtyRange()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderMaxReplenishTimeRange()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderReferencePriceTarget()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderExpireTime()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderUserData()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderMpid()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderMemberGroup()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderLocateBroker()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderMinQtyInstruction()) {
            length += 1;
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
    public int limitOrderPresenceBits() {
        return Codec.getIntLE(buffer, offset + LIMIT_ORDER_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when limitOrderSelfMatchScope is present.
     *
     * @return bit 0 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderSelfMatchScope() {
        return (limitOrderPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when limitOrderSelfMatchInstruction is present.
     *
     * @return bit 1 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderSelfMatchInstruction() {
        return ((limitOrderPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when limitOrderPriceSlideInstruction is present.
     *
     * @return bit 2 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderPriceSlideInstruction() {
        return ((limitOrderPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when limitOrderMinQty is present.
     *
     * @return bit 3 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderMinQty() {
        return ((limitOrderPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Set when limitOrderMaxFloorQty is present.
     *
     * @return bit 4 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderMaxFloorQty() {
        return ((limitOrderPresenceBits() >>> 4) & 1L) != 0L;
    }

    /**
     * Set when limitOrderMaxReplenishQtyRange is present.
     *
     * @return bit 5 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderMaxReplenishQtyRange() {
        return ((limitOrderPresenceBits() >>> 5) & 1L) != 0L;
    }

    /**
     * Set when limitOrderMaxReplenishTimeRange is present.
     *
     * @return bit 6 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderMaxReplenishTimeRange() {
        return ((limitOrderPresenceBits() >>> 6) & 1L) != 0L;
    }

    /**
     * Set when limitOrderReferencePriceTarget is present.
     *
     * @return bit 7 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderReferencePriceTarget() {
        return ((limitOrderPresenceBits() >>> 7) & 1L) != 0L;
    }

    /**
     * Set when limitOrderExpireTime is present.
     *
     * @return bit 8 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderExpireTime() {
        return ((limitOrderPresenceBits() >>> 8) & 1L) != 0L;
    }

    /**
     * Set when limitOrderUserData is present.
     *
     * @return bit 9 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderUserData() {
        return ((limitOrderPresenceBits() >>> 9) & 1L) != 0L;
    }

    /**
     * Set when limitOrderMpid is present.
     *
     * @return bit 10 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderMpid() {
        return ((limitOrderPresenceBits() >>> 10) & 1L) != 0L;
    }

    /**
     * Set when limitOrderMemberGroup is present.
     *
     * @return bit 11 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderMemberGroup() {
        return ((limitOrderPresenceBits() >>> 11) & 1L) != 0L;
    }

    /**
     * Set when limitOrderLocateBroker is present.
     *
     * @return bit 12 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderLocateBroker() {
        return ((limitOrderPresenceBits() >>> 12) & 1L) != 0L;
    }

    /**
     * Set when limitOrderMinQtyInstruction is present.
     *
     * @return bit 13 of {@link #limitOrderPresenceBits()}
     */
    public boolean limitOrderPresenceBitsHasLimitOrderMinQtyInstruction() {
        return ((limitOrderPresenceBits() >>> 13) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 14 through 31 of {@link #limitOrderPresenceBits()}
     */
    public int limitOrderPresenceBitsReserved() {
        return (int) ((limitOrderPresenceBits() >>> 14) & 0x3FFFFL);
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
     * Order quantity.
     *
     * @return the value
     */
    public int orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Bitfield used in LimitOrder, LimitOrderAccepted, and LimitOrderRejected messages.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public int limitOrderBitFields() {
        return Codec.getIntLE(buffer, offset + LIMIT_ORDER_BIT_FIELDS_OFFSET);
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #limitOrderBitFields()}
     */
    public int limitOrderBitFieldsSide() {
        return (int) (limitOrderBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #limitOrderBitFields()}
     */
    public boolean limitOrderBitFieldsIsLocateRequired() {
        return ((limitOrderBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * Enum TimeInForce.
     *
     * @return bits 4 through 7 of {@link #limitOrderBitFields()}
     */
    public int limitOrderBitFieldsTimeInForce() {
        return (int) ((limitOrderBitFields() >>> 4) & 0xFL);
    }

    /**
     * Enum OrderCapacity.
     *
     * @return bits 8 through 10 of {@link #limitOrderBitFields()}
     */
    public int limitOrderBitFieldsOrderCapacity() {
        return (int) ((limitOrderBitFields() >>> 8) & 0x7L);
    }

    /**
     * True for Reg NMS Intermarket sweep orders, false otherwise.
     *
     * @return bit 11 of {@link #limitOrderBitFields()}
     */
    public boolean limitOrderBitFieldsIsIso() {
        return ((limitOrderBitFields() >>> 11) & 1L) != 0L;
    }

    /**
     * True if any of the order quantity is hidden, false for order quantity to be displayed.
     *
     * @return bit 12 of {@link #limitOrderBitFields()}
     */
    public boolean limitOrderBitFieldsIsHidden() {
        return ((limitOrderBitFields() >>> 12) & 1L) != 0L;
    }

    /**
     * True to only add the order to the book if it would be added as a resting order with no quantity executed.
     *
     * @return bit 13 of {@link #limitOrderBitFields()}
     */
    public boolean limitOrderBitFieldsIsPostOnly() {
        return ((limitOrderBitFields() >>> 13) & 1L) != 0L;
    }

    /**
     * True to cancel the order at entry if market conditions are crossed.
     *
     * @return bit 14 of {@link #limitOrderBitFields()}
     */
    public boolean limitOrderBitFieldsCancelAtEntryIfCrossed() {
        return ((limitOrderBitFields() >>> 14) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 15 through 31 of {@link #limitOrderBitFields()}
     */
    public int limitOrderBitFieldsReserved() {
        return (int) ((limitOrderBitFields() >>> 15) & 0x1FFFFL);
    }

    /**
     * Symbol identifier.
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Limit price. Must be greater than 0. Maximum price is $999,999.99.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Gets whether {@link #limitOrderSelfMatchScope()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderSelfMatchScope() {
        return limitOrderPresenceBitsHasLimitOrderSelfMatchScope();
    }

    /**
     * Enum LimitOrderSelfMatchScope. Determines the scope for self-match prevention.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderSelfMatchScopeRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderSelfMatchScope()} says it is not on the wire
     */
    public LimitOrderSelfMatchScope limitOrderSelfMatchScope() {
        return LimitOrderSelfMatchScope.get(limitOrderSelfMatchScopeRaw());
    }

    /**
     * Enum LimitOrderSelfMatchScope. Determines the scope for self-match prevention.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderSelfMatchScope()} says it is not on the wire
     */
    public byte limitOrderSelfMatchScopeRaw() {
        if (!hasLimitOrderSelfMatchScope()) {
            throw new IllegalStateException("Limit Order Self Match Scope is not on the wire");
        }
        return buffer.getByte(offset + LIMIT_ORDER_SELF_MATCH_SCOPE_OFFSET);
    }

    /**
     * Gets whether {@link #limitOrderSelfMatchInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderSelfMatchInstruction() {
        return limitOrderPresenceBitsHasLimitOrderSelfMatchInstruction();
    }

    /**
     * Enum LimitOrderSelfMatchInstruction. Determines the behavior when orders from the same entity would match.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderSelfMatchInstructionRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderSelfMatchInstruction()} says it is not on the wire
     */
    public LimitOrderSelfMatchInstruction limitOrderSelfMatchInstruction() {
        return LimitOrderSelfMatchInstruction.get(limitOrderSelfMatchInstructionRaw());
    }

    /**
     * Enum LimitOrderSelfMatchInstruction. Determines the behavior when orders from the same entity would match.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderSelfMatchInstruction()} says it is not on the wire
     */
    public byte limitOrderSelfMatchInstructionRaw() {
        if (!hasLimitOrderSelfMatchInstruction()) {
            throw new IllegalStateException("Limit Order Self Match Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfLimitOrderSelfMatchInstruction());
    }

    private int offsetOfLimitOrderSelfMatchInstruction() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0);
    }

    /**
     * Gets whether {@link #limitOrderPriceSlideInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderPriceSlideInstruction() {
        return limitOrderPresenceBitsHasLimitOrderPriceSlideInstruction();
    }

    /**
     * Enum LimitOrderPriceSlideInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderPriceSlideInstructionRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderPriceSlideInstruction()} says it is not on the wire
     */
    public LimitOrderPriceSlideInstruction limitOrderPriceSlideInstruction() {
        return LimitOrderPriceSlideInstruction.get(limitOrderPriceSlideInstructionRaw());
    }

    /**
     * Enum LimitOrderPriceSlideInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderPriceSlideInstruction()} says it is not on the wire
     */
    public byte limitOrderPriceSlideInstructionRaw() {
        if (!hasLimitOrderPriceSlideInstruction()) {
            throw new IllegalStateException("Limit Order Price Slide Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfLimitOrderPriceSlideInstruction());
    }

    private int offsetOfLimitOrderPriceSlideInstruction() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #limitOrderMinQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderMinQty() {
        return limitOrderPresenceBitsHasLimitOrderMinQty();
    }

    /**
     * Smallest number of shares the order will execute.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderMinQty()} says it is not on the wire
     */
    public int limitOrderMinQty() {
        if (!hasLimitOrderMinQty()) {
            throw new IllegalStateException("Limit Order Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLimitOrderMinQty());
    }

    private int offsetOfLimitOrderMinQty() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #limitOrderMaxFloorQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderMaxFloorQty() {
        return limitOrderPresenceBitsHasLimitOrderMaxFloorQty();
    }

    /**
     * Quantity to be displayed at one time with remaining quantity not displayed on the book.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderMaxFloorQty()} says it is not on the wire
     */
    public int limitOrderMaxFloorQty() {
        if (!hasLimitOrderMaxFloorQty()) {
            throw new IllegalStateException("Limit Order Max Floor Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLimitOrderMaxFloorQty());
    }

    private int offsetOfLimitOrderMaxFloorQty() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderMaxReplenishQtyRange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderMaxReplenishQtyRange() {
        return limitOrderPresenceBitsHasLimitOrderMaxReplenishQtyRange();
    }

    /**
     * Defines the maximum range to be used when calculating a random refresh quantity.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderMaxReplenishQtyRange()} says it is not on the wire
     */
    public int limitOrderMaxReplenishQtyRange() {
        if (!hasLimitOrderMaxReplenishQtyRange()) {
            throw new IllegalStateException("Limit Order Max Replenish Qty Range is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLimitOrderMaxReplenishQtyRange());
    }

    private int offsetOfLimitOrderMaxReplenishQtyRange() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderMinQty() ? 4 : 0) + (hasLimitOrderMaxFloorQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderMaxReplenishTimeRange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderMaxReplenishTimeRange() {
        return limitOrderPresenceBitsHasLimitOrderMaxReplenishTimeRange();
    }

    /**
     * Defines the maximum range to be used when calculating a random refresh time, in nanoseconds.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderMaxReplenishTimeRange()} says it is not on the wire
     */
    public long limitOrderMaxReplenishTimeRange() {
        if (!hasLimitOrderMaxReplenishTimeRange()) {
            throw new IllegalStateException("Limit Order Max Replenish Time Range is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderMaxReplenishTimeRange());
    }

    private int offsetOfLimitOrderMaxReplenishTimeRange() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderMinQty() ? 4 : 0) + (hasLimitOrderMaxFloorQty() ? 4 : 0) + (hasLimitOrderMaxReplenishQtyRange() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderReferencePriceTarget()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderReferencePriceTarget() {
        return limitOrderPresenceBitsHasLimitOrderReferencePriceTarget();
    }

    /**
     * The target relative to the reference base price in basis points of the NBBO spread.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderReferencePriceTarget()} says it is not on the wire
     */
    public short limitOrderReferencePriceTarget() {
        if (!hasLimitOrderReferencePriceTarget()) {
            throw new IllegalStateException("Limit Order Reference Price Target is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfLimitOrderReferencePriceTarget());
    }

    private int offsetOfLimitOrderReferencePriceTarget() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderMinQty() ? 4 : 0) + (hasLimitOrderMaxFloorQty() ? 4 : 0) + (hasLimitOrderMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderMaxReplenishTimeRange() ? 8 : 0);
    }

    /**
     * Gets whether {@link #limitOrderExpireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderExpireTime() {
        return limitOrderPresenceBitsHasLimitOrderExpireTime();
    }

    /**
     * Timestamp at which the order's open quantity will be canceled, valid only with GTT time in force.
     *
     * @return nanoseconds since the Unix epoch
     * @throws IllegalStateException when {@link #hasLimitOrderExpireTime()} says it is not on the wire
     */
    public long limitOrderExpireTime() {
        if (!hasLimitOrderExpireTime()) {
            throw new IllegalStateException("Limit Order Expire Time is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderExpireTime());
    }

    private int offsetOfLimitOrderExpireTime() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderMinQty() ? 4 : 0) + (hasLimitOrderMaxFloorQty() ? 4 : 0) + (hasLimitOrderMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderReferencePriceTarget() ? 2 : 0);
    }

    /**
     * Gets whether {@link #limitOrderUserData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderUserData() {
        return limitOrderPresenceBitsHasLimitOrderUserData();
    }

    /**
     * Pass-through field for use by clients, not used by the Exchange.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderUserData()} says it is not on the wire
     */
    public long limitOrderUserData() {
        if (!hasLimitOrderUserData()) {
            throw new IllegalStateException("Limit Order User Data is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderUserData());
    }

    private int offsetOfLimitOrderUserData() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderMinQty() ? 4 : 0) + (hasLimitOrderMaxFloorQty() ? 4 : 0) + (hasLimitOrderMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderReferencePriceTarget() ? 2 : 0) + (hasLimitOrderExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #limitOrderMpid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderMpid() {
        return limitOrderPresenceBitsHasLimitOrderMpid();
    }

    /**
     * Market Participant Identifier. Upper-case alpha only.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLimitOrderMpid()} says it is not on the wire
     */
    public TextView limitOrderMpid() {
        if (!hasLimitOrderMpid()) {
            throw new IllegalStateException("Limit Order Mpid is not on the wire");
        }
        return limitOrderMpidView.wrap(buffer, offset + offsetOfLimitOrderMpid());
    }

    /**
     * Market Participant Identifier. Upper-case alpha only.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLimitOrderMpid()} says it is not on the wire
     */
    public long limitOrderMpidRaw() {
        if (!hasLimitOrderMpid()) {
            throw new IllegalStateException("Limit Order Mpid is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfLimitOrderMpid()) & 0xFFFFFFFFL);
    }

    private int offsetOfLimitOrderMpid() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderMinQty() ? 4 : 0) + (hasLimitOrderMaxFloorQty() ? 4 : 0) + (hasLimitOrderMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderReferencePriceTarget() ? 2 : 0) + (hasLimitOrderExpireTime() ? 8 : 0) + (hasLimitOrderUserData() ? 8 : 0);
    }

    /**
     * Gets whether {@link #limitOrderMemberGroup()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderMemberGroup() {
        return limitOrderPresenceBitsHasLimitOrderMemberGroup();
    }

    /**
     * Member supplied grouping.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLimitOrderMemberGroup()} says it is not on the wire
     */
    public TextView limitOrderMemberGroup() {
        if (!hasLimitOrderMemberGroup()) {
            throw new IllegalStateException("Limit Order Member Group is not on the wire");
        }
        return limitOrderMemberGroupView.wrap(buffer, offset + offsetOfLimitOrderMemberGroup());
    }

    /**
     * Member supplied grouping.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLimitOrderMemberGroup()} says it is not on the wire
     */
    public long limitOrderMemberGroupRaw() {
        if (!hasLimitOrderMemberGroup()) {
            throw new IllegalStateException("Limit Order Member Group is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfLimitOrderMemberGroup()) & 0xFFFFL);
    }

    private int offsetOfLimitOrderMemberGroup() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderMinQty() ? 4 : 0) + (hasLimitOrderMaxFloorQty() ? 4 : 0) + (hasLimitOrderMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderReferencePriceTarget() ? 2 : 0) + (hasLimitOrderExpireTime() ? 8 : 0) + (hasLimitOrderUserData() ? 8 : 0) + (hasLimitOrderMpid() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderLocateBroker() {
        return limitOrderPresenceBitsHasLimitOrderLocateBroker();
    }

    /**
     * Identifies the broker that has loaned the stock to settle the short sale.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLimitOrderLocateBroker()} says it is not on the wire
     */
    public TextView limitOrderLocateBroker() {
        if (!hasLimitOrderLocateBroker()) {
            throw new IllegalStateException("Limit Order Locate Broker is not on the wire");
        }
        return limitOrderLocateBrokerView.wrap(buffer, offset + offsetOfLimitOrderLocateBroker());
    }

    /**
     * Identifies the broker that has loaned the stock to settle the short sale.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLimitOrderLocateBroker()} says it is not on the wire
     */
    public long limitOrderLocateBrokerRaw() {
        if (!hasLimitOrderLocateBroker()) {
            throw new IllegalStateException("Limit Order Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfLimitOrderLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfLimitOrderLocateBroker() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderMinQty() ? 4 : 0) + (hasLimitOrderMaxFloorQty() ? 4 : 0) + (hasLimitOrderMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderReferencePriceTarget() ? 2 : 0) + (hasLimitOrderExpireTime() ? 8 : 0) + (hasLimitOrderUserData() ? 8 : 0) + (hasLimitOrderMpid() ? 4 : 0) + (hasLimitOrderMemberGroup() ? 2 : 0);
    }

    /**
     * Gets whether {@link #limitOrderMinQtyInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderMinQtyInstruction() {
        return limitOrderPresenceBitsHasLimitOrderMinQtyInstruction();
    }

    /**
     * Enum LimitOrderMinQtyInstruction. Overrides the MinQtyInstruction in Port Settings.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderMinQtyInstructionRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderMinQtyInstruction()} says it is not on the wire
     */
    public LimitOrderMinQtyInstruction limitOrderMinQtyInstruction() {
        return LimitOrderMinQtyInstruction.get(limitOrderMinQtyInstructionRaw());
    }

    /**
     * Enum LimitOrderMinQtyInstruction. Overrides the MinQtyInstruction in Port Settings.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderMinQtyInstruction()} says it is not on the wire
     */
    public byte limitOrderMinQtyInstructionRaw() {
        if (!hasLimitOrderMinQtyInstruction()) {
            throw new IllegalStateException("Limit Order Min Qty Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfLimitOrderMinQtyInstruction());
    }

    private int offsetOfLimitOrderMinQtyInstruction() {
        return 30 + (hasLimitOrderSelfMatchScope() ? 1 : 0) + (hasLimitOrderSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderMinQty() ? 4 : 0) + (hasLimitOrderMaxFloorQty() ? 4 : 0) + (hasLimitOrderMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderReferencePriceTarget() ? 2 : 0) + (hasLimitOrderExpireTime() ? 8 : 0) + (hasLimitOrderUserData() ? 8 : 0) + (hasLimitOrderMpid() ? 4 : 0) + (hasLimitOrderMemberGroup() ? 2 : 0) + (hasLimitOrderLocateBroker() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("limitOrderPresenceBits=").append(limitOrderPresenceBits());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", limitOrderBitFields=").append(limitOrderBitFields());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", price=").append(price());
        if (hasLimitOrderSelfMatchScope()) {
            LimitOrderSelfMatchScope limitOrderSelfMatchScope = limitOrderSelfMatchScope();
            if (limitOrderSelfMatchScope == null) {
                builder.append(", limitOrderSelfMatchScope=").append(limitOrderSelfMatchScopeRaw());
            }
            else {
                builder.append(", limitOrderSelfMatchScope=").append(limitOrderSelfMatchScope.name());
            }
        }
        if (hasLimitOrderSelfMatchInstruction()) {
            LimitOrderSelfMatchInstruction limitOrderSelfMatchInstruction = limitOrderSelfMatchInstruction();
            if (limitOrderSelfMatchInstruction == null) {
                builder.append(", limitOrderSelfMatchInstruction=").append(limitOrderSelfMatchInstructionRaw());
            }
            else {
                builder.append(", limitOrderSelfMatchInstruction=").append(limitOrderSelfMatchInstruction.name());
            }
        }
        if (hasLimitOrderPriceSlideInstruction()) {
            LimitOrderPriceSlideInstruction limitOrderPriceSlideInstruction = limitOrderPriceSlideInstruction();
            if (limitOrderPriceSlideInstruction == null) {
                builder.append(", limitOrderPriceSlideInstruction=").append(limitOrderPriceSlideInstructionRaw());
            }
            else {
                builder.append(", limitOrderPriceSlideInstruction=").append(limitOrderPriceSlideInstruction.name());
            }
        }
        if (hasLimitOrderMinQty()) {
            builder.append(", limitOrderMinQty=").append(limitOrderMinQty());
        }
        if (hasLimitOrderMaxFloorQty()) {
            builder.append(", limitOrderMaxFloorQty=").append(limitOrderMaxFloorQty());
        }
        if (hasLimitOrderMaxReplenishQtyRange()) {
            builder.append(", limitOrderMaxReplenishQtyRange=").append(limitOrderMaxReplenishQtyRange());
        }
        if (hasLimitOrderMaxReplenishTimeRange()) {
            builder.append(", limitOrderMaxReplenishTimeRange=").append(limitOrderMaxReplenishTimeRange());
        }
        if (hasLimitOrderReferencePriceTarget()) {
            builder.append(", limitOrderReferencePriceTarget=").append(limitOrderReferencePriceTarget());
        }
        if (hasLimitOrderExpireTime()) {
            builder.append(", limitOrderExpireTime=").append(limitOrderExpireTime());
        }
        if (hasLimitOrderUserData()) {
            builder.append(", limitOrderUserData=").append(limitOrderUserData());
        }
        if (hasLimitOrderMpid()) {
            builder.append(", limitOrderMpid=").append(limitOrderMpid());
        }
        if (hasLimitOrderMemberGroup()) {
            builder.append(", limitOrderMemberGroup=").append(limitOrderMemberGroup());
        }
        if (hasLimitOrderLocateBroker()) {
            builder.append(", limitOrderLocateBroker=").append(limitOrderLocateBroker());
        }
        if (hasLimitOrderMinQtyInstruction()) {
            LimitOrderMinQtyInstruction limitOrderMinQtyInstruction = limitOrderMinQtyInstruction();
            if (limitOrderMinQtyInstruction == null) {
                builder.append(", limitOrderMinQtyInstruction=").append(limitOrderMinQtyInstructionRaw());
            }
            else {
                builder.append(", limitOrderMinQtyInstruction=").append(limitOrderMinQtyInstruction.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
