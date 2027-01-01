package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.QuantitySignOr;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.VerbSide;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Bulk Quote Price 10 Quantity 4 Occurrence.
 *
 * <p>
 * 1 to 280 occurrences
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BulkQuotePrice10Quantity4OccurrenceEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #group()} starts, from the entry's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #instrument()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_OFFSET = 2;

    /**
     * Where {@link #verbSide()} starts, from the entry's start.
     */
    public static final int VERB_SIDE_OFFSET = 6;

    /**
     * Where {@link #quantitySignOr()} starts, from the entry's start.
     */
    public static final int QUANTITY_SIGN_OR_OFFSET = 7;

    /**
     * Where {@link #quantity()} starts, from the entry's start.
     */
    public static final int QUANTITY_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 12;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentView = new TextView(4, (byte) '0', true, false);

    private final TextView priceView = new TextView(10, (byte) ' ', true, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BulkQuotePrice10Quantity4OccurrenceEntry() {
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
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #verbSideRaw()}
     */
    public VerbSide verbSide() {
        return VerbSide.get(verbSideRaw());
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the value as it was sent
     */
    public char verbSideRaw() {
        return (char) (buffer.getByte(offset + VERB_SIDE_OFFSET) & 0xFF);
    }

    /**
     * For an order or quote update, it identifies how to handle the quantity: ‘+’ adds the incoming quantity to the booked quantity ‘-’ subtracts the incoming quantity from the booked quantity ‘=’ replaces the booked quantity with the incoming quantity
     *
     * @return the value, or null when the protocol declares none for {@link #quantitySignOrRaw()}
     */
    public QuantitySignOr quantitySignOr() {
        return QuantitySignOr.get(quantitySignOrRaw());
    }

    /**
     * For an order or quote update, it identifies how to handle the quantity: ‘+’ adds the incoming quantity to the booked quantity ‘-’ subtracts the incoming quantity from the booked quantity ‘=’ replaces the booked quantity with the incoming quantity
     *
     * @return the value as it was sent
     */
    public char quantitySignOrRaw() {
        return (char) (buffer.getByte(offset + QUANTITY_SIGN_OR_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long quantity() {
        return Codec.getDigits(buffer, offset + QUANTITY_OFFSET, 4);
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView price() {
        return priceView.wrap(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("group=").append(group());
        builder.append(", instrument=").append(instrument());
        VerbSide verbSide = verbSide();
        if (verbSide == null) {
            builder.append(", verbSide=").append(verbSideRaw());
        }
        else {
            builder.append(", verbSide=").append(verbSide.name());
        }
        QuantitySignOr quantitySignOr = quantitySignOr();
        if (quantitySignOr == null) {
            builder.append(", quantitySignOr=").append(quantitySignOrRaw());
        }
        else {
            builder.append(", quantitySignOr=").append(quantitySignOr.name());
        }
        builder.append(", quantity=");
        Codec.appendText(builder, buffer, offset + QUANTITY_OFFSET, 4);
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
