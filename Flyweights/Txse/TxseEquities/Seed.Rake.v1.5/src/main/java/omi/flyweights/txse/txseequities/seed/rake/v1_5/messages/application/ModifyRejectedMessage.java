package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.ModifyRejectedReason;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the ModifyRejectedMessage message from the Seed protocol.
 *
 * <p>
 * The requested ModifyOrder has been rejected.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Rejected Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * Where {@link #modifyRejectedPresenceBits()} starts, from the message's start.
     */
    public static final int MODIFY_REJECTED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 1;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 9;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 17;

    /**
     * Where {@link #modifyRejectedReason()} starts, from the message's start.
     */
    public static final int MODIFY_REJECTED_REASON_OFFSET = 25;

    /**
     * Where {@link #modifyRejectedOrderQty()} starts, from the message's start.
     */
    public static final int MODIFY_REJECTED_ORDER_QTY_OFFSET = 26;

    private final TextView modifyRejectedLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyRejectedMessage() {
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
        if (hasModifyRejectedOrderQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasModifyRejectedBitFields()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasModifyRejectedLocateBroker()) {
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
    public byte modifyRejectedPresenceBits() {
        return buffer.getByte(offset + MODIFY_REJECTED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when modifyRejectedOrderQty is present.
     *
     * @return bit 0 of {@link #modifyRejectedPresenceBits()}
     */
    public boolean modifyRejectedPresenceBitsHasModifyRejectedOrderQty() {
        return (modifyRejectedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when modifyRejectedBitFields is present.
     *
     * @return bit 1 of {@link #modifyRejectedPresenceBits()}
     */
    public boolean modifyRejectedPresenceBitsHasModifyRejectedBitFields() {
        return ((modifyRejectedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when modifyRejectedLocateBroker is present.
     *
     * @return bit 2 of {@link #modifyRejectedPresenceBits()}
     */
    public boolean modifyRejectedPresenceBitsHasModifyRejectedLocateBroker() {
        return ((modifyRejectedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 3 through 7 of {@link #modifyRejectedPresenceBits()}
     */
    public int modifyRejectedPresenceBitsReserved() {
        return (int) ((modifyRejectedPresenceBits() >>> 3) & 0x1FL);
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
     * Enum ModifyRejectedReason.
     *
     * @return the value, or null when the protocol declares none for {@link #modifyRejectedReasonRaw()}
     */
    public ModifyRejectedReason modifyRejectedReason() {
        return ModifyRejectedReason.get(modifyRejectedReasonRaw());
    }

    /**
     * Enum ModifyRejectedReason.
     *
     * @return the value as it was sent
     */
    public byte modifyRejectedReasonRaw() {
        return buffer.getByte(offset + MODIFY_REJECTED_REASON_OFFSET);
    }

    /**
     * Gets whether {@link #modifyRejectedOrderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasModifyRejectedOrderQty() {
        return modifyRejectedPresenceBitsHasModifyRejectedOrderQty();
    }

    /**
     * Quantity can remain the same or decrease.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasModifyRejectedOrderQty()} says it is not on the wire
     */
    public int modifyRejectedOrderQty() {
        if (!hasModifyRejectedOrderQty()) {
            throw new IllegalStateException("Modify Rejected Order Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + MODIFY_REJECTED_ORDER_QTY_OFFSET);
    }

    /**
     * Gets whether {@link #modifyRejectedBitFields()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasModifyRejectedBitFields() {
        return modifyRejectedPresenceBitsHasModifyRejectedBitFields();
    }

    /**
     * Bitfield used in ModifyOrder, OrderModified, and ModifyRejected messages.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasModifyRejectedBitFields()} says it is not on the wire
     */
    public byte modifyRejectedBitFields() {
        if (!hasModifyRejectedBitFields()) {
            throw new IllegalStateException("Modify Rejected Bit Fields is not on the wire");
        }
        return buffer.getByte(offset + offsetOfModifyRejectedBitFields());
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #modifyRejectedBitFields()}
     */
    public int modifyRejectedBitFieldsSide() {
        return (int) (modifyRejectedBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #modifyRejectedBitFields()}
     */
    public boolean modifyRejectedBitFieldsIsLocateRequired() {
        return ((modifyRejectedBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 4 through 7 of {@link #modifyRejectedBitFields()}
     */
    public int modifyRejectedBitFieldsReserved() {
        return (int) ((modifyRejectedBitFields() >>> 4) & 0xFL);
    }

    private int offsetOfModifyRejectedBitFields() {
        return 26 + (hasModifyRejectedOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #modifyRejectedLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasModifyRejectedLocateBroker() {
        return modifyRejectedPresenceBitsHasModifyRejectedLocateBroker();
    }

    /**
     * Locate broker.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasModifyRejectedLocateBroker()} says it is not on the wire
     */
    public TextView modifyRejectedLocateBroker() {
        if (!hasModifyRejectedLocateBroker()) {
            throw new IllegalStateException("Modify Rejected Locate Broker is not on the wire");
        }
        return modifyRejectedLocateBrokerView.wrap(buffer, offset + offsetOfModifyRejectedLocateBroker());
    }

    /**
     * Locate broker.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasModifyRejectedLocateBroker()} says it is not on the wire
     */
    public long modifyRejectedLocateBrokerRaw() {
        if (!hasModifyRejectedLocateBroker()) {
            throw new IllegalStateException("Modify Rejected Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfModifyRejectedLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfModifyRejectedLocateBroker() {
        return 26 + (hasModifyRejectedOrderQty() ? 4 : 0) + (hasModifyRejectedBitFields() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("modifyRejectedPresenceBits=").append(modifyRejectedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", origClOrdId=").append(origClOrdId());
        ModifyRejectedReason modifyRejectedReason = modifyRejectedReason();
        if (modifyRejectedReason == null) {
            builder.append(", modifyRejectedReason=").append(modifyRejectedReasonRaw());
        }
        else {
            builder.append(", modifyRejectedReason=").append(modifyRejectedReason.name());
        }
        if (hasModifyRejectedOrderQty()) {
            builder.append(", modifyRejectedOrderQty=").append(modifyRejectedOrderQty());
        }
        if (hasModifyRejectedBitFields()) {
            builder.append(", modifyRejectedBitFields=").append(modifyRejectedBitFields());
        }
        if (hasModifyRejectedLocateBroker()) {
            builder.append(", modifyRejectedLocateBroker=").append(modifyRejectedLocateBroker());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
