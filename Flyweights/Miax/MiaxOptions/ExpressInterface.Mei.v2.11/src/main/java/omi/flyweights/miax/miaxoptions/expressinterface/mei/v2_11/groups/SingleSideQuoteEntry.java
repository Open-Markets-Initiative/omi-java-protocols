package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.groups;

import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.enums.Side;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.types.Codec;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Single Side Quote.
 *
 * <p>
 * 1 to 50 single-side quotes
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SingleSideQuoteEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #productId()} starts, from the entry's start.
     */
    public static final int PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #size()} starts, from the entry's start.
     */
    public static final int SIZE_OFFSET = 8;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 12;

    /**
     * Where {@link #slapCodes()} starts, from the entry's start.
     */
    public static final int SLAP_CODES_OFFSET = 13;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SingleSideQuoteEntry() {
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
     * MIAX Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price up to which the Market Maker is willing to match. Max Price: Defined in Technical Circular This can be changed in a replacement eQuote. This is ignored for eQuote cancels.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of contracts. Max Size: 999,999 This can be changed in a replacement eQuote. Not applicable for eQuote cancel because eQuote cancel request will result in entire remaining size to be canceled.
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of this eQuote
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of this eQuote
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * SLAP codes. Bit 0 is the least significant bit.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte slapCodes() {
        return buffer.getByte(offset + SLAP_CODES_OFFSET);
    }

    /**
     * Bit 0: SLAP Code 1
     *
     * @return bit 0 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode1() {
        return (slapCodes() & 1L) != 0L;
    }

    /**
     * Bit 1: SLAP Code 2
     *
     * @return bit 1 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode2() {
        return ((slapCodes() >>> 1) & 1L) != 0L;
    }

    /**
     * Bit 2: SLAP Code 3
     *
     * @return bit 2 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode3() {
        return ((slapCodes() >>> 2) & 1L) != 0L;
    }

    /**
     * Bit 3: SLAP Code 4
     *
     * @return bit 3 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode4() {
        return ((slapCodes() >>> 3) & 1L) != 0L;
    }

    /**
     * Bit 4: SLAP Code 5
     *
     * @return bit 4 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode5() {
        return ((slapCodes() >>> 4) & 1L) != 0L;
    }

    /**
     * Bit 5: SLAP Code 6
     *
     * @return bit 5 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode6() {
        return ((slapCodes() >>> 5) & 1L) != 0L;
    }

    /**
     * Bit 6: SLAP Code 7
     *
     * @return bit 6 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode7() {
        return ((slapCodes() >>> 6) & 1L) != 0L;
    }

    /**
     * Bit 7: SLAP Code 8
     *
     * @return bit 7 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode8() {
        return ((slapCodes() >>> 7) & 1L) != 0L;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("productId=").append(productId());
        builder.append(", price=").append(price());
        builder.append(", size=").append(size());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", slapCodes=").append(slapCodes());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
