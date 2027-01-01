package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderAcceptedMinQtyInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderAcceptedPriceSlideInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderAcceptedSelfMatchInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderAcceptedSelfMatchScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the LimitOrderAcceptedMessage message from the Seed protocol.
 *
 * <p>
 * Acknowledges acceptance of a submitted LimitOrder.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LimitOrderAcceptedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Limit Order Accepted Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 46;

    /**
     * Where {@link #limitOrderAcceptedPresenceBits()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_ACCEPTED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 4;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 28;

    /**
     * Where {@link #limitOrderAcceptedBitFields()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_ACCEPTED_BIT_FIELDS_OFFSET = 32;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 36;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #limitOrderAcceptedSelfMatchScope()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_ACCEPTED_SELF_MATCH_SCOPE_OFFSET = 46;

    /**
     * The decimal places of {@link #limitOrderAcceptedRankPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_ORDER_ACCEPTED_RANK_PRICE_DECIMALS = 8;

    /**
     * The decimal places of {@link #limitOrderAcceptedDisplayPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_ORDER_ACCEPTED_DISPLAY_PRICE_DECIMALS = 8;

    private final TextView limitOrderAcceptedMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView limitOrderAcceptedMemberGroupView = new TextView(2, (byte) ' ', false, true);

    private final TextView limitOrderAcceptedLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LimitOrderAcceptedMessage() {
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
        if (hasLimitOrderAcceptedSelfMatchScope()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedSelfMatchInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedPriceSlideInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedMinQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedMaxFloorQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedMaxReplenishQtyRange()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedMaxReplenishTimeRange()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedReferencePriceTarget()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedExpireTime()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedUserData()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedMpid()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedMemberGroup()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedLocateBroker()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedRankPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedDisplayPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderAcceptedMinQtyInstruction()) {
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
    public int limitOrderAcceptedPresenceBits() {
        return Codec.getIntLE(buffer, offset + LIMIT_ORDER_ACCEPTED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when limitOrderAcceptedSelfMatchScope is present.
     *
     * @return bit 0 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedSelfMatchScope() {
        return (limitOrderAcceptedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedSelfMatchInstruction is present.
     *
     * @return bit 1 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedSelfMatchInstruction() {
        return ((limitOrderAcceptedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedPriceSlideInstruction is present.
     *
     * @return bit 2 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedPriceSlideInstruction() {
        return ((limitOrderAcceptedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedMinQty is present.
     *
     * @return bit 3 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMinQty() {
        return ((limitOrderAcceptedPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedMaxFloorQty is present.
     *
     * @return bit 4 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMaxFloorQty() {
        return ((limitOrderAcceptedPresenceBits() >>> 4) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedMaxReplenishQtyRange is present.
     *
     * @return bit 5 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMaxReplenishQtyRange() {
        return ((limitOrderAcceptedPresenceBits() >>> 5) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedMaxReplenishTimeRange is present.
     *
     * @return bit 6 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMaxReplenishTimeRange() {
        return ((limitOrderAcceptedPresenceBits() >>> 6) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedReferencePriceTarget is present.
     *
     * @return bit 7 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedReferencePriceTarget() {
        return ((limitOrderAcceptedPresenceBits() >>> 7) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedExpireTime is present.
     *
     * @return bit 8 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedExpireTime() {
        return ((limitOrderAcceptedPresenceBits() >>> 8) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedUserData is present.
     *
     * @return bit 9 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedUserData() {
        return ((limitOrderAcceptedPresenceBits() >>> 9) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedMpid is present.
     *
     * @return bit 10 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMpid() {
        return ((limitOrderAcceptedPresenceBits() >>> 10) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedMemberGroup is present.
     *
     * @return bit 11 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMemberGroup() {
        return ((limitOrderAcceptedPresenceBits() >>> 11) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedLocateBroker is present.
     *
     * @return bit 12 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedLocateBroker() {
        return ((limitOrderAcceptedPresenceBits() >>> 12) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedRankPrice is present.
     *
     * @return bit 13 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedRankPrice() {
        return ((limitOrderAcceptedPresenceBits() >>> 13) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedDisplayPrice is present.
     *
     * @return bit 14 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedDisplayPrice() {
        return ((limitOrderAcceptedPresenceBits() >>> 14) & 1L) != 0L;
    }

    /**
     * Set when limitOrderAcceptedMinQtyInstruction is present.
     *
     * @return bit 15 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public boolean limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMinQtyInstruction() {
        return ((limitOrderAcceptedPresenceBits() >>> 15) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 16 through 31 of {@link #limitOrderAcceptedPresenceBits()}
     */
    public int limitOrderAcceptedPresenceBitsReserved() {
        return (int) ((limitOrderAcceptedPresenceBits() >>> 16) & 0xFFFFL);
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
    public int limitOrderAcceptedBitFields() {
        return Codec.getIntLE(buffer, offset + LIMIT_ORDER_ACCEPTED_BIT_FIELDS_OFFSET);
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #limitOrderAcceptedBitFields()}
     */
    public int limitOrderAcceptedBitFieldsSide() {
        return (int) (limitOrderAcceptedBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #limitOrderAcceptedBitFields()}
     */
    public boolean limitOrderAcceptedBitFieldsIsLocateRequired() {
        return ((limitOrderAcceptedBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * Enum TimeInForce.
     *
     * @return bits 4 through 7 of {@link #limitOrderAcceptedBitFields()}
     */
    public int limitOrderAcceptedBitFieldsTimeInForce() {
        return (int) ((limitOrderAcceptedBitFields() >>> 4) & 0xFL);
    }

    /**
     * Enum OrderCapacity.
     *
     * @return bits 8 through 10 of {@link #limitOrderAcceptedBitFields()}
     */
    public int limitOrderAcceptedBitFieldsOrderCapacity() {
        return (int) ((limitOrderAcceptedBitFields() >>> 8) & 0x7L);
    }

    /**
     * True for Reg NMS Intermarket sweep orders, false otherwise.
     *
     * @return bit 11 of {@link #limitOrderAcceptedBitFields()}
     */
    public boolean limitOrderAcceptedBitFieldsIsIso() {
        return ((limitOrderAcceptedBitFields() >>> 11) & 1L) != 0L;
    }

    /**
     * True if any of the order quantity is hidden, false for order quantity to be displayed.
     *
     * @return bit 12 of {@link #limitOrderAcceptedBitFields()}
     */
    public boolean limitOrderAcceptedBitFieldsIsHidden() {
        return ((limitOrderAcceptedBitFields() >>> 12) & 1L) != 0L;
    }

    /**
     * True to only add the order to the book if it would be added as a resting order with no quantity executed.
     *
     * @return bit 13 of {@link #limitOrderAcceptedBitFields()}
     */
    public boolean limitOrderAcceptedBitFieldsIsPostOnly() {
        return ((limitOrderAcceptedBitFields() >>> 13) & 1L) != 0L;
    }

    /**
     * True to cancel the order at entry if market conditions are crossed.
     *
     * @return bit 14 of {@link #limitOrderAcceptedBitFields()}
     */
    public boolean limitOrderAcceptedBitFieldsCancelAtEntryIfCrossed() {
        return ((limitOrderAcceptedBitFields() >>> 14) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 15 through 31 of {@link #limitOrderAcceptedBitFields()}
     */
    public int limitOrderAcceptedBitFieldsReserved() {
        return (int) ((limitOrderAcceptedBitFields() >>> 15) & 0x1FFFFL);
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
     * Gets whether {@link #limitOrderAcceptedSelfMatchScope()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedSelfMatchScope() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedSelfMatchScope();
    }

    /**
     * Enum LimitOrderAcceptedSelfMatchScope.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderAcceptedSelfMatchScopeRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedSelfMatchScope()} says it is not on the wire
     */
    public LimitOrderAcceptedSelfMatchScope limitOrderAcceptedSelfMatchScope() {
        return LimitOrderAcceptedSelfMatchScope.get(limitOrderAcceptedSelfMatchScopeRaw());
    }

    /**
     * Enum LimitOrderAcceptedSelfMatchScope.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedSelfMatchScope()} says it is not on the wire
     */
    public byte limitOrderAcceptedSelfMatchScopeRaw() {
        if (!hasLimitOrderAcceptedSelfMatchScope()) {
            throw new IllegalStateException("Limit Order Accepted Self Match Scope is not on the wire");
        }
        return buffer.getByte(offset + LIMIT_ORDER_ACCEPTED_SELF_MATCH_SCOPE_OFFSET);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedSelfMatchInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedSelfMatchInstruction() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedSelfMatchInstruction();
    }

    /**
     * Enum LimitOrderAcceptedSelfMatchInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderAcceptedSelfMatchInstructionRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedSelfMatchInstruction()} says it is not on the wire
     */
    public LimitOrderAcceptedSelfMatchInstruction limitOrderAcceptedSelfMatchInstruction() {
        return LimitOrderAcceptedSelfMatchInstruction.get(limitOrderAcceptedSelfMatchInstructionRaw());
    }

    /**
     * Enum LimitOrderAcceptedSelfMatchInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedSelfMatchInstruction()} says it is not on the wire
     */
    public byte limitOrderAcceptedSelfMatchInstructionRaw() {
        if (!hasLimitOrderAcceptedSelfMatchInstruction()) {
            throw new IllegalStateException("Limit Order Accepted Self Match Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfLimitOrderAcceptedSelfMatchInstruction());
    }

    private int offsetOfLimitOrderAcceptedSelfMatchInstruction() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedPriceSlideInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedPriceSlideInstruction() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedPriceSlideInstruction();
    }

    /**
     * Enum LimitOrderAcceptedPriceSlideInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderAcceptedPriceSlideInstructionRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedPriceSlideInstruction()} says it is not on the wire
     */
    public LimitOrderAcceptedPriceSlideInstruction limitOrderAcceptedPriceSlideInstruction() {
        return LimitOrderAcceptedPriceSlideInstruction.get(limitOrderAcceptedPriceSlideInstructionRaw());
    }

    /**
     * Enum LimitOrderAcceptedPriceSlideInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedPriceSlideInstruction()} says it is not on the wire
     */
    public byte limitOrderAcceptedPriceSlideInstructionRaw() {
        if (!hasLimitOrderAcceptedPriceSlideInstruction()) {
            throw new IllegalStateException("Limit Order Accepted Price Slide Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfLimitOrderAcceptedPriceSlideInstruction());
    }

    private int offsetOfLimitOrderAcceptedPriceSlideInstruction() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedMinQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedMinQty() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMinQty();
    }

    /**
     * Smallest number of shares the order will execute.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedMinQty()} says it is not on the wire
     */
    public int limitOrderAcceptedMinQty() {
        if (!hasLimitOrderAcceptedMinQty()) {
            throw new IllegalStateException("Limit Order Accepted Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLimitOrderAcceptedMinQty());
    }

    private int offsetOfLimitOrderAcceptedMinQty() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedMaxFloorQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedMaxFloorQty() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMaxFloorQty();
    }

    /**
     * Quantity to be displayed at one time with remaining quantity not displayed on the book.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedMaxFloorQty()} says it is not on the wire
     */
    public int limitOrderAcceptedMaxFloorQty() {
        if (!hasLimitOrderAcceptedMaxFloorQty()) {
            throw new IllegalStateException("Limit Order Accepted Max Floor Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLimitOrderAcceptedMaxFloorQty());
    }

    private int offsetOfLimitOrderAcceptedMaxFloorQty() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedMaxReplenishQtyRange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedMaxReplenishQtyRange() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMaxReplenishQtyRange();
    }

    /**
     * Defines the maximum range to be used when calculating a random refresh quantity.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedMaxReplenishQtyRange()} says it is not on the wire
     */
    public int limitOrderAcceptedMaxReplenishQtyRange() {
        if (!hasLimitOrderAcceptedMaxReplenishQtyRange()) {
            throw new IllegalStateException("Limit Order Accepted Max Replenish Qty Range is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLimitOrderAcceptedMaxReplenishQtyRange());
    }

    private int offsetOfLimitOrderAcceptedMaxReplenishQtyRange() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedMaxReplenishTimeRange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedMaxReplenishTimeRange() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMaxReplenishTimeRange();
    }

    /**
     * Defines the maximum range to be used when calculating a random refresh time, in nanoseconds.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedMaxReplenishTimeRange()} says it is not on the wire
     */
    public long limitOrderAcceptedMaxReplenishTimeRange() {
        if (!hasLimitOrderAcceptedMaxReplenishTimeRange()) {
            throw new IllegalStateException("Limit Order Accepted Max Replenish Time Range is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderAcceptedMaxReplenishTimeRange());
    }

    private int offsetOfLimitOrderAcceptedMaxReplenishTimeRange() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishQtyRange() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedReferencePriceTarget()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedReferencePriceTarget() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedReferencePriceTarget();
    }

    /**
     * The target relative to the reference base price in basis points of the NBBO spread.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedReferencePriceTarget()} says it is not on the wire
     */
    public short limitOrderAcceptedReferencePriceTarget() {
        if (!hasLimitOrderAcceptedReferencePriceTarget()) {
            throw new IllegalStateException("Limit Order Accepted Reference Price Target is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfLimitOrderAcceptedReferencePriceTarget());
    }

    private int offsetOfLimitOrderAcceptedReferencePriceTarget() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishTimeRange() ? 8 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedExpireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedExpireTime() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedExpireTime();
    }

    /**
     * Timestamp at which the order's open quantity will be canceled, valid only with GTT time in force.
     *
     * @return nanoseconds since the Unix epoch
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedExpireTime()} says it is not on the wire
     */
    public long limitOrderAcceptedExpireTime() {
        if (!hasLimitOrderAcceptedExpireTime()) {
            throw new IllegalStateException("Limit Order Accepted Expire Time is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderAcceptedExpireTime());
    }

    private int offsetOfLimitOrderAcceptedExpireTime() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderAcceptedReferencePriceTarget() ? 2 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedUserData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedUserData() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedUserData();
    }

    /**
     * Pass-through field for use by clients, not used by the Exchange.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedUserData()} says it is not on the wire
     */
    public long limitOrderAcceptedUserData() {
        if (!hasLimitOrderAcceptedUserData()) {
            throw new IllegalStateException("Limit Order Accepted User Data is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderAcceptedUserData());
    }

    private int offsetOfLimitOrderAcceptedUserData() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderAcceptedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderAcceptedExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedMpid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedMpid() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMpid();
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedMpid()} says it is not on the wire
     */
    public TextView limitOrderAcceptedMpid() {
        if (!hasLimitOrderAcceptedMpid()) {
            throw new IllegalStateException("Limit Order Accepted Mpid is not on the wire");
        }
        return limitOrderAcceptedMpidView.wrap(buffer, offset + offsetOfLimitOrderAcceptedMpid());
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedMpid()} says it is not on the wire
     */
    public long limitOrderAcceptedMpidRaw() {
        if (!hasLimitOrderAcceptedMpid()) {
            throw new IllegalStateException("Limit Order Accepted Mpid is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfLimitOrderAcceptedMpid()) & 0xFFFFFFFFL);
    }

    private int offsetOfLimitOrderAcceptedMpid() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderAcceptedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderAcceptedExpireTime() ? 8 : 0) + (hasLimitOrderAcceptedUserData() ? 8 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedMemberGroup()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedMemberGroup() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMemberGroup();
    }

    /**
     * Member supplied grouping.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedMemberGroup()} says it is not on the wire
     */
    public TextView limitOrderAcceptedMemberGroup() {
        if (!hasLimitOrderAcceptedMemberGroup()) {
            throw new IllegalStateException("Limit Order Accepted Member Group is not on the wire");
        }
        return limitOrderAcceptedMemberGroupView.wrap(buffer, offset + offsetOfLimitOrderAcceptedMemberGroup());
    }

    /**
     * Member supplied grouping.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedMemberGroup()} says it is not on the wire
     */
    public long limitOrderAcceptedMemberGroupRaw() {
        if (!hasLimitOrderAcceptedMemberGroup()) {
            throw new IllegalStateException("Limit Order Accepted Member Group is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfLimitOrderAcceptedMemberGroup()) & 0xFFFFL);
    }

    private int offsetOfLimitOrderAcceptedMemberGroup() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderAcceptedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderAcceptedExpireTime() ? 8 : 0) + (hasLimitOrderAcceptedUserData() ? 8 : 0) + (hasLimitOrderAcceptedMpid() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedLocateBroker() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedLocateBroker();
    }

    /**
     * Identifies the broker that has loaned the stock to settle the short sale.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedLocateBroker()} says it is not on the wire
     */
    public TextView limitOrderAcceptedLocateBroker() {
        if (!hasLimitOrderAcceptedLocateBroker()) {
            throw new IllegalStateException("Limit Order Accepted Locate Broker is not on the wire");
        }
        return limitOrderAcceptedLocateBrokerView.wrap(buffer, offset + offsetOfLimitOrderAcceptedLocateBroker());
    }

    /**
     * Identifies the broker that has loaned the stock to settle the short sale.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedLocateBroker()} says it is not on the wire
     */
    public long limitOrderAcceptedLocateBrokerRaw() {
        if (!hasLimitOrderAcceptedLocateBroker()) {
            throw new IllegalStateException("Limit Order Accepted Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfLimitOrderAcceptedLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfLimitOrderAcceptedLocateBroker() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderAcceptedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderAcceptedExpireTime() ? 8 : 0) + (hasLimitOrderAcceptedUserData() ? 8 : 0) + (hasLimitOrderAcceptedMpid() ? 4 : 0) + (hasLimitOrderAcceptedMemberGroup() ? 2 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedRankPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedRankPrice() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedRankPrice();
    }

    /**
     * Optional rank price, when different from limit price.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_ORDER_ACCEPTED_RANK_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedRankPrice()} says it is not on the wire
     */
    public long limitOrderAcceptedRankPrice() {
        if (!hasLimitOrderAcceptedRankPrice()) {
            throw new IllegalStateException("Limit Order Accepted Rank Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderAcceptedRankPrice());
    }

    private int offsetOfLimitOrderAcceptedRankPrice() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderAcceptedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderAcceptedExpireTime() ? 8 : 0) + (hasLimitOrderAcceptedUserData() ? 8 : 0) + (hasLimitOrderAcceptedMpid() ? 4 : 0) + (hasLimitOrderAcceptedMemberGroup() ? 2 : 0) + (hasLimitOrderAcceptedLocateBroker() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedDisplayPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedDisplayPrice() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedDisplayPrice();
    }

    /**
     * Optional display price, when different from limit price.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_ORDER_ACCEPTED_DISPLAY_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedDisplayPrice()} says it is not on the wire
     */
    public long limitOrderAcceptedDisplayPrice() {
        if (!hasLimitOrderAcceptedDisplayPrice()) {
            throw new IllegalStateException("Limit Order Accepted Display Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderAcceptedDisplayPrice());
    }

    private int offsetOfLimitOrderAcceptedDisplayPrice() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderAcceptedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderAcceptedExpireTime() ? 8 : 0) + (hasLimitOrderAcceptedUserData() ? 8 : 0) + (hasLimitOrderAcceptedMpid() ? 4 : 0) + (hasLimitOrderAcceptedMemberGroup() ? 2 : 0) + (hasLimitOrderAcceptedLocateBroker() ? 4 : 0) + (hasLimitOrderAcceptedRankPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #limitOrderAcceptedMinQtyInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderAcceptedMinQtyInstruction() {
        return limitOrderAcceptedPresenceBitsHasLimitOrderAcceptedMinQtyInstruction();
    }

    /**
     * Enum LimitOrderAcceptedMinQtyInstruction. The MinQtyInstruction applied to the order.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderAcceptedMinQtyInstructionRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedMinQtyInstruction()} says it is not on the wire
     */
    public LimitOrderAcceptedMinQtyInstruction limitOrderAcceptedMinQtyInstruction() {
        return LimitOrderAcceptedMinQtyInstruction.get(limitOrderAcceptedMinQtyInstructionRaw());
    }

    /**
     * Enum LimitOrderAcceptedMinQtyInstruction. The MinQtyInstruction applied to the order.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderAcceptedMinQtyInstruction()} says it is not on the wire
     */
    public byte limitOrderAcceptedMinQtyInstructionRaw() {
        if (!hasLimitOrderAcceptedMinQtyInstruction()) {
            throw new IllegalStateException("Limit Order Accepted Min Qty Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfLimitOrderAcceptedMinQtyInstruction());
    }

    private int offsetOfLimitOrderAcceptedMinQtyInstruction() {
        return 46 + (hasLimitOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasLimitOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderAcceptedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderAcceptedMinQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxFloorQty() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderAcceptedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderAcceptedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderAcceptedExpireTime() ? 8 : 0) + (hasLimitOrderAcceptedUserData() ? 8 : 0) + (hasLimitOrderAcceptedMpid() ? 4 : 0) + (hasLimitOrderAcceptedMemberGroup() ? 2 : 0) + (hasLimitOrderAcceptedLocateBroker() ? 4 : 0) + (hasLimitOrderAcceptedRankPrice() ? 8 : 0) + (hasLimitOrderAcceptedDisplayPrice() ? 8 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("limitOrderAcceptedPresenceBits=").append(limitOrderAcceptedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", orderId=").append(orderId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", limitOrderAcceptedBitFields=").append(limitOrderAcceptedBitFields());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", price=").append(price());
        if (hasLimitOrderAcceptedSelfMatchScope()) {
            LimitOrderAcceptedSelfMatchScope limitOrderAcceptedSelfMatchScope = limitOrderAcceptedSelfMatchScope();
            if (limitOrderAcceptedSelfMatchScope == null) {
                builder.append(", limitOrderAcceptedSelfMatchScope=").append(limitOrderAcceptedSelfMatchScopeRaw());
            }
            else {
                builder.append(", limitOrderAcceptedSelfMatchScope=").append(limitOrderAcceptedSelfMatchScope.name());
            }
        }
        if (hasLimitOrderAcceptedSelfMatchInstruction()) {
            LimitOrderAcceptedSelfMatchInstruction limitOrderAcceptedSelfMatchInstruction = limitOrderAcceptedSelfMatchInstruction();
            if (limitOrderAcceptedSelfMatchInstruction == null) {
                builder.append(", limitOrderAcceptedSelfMatchInstruction=").append(limitOrderAcceptedSelfMatchInstructionRaw());
            }
            else {
                builder.append(", limitOrderAcceptedSelfMatchInstruction=").append(limitOrderAcceptedSelfMatchInstruction.name());
            }
        }
        if (hasLimitOrderAcceptedPriceSlideInstruction()) {
            LimitOrderAcceptedPriceSlideInstruction limitOrderAcceptedPriceSlideInstruction = limitOrderAcceptedPriceSlideInstruction();
            if (limitOrderAcceptedPriceSlideInstruction == null) {
                builder.append(", limitOrderAcceptedPriceSlideInstruction=").append(limitOrderAcceptedPriceSlideInstructionRaw());
            }
            else {
                builder.append(", limitOrderAcceptedPriceSlideInstruction=").append(limitOrderAcceptedPriceSlideInstruction.name());
            }
        }
        if (hasLimitOrderAcceptedMinQty()) {
            builder.append(", limitOrderAcceptedMinQty=").append(limitOrderAcceptedMinQty());
        }
        if (hasLimitOrderAcceptedMaxFloorQty()) {
            builder.append(", limitOrderAcceptedMaxFloorQty=").append(limitOrderAcceptedMaxFloorQty());
        }
        if (hasLimitOrderAcceptedMaxReplenishQtyRange()) {
            builder.append(", limitOrderAcceptedMaxReplenishQtyRange=").append(limitOrderAcceptedMaxReplenishQtyRange());
        }
        if (hasLimitOrderAcceptedMaxReplenishTimeRange()) {
            builder.append(", limitOrderAcceptedMaxReplenishTimeRange=").append(limitOrderAcceptedMaxReplenishTimeRange());
        }
        if (hasLimitOrderAcceptedReferencePriceTarget()) {
            builder.append(", limitOrderAcceptedReferencePriceTarget=").append(limitOrderAcceptedReferencePriceTarget());
        }
        if (hasLimitOrderAcceptedExpireTime()) {
            builder.append(", limitOrderAcceptedExpireTime=").append(limitOrderAcceptedExpireTime());
        }
        if (hasLimitOrderAcceptedUserData()) {
            builder.append(", limitOrderAcceptedUserData=").append(limitOrderAcceptedUserData());
        }
        if (hasLimitOrderAcceptedMpid()) {
            builder.append(", limitOrderAcceptedMpid=").append(limitOrderAcceptedMpid());
        }
        if (hasLimitOrderAcceptedMemberGroup()) {
            builder.append(", limitOrderAcceptedMemberGroup=").append(limitOrderAcceptedMemberGroup());
        }
        if (hasLimitOrderAcceptedLocateBroker()) {
            builder.append(", limitOrderAcceptedLocateBroker=").append(limitOrderAcceptedLocateBroker());
        }
        if (hasLimitOrderAcceptedRankPrice()) {
            builder.append(", limitOrderAcceptedRankPrice=").append(limitOrderAcceptedRankPrice());
        }
        if (hasLimitOrderAcceptedDisplayPrice()) {
            builder.append(", limitOrderAcceptedDisplayPrice=").append(limitOrderAcceptedDisplayPrice());
        }
        if (hasLimitOrderAcceptedMinQtyInstruction()) {
            LimitOrderAcceptedMinQtyInstruction limitOrderAcceptedMinQtyInstruction = limitOrderAcceptedMinQtyInstruction();
            if (limitOrderAcceptedMinQtyInstruction == null) {
                builder.append(", limitOrderAcceptedMinQtyInstruction=").append(limitOrderAcceptedMinQtyInstructionRaw());
            }
            else {
                builder.append(", limitOrderAcceptedMinQtyInstruction=").append(limitOrderAcceptedMinQtyInstruction.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
