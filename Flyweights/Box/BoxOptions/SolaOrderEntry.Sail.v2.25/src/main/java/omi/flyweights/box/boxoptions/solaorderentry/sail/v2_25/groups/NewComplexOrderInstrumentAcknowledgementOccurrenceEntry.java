package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.LegVerb;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of New Complex Order Instrument Acknowledgement Occurrence.
 *
 * <p>
 * The guide states this block as 2 to 16 occurrences.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class NewComplexOrderInstrumentAcknowledgementOccurrenceEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #legGroup()} starts, from the entry's start.
     */
    public static final int LEG_GROUP_OFFSET = 0;

    /**
     * Where {@link #legInstrumentId()} starts, from the entry's start.
     */
    public static final int LEG_INSTRUMENT_ID_OFFSET = 2;

    /**
     * Where {@link #legVerb()} starts, from the entry's start.
     */
    public static final int LEG_VERB_OFFSET = 6;

    /**
     * Where {@link #legQuantityRatio()} starts, from the entry's start.
     */
    public static final int LEG_QUANTITY_RATIO_OFFSET = 8;

    private final TextView legGroupView = new TextView(2, (byte) '0', true, false);

    private final TextView legInstrumentIdView = new TextView(4, (byte) '0', true, false);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public NewComplexOrderInstrumentAcknowledgementOccurrenceEntry() {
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
    public TextView legInstrumentId() {
        return legInstrumentIdView.wrap(buffer, offset + LEG_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long legInstrumentIdRaw() {
        return (Codec.getIntBE(buffer, offset + LEG_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value, or null when the protocol declares none for {@link #legVerbRaw()}
     */
    public LegVerb legVerb() {
        return LegVerb.get(legVerbRaw());
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value as it was sent
     */
    public char legVerbRaw() {
        return (char) (buffer.getByte(offset + LEG_VERB_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long legQuantityRatio() {
        return Codec.getDigits(buffer, offset + LEG_QUANTITY_RATIO_OFFSET, 8);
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
        builder.append(", legInstrumentId=").append(legInstrumentId());
        LegVerb legVerb = legVerb();
        if (legVerb == null) {
            builder.append(", legVerb=").append(legVerbRaw());
        }
        else {
            builder.append(", legVerb=").append(legVerb.name());
        }
        builder.append(", legQuantityRatio=");
        Codec.appendText(builder, buffer, offset + LEG_QUANTITY_RATIO_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
