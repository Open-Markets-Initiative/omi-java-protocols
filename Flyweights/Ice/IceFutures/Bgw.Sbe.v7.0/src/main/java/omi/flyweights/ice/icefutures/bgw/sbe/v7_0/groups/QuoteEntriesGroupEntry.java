package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Entries Group.
 *
 * <p>
 * noQuoteEntries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteEntriesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #underlyingSymbolOptional()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SYMBOL_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #underlyingSecurityId()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_ID_OFFSET = 4;

    /**
     * Where {@link #underlyingProduct()} starts, from the entry's start.
     */
    public static final int UNDERLYING_PRODUCT_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteEntriesGroupEntry() {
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
     * underlyingSymbol
     *
     * @return the value
     */
    public int underlyingSymbolOptional() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SYMBOL_OPTIONAL_OFFSET);
    }

    /**
     * underlyingSecurityID
     *
     * @return the value
     */
    public int underlyingSecurityId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SECURITY_ID_OFFSET);
    }

    /**
     * underlyingProduct
     *
     * @return the value
     */
    public int underlyingProduct() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_PRODUCT_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("underlyingSymbolOptional=").append(underlyingSymbolOptional());
        builder.append(", underlyingSecurityId=").append(underlyingSecurityId());
        builder.append(", underlyingProduct=").append(underlyingProduct());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
