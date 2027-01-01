package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.groups;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.LevelUpdateAction;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.Side;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Array Of Level Items.
 *
 * <p>
 * Array of Level items
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ArrayOfLevelItemsEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #levelUpdateAction()} starts, from the entry's start.
     */
    public static final int LEVEL_UPDATE_ACTION_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 1;

    /**
     * Where {@link #level()} starts, from the entry's start.
     */
    public static final int LEVEL_OFFSET = 2;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 3;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #quantity()} starts, from the entry's start.
     */
    public static final int QUANTITY_OFFSET = 11;

    /**
     * Where {@link #numberOfDeletes()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_DELETES_OFFSET = 19;

    /**
     * Where {@link #numberOfOrders()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ORDERS_OFFSET = 20;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ArrayOfLevelItemsEntry() {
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
     * Type of market update action.
     *
     * @return the value, or null when the protocol declares none for {@link #levelUpdateActionRaw()}
     */
    public LevelUpdateAction levelUpdateAction() {
        return LevelUpdateAction.get(levelUpdateActionRaw());
    }

    /**
     * Type of market update action.
     *
     * @return the value as it was sent
     */
    public char levelUpdateActionRaw() {
        return (char) (buffer.getByte(offset + LEVEL_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The numeric order of the price level, where 1 is the first price level.
     *
     * @return the value
     */
    public short level() {
        return (short) (buffer.getByte(offset + LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Number of Levels deleted in this update. Used for a Price Delete Item.
     *
     * @return the value
     */
    public short numberOfDeletes() {
        return (short) (buffer.getByte(offset + NUMBER_OF_DELETES_OFFSET) & 0xFF);
    }

    /**
     * Number of orders at this level.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long numberOfOrders() {
        return Codec.getLongBE(buffer, offset + NUMBER_OF_ORDERS_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        LevelUpdateAction levelUpdateAction = levelUpdateAction();
        if (levelUpdateAction == null) {
            builder.append("levelUpdateAction=").append(levelUpdateActionRaw());
        }
        else {
            builder.append("levelUpdateAction=").append(levelUpdateAction.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", level=").append(level());
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", numberOfDeletes=").append(numberOfDeletes());
        builder.append(", numberOfOrders=").append(Long.toUnsignedString(numberOfOrders()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
