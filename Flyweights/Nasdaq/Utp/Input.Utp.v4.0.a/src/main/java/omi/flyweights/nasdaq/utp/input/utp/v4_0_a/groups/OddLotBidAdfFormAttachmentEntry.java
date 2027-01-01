package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.groups;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Odd Lot Bid Adf Form Attachment.
 *
 * <p>
 * ADF-form Odd Lot Quote Attachment for the bid side, including FINRA mpid attribution. Repeats olBidLevelCount times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OddLotBidAdfFormAttachmentEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #olPriceLong()} starts, from the entry's start.
     */
    public static final int OL_PRICE_LONG_OFFSET = 0;

    /**
     * The decimal places of {@link #olPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int OL_PRICE_LONG_DECIMALS = 6;

    /**
     * Where {@link #olSize()} starts, from the entry's start.
     */
    public static final int OL_SIZE_OFFSET = 8;

    /**
     * Where {@link #mpid()} starts, from the entry's start.
     */
    public static final int MPID_OFFSET = 10;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OddLotBidAdfFormAttachmentEntry() {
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
     * olPrice
     *
     * @return the raw integer, the value times ten to the power of OL_PRICE_LONG_DECIMALS
     */
    public long olPriceLong() {
        return Codec.getLongBE(buffer, offset + OL_PRICE_LONG_OFFSET);
    }

    /**
     * olSize
     *
     * @return the value
     */
    public int olSize() {
        return Codec.getShortBE(buffer, offset + OL_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * FINRA Market Participant identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * FINRA Market Participant identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("olPriceLong=").append(Long.toUnsignedString(olPriceLong()));
        builder.append(", olSize=").append(olSize());
        builder.append(", mpid=").append(mpid());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
