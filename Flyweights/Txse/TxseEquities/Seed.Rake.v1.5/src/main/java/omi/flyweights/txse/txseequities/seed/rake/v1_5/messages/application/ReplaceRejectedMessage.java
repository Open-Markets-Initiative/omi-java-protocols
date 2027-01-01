package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.ReplaceRejectedPriceSlideInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.ReplaceRejectedReason;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.ReplaceRejectedSelfMatchInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.ReplaceRejectedSelfMatchScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the ReplaceRejectedMessage message from the Seed protocol.
 *
 * <p>
 * The requested ReplaceOrder has been rejected.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplaceRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replace Rejected Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 29;

    /**
     * Where {@link #replaceRejectedPresenceBits()} starts, from the message's start.
     */
    public static final int REPLACE_REJECTED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 2;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 18;

    /**
     * Where {@link #replaceRejectedBitFields()} starts, from the message's start.
     */
    public static final int REPLACE_REJECTED_BIT_FIELDS_OFFSET = 26;

    /**
     * Where {@link #replaceRejectedReason()} starts, from the message's start.
     */
    public static final int REPLACE_REJECTED_REASON_OFFSET = 28;

    /**
     * Where {@link #replaceRejectedPrice()} starts, from the message's start.
     */
    public static final int REPLACE_REJECTED_PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #replaceRejectedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REPLACE_REJECTED_PRICE_DECIMALS = 8;

    private final TextView replaceRejectedLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplaceRejectedMessage() {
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
        if (hasReplaceRejectedPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceRejectedOrderQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceRejectedMaxFloorQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceRejectedSelfMatchScope()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceRejectedSelfMatchInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceRejectedPriceSlideInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceRejectedReferencePriceTarget()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceRejectedLocateBroker()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReplaceRejectedMinQty()) {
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
    public short replaceRejectedPresenceBits() {
        return Codec.getShortLE(buffer, offset + REPLACE_REJECTED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when replaceRejectedPrice is present.
     *
     * @return bit 0 of {@link #replaceRejectedPresenceBits()}
     */
    public boolean replaceRejectedPresenceBitsHasReplaceRejectedPrice() {
        return (replaceRejectedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when replaceRejectedOrderQty is present.
     *
     * @return bit 1 of {@link #replaceRejectedPresenceBits()}
     */
    public boolean replaceRejectedPresenceBitsHasReplaceRejectedOrderQty() {
        return ((replaceRejectedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when replaceRejectedMaxFloorQty is present.
     *
     * @return bit 2 of {@link #replaceRejectedPresenceBits()}
     */
    public boolean replaceRejectedPresenceBitsHasReplaceRejectedMaxFloorQty() {
        return ((replaceRejectedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when replaceRejectedSelfMatchScope is present.
     *
     * @return bit 3 of {@link #replaceRejectedPresenceBits()}
     */
    public boolean replaceRejectedPresenceBitsHasReplaceRejectedSelfMatchScope() {
        return ((replaceRejectedPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Set when replaceRejectedSelfMatchInstruction is present.
     *
     * @return bit 4 of {@link #replaceRejectedPresenceBits()}
     */
    public boolean replaceRejectedPresenceBitsHasReplaceRejectedSelfMatchInstruction() {
        return ((replaceRejectedPresenceBits() >>> 4) & 1L) != 0L;
    }

    /**
     * Set when replaceRejectedPriceSlideInstruction is present.
     *
     * @return bit 5 of {@link #replaceRejectedPresenceBits()}
     */
    public boolean replaceRejectedPresenceBitsHasReplaceRejectedPriceSlideInstruction() {
        return ((replaceRejectedPresenceBits() >>> 5) & 1L) != 0L;
    }

    /**
     * Set when replaceRejectedReferencePriceTarget is present.
     *
     * @return bit 6 of {@link #replaceRejectedPresenceBits()}
     */
    public boolean replaceRejectedPresenceBitsHasReplaceRejectedReferencePriceTarget() {
        return ((replaceRejectedPresenceBits() >>> 6) & 1L) != 0L;
    }

    /**
     * Set when replaceRejectedLocateBroker is present.
     *
     * @return bit 7 of {@link #replaceRejectedPresenceBits()}
     */
    public boolean replaceRejectedPresenceBitsHasReplaceRejectedLocateBroker() {
        return ((replaceRejectedPresenceBits() >>> 7) & 1L) != 0L;
    }

    /**
     * Set when replaceRejectedMinQty is present.
     *
     * @return bit 8 of {@link #replaceRejectedPresenceBits()}
     */
    public boolean replaceRejectedPresenceBitsHasReplaceRejectedMinQty() {
        return ((replaceRejectedPresenceBits() >>> 8) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 9 through 15 of {@link #replaceRejectedPresenceBits()}
     */
    public int replaceRejectedPresenceBitsReserved() {
        return (int) ((replaceRejectedPresenceBits() >>> 9) & 0x7FL);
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
    public short replaceRejectedBitFields() {
        return Codec.getShortLE(buffer, offset + REPLACE_REJECTED_BIT_FIELDS_OFFSET);
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #replaceRejectedBitFields()}
     */
    public int replaceRejectedBitFieldsSide() {
        return (int) (replaceRejectedBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #replaceRejectedBitFields()}
     */
    public boolean replaceRejectedBitFieldsIsLocateRequired() {
        return ((replaceRejectedBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * True for Reg NMS Intermarket sweep orders, false otherwise.
     *
     * @return bit 4 of {@link #replaceRejectedBitFields()}
     */
    public boolean replaceRejectedBitFieldsReplaceRejectedIsIso() {
        return ((replaceRejectedBitFields() >>> 4) & 1L) != 0L;
    }

    /**
     * True to only add the order to the book if it would be added as a resting order with no quantity executed.
     *
     * @return bit 5 of {@link #replaceRejectedBitFields()}
     */
    public boolean replaceRejectedBitFieldsReplaceRejectedIsPostOnly() {
        return ((replaceRejectedBitFields() >>> 5) & 1L) != 0L;
    }

    /**
     * True to cancel the order at entry if market conditions are crossed.
     *
     * @return bit 6 of {@link #replaceRejectedBitFields()}
     */
    public boolean replaceRejectedBitFieldsReplaceRejectedCancelAtEntryIfCrossed() {
        return ((replaceRejectedBitFields() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 7 through 15 of {@link #replaceRejectedBitFields()}
     */
    public int replaceRejectedBitFieldsReserved() {
        return (int) ((replaceRejectedBitFields() >>> 7) & 0x1FFL);
    }

    /**
     * Enum ReplaceRejectedReason.
     *
     * @return the value, or null when the protocol declares none for {@link #replaceRejectedReasonRaw()}
     */
    public ReplaceRejectedReason replaceRejectedReason() {
        return ReplaceRejectedReason.get(replaceRejectedReasonRaw());
    }

    /**
     * Enum ReplaceRejectedReason.
     *
     * @return the value as it was sent
     */
    public byte replaceRejectedReasonRaw() {
        return buffer.getByte(offset + REPLACE_REJECTED_REASON_OFFSET);
    }

    /**
     * Gets whether {@link #replaceRejectedPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceRejectedPrice() {
        return replaceRejectedPresenceBitsHasReplaceRejectedPrice();
    }

    /**
     * Limit price. Must be greater than 0. Maximum price is $999,999.99.
     *
     * @return the raw integer, the value times ten to the power of REPLACE_REJECTED_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasReplaceRejectedPrice()} says it is not on the wire
     */
    public long replaceRejectedPrice() {
        if (!hasReplaceRejectedPrice()) {
            throw new IllegalStateException("Replace Rejected Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + REPLACE_REJECTED_PRICE_OFFSET);
    }

    /**
     * Gets whether {@link #replaceRejectedOrderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceRejectedOrderQty() {
        return replaceRejectedPresenceBitsHasReplaceRejectedOrderQty();
    }

    /**
     * Quantity.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasReplaceRejectedOrderQty()} says it is not on the wire
     */
    public int replaceRejectedOrderQty() {
        if (!hasReplaceRejectedOrderQty()) {
            throw new IllegalStateException("Replace Rejected Order Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfReplaceRejectedOrderQty());
    }

    private int offsetOfReplaceRejectedOrderQty() {
        return 29 + (hasReplaceRejectedPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #replaceRejectedMaxFloorQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceRejectedMaxFloorQty() {
        return replaceRejectedPresenceBitsHasReplaceRejectedMaxFloorQty();
    }

    /**
     * Quantity to be displayed at one time.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasReplaceRejectedMaxFloorQty()} says it is not on the wire
     */
    public int replaceRejectedMaxFloorQty() {
        if (!hasReplaceRejectedMaxFloorQty()) {
            throw new IllegalStateException("Replace Rejected Max Floor Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfReplaceRejectedMaxFloorQty());
    }

    private int offsetOfReplaceRejectedMaxFloorQty() {
        return 29 + (hasReplaceRejectedPrice() ? 8 : 0) + (hasReplaceRejectedOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #replaceRejectedSelfMatchScope()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceRejectedSelfMatchScope() {
        return replaceRejectedPresenceBitsHasReplaceRejectedSelfMatchScope();
    }

    /**
     * Enum ReplaceRejectedSelfMatchScope.
     *
     * @return the value, or null when the protocol declares none for {@link #replaceRejectedSelfMatchScopeRaw()}
     * @throws IllegalStateException when {@link #hasReplaceRejectedSelfMatchScope()} says it is not on the wire
     */
    public ReplaceRejectedSelfMatchScope replaceRejectedSelfMatchScope() {
        return ReplaceRejectedSelfMatchScope.get(replaceRejectedSelfMatchScopeRaw());
    }

    /**
     * Enum ReplaceRejectedSelfMatchScope.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasReplaceRejectedSelfMatchScope()} says it is not on the wire
     */
    public byte replaceRejectedSelfMatchScopeRaw() {
        if (!hasReplaceRejectedSelfMatchScope()) {
            throw new IllegalStateException("Replace Rejected Self Match Scope is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReplaceRejectedSelfMatchScope());
    }

    private int offsetOfReplaceRejectedSelfMatchScope() {
        return 29 + (hasReplaceRejectedPrice() ? 8 : 0) + (hasReplaceRejectedOrderQty() ? 4 : 0) + (hasReplaceRejectedMaxFloorQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #replaceRejectedSelfMatchInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceRejectedSelfMatchInstruction() {
        return replaceRejectedPresenceBitsHasReplaceRejectedSelfMatchInstruction();
    }

    /**
     * Enum ReplaceRejectedSelfMatchInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #replaceRejectedSelfMatchInstructionRaw()}
     * @throws IllegalStateException when {@link #hasReplaceRejectedSelfMatchInstruction()} says it is not on the wire
     */
    public ReplaceRejectedSelfMatchInstruction replaceRejectedSelfMatchInstruction() {
        return ReplaceRejectedSelfMatchInstruction.get(replaceRejectedSelfMatchInstructionRaw());
    }

    /**
     * Enum ReplaceRejectedSelfMatchInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasReplaceRejectedSelfMatchInstruction()} says it is not on the wire
     */
    public byte replaceRejectedSelfMatchInstructionRaw() {
        if (!hasReplaceRejectedSelfMatchInstruction()) {
            throw new IllegalStateException("Replace Rejected Self Match Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReplaceRejectedSelfMatchInstruction());
    }

    private int offsetOfReplaceRejectedSelfMatchInstruction() {
        return 29 + (hasReplaceRejectedPrice() ? 8 : 0) + (hasReplaceRejectedOrderQty() ? 4 : 0) + (hasReplaceRejectedMaxFloorQty() ? 4 : 0) + (hasReplaceRejectedSelfMatchScope() ? 1 : 0);
    }

    /**
     * Gets whether {@link #replaceRejectedPriceSlideInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceRejectedPriceSlideInstruction() {
        return replaceRejectedPresenceBitsHasReplaceRejectedPriceSlideInstruction();
    }

    /**
     * Enum ReplaceRejectedPriceSlideInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #replaceRejectedPriceSlideInstructionRaw()}
     * @throws IllegalStateException when {@link #hasReplaceRejectedPriceSlideInstruction()} says it is not on the wire
     */
    public ReplaceRejectedPriceSlideInstruction replaceRejectedPriceSlideInstruction() {
        return ReplaceRejectedPriceSlideInstruction.get(replaceRejectedPriceSlideInstructionRaw());
    }

    /**
     * Enum ReplaceRejectedPriceSlideInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasReplaceRejectedPriceSlideInstruction()} says it is not on the wire
     */
    public byte replaceRejectedPriceSlideInstructionRaw() {
        if (!hasReplaceRejectedPriceSlideInstruction()) {
            throw new IllegalStateException("Replace Rejected Price Slide Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReplaceRejectedPriceSlideInstruction());
    }

    private int offsetOfReplaceRejectedPriceSlideInstruction() {
        return 29 + (hasReplaceRejectedPrice() ? 8 : 0) + (hasReplaceRejectedOrderQty() ? 4 : 0) + (hasReplaceRejectedMaxFloorQty() ? 4 : 0) + (hasReplaceRejectedSelfMatchScope() ? 1 : 0) + (hasReplaceRejectedSelfMatchInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #replaceRejectedReferencePriceTarget()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceRejectedReferencePriceTarget() {
        return replaceRejectedPresenceBitsHasReplaceRejectedReferencePriceTarget();
    }

    /**
     * Basis points relative to the NBBO spread.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasReplaceRejectedReferencePriceTarget()} says it is not on the wire
     */
    public short replaceRejectedReferencePriceTarget() {
        if (!hasReplaceRejectedReferencePriceTarget()) {
            throw new IllegalStateException("Replace Rejected Reference Price Target is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfReplaceRejectedReferencePriceTarget());
    }

    private int offsetOfReplaceRejectedReferencePriceTarget() {
        return 29 + (hasReplaceRejectedPrice() ? 8 : 0) + (hasReplaceRejectedOrderQty() ? 4 : 0) + (hasReplaceRejectedMaxFloorQty() ? 4 : 0) + (hasReplaceRejectedSelfMatchScope() ? 1 : 0) + (hasReplaceRejectedSelfMatchInstruction() ? 1 : 0) + (hasReplaceRejectedPriceSlideInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #replaceRejectedLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceRejectedLocateBroker() {
        return replaceRejectedPresenceBitsHasReplaceRejectedLocateBroker();
    }

    /**
     * Locate broker.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasReplaceRejectedLocateBroker()} says it is not on the wire
     */
    public TextView replaceRejectedLocateBroker() {
        if (!hasReplaceRejectedLocateBroker()) {
            throw new IllegalStateException("Replace Rejected Locate Broker is not on the wire");
        }
        return replaceRejectedLocateBrokerView.wrap(buffer, offset + offsetOfReplaceRejectedLocateBroker());
    }

    /**
     * Locate broker.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasReplaceRejectedLocateBroker()} says it is not on the wire
     */
    public long replaceRejectedLocateBrokerRaw() {
        if (!hasReplaceRejectedLocateBroker()) {
            throw new IllegalStateException("Replace Rejected Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfReplaceRejectedLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfReplaceRejectedLocateBroker() {
        return 29 + (hasReplaceRejectedPrice() ? 8 : 0) + (hasReplaceRejectedOrderQty() ? 4 : 0) + (hasReplaceRejectedMaxFloorQty() ? 4 : 0) + (hasReplaceRejectedSelfMatchScope() ? 1 : 0) + (hasReplaceRejectedSelfMatchInstruction() ? 1 : 0) + (hasReplaceRejectedPriceSlideInstruction() ? 1 : 0) + (hasReplaceRejectedReferencePriceTarget() ? 2 : 0);
    }

    /**
     * Gets whether {@link #replaceRejectedMinQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReplaceRejectedMinQty() {
        return replaceRejectedPresenceBitsHasReplaceRejectedMinQty();
    }

    /**
     * Smallest number of shares the order will execute.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasReplaceRejectedMinQty()} says it is not on the wire
     */
    public int replaceRejectedMinQty() {
        if (!hasReplaceRejectedMinQty()) {
            throw new IllegalStateException("Replace Rejected Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfReplaceRejectedMinQty());
    }

    private int offsetOfReplaceRejectedMinQty() {
        return 29 + (hasReplaceRejectedPrice() ? 8 : 0) + (hasReplaceRejectedOrderQty() ? 4 : 0) + (hasReplaceRejectedMaxFloorQty() ? 4 : 0) + (hasReplaceRejectedSelfMatchScope() ? 1 : 0) + (hasReplaceRejectedSelfMatchInstruction() ? 1 : 0) + (hasReplaceRejectedPriceSlideInstruction() ? 1 : 0) + (hasReplaceRejectedReferencePriceTarget() ? 2 : 0) + (hasReplaceRejectedLocateBroker() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("replaceRejectedPresenceBits=").append(replaceRejectedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", origClOrdId=").append(origClOrdId());
        builder.append(", replaceRejectedBitFields=").append(replaceRejectedBitFields());
        ReplaceRejectedReason replaceRejectedReason = replaceRejectedReason();
        if (replaceRejectedReason == null) {
            builder.append(", replaceRejectedReason=").append(replaceRejectedReasonRaw());
        }
        else {
            builder.append(", replaceRejectedReason=").append(replaceRejectedReason.name());
        }
        if (hasReplaceRejectedPrice()) {
            builder.append(", replaceRejectedPrice=").append(replaceRejectedPrice());
        }
        if (hasReplaceRejectedOrderQty()) {
            builder.append(", replaceRejectedOrderQty=").append(replaceRejectedOrderQty());
        }
        if (hasReplaceRejectedMaxFloorQty()) {
            builder.append(", replaceRejectedMaxFloorQty=").append(replaceRejectedMaxFloorQty());
        }
        if (hasReplaceRejectedSelfMatchScope()) {
            ReplaceRejectedSelfMatchScope replaceRejectedSelfMatchScope = replaceRejectedSelfMatchScope();
            if (replaceRejectedSelfMatchScope == null) {
                builder.append(", replaceRejectedSelfMatchScope=").append(replaceRejectedSelfMatchScopeRaw());
            }
            else {
                builder.append(", replaceRejectedSelfMatchScope=").append(replaceRejectedSelfMatchScope.name());
            }
        }
        if (hasReplaceRejectedSelfMatchInstruction()) {
            ReplaceRejectedSelfMatchInstruction replaceRejectedSelfMatchInstruction = replaceRejectedSelfMatchInstruction();
            if (replaceRejectedSelfMatchInstruction == null) {
                builder.append(", replaceRejectedSelfMatchInstruction=").append(replaceRejectedSelfMatchInstructionRaw());
            }
            else {
                builder.append(", replaceRejectedSelfMatchInstruction=").append(replaceRejectedSelfMatchInstruction.name());
            }
        }
        if (hasReplaceRejectedPriceSlideInstruction()) {
            ReplaceRejectedPriceSlideInstruction replaceRejectedPriceSlideInstruction = replaceRejectedPriceSlideInstruction();
            if (replaceRejectedPriceSlideInstruction == null) {
                builder.append(", replaceRejectedPriceSlideInstruction=").append(replaceRejectedPriceSlideInstructionRaw());
            }
            else {
                builder.append(", replaceRejectedPriceSlideInstruction=").append(replaceRejectedPriceSlideInstruction.name());
            }
        }
        if (hasReplaceRejectedReferencePriceTarget()) {
            builder.append(", replaceRejectedReferencePriceTarget=").append(replaceRejectedReferencePriceTarget());
        }
        if (hasReplaceRejectedLocateBroker()) {
            builder.append(", replaceRejectedLocateBroker=").append(replaceRejectedLocateBroker());
        }
        if (hasReplaceRejectedMinQty()) {
            builder.append(", replaceRejectedMinQty=").append(replaceRejectedMinQty());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
