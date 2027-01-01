package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.groups;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.QuoteType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.Side;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Updates Group.
 *
 * <p>
 * quoteUpdates
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteUpdatesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #instrumentId()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 4;

    /**
     * Where {@link #pricePrice4Optional()} starts, from the entry's start.
     */
    public static final int PRICE_PRICE_4_OPTIONAL_OFFSET = 5;

    /**
     * The decimal places of {@link #pricePrice4Optional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_PRICE_4_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #orderQtyOptional()} starts, from the entry's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 9;

    /**
     * Where {@link #quoteType()} starts, from the entry's start.
     */
    public static final int QUOTE_TYPE_OFFSET = 13;

    /**
     * Where {@link #reserved()} starts, from the entry's start.
     */
    public static final int RESERVED_OFFSET = 14;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteUpdatesGroupEntry() {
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
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * Order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_PRICE_4_OPTIONAL_DECIMALS
     */
    public int pricePrice4Optional() {
        return Codec.getIntLE(buffer, offset + PRICE_PRICE_4_OPTIONAL_OFFSET);
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public long orderQtyOptional() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of quote
     *
     * @return the value, or null when the protocol declares none for {@link #quoteTypeRaw()}
     */
    public QuoteType quoteType() {
        return QuoteType.get(quoteTypeRaw());
    }

    /**
     * Type of quote
     *
     * @return the value as it was sent
     */
    public byte quoteTypeRaw() {
        return buffer.getByte(offset + QUOTE_TYPE_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return the value
     */
    public byte reserved() {
        return buffer.getByte(offset + RESERVED_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("instrumentId=").append(instrumentId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", pricePrice4Optional=").append(pricePrice4Optional());
        builder.append(", orderQtyOptional=").append(orderQtyOptional());
        QuoteType quoteType = quoteType();
        if (quoteType == null) {
            builder.append(", quoteType=").append(quoteTypeRaw());
        }
        else {
            builder.append(", quoteType=").append(quoteType.name());
        }
        builder.append(", reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
