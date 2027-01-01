package omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.groups;

import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.types.Codec;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Underlying Security.
 *
 * <p>
 * Repeating group of underlying security references.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class UnderlyingSecurityEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #underlyingSecurityCode()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_CODE_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public UnderlyingSecurityEntry() {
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
     * 5-digit code identifying the underlying security.
     *
     * @return the value
     */
    public long underlyingSecurityCode() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("underlyingSecurityCode=").append(underlyingSecurityCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
