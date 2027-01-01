package omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.groups;

import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums.QuoteStatusCode;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Detailed Quote Responses.
 *
 * <p>
 * 1-200 quote responses of a Detailed Quote Block Reply, one per quote of the submitted block
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class DetailedQuoteResponsesEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #quoteStatusCode()} starts, from the entry's start.
     */
    public static final int QUOTE_STATUS_CODE_OFFSET = 0;

    /**
     * Where {@link #sequence()} starts, from the entry's start.
     */
    public static final int SEQUENCE_OFFSET = 1;

    /**
     * Where {@link #bidSequence()} starts, from the entry's start.
     */
    public static final int BID_SEQUENCE_OFFSET = 9;

    /**
     * Where {@link #askSequence()} starts, from the entry's start.
     */
    public static final int ASK_SEQUENCE_OFFSET = 17;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public DetailedQuoteResponsesEntry() {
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
     * See Status Code Appendix
     *
     * @return the value, or null when the protocol declares none for {@link #quoteStatusCodeRaw()}
     */
    public QuoteStatusCode quoteStatusCode() {
        return QuoteStatusCode.get(quoteStatusCodeRaw());
    }

    /**
     * See Status Code Appendix
     *
     * @return the value as it was sent
     */
    public char quoteStatusCodeRaw() {
        return (char) (buffer.getByte(offset + QUOTE_STATUS_CODE_OFFSET) & 0xFF);
    }

    /**
     * Relative sequence of the underlying purge processed by the matching engine. Quotes/purges with higher sequence number occur after quotes/purges with lower sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sequence() {
        return Codec.getLongBE(buffer, offset + SEQUENCE_OFFSET);
    }

    /**
     * Day-unique order reference number assigned by NASDAQ to the Bid side of the quote
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidSequence() {
        return Codec.getLongBE(buffer, offset + BID_SEQUENCE_OFFSET);
    }

    /**
     * Day-unique order reference number assigned by NASDAQ to the Sell side of the quote
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long askSequence() {
        return Codec.getLongBE(buffer, offset + ASK_SEQUENCE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        QuoteStatusCode quoteStatusCode = quoteStatusCode();
        if (quoteStatusCode == null) {
            builder.append("quoteStatusCode=").append(quoteStatusCodeRaw());
        }
        else {
            builder.append("quoteStatusCode=").append(quoteStatusCode.name());
        }
        builder.append(", sequence=").append(Long.toUnsignedString(sequence()));
        builder.append(", bidSequence=").append(Long.toUnsignedString(bidSequence()));
        builder.append(", askSequence=").append(Long.toUnsignedString(askSequence()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
