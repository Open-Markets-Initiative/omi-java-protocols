package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderRejectedMinQtyInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderRejectedPriceSlideInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderRejectedReason;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderRejectedSelfMatchInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LimitOrderRejectedSelfMatchScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the LimitOrderRejectedMessage message from the Seed protocol.
 *
 * <p>
 * The submitted limit order has been rejected by the Exchange.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LimitOrderRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Limit Order Rejected Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 39;

    /**
     * Where {@link #limitOrderRejectedPresenceBits()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_REJECTED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 4;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 12;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 20;

    /**
     * Where {@link #limitOrderRejectedBitFields()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_REJECTED_BIT_FIELDS_OFFSET = 24;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 28;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #limitOrderRejectedReason()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_REJECTED_REASON_OFFSET = 38;

    /**
     * Where {@link #limitOrderRejectedSelfMatchScope()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_REJECTED_SELF_MATCH_SCOPE_OFFSET = 39;

    private final TextView limitOrderRejectedMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView limitOrderRejectedMemberGroupView = new TextView(2, (byte) ' ', false, true);

    private final TextView limitOrderRejectedLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LimitOrderRejectedMessage() {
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
        if (hasLimitOrderRejectedSelfMatchScope()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedSelfMatchInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedPriceSlideInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedMinQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedMaxFloorQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedMaxReplenishQtyRange()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedMaxReplenishTimeRange()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedReferencePriceTarget()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedExpireTime()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedUserData()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedMpid()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedMemberGroup()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedLocateBroker()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLimitOrderRejectedMinQtyInstruction()) {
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
    public int limitOrderRejectedPresenceBits() {
        return Codec.getIntLE(buffer, offset + LIMIT_ORDER_REJECTED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when limitOrderRejectedSelfMatchScope is present.
     *
     * @return bit 0 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedSelfMatchScope() {
        return (limitOrderRejectedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedSelfMatchInstruction is present.
     *
     * @return bit 1 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedSelfMatchInstruction() {
        return ((limitOrderRejectedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedPriceSlideInstruction is present.
     *
     * @return bit 2 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedPriceSlideInstruction() {
        return ((limitOrderRejectedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedMinQty is present.
     *
     * @return bit 3 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedMinQty() {
        return ((limitOrderRejectedPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedMaxFloorQty is present.
     *
     * @return bit 4 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedMaxFloorQty() {
        return ((limitOrderRejectedPresenceBits() >>> 4) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedMaxReplenishQtyRange is present.
     *
     * @return bit 5 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedMaxReplenishQtyRange() {
        return ((limitOrderRejectedPresenceBits() >>> 5) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedMaxReplenishTimeRange is present.
     *
     * @return bit 6 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedMaxReplenishTimeRange() {
        return ((limitOrderRejectedPresenceBits() >>> 6) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedReferencePriceTarget is present.
     *
     * @return bit 7 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedReferencePriceTarget() {
        return ((limitOrderRejectedPresenceBits() >>> 7) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedExpireTime is present.
     *
     * @return bit 8 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedExpireTime() {
        return ((limitOrderRejectedPresenceBits() >>> 8) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedUserData is present.
     *
     * @return bit 9 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedUserData() {
        return ((limitOrderRejectedPresenceBits() >>> 9) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedMpid is present.
     *
     * @return bit 10 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedMpid() {
        return ((limitOrderRejectedPresenceBits() >>> 10) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedMemberGroup is present.
     *
     * @return bit 11 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedMemberGroup() {
        return ((limitOrderRejectedPresenceBits() >>> 11) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedLocateBroker is present.
     *
     * @return bit 12 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedLocateBroker() {
        return ((limitOrderRejectedPresenceBits() >>> 12) & 1L) != 0L;
    }

    /**
     * Set when limitOrderRejectedMinQtyInstruction is present.
     *
     * @return bit 13 of {@link #limitOrderRejectedPresenceBits()}
     */
    public boolean limitOrderRejectedPresenceBitsHasLimitOrderRejectedMinQtyInstruction() {
        return ((limitOrderRejectedPresenceBits() >>> 13) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 14 through 31 of {@link #limitOrderRejectedPresenceBits()}
     */
    public int limitOrderRejectedPresenceBitsReserved() {
        return (int) ((limitOrderRejectedPresenceBits() >>> 14) & 0x3FFFFL);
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
    public int limitOrderRejectedBitFields() {
        return Codec.getIntLE(buffer, offset + LIMIT_ORDER_REJECTED_BIT_FIELDS_OFFSET);
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #limitOrderRejectedBitFields()}
     */
    public int limitOrderRejectedBitFieldsSide() {
        return (int) (limitOrderRejectedBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #limitOrderRejectedBitFields()}
     */
    public boolean limitOrderRejectedBitFieldsIsLocateRequired() {
        return ((limitOrderRejectedBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * Enum TimeInForce.
     *
     * @return bits 4 through 7 of {@link #limitOrderRejectedBitFields()}
     */
    public int limitOrderRejectedBitFieldsTimeInForce() {
        return (int) ((limitOrderRejectedBitFields() >>> 4) & 0xFL);
    }

    /**
     * Enum OrderCapacity.
     *
     * @return bits 8 through 10 of {@link #limitOrderRejectedBitFields()}
     */
    public int limitOrderRejectedBitFieldsOrderCapacity() {
        return (int) ((limitOrderRejectedBitFields() >>> 8) & 0x7L);
    }

    /**
     * True for Reg NMS Intermarket sweep orders, false otherwise.
     *
     * @return bit 11 of {@link #limitOrderRejectedBitFields()}
     */
    public boolean limitOrderRejectedBitFieldsIsIso() {
        return ((limitOrderRejectedBitFields() >>> 11) & 1L) != 0L;
    }

    /**
     * True if any of the order quantity is hidden, false for order quantity to be displayed.
     *
     * @return bit 12 of {@link #limitOrderRejectedBitFields()}
     */
    public boolean limitOrderRejectedBitFieldsIsHidden() {
        return ((limitOrderRejectedBitFields() >>> 12) & 1L) != 0L;
    }

    /**
     * True to only add the order to the book if it would be added as a resting order with no quantity executed.
     *
     * @return bit 13 of {@link #limitOrderRejectedBitFields()}
     */
    public boolean limitOrderRejectedBitFieldsIsPostOnly() {
        return ((limitOrderRejectedBitFields() >>> 13) & 1L) != 0L;
    }

    /**
     * True to cancel the order at entry if market conditions are crossed.
     *
     * @return bit 14 of {@link #limitOrderRejectedBitFields()}
     */
    public boolean limitOrderRejectedBitFieldsCancelAtEntryIfCrossed() {
        return ((limitOrderRejectedBitFields() >>> 14) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 15 through 31 of {@link #limitOrderRejectedBitFields()}
     */
    public int limitOrderRejectedBitFieldsReserved() {
        return (int) ((limitOrderRejectedBitFields() >>> 15) & 0x1FFFFL);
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
     * Enum LimitOrderRejectedReason.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderRejectedReasonRaw()}
     */
    public LimitOrderRejectedReason limitOrderRejectedReason() {
        return LimitOrderRejectedReason.get(limitOrderRejectedReasonRaw());
    }

    /**
     * Enum LimitOrderRejectedReason.
     *
     * @return the value as it was sent
     */
    public byte limitOrderRejectedReasonRaw() {
        return buffer.getByte(offset + LIMIT_ORDER_REJECTED_REASON_OFFSET);
    }

    /**
     * Gets whether {@link #limitOrderRejectedSelfMatchScope()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedSelfMatchScope() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedSelfMatchScope();
    }

    /**
     * Enum LimitOrderRejectedSelfMatchScope.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderRejectedSelfMatchScopeRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedSelfMatchScope()} says it is not on the wire
     */
    public LimitOrderRejectedSelfMatchScope limitOrderRejectedSelfMatchScope() {
        return LimitOrderRejectedSelfMatchScope.get(limitOrderRejectedSelfMatchScopeRaw());
    }

    /**
     * Enum LimitOrderRejectedSelfMatchScope.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedSelfMatchScope()} says it is not on the wire
     */
    public byte limitOrderRejectedSelfMatchScopeRaw() {
        if (!hasLimitOrderRejectedSelfMatchScope()) {
            throw new IllegalStateException("Limit Order Rejected Self Match Scope is not on the wire");
        }
        return buffer.getByte(offset + LIMIT_ORDER_REJECTED_SELF_MATCH_SCOPE_OFFSET);
    }

    /**
     * Gets whether {@link #limitOrderRejectedSelfMatchInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedSelfMatchInstruction() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedSelfMatchInstruction();
    }

    /**
     * Enum LimitOrderRejectedSelfMatchInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderRejectedSelfMatchInstructionRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedSelfMatchInstruction()} says it is not on the wire
     */
    public LimitOrderRejectedSelfMatchInstruction limitOrderRejectedSelfMatchInstruction() {
        return LimitOrderRejectedSelfMatchInstruction.get(limitOrderRejectedSelfMatchInstructionRaw());
    }

    /**
     * Enum LimitOrderRejectedSelfMatchInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedSelfMatchInstruction()} says it is not on the wire
     */
    public byte limitOrderRejectedSelfMatchInstructionRaw() {
        if (!hasLimitOrderRejectedSelfMatchInstruction()) {
            throw new IllegalStateException("Limit Order Rejected Self Match Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfLimitOrderRejectedSelfMatchInstruction());
    }

    private int offsetOfLimitOrderRejectedSelfMatchInstruction() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedPriceSlideInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedPriceSlideInstruction() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedPriceSlideInstruction();
    }

    /**
     * Enum LimitOrderRejectedPriceSlideInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderRejectedPriceSlideInstructionRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedPriceSlideInstruction()} says it is not on the wire
     */
    public LimitOrderRejectedPriceSlideInstruction limitOrderRejectedPriceSlideInstruction() {
        return LimitOrderRejectedPriceSlideInstruction.get(limitOrderRejectedPriceSlideInstructionRaw());
    }

    /**
     * Enum LimitOrderRejectedPriceSlideInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedPriceSlideInstruction()} says it is not on the wire
     */
    public byte limitOrderRejectedPriceSlideInstructionRaw() {
        if (!hasLimitOrderRejectedPriceSlideInstruction()) {
            throw new IllegalStateException("Limit Order Rejected Price Slide Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfLimitOrderRejectedPriceSlideInstruction());
    }

    private int offsetOfLimitOrderRejectedPriceSlideInstruction() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedMinQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedMinQty() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedMinQty();
    }

    /**
     * Smallest number of shares the order will execute.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedMinQty()} says it is not on the wire
     */
    public int limitOrderRejectedMinQty() {
        if (!hasLimitOrderRejectedMinQty()) {
            throw new IllegalStateException("Limit Order Rejected Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLimitOrderRejectedMinQty());
    }

    private int offsetOfLimitOrderRejectedMinQty() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedMaxFloorQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedMaxFloorQty() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedMaxFloorQty();
    }

    /**
     * Quantity to be displayed at one time.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedMaxFloorQty()} says it is not on the wire
     */
    public int limitOrderRejectedMaxFloorQty() {
        if (!hasLimitOrderRejectedMaxFloorQty()) {
            throw new IllegalStateException("Limit Order Rejected Max Floor Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLimitOrderRejectedMaxFloorQty());
    }

    private int offsetOfLimitOrderRejectedMaxFloorQty() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderRejectedMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedMaxReplenishQtyRange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedMaxReplenishQtyRange() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedMaxReplenishQtyRange();
    }

    /**
     * Maximum range for random refresh quantity.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedMaxReplenishQtyRange()} says it is not on the wire
     */
    public int limitOrderRejectedMaxReplenishQtyRange() {
        if (!hasLimitOrderRejectedMaxReplenishQtyRange()) {
            throw new IllegalStateException("Limit Order Rejected Max Replenish Qty Range is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLimitOrderRejectedMaxReplenishQtyRange());
    }

    private int offsetOfLimitOrderRejectedMaxReplenishQtyRange() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderRejectedMinQty() ? 4 : 0) + (hasLimitOrderRejectedMaxFloorQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedMaxReplenishTimeRange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedMaxReplenishTimeRange() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedMaxReplenishTimeRange();
    }

    /**
     * Maximum range for random refresh time.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedMaxReplenishTimeRange()} says it is not on the wire
     */
    public long limitOrderRejectedMaxReplenishTimeRange() {
        if (!hasLimitOrderRejectedMaxReplenishTimeRange()) {
            throw new IllegalStateException("Limit Order Rejected Max Replenish Time Range is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderRejectedMaxReplenishTimeRange());
    }

    private int offsetOfLimitOrderRejectedMaxReplenishTimeRange() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderRejectedMinQty() ? 4 : 0) + (hasLimitOrderRejectedMaxFloorQty() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishQtyRange() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedReferencePriceTarget()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedReferencePriceTarget() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedReferencePriceTarget();
    }

    /**
     * Basis points relative to the NBBO spread.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedReferencePriceTarget()} says it is not on the wire
     */
    public short limitOrderRejectedReferencePriceTarget() {
        if (!hasLimitOrderRejectedReferencePriceTarget()) {
            throw new IllegalStateException("Limit Order Rejected Reference Price Target is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfLimitOrderRejectedReferencePriceTarget());
    }

    private int offsetOfLimitOrderRejectedReferencePriceTarget() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderRejectedMinQty() ? 4 : 0) + (hasLimitOrderRejectedMaxFloorQty() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishTimeRange() ? 8 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedExpireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedExpireTime() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedExpireTime();
    }

    /**
     * Timestamp at which the order will be canceled.
     *
     * @return nanoseconds since the Unix epoch
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedExpireTime()} says it is not on the wire
     */
    public long limitOrderRejectedExpireTime() {
        if (!hasLimitOrderRejectedExpireTime()) {
            throw new IllegalStateException("Limit Order Rejected Expire Time is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderRejectedExpireTime());
    }

    private int offsetOfLimitOrderRejectedExpireTime() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderRejectedMinQty() ? 4 : 0) + (hasLimitOrderRejectedMaxFloorQty() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderRejectedReferencePriceTarget() ? 2 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedUserData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedUserData() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedUserData();
    }

    /**
     * Pass-through field.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedUserData()} says it is not on the wire
     */
    public long limitOrderRejectedUserData() {
        if (!hasLimitOrderRejectedUserData()) {
            throw new IllegalStateException("Limit Order Rejected User Data is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLimitOrderRejectedUserData());
    }

    private int offsetOfLimitOrderRejectedUserData() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderRejectedMinQty() ? 4 : 0) + (hasLimitOrderRejectedMaxFloorQty() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderRejectedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderRejectedExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedMpid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedMpid() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedMpid();
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedMpid()} says it is not on the wire
     */
    public TextView limitOrderRejectedMpid() {
        if (!hasLimitOrderRejectedMpid()) {
            throw new IllegalStateException("Limit Order Rejected Mpid is not on the wire");
        }
        return limitOrderRejectedMpidView.wrap(buffer, offset + offsetOfLimitOrderRejectedMpid());
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedMpid()} says it is not on the wire
     */
    public long limitOrderRejectedMpidRaw() {
        if (!hasLimitOrderRejectedMpid()) {
            throw new IllegalStateException("Limit Order Rejected Mpid is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfLimitOrderRejectedMpid()) & 0xFFFFFFFFL);
    }

    private int offsetOfLimitOrderRejectedMpid() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderRejectedMinQty() ? 4 : 0) + (hasLimitOrderRejectedMaxFloorQty() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderRejectedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderRejectedExpireTime() ? 8 : 0) + (hasLimitOrderRejectedUserData() ? 8 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedMemberGroup()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedMemberGroup() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedMemberGroup();
    }

    /**
     * Member supplied grouping.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedMemberGroup()} says it is not on the wire
     */
    public TextView limitOrderRejectedMemberGroup() {
        if (!hasLimitOrderRejectedMemberGroup()) {
            throw new IllegalStateException("Limit Order Rejected Member Group is not on the wire");
        }
        return limitOrderRejectedMemberGroupView.wrap(buffer, offset + offsetOfLimitOrderRejectedMemberGroup());
    }

    /**
     * Member supplied grouping.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedMemberGroup()} says it is not on the wire
     */
    public long limitOrderRejectedMemberGroupRaw() {
        if (!hasLimitOrderRejectedMemberGroup()) {
            throw new IllegalStateException("Limit Order Rejected Member Group is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfLimitOrderRejectedMemberGroup()) & 0xFFFFL);
    }

    private int offsetOfLimitOrderRejectedMemberGroup() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderRejectedMinQty() ? 4 : 0) + (hasLimitOrderRejectedMaxFloorQty() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderRejectedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderRejectedExpireTime() ? 8 : 0) + (hasLimitOrderRejectedUserData() ? 8 : 0) + (hasLimitOrderRejectedMpid() ? 4 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedLocateBroker() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedLocateBroker();
    }

    /**
     * Locate broker.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedLocateBroker()} says it is not on the wire
     */
    public TextView limitOrderRejectedLocateBroker() {
        if (!hasLimitOrderRejectedLocateBroker()) {
            throw new IllegalStateException("Limit Order Rejected Locate Broker is not on the wire");
        }
        return limitOrderRejectedLocateBrokerView.wrap(buffer, offset + offsetOfLimitOrderRejectedLocateBroker());
    }

    /**
     * Locate broker.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedLocateBroker()} says it is not on the wire
     */
    public long limitOrderRejectedLocateBrokerRaw() {
        if (!hasLimitOrderRejectedLocateBroker()) {
            throw new IllegalStateException("Limit Order Rejected Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfLimitOrderRejectedLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfLimitOrderRejectedLocateBroker() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderRejectedMinQty() ? 4 : 0) + (hasLimitOrderRejectedMaxFloorQty() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderRejectedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderRejectedExpireTime() ? 8 : 0) + (hasLimitOrderRejectedUserData() ? 8 : 0) + (hasLimitOrderRejectedMpid() ? 4 : 0) + (hasLimitOrderRejectedMemberGroup() ? 2 : 0);
    }

    /**
     * Gets whether {@link #limitOrderRejectedMinQtyInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLimitOrderRejectedMinQtyInstruction() {
        return limitOrderRejectedPresenceBitsHasLimitOrderRejectedMinQtyInstruction();
    }

    /**
     * Enum LimitOrderRejectedMinQtyInstruction. Determines the behavior of a resting order with a minimum quantity.
     *
     * @return the value, or null when the protocol declares none for {@link #limitOrderRejectedMinQtyInstructionRaw()}
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedMinQtyInstruction()} says it is not on the wire
     */
    public LimitOrderRejectedMinQtyInstruction limitOrderRejectedMinQtyInstruction() {
        return LimitOrderRejectedMinQtyInstruction.get(limitOrderRejectedMinQtyInstructionRaw());
    }

    /**
     * Enum LimitOrderRejectedMinQtyInstruction. Determines the behavior of a resting order with a minimum quantity.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLimitOrderRejectedMinQtyInstruction()} says it is not on the wire
     */
    public byte limitOrderRejectedMinQtyInstructionRaw() {
        if (!hasLimitOrderRejectedMinQtyInstruction()) {
            throw new IllegalStateException("Limit Order Rejected Min Qty Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfLimitOrderRejectedMinQtyInstruction());
    }

    private int offsetOfLimitOrderRejectedMinQtyInstruction() {
        return 39 + (hasLimitOrderRejectedSelfMatchScope() ? 1 : 0) + (hasLimitOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasLimitOrderRejectedPriceSlideInstruction() ? 1 : 0) + (hasLimitOrderRejectedMinQty() ? 4 : 0) + (hasLimitOrderRejectedMaxFloorQty() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishQtyRange() ? 4 : 0) + (hasLimitOrderRejectedMaxReplenishTimeRange() ? 8 : 0) + (hasLimitOrderRejectedReferencePriceTarget() ? 2 : 0) + (hasLimitOrderRejectedExpireTime() ? 8 : 0) + (hasLimitOrderRejectedUserData() ? 8 : 0) + (hasLimitOrderRejectedMpid() ? 4 : 0) + (hasLimitOrderRejectedMemberGroup() ? 2 : 0) + (hasLimitOrderRejectedLocateBroker() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("limitOrderRejectedPresenceBits=").append(limitOrderRejectedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", limitOrderRejectedBitFields=").append(limitOrderRejectedBitFields());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", price=").append(price());
        LimitOrderRejectedReason limitOrderRejectedReason = limitOrderRejectedReason();
        if (limitOrderRejectedReason == null) {
            builder.append(", limitOrderRejectedReason=").append(limitOrderRejectedReasonRaw());
        }
        else {
            builder.append(", limitOrderRejectedReason=").append(limitOrderRejectedReason.name());
        }
        if (hasLimitOrderRejectedSelfMatchScope()) {
            LimitOrderRejectedSelfMatchScope limitOrderRejectedSelfMatchScope = limitOrderRejectedSelfMatchScope();
            if (limitOrderRejectedSelfMatchScope == null) {
                builder.append(", limitOrderRejectedSelfMatchScope=").append(limitOrderRejectedSelfMatchScopeRaw());
            }
            else {
                builder.append(", limitOrderRejectedSelfMatchScope=").append(limitOrderRejectedSelfMatchScope.name());
            }
        }
        if (hasLimitOrderRejectedSelfMatchInstruction()) {
            LimitOrderRejectedSelfMatchInstruction limitOrderRejectedSelfMatchInstruction = limitOrderRejectedSelfMatchInstruction();
            if (limitOrderRejectedSelfMatchInstruction == null) {
                builder.append(", limitOrderRejectedSelfMatchInstruction=").append(limitOrderRejectedSelfMatchInstructionRaw());
            }
            else {
                builder.append(", limitOrderRejectedSelfMatchInstruction=").append(limitOrderRejectedSelfMatchInstruction.name());
            }
        }
        if (hasLimitOrderRejectedPriceSlideInstruction()) {
            LimitOrderRejectedPriceSlideInstruction limitOrderRejectedPriceSlideInstruction = limitOrderRejectedPriceSlideInstruction();
            if (limitOrderRejectedPriceSlideInstruction == null) {
                builder.append(", limitOrderRejectedPriceSlideInstruction=").append(limitOrderRejectedPriceSlideInstructionRaw());
            }
            else {
                builder.append(", limitOrderRejectedPriceSlideInstruction=").append(limitOrderRejectedPriceSlideInstruction.name());
            }
        }
        if (hasLimitOrderRejectedMinQty()) {
            builder.append(", limitOrderRejectedMinQty=").append(limitOrderRejectedMinQty());
        }
        if (hasLimitOrderRejectedMaxFloorQty()) {
            builder.append(", limitOrderRejectedMaxFloorQty=").append(limitOrderRejectedMaxFloorQty());
        }
        if (hasLimitOrderRejectedMaxReplenishQtyRange()) {
            builder.append(", limitOrderRejectedMaxReplenishQtyRange=").append(limitOrderRejectedMaxReplenishQtyRange());
        }
        if (hasLimitOrderRejectedMaxReplenishTimeRange()) {
            builder.append(", limitOrderRejectedMaxReplenishTimeRange=").append(limitOrderRejectedMaxReplenishTimeRange());
        }
        if (hasLimitOrderRejectedReferencePriceTarget()) {
            builder.append(", limitOrderRejectedReferencePriceTarget=").append(limitOrderRejectedReferencePriceTarget());
        }
        if (hasLimitOrderRejectedExpireTime()) {
            builder.append(", limitOrderRejectedExpireTime=").append(limitOrderRejectedExpireTime());
        }
        if (hasLimitOrderRejectedUserData()) {
            builder.append(", limitOrderRejectedUserData=").append(limitOrderRejectedUserData());
        }
        if (hasLimitOrderRejectedMpid()) {
            builder.append(", limitOrderRejectedMpid=").append(limitOrderRejectedMpid());
        }
        if (hasLimitOrderRejectedMemberGroup()) {
            builder.append(", limitOrderRejectedMemberGroup=").append(limitOrderRejectedMemberGroup());
        }
        if (hasLimitOrderRejectedLocateBroker()) {
            builder.append(", limitOrderRejectedLocateBroker=").append(limitOrderRejectedLocateBroker());
        }
        if (hasLimitOrderRejectedMinQtyInstruction()) {
            LimitOrderRejectedMinQtyInstruction limitOrderRejectedMinQtyInstruction = limitOrderRejectedMinQtyInstruction();
            if (limitOrderRejectedMinQtyInstruction == null) {
                builder.append(", limitOrderRejectedMinQtyInstruction=").append(limitOrderRejectedMinQtyInstructionRaw());
            }
            else {
                builder.append(", limitOrderRejectedMinQtyInstruction=").append(limitOrderRejectedMinQtyInstruction.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
