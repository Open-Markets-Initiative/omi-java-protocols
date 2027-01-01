package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.QuoteLiquidityIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.QuoteResult;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Result Group.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteResultGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #quoteResult()} starts, from the entry's start.
     */
    public static final int QUOTE_RESULT_OFFSET = 8;

    /**
     * Where {@link #quoteLiquidityIndicator()} starts, from the entry's start.
     */
    public static final int QUOTE_LIQUIDITY_INDICATOR_OFFSET = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteResultGroupEntry() {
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
     * Order identifier supplied by Cboe. This Identifier corresponds to the identifiers used in Cboe market data products
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Result of the quote request.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteResultRaw()}
     */
    public QuoteResult quoteResult() {
        return QuoteResult.get(quoteResultRaw());
    }

    /**
     * Result of the quote request.
     *
     * @return the value as it was sent
     */
    public char quoteResultRaw() {
        return (char) (buffer.getByte(offset + QUOTE_RESULT_OFFSET) & 0xFF);
    }

    /**
     * Quote Liquidity Indicator Values
     *
     * @return the value, or null when the protocol declares none for {@link #quoteLiquidityIndicatorRaw()}
     */
    public QuoteLiquidityIndicator quoteLiquidityIndicator() {
        return QuoteLiquidityIndicator.get(quoteLiquidityIndicatorRaw());
    }

    /**
     * Quote Liquidity Indicator Values
     *
     * @return the value as it was sent
     */
    public char quoteLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + QUOTE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        QuoteResult quoteResult = quoteResult();
        if (quoteResult == null) {
            builder.append(", quoteResult=").append(quoteResultRaw());
        }
        else {
            builder.append(", quoteResult=").append(quoteResult.name());
        }
        QuoteLiquidityIndicator quoteLiquidityIndicator = quoteLiquidityIndicator();
        if (quoteLiquidityIndicator == null) {
            builder.append(", quoteLiquidityIndicator=").append(quoteLiquidityIndicatorRaw());
        }
        else {
            builder.append(", quoteLiquidityIndicator=").append(quoteLiquidityIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
