package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.ReplaceOrderPriceSlideInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.ReplaceOrderSelfMatchInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.ReplaceOrderSelfMatchScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the ReplaceOrderMessage message from the Seed protocol.
 *
 * <p>
 * Replace an existing order with a new order, always losing priority.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplaceOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replace Order Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

    /**
     * Where {@link #replaceOrderPresenceBits()} starts, from the message's start.
     */
    public static final int REPLACE_ORDER_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 2;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #replaceOrderBitFields()} starts, from the message's start.
     */
    public static final int REPLACE_ORDER_BIT_FIELDS_OFFSET = 18;

    /**
     * Where {@link #replaceOrderPrice()} starts, from the message's start.
     */
    public static final int REPLACE_ORDER_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #replaceOrderPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REPLACE_ORDER_PRICE_DECIMALS = 8;

    private final TextView replaceOrderLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplaceOrderMessage() {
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
        if (hasReplaceOrderPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceOrderOrderQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceOrderMaxFloorQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceOrderSelfMatchScope()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceOrderSelfMatchInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceOrderPriceSlideInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceOrderReferencePriceTarget()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceOrderLocateBroker()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceOrderMinQty()) {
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
    public short replaceOrderPresenceBits() {
        return Codec.getShortLE(buffer, offset + REPLACE_ORDER_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when replaceOrderPrice is present.
     *
     * @return bit 0 of {@link #replaceOrderPresenceBits()}
     */
    public boolean replaceOrderPresenceBitsHasReplaceOrderPrice() {
        return (replaceOrderPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when replaceOrderOrderQty is present.
     *
     * @return bit 1 of {@link #replaceOrderPresenceBits()}
     */
    public boolean replaceOrderPresenceBitsHasReplaceOrderOrderQty() {
        return ((replaceOrderPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when replaceOrderMaxFloorQty is present.
     *
     * @return bit 2 of {@link #replaceOrderPresenceBits()}
     */
    public boolean replaceOrderPresenceBitsHasReplaceOrderMaxFloorQty() {
        return ((replaceOrderPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when replaceOrderSelfMatchScope is present.
     *
     * @return bit 3 of {@link #replaceOrderPresenceBits()}
     */
    public boolean replaceOrderPresenceBitsHasReplaceOrderSelfMatchScope() {
        return ((replaceOrderPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Set when replaceOrderSelfMatchInstruction is present.
     *
     * @return bit 4 of {@link #replaceOrderPresenceBits()}
     */
    public boolean replaceOrderPresenceBitsHasReplaceOrderSelfMatchInstruction() {
        return ((replaceOrderPresenceBits() >>> 4) & 1L) != 0L;
    }

    /**
     * Set when replaceOrderPriceSlideInstruction is present.
     *
     * @return bit 5 of {@link #replaceOrderPresenceBits()}
     */
    public boolean replaceOrderPresenceBitsHasReplaceOrderPriceSlideInstruction() {
        return ((replaceOrderPresenceBits() >>> 5) & 1L) != 0L;
    }

    /**
     * Set when replaceOrderReferencePriceTarget is present.
     *
     * @return bit 6 of {@link #replaceOrderPresenceBits()}
     */
    public boolean replaceOrderPresenceBitsHasReplaceOrderReferencePriceTarget() {
        return ((replaceOrderPresenceBits() >>> 6) & 1L) != 0L;
    }

    /**
     * Set when replaceOrderLocateBroker is present.
     *
     * @return bit 7 of {@link #replaceOrderPresenceBits()}
     */
    public boolean replaceOrderPresenceBitsHasReplaceOrderLocateBroker() {
        return ((replaceOrderPresenceBits() >>> 7) & 1L) != 0L;
    }

    /**
     * Set when replaceOrderMinQty is present.
     *
     * @return bit 8 of {@link #replaceOrderPresenceBits()}
     */
    public boolean replaceOrderPresenceBitsHasReplaceOrderMinQty() {
        return ((replaceOrderPresenceBits() >>> 8) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 9 through 15 of {@link #replaceOrderPresenceBits()}
     */
    public int replaceOrderPresenceBitsReserved() {
        return (int) ((replaceOrderPresenceBits() >>> 9) & 0x7FL);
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
    public short replaceOrderBitFields() {
        return Codec.getShortLE(buffer, offset + REPLACE_ORDER_BIT_FIELDS_OFFSET);
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #replaceOrderBitFields()}
     */
    public int replaceOrderBitFieldsSide() {
        return (int) (replaceOrderBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #replaceOrderBitFields()}
     */
    public boolean replaceOrderBitFieldsIsLocateRequired() {
        return ((replaceOrderBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * True for Reg NMS Intermarket sweep orders, false otherwise.
     *
     * @return bit 4 of {@link #replaceOrderBitFields()}
     */
    public boolean replaceOrderBitFieldsReplaceOrderIsIso() {
        return ((replaceOrderBitFields() >>> 4) & 1L) != 0L;
    }

    /**
     * True to only add the order to the book if it would be added as a resting order with no quantity executed.
     *
     * @return bit 5 of {@link #replaceOrderBitFields()}
     */
    public boolean replaceOrderBitFieldsReplaceOrderIsPostOnly() {
        return ((replaceOrderBitFields() >>> 5) & 1L) != 0L;
    }

    /**
     * True to cancel the order at entry if market conditions are crossed.
     *
     * @return bit 6 of {@link #replaceOrderBitFields()}
     */
    public boolean replaceOrderBitFieldsReplaceOrderCancelAtEntryIfCrossed() {
        return ((replaceOrderBitFields() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 7 through 15 of {@link #replaceOrderBitFields()}
     */
    public int replaceOrderBitFieldsReserved() {
        return (int) ((replaceOrderBitFields() >>> 7) & 0x1FFL);
    }

    /**
     * Gets whether {@link #replaceOrderPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceOrderPrice() {
        return replaceOrderPresenceBitsHasReplaceOrderPrice();
    }

    /**
     * Limit price. Must be greater than 0. Maximum price is $999,999.99.
     *
     * @return the raw integer, the value times ten to the power of REPLACE_ORDER_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasReplaceOrderPrice()} says it is not on the wire
     */
    public long replaceOrderPrice() {
        if (!hasReplaceOrderPrice()) {
            throw new IllegalStateException("Replace Order Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + REPLACE_ORDER_PRICE_OFFSET);
    }

    /**
     * Gets whether {@link #replaceOrderOrderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceOrderOrderQty() {
        return replaceOrderPresenceBitsHasReplaceOrderOrderQty();
    }

    /**
     * Quantity can remain the same, decrease or increase.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasReplaceOrderOrderQty()} says it is not on the wire
     */
    public int replaceOrderOrderQty() {
        if (!hasReplaceOrderOrderQty()) {
            throw new IllegalStateException("Replace Order Order Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfReplaceOrderOrderQty());
    }

    private int offsetOfReplaceOrderOrderQty() {
        return 20 + (hasReplaceOrderPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #replaceOrderMaxFloorQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceOrderMaxFloorQty() {
        return replaceOrderPresenceBitsHasReplaceOrderMaxFloorQty();
    }

    /**
     * Quantity to be displayed at one time with remaining quantity not displayed on the book.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasReplaceOrderMaxFloorQty()} says it is not on the wire
     */
    public int replaceOrderMaxFloorQty() {
        if (!hasReplaceOrderMaxFloorQty()) {
            throw new IllegalStateException("Replace Order Max Floor Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfReplaceOrderMaxFloorQty());
    }

    private int offsetOfReplaceOrderMaxFloorQty() {
        return 20 + (hasReplaceOrderPrice() ? 8 : 0) + (hasReplaceOrderOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #replaceOrderSelfMatchScope()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceOrderSelfMatchScope() {
        return replaceOrderPresenceBitsHasReplaceOrderSelfMatchScope();
    }

    /**
     * Enum ReplaceOrderSelfMatchScope.
     *
     * @return the value, or null when the protocol declares none for {@link #replaceOrderSelfMatchScopeRaw()}
     * @throws IllegalStateException when {@link #hasReplaceOrderSelfMatchScope()} says it is not on the wire
     */
    public ReplaceOrderSelfMatchScope replaceOrderSelfMatchScope() {
        return ReplaceOrderSelfMatchScope.get(replaceOrderSelfMatchScopeRaw());
    }

    /**
     * Enum ReplaceOrderSelfMatchScope.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasReplaceOrderSelfMatchScope()} says it is not on the wire
     */
    public byte replaceOrderSelfMatchScopeRaw() {
        if (!hasReplaceOrderSelfMatchScope()) {
            throw new IllegalStateException("Replace Order Self Match Scope is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReplaceOrderSelfMatchScope());
    }

    private int offsetOfReplaceOrderSelfMatchScope() {
        return 20 + (hasReplaceOrderPrice() ? 8 : 0) + (hasReplaceOrderOrderQty() ? 4 : 0) + (hasReplaceOrderMaxFloorQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #replaceOrderSelfMatchInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceOrderSelfMatchInstruction() {
        return replaceOrderPresenceBitsHasReplaceOrderSelfMatchInstruction();
    }

    /**
     * Enum ReplaceOrderSelfMatchInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #replaceOrderSelfMatchInstructionRaw()}
     * @throws IllegalStateException when {@link #hasReplaceOrderSelfMatchInstruction()} says it is not on the wire
     */
    public ReplaceOrderSelfMatchInstruction replaceOrderSelfMatchInstruction() {
        return ReplaceOrderSelfMatchInstruction.get(replaceOrderSelfMatchInstructionRaw());
    }

    /**
     * Enum ReplaceOrderSelfMatchInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasReplaceOrderSelfMatchInstruction()} says it is not on the wire
     */
    public byte replaceOrderSelfMatchInstructionRaw() {
        if (!hasReplaceOrderSelfMatchInstruction()) {
            throw new IllegalStateException("Replace Order Self Match Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReplaceOrderSelfMatchInstruction());
    }

    private int offsetOfReplaceOrderSelfMatchInstruction() {
        return 20 + (hasReplaceOrderPrice() ? 8 : 0) + (hasReplaceOrderOrderQty() ? 4 : 0) + (hasReplaceOrderMaxFloorQty() ? 4 : 0) + (hasReplaceOrderSelfMatchScope() ? 1 : 0);
    }

    /**
     * Gets whether {@link #replaceOrderPriceSlideInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceOrderPriceSlideInstruction() {
        return replaceOrderPresenceBitsHasReplaceOrderPriceSlideInstruction();
    }

    /**
     * Enum ReplaceOrderPriceSlideInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #replaceOrderPriceSlideInstructionRaw()}
     * @throws IllegalStateException when {@link #hasReplaceOrderPriceSlideInstruction()} says it is not on the wire
     */
    public ReplaceOrderPriceSlideInstruction replaceOrderPriceSlideInstruction() {
        return ReplaceOrderPriceSlideInstruction.get(replaceOrderPriceSlideInstructionRaw());
    }

    /**
     * Enum ReplaceOrderPriceSlideInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasReplaceOrderPriceSlideInstruction()} says it is not on the wire
     */
    public byte replaceOrderPriceSlideInstructionRaw() {
        if (!hasReplaceOrderPriceSlideInstruction()) {
            throw new IllegalStateException("Replace Order Price Slide Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReplaceOrderPriceSlideInstruction());
    }

    private int offsetOfReplaceOrderPriceSlideInstruction() {
        return 20 + (hasReplaceOrderPrice() ? 8 : 0) + (hasReplaceOrderOrderQty() ? 4 : 0) + (hasReplaceOrderMaxFloorQty() ? 4 : 0) + (hasReplaceOrderSelfMatchScope() ? 1 : 0) + (hasReplaceOrderSelfMatchInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #replaceOrderReferencePriceTarget()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceOrderReferencePriceTarget() {
        return replaceOrderPresenceBitsHasReplaceOrderReferencePriceTarget();
    }

    /**
     * The target relative to the reference base price in basis points of the NBBO spread.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasReplaceOrderReferencePriceTarget()} says it is not on the wire
     */
    public short replaceOrderReferencePriceTarget() {
        if (!hasReplaceOrderReferencePriceTarget()) {
            throw new IllegalStateException("Replace Order Reference Price Target is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfReplaceOrderReferencePriceTarget());
    }

    private int offsetOfReplaceOrderReferencePriceTarget() {
        return 20 + (hasReplaceOrderPrice() ? 8 : 0) + (hasReplaceOrderOrderQty() ? 4 : 0) + (hasReplaceOrderMaxFloorQty() ? 4 : 0) + (hasReplaceOrderSelfMatchScope() ? 1 : 0) + (hasReplaceOrderSelfMatchInstruction() ? 1 : 0) + (hasReplaceOrderPriceSlideInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #replaceOrderLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceOrderLocateBroker() {
        return replaceOrderPresenceBitsHasReplaceOrderLocateBroker();
    }

    /**
     * Identifies the broker that has loaned the stock to settle the short sale.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasReplaceOrderLocateBroker()} says it is not on the wire
     */
    public TextView replaceOrderLocateBroker() {
        if (!hasReplaceOrderLocateBroker()) {
            throw new IllegalStateException("Replace Order Locate Broker is not on the wire");
        }
        return replaceOrderLocateBrokerView.wrap(buffer, offset + offsetOfReplaceOrderLocateBroker());
    }

    /**
     * Identifies the broker that has loaned the stock to settle the short sale.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasReplaceOrderLocateBroker()} says it is not on the wire
     */
    public long replaceOrderLocateBrokerRaw() {
        if (!hasReplaceOrderLocateBroker()) {
            throw new IllegalStateException("Replace Order Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfReplaceOrderLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfReplaceOrderLocateBroker() {
        return 20 + (hasReplaceOrderPrice() ? 8 : 0) + (hasReplaceOrderOrderQty() ? 4 : 0) + (hasReplaceOrderMaxFloorQty() ? 4 : 0) + (hasReplaceOrderSelfMatchScope() ? 1 : 0) + (hasReplaceOrderSelfMatchInstruction() ? 1 : 0) + (hasReplaceOrderPriceSlideInstruction() ? 1 : 0) + (hasReplaceOrderReferencePriceTarget() ? 2 : 0);
    }

    /**
     * Gets whether {@link #replaceOrderMinQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceOrderMinQty() {
        return replaceOrderPresenceBitsHasReplaceOrderMinQty();
    }

    /**
     * Smallest number of shares the order will execute.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasReplaceOrderMinQty()} says it is not on the wire
     */
    public int replaceOrderMinQty() {
        if (!hasReplaceOrderMinQty()) {
            throw new IllegalStateException("Replace Order Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfReplaceOrderMinQty());
    }

    private int offsetOfReplaceOrderMinQty() {
        return 20 + (hasReplaceOrderPrice() ? 8 : 0) + (hasReplaceOrderOrderQty() ? 4 : 0) + (hasReplaceOrderMaxFloorQty() ? 4 : 0) + (hasReplaceOrderSelfMatchScope() ? 1 : 0) + (hasReplaceOrderSelfMatchInstruction() ? 1 : 0) + (hasReplaceOrderPriceSlideInstruction() ? 1 : 0) + (hasReplaceOrderReferencePriceTarget() ? 2 : 0) + (hasReplaceOrderLocateBroker() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("replaceOrderPresenceBits=").append(replaceOrderPresenceBits());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", origClOrdId=").append(origClOrdId());
        builder.append(", replaceOrderBitFields=").append(replaceOrderBitFields());
        if (hasReplaceOrderPrice()) {
            builder.append(", replaceOrderPrice=").append(replaceOrderPrice());
        }
        if (hasReplaceOrderOrderQty()) {
            builder.append(", replaceOrderOrderQty=").append(replaceOrderOrderQty());
        }
        if (hasReplaceOrderMaxFloorQty()) {
            builder.append(", replaceOrderMaxFloorQty=").append(replaceOrderMaxFloorQty());
        }
        if (hasReplaceOrderSelfMatchScope()) {
            ReplaceOrderSelfMatchScope replaceOrderSelfMatchScope = replaceOrderSelfMatchScope();
            if (replaceOrderSelfMatchScope == null) {
                builder.append(", replaceOrderSelfMatchScope=").append(replaceOrderSelfMatchScopeRaw());
            }
            else {
                builder.append(", replaceOrderSelfMatchScope=").append(replaceOrderSelfMatchScope.name());
            }
        }
        if (hasReplaceOrderSelfMatchInstruction()) {
            ReplaceOrderSelfMatchInstruction replaceOrderSelfMatchInstruction = replaceOrderSelfMatchInstruction();
            if (replaceOrderSelfMatchInstruction == null) {
                builder.append(", replaceOrderSelfMatchInstruction=").append(replaceOrderSelfMatchInstructionRaw());
            }
            else {
                builder.append(", replaceOrderSelfMatchInstruction=").append(replaceOrderSelfMatchInstruction.name());
            }
        }
        if (hasReplaceOrderPriceSlideInstruction()) {
            ReplaceOrderPriceSlideInstruction replaceOrderPriceSlideInstruction = replaceOrderPriceSlideInstruction();
            if (replaceOrderPriceSlideInstruction == null) {
                builder.append(", replaceOrderPriceSlideInstruction=").append(replaceOrderPriceSlideInstructionRaw());
            }
            else {
                builder.append(", replaceOrderPriceSlideInstruction=").append(replaceOrderPriceSlideInstruction.name());
            }
        }
        if (hasReplaceOrderReferencePriceTarget()) {
            builder.append(", replaceOrderReferencePriceTarget=").append(replaceOrderReferencePriceTarget());
        }
        if (hasReplaceOrderLocateBroker()) {
            builder.append(", replaceOrderLocateBroker=").append(replaceOrderLocateBroker());
        }
        if (hasReplaceOrderMinQty()) {
            builder.append(", replaceOrderMinQty=").append(replaceOrderMinQty());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
