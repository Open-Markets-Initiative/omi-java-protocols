package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Rfq Optional Field Group.
 *
 * <p>
 * RFQOptionalFields
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RfqOptionalFieldGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #limitMatchingPrice()} starts, from the entry's start.
     */
    public static final int LIMIT_MATCHING_PRICE_OFFSET = 0;

    /**
     * Where {@link #minimumNumberOfLPs()} starts, from the entry's start.
     */
    public static final int MINIMUM_NUMBER_OF_L_PS_OFFSET = 8;

    /**
     * Where {@link #expirationDelay()} starts, from the entry's start.
     */
    public static final int EXPIRATION_DELAY_OFFSET = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RfqOptionalFieldGroupEntry() {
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
     * limitMatchingPrice
     *
     * @return the value
     */
    public long limitMatchingPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_MATCHING_PRICE_OFFSET);
    }

    /**
     * minimumNumberOfLPs
     *
     * @return the value
     */
    public short minimumNumberOfLPs() {
        return (short) (buffer.getByte(offset + MINIMUM_NUMBER_OF_L_PS_OFFSET) & 0xFF);
    }

    /**
     * expirationDelay
     *
     * @return the value
     */
    public int expirationDelay() {
        return Codec.getShortLE(buffer, offset + EXPIRATION_DELAY_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("limitMatchingPrice=").append(limitMatchingPrice());
        builder.append(", minimumNumberOfLPs=").append(minimumNumberOfLPs());
        builder.append(", expirationDelay=").append(expirationDelay());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
