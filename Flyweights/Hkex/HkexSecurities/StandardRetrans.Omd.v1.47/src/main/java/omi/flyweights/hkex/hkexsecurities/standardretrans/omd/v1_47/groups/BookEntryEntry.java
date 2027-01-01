package omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_47.groups;

import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_47.enums.Side;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_47.enums.UpdateAction;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_47.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Book Entry.
 *
 * <p>
 * Aggregate order book entry repeating group.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BookEntryEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #aggregateQuantity()} starts, from the entry's start.
     */
    public static final int AGGREGATE_QUANTITY_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 3;

    /**
     * Where {@link #numberOfOrders()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ORDERS_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #priceLevel()} starts, from the entry's start.
     */
    public static final int PRICE_LEVEL_OFFSET = 18;

    /**
     * Where {@link #updateAction()} starts, from the entry's start.
     */
    public static final int UPDATE_ACTION_OFFSET = 19;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BookEntryEntry() {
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
     * IEV.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long aggregateQuantity() {
        return Codec.getLongLE(buffer, offset + AGGREGATE_QUANTITY_OFFSET);
    }

    /**
     * IEP. 3 implied decimal places. Value is 0 if IEP is not available.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of orders.
     *
     * @return the value
     */
    public long numberOfOrders() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public int sideRaw() {
        return Codec.getShortLE(buffer, offset + SIDE_OFFSET) & 0xFFFF;
    }

    /**
     * Price level.
     *
     * @return the value
     */
    public short priceLevel() {
        return (short) (buffer.getByte(offset + PRICE_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Type of market data update action.
     *
     * @return the value, or null when the protocol declares none for {@link #updateActionRaw()}
     */
    public UpdateAction updateAction() {
        return UpdateAction.get(updateActionRaw());
    }

    /**
     * Type of market data update action.
     *
     * @return the value as it was sent
     */
    public short updateActionRaw() {
        return (short) (buffer.getByte(offset + UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("aggregateQuantity=").append(Long.toUnsignedString(aggregateQuantity()));
        builder.append(", price=").append(price());
        builder.append(", numberOfOrders=").append(numberOfOrders());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", priceLevel=").append(priceLevel());
        UpdateAction updateAction = updateAction();
        if (updateAction == null) {
            builder.append(", updateAction=").append(updateActionRaw());
        }
        else {
            builder.append(", updateAction=").append(updateAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
