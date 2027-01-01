package omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Related Sym Group.
 *
 * <p>
 * Indicates the number of repeating symbols specified
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RelatedSymGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #symbol()} starts, from the entry's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 20;

    /**
     * Where {@link #orderQty()} starts, from the entry's start.
     */
    public static final int ORDER_QTY_OFFSET = 24;

    /**
     * Where {@link #quoteType()} starts, from the entry's start.
     */
    public static final int QUOTE_TYPE_OFFSET = 28;

    /**
     * Where {@link #sideOptional()} starts, from the entry's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 29;

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RelatedSymGroupEntry() {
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
     * Instrument Name or Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Security ID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Quantity requested
     *
     * @return the value
     */
    public int orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Type of quote requested
     *
     * @return the value
     */
    public byte quoteType() {
        return buffer.getByte(offset + QUOTE_TYPE_OFFSET);
    }

    /**
     * Side requested
     *
     * @return the value
     */
    public byte sideOptional() {
        return buffer.getByte(offset + SIDE_OPTIONAL_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", securityId=").append(securityId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", quoteType=").append(quoteType());
        builder.append(", sideOptional=").append(sideOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
