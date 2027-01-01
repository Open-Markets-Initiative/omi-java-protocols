package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Complex Order Auction Entry Occurrence.
 *
 * <p>
 * The guide states this block as 2 to 16 occurrences.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ComplexOrderAuctionEntryOccurrenceEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #legGroup()} starts, from the entry's start.
     */
    public static final int LEG_GROUP_OFFSET = 0;

    /**
     * Where {@link #legInstrument()} starts, from the entry's start.
     */
    public static final int LEG_INSTRUMENT_OFFSET = 2;

    /**
     * Where {@link #tradeLegPrice()} starts, from the entry's start.
     */
    public static final int TRADE_LEG_PRICE_OFFSET = 6;

    private final TextView legGroupView = new TextView(2, (byte) '0', true, false);

    private final TextView legInstrumentView = new TextView(4, (byte) '0', true, false);

    private final TextView tradeLegPriceView = new TextView(10, (byte) '0', true, false);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ComplexOrderAuctionEntryOccurrenceEntry() {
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
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legGroup() {
        return legGroupView.wrap(buffer, offset + LEG_GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long legGroupRaw() {
        return (Codec.getShortBE(buffer, offset + LEG_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legInstrument() {
        return legInstrumentView.wrap(buffer, offset + LEG_INSTRUMENT_OFFSET);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long legInstrumentRaw() {
        return (Codec.getIntBE(buffer, offset + LEG_INSTRUMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeLegPrice() {
        return tradeLegPriceView.wrap(buffer, offset + TRADE_LEG_PRICE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legGroup=").append(legGroup());
        builder.append(", legInstrument=").append(legInstrument());
        builder.append(", tradeLegPrice=").append(tradeLegPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
