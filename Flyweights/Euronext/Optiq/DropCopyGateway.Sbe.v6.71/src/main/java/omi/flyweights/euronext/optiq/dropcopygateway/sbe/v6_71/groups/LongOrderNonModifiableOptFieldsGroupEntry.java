package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.AccountTypeCross;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.TradingCapacityOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Long Order Non Modifiable Opt Fields Group.
 *
 * <p>
 * NonModifiableOptFields
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LongOrderNonModifiableOptFieldsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #tradingCapacityOptional()} starts, from the entry's start.
     */
    public static final int TRADING_CAPACITY_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #minimumOrderQuantity()} starts, from the entry's start.
     */
    public static final int MINIMUM_ORDER_QUANTITY_OFFSET = 1;

    /**
     * Where {@link #accountTypeCross()} starts, from the entry's start.
     */
    public static final int ACCOUNT_TYPE_CROSS_OFFSET = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LongOrderNonModifiableOptFieldsGroupEntry() {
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
     * tradingCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityOptionalRaw()}
     */
    public TradingCapacityOptional tradingCapacityOptional() {
        return TradingCapacityOptional.get(tradingCapacityOptionalRaw());
    }

    /**
     * tradingCapacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityOptionalRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * minimumOrderQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minimumOrderQuantity() {
        return Codec.getLongLE(buffer, offset + MINIMUM_ORDER_QUANTITY_OFFSET);
    }

    /**
     * accountTypeCross
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeCrossRaw()}
     */
    public AccountTypeCross accountTypeCross() {
        return AccountTypeCross.get(accountTypeCrossRaw());
    }

    /**
     * accountTypeCross
     *
     * @return the value as it was sent
     */
    public short accountTypeCrossRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_CROSS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        TradingCapacityOptional tradingCapacityOptional = tradingCapacityOptional();
        if (tradingCapacityOptional == null) {
            builder.append("tradingCapacityOptional=").append(tradingCapacityOptionalRaw());
        }
        else {
            builder.append("tradingCapacityOptional=").append(tradingCapacityOptional.name());
        }
        builder.append(", minimumOrderQuantity=").append(Long.toUnsignedString(minimumOrderQuantity()));
        AccountTypeCross accountTypeCross = accountTypeCross();
        if (accountTypeCross == null) {
            builder.append(", accountTypeCross=").append(accountTypeCrossRaw());
        }
        else {
            builder.append(", accountTypeCross=").append(accountTypeCross.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
