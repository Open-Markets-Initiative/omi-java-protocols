package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.enums.UpdateType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Market Updates Group.
 *
 * <p>
 * Updates
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MarketUpdatesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #updateType()} starts, from the entry's start.
     */
    public static final int UPDATE_TYPE_OFFSET = 0;

    /**
     * Where {@link #symbolIndex()} starts, from the entry's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 1;

    /**
     * Where {@link #numberOfOrders()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ORDERS_OFFSET = 5;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 7;

    /**
     * Where {@link #quantityOptional()} starts, from the entry's start.
     */
    public static final int QUANTITY_OPTIONAL_OFFSET = 15;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MarketUpdatesGroupEntry() {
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
     * updateType
     *
     * @return the value, or null when the protocol declares none for {@link #updateTypeRaw()}
     */
    public UpdateType updateType() {
        return UpdateType.get(updateTypeRaw());
    }

    /**
     * updateType
     *
     * @return the value as it was sent
     */
    public short updateTypeRaw() {
        return (short) (buffer.getByte(offset + UPDATE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * numberOfOrders
     *
     * @return the value
     */
    public int numberOfOrders() {
        return Codec.getShortLE(buffer, offset + NUMBER_OF_ORDERS_OFFSET) & 0xFFFF;
    }

    /**
     * price
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantityOptional() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OPTIONAL_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        UpdateType updateType = updateType();
        if (updateType == null) {
            builder.append("updateType=").append(updateTypeRaw());
        }
        else {
            builder.append("updateType=").append(updateType.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", numberOfOrders=").append(numberOfOrders());
        builder.append(", price=").append(price());
        builder.append(", quantityOptional=").append(Long.toUnsignedString(quantityOptional()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
