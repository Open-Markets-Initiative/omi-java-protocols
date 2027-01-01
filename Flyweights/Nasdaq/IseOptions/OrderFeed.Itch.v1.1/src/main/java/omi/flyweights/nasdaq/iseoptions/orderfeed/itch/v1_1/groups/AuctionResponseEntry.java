package omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.groups;

import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Codec;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Auction Response.
 *
 * <p>
 * Auction Response Information
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class AuctionResponseEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #responsePrice()} starts, from the entry's start.
     */
    public static final int RESPONSE_PRICE_OFFSET = 0;

    /**
     * The decimal places of {@link #responsePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int RESPONSE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #responseSize()} starts, from the entry's start.
     */
    public static final int RESPONSE_SIZE_OFFSET = 4;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public AuctionResponseEntry() {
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
     * Best price of the auction response in fixed point format with 6 whole number places followed by 4 decimal digits. The response, if shown (zero if not shown) is the best response on the contra side.
     *
     * @return the raw integer, the value times ten to the power of RESPONSE_PRICE_DECIMALS
     */
    public long responsePrice() {
        return Codec.getIntBE(buffer, offset + RESPONSE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best size of the auction response (zero if not shown).
     *
     * @return the value
     */
    public long responseSize() {
        return Codec.getIntBE(buffer, offset + RESPONSE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("responsePrice=").append(responsePrice());
        builder.append(", responseSize=").append(responseSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
