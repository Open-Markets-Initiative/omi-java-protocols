package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the ModifyOrderMessage message from the Seed protocol.
 *
 * <p>
 * Request to modify an existing order without losing book priority.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 17;

    /**
     * Where {@link #modifyOrderPresenceBits()} starts, from the message's start.
     */
    public static final int MODIFY_ORDER_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 1;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 9;

    /**
     * Where {@link #modifyOrderOrderQty()} starts, from the message's start.
     */
    public static final int MODIFY_ORDER_ORDER_QTY_OFFSET = 17;

    private final TextView modifyOrderLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderMessage() {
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
        if (hasModifyOrderOrderQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasModifyOrderBitFields()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasModifyOrderLocateBroker()) {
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
    public byte modifyOrderPresenceBits() {
        return buffer.getByte(offset + MODIFY_ORDER_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when modifyOrderOrderQty is present.
     *
     * @return bit 0 of {@link #modifyOrderPresenceBits()}
     */
    public boolean modifyOrderPresenceBitsHasModifyOrderOrderQty() {
        return (modifyOrderPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when modifyOrderBitFields is present.
     *
     * @return bit 1 of {@link #modifyOrderPresenceBits()}
     */
    public boolean modifyOrderPresenceBitsHasModifyOrderBitFields() {
        return ((modifyOrderPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when modifyOrderLocateBroker is present.
     *
     * @return bit 2 of {@link #modifyOrderPresenceBits()}
     */
    public boolean modifyOrderPresenceBitsHasModifyOrderLocateBroker() {
        return ((modifyOrderPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 3 through 7 of {@link #modifyOrderPresenceBits()}
     */
    public int modifyOrderPresenceBitsReserved() {
        return (int) ((modifyOrderPresenceBits() >>> 3) & 0x1FL);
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
     * Gets whether {@link #modifyOrderOrderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasModifyOrderOrderQty() {
        return modifyOrderPresenceBitsHasModifyOrderOrderQty();
    }

    /**
     * Quantity can remain the same or decrease. Quantity cannot increase.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasModifyOrderOrderQty()} says it is not on the wire
     */
    public int modifyOrderOrderQty() {
        if (!hasModifyOrderOrderQty()) {
            throw new IllegalStateException("Modify Order Order Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + MODIFY_ORDER_ORDER_QTY_OFFSET);
    }

    /**
     * Gets whether {@link #modifyOrderBitFields()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasModifyOrderBitFields() {
        return modifyOrderPresenceBitsHasModifyOrderBitFields();
    }

    /**
     * Bitfield used in ModifyOrder, OrderModified, and ModifyRejected messages.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasModifyOrderBitFields()} says it is not on the wire
     */
    public byte modifyOrderBitFields() {
        if (!hasModifyOrderBitFields()) {
            throw new IllegalStateException("Modify Order Bit Fields is not on the wire");
        }
        return buffer.getByte(offset + offsetOfModifyOrderBitFields());
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #modifyOrderBitFields()}
     */
    public int modifyOrderBitFieldsSide() {
        return (int) (modifyOrderBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #modifyOrderBitFields()}
     */
    public boolean modifyOrderBitFieldsIsLocateRequired() {
        return ((modifyOrderBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 4 through 7 of {@link #modifyOrderBitFields()}
     */
    public int modifyOrderBitFieldsReserved() {
        return (int) ((modifyOrderBitFields() >>> 4) & 0xFL);
    }

    private int offsetOfModifyOrderBitFields() {
        return 17 + (hasModifyOrderOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #modifyOrderLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasModifyOrderLocateBroker() {
        return modifyOrderPresenceBitsHasModifyOrderLocateBroker();
    }

    /**
     * Identifies the broker that has loaned the stock to settle the short sale.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasModifyOrderLocateBroker()} says it is not on the wire
     */
    public TextView modifyOrderLocateBroker() {
        if (!hasModifyOrderLocateBroker()) {
            throw new IllegalStateException("Modify Order Locate Broker is not on the wire");
        }
        return modifyOrderLocateBrokerView.wrap(buffer, offset + offsetOfModifyOrderLocateBroker());
    }

    /**
     * Identifies the broker that has loaned the stock to settle the short sale.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasModifyOrderLocateBroker()} says it is not on the wire
     */
    public long modifyOrderLocateBrokerRaw() {
        if (!hasModifyOrderLocateBroker()) {
            throw new IllegalStateException("Modify Order Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfModifyOrderLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfModifyOrderLocateBroker() {
        return 17 + (hasModifyOrderOrderQty() ? 4 : 0) + (hasModifyOrderBitFields() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("modifyOrderPresenceBits=").append(modifyOrderPresenceBits());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", origClOrdId=").append(origClOrdId());
        if (hasModifyOrderOrderQty()) {
            builder.append(", modifyOrderOrderQty=").append(modifyOrderOrderQty());
        }
        if (hasModifyOrderBitFields()) {
            builder.append(", modifyOrderBitFields=").append(modifyOrderBitFields());
        }
        if (hasModifyOrderLocateBroker()) {
            builder.append(", modifyOrderLocateBroker=").append(modifyOrderLocateBroker());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
