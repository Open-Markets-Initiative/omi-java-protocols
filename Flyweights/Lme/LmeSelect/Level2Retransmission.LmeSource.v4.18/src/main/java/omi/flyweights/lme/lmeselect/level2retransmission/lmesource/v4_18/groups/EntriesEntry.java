package omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.groups;

import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.enums.BuySell;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.enums.UpdateAction;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Entries.
 *
 * <p>
 * One aggregate order book entry, giving the aggregated state of one price level on one side
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class EntriesEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #aggregateVolume()} starts, from the entry's start.
     */
    public static final int AGGREGATE_VOLUME_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #numberOfExplicitOrders()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_EXPLICIT_ORDERS_OFFSET = 16;

    /**
     * Where {@link #totalQtyOfExplicitOrders()} starts, from the entry's start.
     */
    public static final int TOTAL_QTY_OF_EXPLICIT_ORDERS_OFFSET = 20;

    /**
     * Where {@link #numberOfImpliedOrders()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_IMPLIED_ORDERS_OFFSET = 28;

    /**
     * Where {@link #totalQtyOfImpliedOrders()} starts, from the entry's start.
     */
    public static final int TOTAL_QTY_OF_IMPLIED_ORDERS_OFFSET = 32;

    /**
     * Where {@link #buySell()} starts, from the entry's start.
     */
    public static final int BUY_SELL_OFFSET = 40;

    /**
     * Where {@link #priceLevel()} starts, from the entry's start.
     */
    public static final int PRICE_LEVEL_OFFSET = 41;

    /**
     * Where {@link #updateAction()} starts, from the entry's start.
     */
    public static final int UPDATE_ACTION_OFFSET = 42;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public EntriesEntry() {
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
     * Total quantity of orders in this price level and side.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long aggregateVolume() {
        return Codec.getLongLE(buffer, offset + AGGREGATE_VOLUME_OFFSET);
    }

    /**
     * The price of the trade. For TaS and TaR either the differential or the substituted price. Null for a strategy from a non-electronic venue. Implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of explicit orders in this price level and side.
     *
     * @return the value
     */
    public long numberOfExplicitOrders() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_EXPLICIT_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity of explicit orders in this price level and side.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalQtyOfExplicitOrders() {
        return Codec.getLongLE(buffer, offset + TOTAL_QTY_OF_EXPLICIT_ORDERS_OFFSET);
    }

    /**
     * Number of implied orders in this price level and side.
     *
     * @return the value
     */
    public long numberOfImpliedOrders() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_IMPLIED_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity of implied orders in this price level and side.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalQtyOfImpliedOrders() {
        return Codec.getLongLE(buffer, offset + TOTAL_QTY_OF_IMPLIED_ORDERS_OFFSET);
    }

    /**
     * Side of order. Null for a two sided quote.
     *
     * @return the value, or null when the protocol declares none for {@link #buySellRaw()}
     */
    public BuySell buySell() {
        return BuySell.get(buySellRaw());
    }

    /**
     * Side of order. Null for a two sided quote.
     *
     * @return the value as it was sent
     */
    public char buySellRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_OFFSET) & 0xFF);
    }

    /**
     * Indicates the price level, within the top fifteen, of the information carried in the message.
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
        builder.append("aggregateVolume=").append(Long.toUnsignedString(aggregateVolume()));
        builder.append(", price=").append(price());
        builder.append(", numberOfExplicitOrders=").append(numberOfExplicitOrders());
        builder.append(", totalQtyOfExplicitOrders=").append(Long.toUnsignedString(totalQtyOfExplicitOrders()));
        builder.append(", numberOfImpliedOrders=").append(numberOfImpliedOrders());
        builder.append(", totalQtyOfImpliedOrders=").append(Long.toUnsignedString(totalQtyOfImpliedOrders()));
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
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
