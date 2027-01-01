package omi.flyweights.cme.globex.mdp3.sbe.v1_9.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Limits Banding Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshLimitsBandingGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #highLimitPriceEx()} starts, from the entry's start.
     */
    public static final int HIGH_LIMIT_PRICE_EX_OFFSET = 0;

    /**
     * The decimal places of {@link #highLimitPriceEx()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_EX_DECIMALS = 9;

    /**
     * Where {@link #lowLimitPriceEx()} starts, from the entry's start.
     */
    public static final int LOW_LIMIT_PRICE_EX_OFFSET = 8;

    /**
     * The decimal places of {@link #lowLimitPriceEx()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_EX_DECIMALS = 9;

    /**
     * Where {@link #maxPriceVariationEx()} starts, from the entry's start.
     */
    public static final int MAX_PRICE_VARIATION_EX_OFFSET = 16;

    /**
     * The decimal places of {@link #maxPriceVariationEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_VARIATION_EX_DECIMALS = 9;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #rptSeq()} starts, from the entry's start.
     */
    public static final int RPT_SEQ_OFFSET = 28;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshLimitsBandingGroupEntry() {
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
     * Upper price threshold for the instrument
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_EX_DECIMALS
     */
    public long highLimitPriceEx() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_EX_OFFSET);
    }

    /**
     * Lower price threshold for the instrument
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_EX_DECIMALS
     */
    public long lowLimitPriceEx() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PRICE_EX_OFFSET);
    }

    /**
     * Differential value for price banding
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_VARIATION_EX_DECIMALS
     */
    public long maxPriceVariationEx() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_VARIATION_EX_OFFSET);
    }

    /**
     * Unique instrument ID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Sequence number of the last Market Data entry processed for the instrument
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("highLimitPriceEx=").append(highLimitPriceEx());
        builder.append(", lowLimitPriceEx=").append(lowLimitPriceEx());
        builder.append(", maxPriceVariationEx=").append(maxPriceVariationEx());
        builder.append(", securityId=").append(securityId());
        builder.append(", rptSeq=").append(rptSeq());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
