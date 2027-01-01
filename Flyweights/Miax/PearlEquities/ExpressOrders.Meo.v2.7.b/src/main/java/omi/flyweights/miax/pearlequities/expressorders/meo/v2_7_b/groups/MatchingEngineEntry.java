package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.groups;

import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.MatchingEngineStatus;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Matching Engine.
 *
 * <p>
 * Status response for the Mass Cancel Request from each Matching Engine, in sequential order
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MatchingEngineEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #matchingEngineStatus()} starts, from the entry's start.
     */
    public static final int MATCHING_ENGINE_STATUS_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MatchingEngineEntry() {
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
     * Status response for the Mass Cancel Request from the Matching Engine
     *
     * @return the value, or null when the protocol declares none for {@link #matchingEngineStatusRaw()}
     */
    public MatchingEngineStatus matchingEngineStatus() {
        return MatchingEngineStatus.get(matchingEngineStatusRaw());
    }

    /**
     * Status response for the Mass Cancel Request from the Matching Engine
     *
     * @return the value as it was sent
     */
    public char matchingEngineStatusRaw() {
        return (char) (buffer.getByte(offset + MATCHING_ENGINE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        MatchingEngineStatus matchingEngineStatus = matchingEngineStatus();
        if (matchingEngineStatus == null) {
            builder.append("matchingEngineStatus=").append(matchingEngineStatusRaw());
        }
        else {
            builder.append("matchingEngineStatus=").append(matchingEngineStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
