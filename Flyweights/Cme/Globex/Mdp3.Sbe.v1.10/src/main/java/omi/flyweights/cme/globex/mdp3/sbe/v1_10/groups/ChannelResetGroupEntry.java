package omi.flyweights.cme.globex.mdp3.sbe.v1_10.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_10.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_10.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Channel Reset Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ChannelResetGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #applId()} starts, from the entry's start.
     */
    public static final int APPL_ID_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ChannelResetGroupEntry() {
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
     * The channel ID as defined in the XML Configuration file
     *
     * @return the value
     */
    public short applId() {
        return Codec.getShortLE(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("applId=").append(applId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
