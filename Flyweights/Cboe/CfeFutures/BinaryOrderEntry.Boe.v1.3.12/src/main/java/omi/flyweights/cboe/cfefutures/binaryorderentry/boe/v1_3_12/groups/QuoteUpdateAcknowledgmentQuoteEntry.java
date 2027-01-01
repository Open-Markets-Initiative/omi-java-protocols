package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.groups;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.QuoteResult;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Update Acknowledgment Quote.
 *
 * <p>
 * Repeating group stated QuoteCnt times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteUpdateAcknowledgmentQuoteEntry extends Flyweight {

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
     * Where {@link #subLiquidityIndicator()} starts, from the entry's start.
     */
    public static final int SUB_LIQUIDITY_INDICATOR_OFFSET = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteUpdateAcknowledgmentQuoteEntry() {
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
     * Corresponds to OrderID (37) in CFE FIX. Order identifier supplied by CFE. This identifier corresponds to the identifiers used in CFE market data products. Sent to the OCC in the Exchange Data field.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Result of the quote request. Acceptance: A = New Quote L = Modified; loss of priority R = Modified; retains priority (size reduction) N = No change, matches existing quote D = New Quote, but may remove liquidity d = Modified, but may remove liquidity Cancellation: U = User cancelled (zero size/price requested) Rejection: a = Admin P = Rejected, can’t post f = Risk management EFID or Custom Group ID level S = Rejected, symbol not found p = Rejected, invalid price s = Risk management product root level n = Risk management configuration is not sufficient u = Rejected, other reason Additional reasons indicating a reject may be added in the future with no notice.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteResultRaw()}
     */
    public QuoteResult quoteResult() {
        return QuoteResult.get(quoteResultRaw());
    }

    /**
     * Result of the quote request. Acceptance: A = New Quote L = Modified; loss of priority R = Modified; retains priority (size reduction) N = No change, matches existing quote D = New Quote, but may remove liquidity d = Modified, but may remove liquidity Cancellation: U = User cancelled (zero size/price requested) Rejection: a = Admin P = Rejected, can’t post f = Risk management EFID or Custom Group ID level S = Rejected, symbol not found p = Rejected, invalid price s = Risk management product root level n = Risk management configuration is not sufficient u = Rejected, other reason Additional reasons indicating a reject may be added in the future with no notice.
     *
     * @return the value as it was sent
     */
    public char quoteResultRaw() {
        return (char) (buffer.getByte(offset + QUOTE_RESULT_OFFSET) & 0xFF);
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #subLiquidityIndicatorRaw()}
     */
    public SubLiquidityIndicator subLiquidityIndicator() {
        return SubLiquidityIndicator.get(subLiquidityIndicatorRaw());
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value as it was sent
     */
    public char subLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + SUB_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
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
        SubLiquidityIndicator subLiquidityIndicator = subLiquidityIndicator();
        if (subLiquidityIndicator == null) {
            builder.append(", subLiquidityIndicator=").append(subLiquidityIndicatorRaw());
        }
        else {
            builder.append(", subLiquidityIndicator=").append(subLiquidityIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
