package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.SessionMode;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.SessionSubMode;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Sessions Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SessionsGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #partyIdSessionId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #sessionMode()} starts, from the entry's start.
     */
    public static final int SESSION_MODE_OFFSET = 4;

    /**
     * Where {@link #sessionSubMode()} starts, from the entry's start.
     */
    public static final int SESSION_SUB_MODE_OFFSET = 5;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SessionsGrpCompEntry() {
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
     * Party Id Session Id
     *
     * @return the value
     */
    public long partyIdSessionId() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Session Mode
     *
     * @return the value, or null when the protocol declares none for {@link #sessionModeRaw()}
     */
    public SessionMode sessionMode() {
        return SessionMode.get(sessionModeRaw());
    }

    /**
     * Session Mode
     *
     * @return the value as it was sent
     */
    public short sessionModeRaw() {
        return (short) (buffer.getByte(offset + SESSION_MODE_OFFSET) & 0xFF);
    }

    /**
     * Session Sub Mode
     *
     * @return the value, or null when the protocol declares none for {@link #sessionSubModeRaw()}
     */
    public SessionSubMode sessionSubMode() {
        return SessionSubMode.get(sessionSubModeRaw());
    }

    /**
     * Session Sub Mode
     *
     * @return the value as it was sent
     */
    public short sessionSubModeRaw() {
        return (short) (buffer.getByte(offset + SESSION_SUB_MODE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("partyIdSessionId=").append(partyIdSessionId());
        SessionMode sessionMode = sessionMode();
        if (sessionMode == null) {
            builder.append(", sessionMode=").append(sessionModeRaw());
        }
        else {
            builder.append(", sessionMode=").append(sessionMode.name());
        }
        SessionSubMode sessionSubMode = sessionSubMode();
        if (sessionSubMode == null) {
            builder.append(", sessionSubMode=").append(sessionSubModeRaw());
        }
        else {
            builder.append(", sessionSubMode=").append(sessionSubMode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
