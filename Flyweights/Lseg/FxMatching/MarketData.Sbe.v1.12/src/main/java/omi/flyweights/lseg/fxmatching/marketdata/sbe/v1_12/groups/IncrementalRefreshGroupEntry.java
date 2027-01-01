package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.groups;

import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.enums.MdEntryType;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.enums.MdUpdateAction;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Codec;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #mdUpdateAction()} starts, from the entry's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 0;

    /**
     * Where {@link #mdEntryType()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 1;

    /**
     * Where {@link #mdEntryPx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OFFSET = 2;

    /**
     * The decimal places of {@link #mdEntryPx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_DECIMALS = 9;

    /**
     * Where {@link #mdEntrySize()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 10;

    /**
     * Where {@link #numberofOrders()} starts, from the entry's start.
     */
    public static final int NUMBEROF_ORDERS_OFFSET = 18;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshGroupEntry() {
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
     * Market Data update action
     *
     * @return the value, or null when the protocol declares none for {@link #mdUpdateActionRaw()}
     */
    public MdUpdateAction mdUpdateAction() {
        return MdUpdateAction.get(mdUpdateActionRaw());
    }

    /**
     * Market Data update action
     *
     * @return the value as it was sent
     */
    public byte mdUpdateActionRaw() {
        return buffer.getByte(offset + MD_UPDATE_ACTION_OFFSET);
    }

    /**
     * Market Data entry type
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeRaw()}
     */
    public MdEntryType mdEntryType() {
        return MdEntryType.get(mdEntryTypeRaw());
    }

    /**
     * Market Data entry type
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Market Data entry price
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_DECIMALS
     */
    public long mdEntryPx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OFFSET);
    }

    /**
     * Market Data entry size
     *
     * @return the value
     */
    public long mdEntrySize() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OFFSET);
    }

    /**
     * Number Of Orders
     *
     * @return the value
     */
    public short numberofOrders() {
        return (short) (buffer.getByte(offset + NUMBEROF_ORDERS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        MdUpdateAction mdUpdateAction = mdUpdateAction();
        if (mdUpdateAction == null) {
            builder.append("mdUpdateAction=").append(mdUpdateActionRaw());
        }
        else {
            builder.append("mdUpdateAction=").append(mdUpdateAction.name());
        }
        MdEntryType mdEntryType = mdEntryType();
        if (mdEntryType == null) {
            builder.append(", mdEntryType=").append(mdEntryTypeRaw());
        }
        else {
            builder.append(", mdEntryType=").append(mdEntryType.name());
        }
        builder.append(", mdEntryPx=").append(mdEntryPx());
        builder.append(", mdEntrySize=").append(mdEntrySize());
        builder.append(", numberofOrders=").append(numberofOrders());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
