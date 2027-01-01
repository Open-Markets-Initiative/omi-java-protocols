package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the OrderModifiedMessage message from the Seed protocol.
 *
 * <p>
 * An order has been modified.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifiedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modified Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 37;

    /**
     * Where {@link #orderModifiedPresenceBits()} starts, from the message's start.
     */
    public static final int ORDER_MODIFIED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 1;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 9;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 17;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 25;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 33;

    /**
     * Where {@link #orderModifiedOrderQty()} starts, from the message's start.
     */
    public static final int ORDER_MODIFIED_ORDER_QTY_OFFSET = 37;

    private final TextView orderModifiedLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifiedMessage() {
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
        if (hasOrderModifiedOrderQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedBitFields()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedLocateBroker()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedMinQty()) {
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
    public byte orderModifiedPresenceBits() {
        return buffer.getByte(offset + ORDER_MODIFIED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when orderModifiedOrderQty is present.
     *
     * @return bit 0 of {@link #orderModifiedPresenceBits()}
     */
    public boolean orderModifiedPresenceBitsHasOrderModifiedOrderQty() {
        return (orderModifiedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when orderModifiedBitFields is present.
     *
     * @return bit 1 of {@link #orderModifiedPresenceBits()}
     */
    public boolean orderModifiedPresenceBitsHasOrderModifiedBitFields() {
        return ((orderModifiedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when orderModifiedLocateBroker is present.
     *
     * @return bit 2 of {@link #orderModifiedPresenceBits()}
     */
    public boolean orderModifiedPresenceBitsHasOrderModifiedLocateBroker() {
        return ((orderModifiedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when orderModifiedMinQty is present.
     *
     * @return bit 3 of {@link #orderModifiedPresenceBits()}
     */
    public boolean orderModifiedPresenceBitsHasOrderModifiedMinQty() {
        return ((orderModifiedPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 4 through 7 of {@link #orderModifiedPresenceBits()}
     */
    public int orderModifiedPresenceBitsReserved() {
        return (int) ((orderModifiedPresenceBits() >>> 4) & 0xFL);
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
     * Number of shares that were still available to execute after the modify.
     *
     * @return the value
     */
    public int leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * Gets whether {@link #orderModifiedOrderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedOrderQty() {
        return orderModifiedPresenceBitsHasOrderModifiedOrderQty();
    }

    /**
     * Quantity can remain the same or decrease.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderModifiedOrderQty()} says it is not on the wire
     */
    public int orderModifiedOrderQty() {
        if (!hasOrderModifiedOrderQty()) {
            throw new IllegalStateException("Order Modified Order Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + ORDER_MODIFIED_ORDER_QTY_OFFSET);
    }

    /**
     * Gets whether {@link #orderModifiedBitFields()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedBitFields() {
        return orderModifiedPresenceBitsHasOrderModifiedBitFields();
    }

    /**
     * Bitfield used in ModifyOrder, OrderModified, and ModifyRejected messages.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedBitFields()} says it is not on the wire
     */
    public byte orderModifiedBitFields() {
        if (!hasOrderModifiedBitFields()) {
            throw new IllegalStateException("Order Modified Bit Fields is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedBitFields());
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #orderModifiedBitFields()}
     */
    public int orderModifiedBitFieldsSide() {
        return (int) (orderModifiedBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #orderModifiedBitFields()}
     */
    public boolean orderModifiedBitFieldsIsLocateRequired() {
        return ((orderModifiedBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 4 through 7 of {@link #orderModifiedBitFields()}
     */
    public int orderModifiedBitFieldsReserved() {
        return (int) ((orderModifiedBitFields() >>> 4) & 0xFL);
    }

    private int offsetOfOrderModifiedBitFields() {
        return 37 + (hasOrderModifiedOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedLocateBroker() {
        return orderModifiedPresenceBitsHasOrderModifiedLocateBroker();
    }

    /**
     * Locate broker.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasOrderModifiedLocateBroker()} says it is not on the wire
     */
    public TextView orderModifiedLocateBroker() {
        if (!hasOrderModifiedLocateBroker()) {
            throw new IllegalStateException("Order Modified Locate Broker is not on the wire");
        }
        return orderModifiedLocateBrokerView.wrap(buffer, offset + offsetOfOrderModifiedLocateBroker());
    }

    /**
     * Locate broker.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasOrderModifiedLocateBroker()} says it is not on the wire
     */
    public long orderModifiedLocateBrokerRaw() {
        if (!hasOrderModifiedLocateBroker()) {
            throw new IllegalStateException("Order Modified Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfOrderModifiedLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfOrderModifiedLocateBroker() {
        return 37 + (hasOrderModifiedOrderQty() ? 4 : 0) + (hasOrderModifiedBitFields() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedMinQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedMinQty() {
        return orderModifiedPresenceBitsHasOrderModifiedMinQty();
    }

    /**
     * Smallest number of shares the order will execute.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderModifiedMinQty()} says it is not on the wire
     */
    public int orderModifiedMinQty() {
        if (!hasOrderModifiedMinQty()) {
            throw new IllegalStateException("Order Modified Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOrderModifiedMinQty());
    }

    private int offsetOfOrderModifiedMinQty() {
        return 37 + (hasOrderModifiedOrderQty() ? 4 : 0) + (hasOrderModifiedBitFields() ? 1 : 0) + (hasOrderModifiedLocateBroker() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderModifiedPresenceBits=").append(orderModifiedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", orderId=").append(orderId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", origClOrdId=").append(origClOrdId());
        builder.append(", leavesQty=").append(leavesQty());
        if (hasOrderModifiedOrderQty()) {
            builder.append(", orderModifiedOrderQty=").append(orderModifiedOrderQty());
        }
        if (hasOrderModifiedBitFields()) {
            builder.append(", orderModifiedBitFields=").append(orderModifiedBitFields());
        }
        if (hasOrderModifiedLocateBroker()) {
            builder.append(", orderModifiedLocateBroker=").append(orderModifiedLocateBroker());
        }
        if (hasOrderModifiedMinQty()) {
            builder.append(", orderModifiedMinQty=").append(orderModifiedMinQty());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
