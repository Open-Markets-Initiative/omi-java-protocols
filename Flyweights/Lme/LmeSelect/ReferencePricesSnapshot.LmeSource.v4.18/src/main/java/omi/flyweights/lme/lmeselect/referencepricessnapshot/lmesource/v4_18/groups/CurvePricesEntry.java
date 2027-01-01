package omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.groups;

import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Curve Prices.
 *
 * <p>
 * One forward curve reference price and the prompt date or dates it relates to. The specification's length formula names the repeat NumPrices, a field no table of this message declares; RecordCount is the count it gives, as the number of reference prices in this message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class CurvePricesEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 0;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #promptDate1()} starts, from the entry's start.
     */
    public static final int PROMPT_DATE_1_OFFSET = 8;

    /**
     * Where {@link #promptDateLabel1()} starts, from the entry's start.
     */
    public static final int PROMPT_DATE_LABEL_1_OFFSET = 12;

    /**
     * Where {@link #promptDate2()} starts, from the entry's start.
     */
    public static final int PROMPT_DATE_2_OFFSET = 18;

    /**
     * Where {@link #promptDateLabel2()} starts, from the entry's start.
     */
    public static final int PROMPT_DATE_LABEL_2_OFFSET = 22;

    private final TextView promptDateLabel1View = new TextView(6, (byte) ' ', false, true);

    private final TextView promptDateLabel2View = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public CurvePricesEntry() {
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
     * A reference price, in implicit six decimal place format. For an Average represents the mean of bid ask averages.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The date to which the price relates, as YYYYMMDD. For a spread this is the first leg.
     *
     * @return the value
     */
    public long promptDate1() {
        return Codec.getIntLE(buffer, offset + PROMPT_DATE_1_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The label representing date1. Not applicable for all dates.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView promptDateLabel1() {
        return promptDateLabel1View.wrap(buffer, offset + PROMPT_DATE_LABEL_1_OFFSET);
    }

    /**
     * The label representing date1. Not applicable for all dates.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long promptDateLabel1Raw() {
        return Codec.getUnsigned6BE(buffer, offset + PROMPT_DATE_LABEL_1_OFFSET);
    }

    /**
     * The date to which the price relates, as YYYYMMDD. For a spread this is the second leg. Null if not applicable.
     *
     * @return the value
     */
    public long promptDate2() {
        return Codec.getIntLE(buffer, offset + PROMPT_DATE_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The label representing date2. For a spread the date label associated with the second leg, if there is one. Not applicable for all dates.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView promptDateLabel2() {
        return promptDateLabel2View.wrap(buffer, offset + PROMPT_DATE_LABEL_2_OFFSET);
    }

    /**
     * The label representing date2. For a spread the date label associated with the second leg, if there is one. Not applicable for all dates.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long promptDateLabel2Raw() {
        return Codec.getUnsigned6BE(buffer, offset + PROMPT_DATE_LABEL_2_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("price=").append(price());
        builder.append(", promptDate1=").append(promptDate1());
        builder.append(", promptDateLabel1=").append(promptDateLabel1());
        builder.append(", promptDate2=").append(promptDate2());
        builder.append(", promptDateLabel2=").append(promptDateLabel2());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
