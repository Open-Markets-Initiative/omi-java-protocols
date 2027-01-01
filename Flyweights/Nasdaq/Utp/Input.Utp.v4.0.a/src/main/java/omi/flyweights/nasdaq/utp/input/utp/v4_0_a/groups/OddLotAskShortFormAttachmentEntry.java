package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.groups;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Odd Lot Ask Short Form Attachment.
 *
 * <p>
 * Short-form Odd Lot Quote Attachment for the ask side. Repeats olAskLevelCount times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OddLotAskShortFormAttachmentEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #olPriceShort()} starts, from the entry's start.
     */
    public static final int OL_PRICE_SHORT_OFFSET = 0;

    /**
     * The decimal places of {@link #olPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int OL_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #olSize()} starts, from the entry's start.
     */
    public static final int OL_SIZE_OFFSET = 2;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OddLotAskShortFormAttachmentEntry() {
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
     * @return the raw integer, the value times ten to the power of OL_PRICE_SHORT_DECIMALS
     */
    public int olPriceShort() {
        return Codec.getShortBE(buffer, offset + OL_PRICE_SHORT_OFFSET) & 0xFFFF;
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
        builder.append("olPriceShort=").append(olPriceShort());
        builder.append(", olSize=").append(olSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
