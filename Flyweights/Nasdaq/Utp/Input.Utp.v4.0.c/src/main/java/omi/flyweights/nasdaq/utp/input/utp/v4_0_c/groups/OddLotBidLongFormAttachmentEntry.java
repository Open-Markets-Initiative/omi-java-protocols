package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.groups;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Odd Lot Bid Long Form Attachment.
 *
 * <p>
 * Long-form Odd Lot Quote Attachment for the bid side. Repeats olBidLevelCount times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OddLotBidLongFormAttachmentEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 10;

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
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OddLotBidLongFormAttachmentEntry() {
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("olPriceLong=").append(Long.toUnsignedString(olPriceLong()));
        builder.append(", olSize=").append(olSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
