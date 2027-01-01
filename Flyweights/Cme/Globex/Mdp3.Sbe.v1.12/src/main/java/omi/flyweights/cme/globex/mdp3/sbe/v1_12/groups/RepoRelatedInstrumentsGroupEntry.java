package omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Repo Related Instruments Group.
 *
 * <p>
 * Number of related instruments group
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RepoRelatedInstrumentsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #relatedSecurityId()} starts, from the entry's start.
     */
    public static final int RELATED_SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #relatedSymbol()} starts, from the entry's start.
     */
    public static final int RELATED_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #relatedInstrumentGuid()} starts, from the entry's start.
     */
    public static final int RELATED_INSTRUMENT_GUID_OFFSET = 24;

    private final TextView relatedSymbolView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RepoRelatedInstrumentsGroupEntry() {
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
     * Related Security ID
     *
     * @return the value
     */
    public int relatedSecurityId() {
        return Codec.getIntLE(buffer, offset + RELATED_SECURITY_ID_OFFSET);
    }

    /**
     * Related instrument Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView relatedSymbol() {
        return relatedSymbolView.wrap(buffer, offset + RELATED_SYMBOL_OFFSET);
    }

    /**
     * Related Instrument GUID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long relatedInstrumentGuid() {
        return Codec.getLongLE(buffer, offset + RELATED_INSTRUMENT_GUID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("relatedSecurityId=").append(relatedSecurityId());
        builder.append(", relatedSymbol=").append(relatedSymbol());
        builder.append(", relatedInstrumentGuid=").append(Long.toUnsignedString(relatedInstrumentGuid()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
