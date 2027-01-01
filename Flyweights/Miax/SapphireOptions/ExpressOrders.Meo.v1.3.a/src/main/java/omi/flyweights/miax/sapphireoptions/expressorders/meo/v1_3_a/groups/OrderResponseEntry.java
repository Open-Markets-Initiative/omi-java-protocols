package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.groups;

import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.enums.OrderStatus;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Order Response.
 *
 * <p>
 * 1 to N single-side order responses
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OrderResponseEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #orderStatus()} starts, from the entry's start.
     */
    public static final int ORDER_STATUS_OFFSET = 0;

    /**
     * Where {@link #engineSequenceNumber()} starts, from the entry's start.
     */
    public static final int ENGINE_SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #engineTransactionTime()} starts, from the entry's start.
     */
    public static final int ENGINE_TRANSACTION_TIME_OFFSET = 9;

    /**
     * Where {@link #openSize()} starts, from the entry's start.
     */
    public static final int OPEN_SIZE_OFFSET = 17;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OrderResponseEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Order status
     *
     * @return the value, or null when the protocol declares none for {@link #orderStatusRaw()}
     */
    public OrderStatus orderStatus() {
        return OrderStatus.get(orderStatusRaw());
    }

    /**
     * Order status
     *
     * @return the value as it was sent
     */
    public char orderStatusRaw() {
        return (char) (buffer.getByte(offset + ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Sapphire Engine sequence number of this cancel
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long engineSequenceNumber() {
        return Codec.getLongLE(buffer, offset + ENGINE_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Unique timestamp, assigned by the Sapphire Matching Engine, for orders processed successfully and zero if rejected
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long engineTransactionTime() {
        return Codec.getLongLE(buffer, offset + ENGINE_TRANSACTION_TIME_OFFSET);
    }

    /**
     * Indicates the remaining size open after processing the new order, cancel/replace or cancel. Zero for rejected orders
     *
     * @return the value
     */
    public long openSize() {
        return Codec.getIntLE(buffer, offset + OPEN_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        OrderStatus orderStatus = orderStatus();
        if (orderStatus == null) {
            builder.append("orderStatus=").append(orderStatusRaw());
        }
        else {
            builder.append("orderStatus=").append(orderStatus.name());
        }
        builder.append(", engineSequenceNumber=").append(Long.toUnsignedString(engineSequenceNumber()));
        builder.append(", engineTransactionTime=").append(Long.toUnsignedString(engineTransactionTime()));
        builder.append(", openSize=").append(openSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
