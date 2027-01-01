package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Security Alt Id Group.
 *
 * <p>
 * noSecurityAltID
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SecurityAltIdGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #securityAltId()} starts, from the entry's start.
     */
    public static final int SECURITY_ALT_ID_OFFSET = 0;

    /**
     * Where {@link #securityAltIdSource()} starts, from the entry's start.
     */
    public static final int SECURITY_ALT_ID_SOURCE_OFFSET = 30;

    private final TextView securityAltIdView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView securityAltIdSourceView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SecurityAltIdGroupEntry() {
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
     * ISIN of equity related market if securityAltIDSource is 4 or as required by MiFID if securityAltIDSource is U4
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityAltId() {
        return securityAltIdView.wrap(buffer, offset + SECURITY_ALT_ID_OFFSET);
    }

    /**
     * securityAltIDSource
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityAltIdSource() {
        return securityAltIdSourceView.wrap(buffer, offset + SECURITY_ALT_ID_SOURCE_OFFSET);
    }

    /**
     * securityAltIDSource
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityAltIdSourceRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SECURITY_ALT_ID_SOURCE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("securityAltId=").append(securityAltId());
        builder.append(", securityAltIdSource=").append(securityAltIdSource());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
