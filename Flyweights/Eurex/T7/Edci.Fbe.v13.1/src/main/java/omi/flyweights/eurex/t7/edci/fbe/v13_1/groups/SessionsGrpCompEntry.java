package omi.flyweights.eurex.t7.edci.fbe.v13_1.groups;

import omi.flyweights.eurex.t7.edci.fbe.v13_1.enums.SessionMode;
import omi.flyweights.eurex.t7.edci.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v13_1.types.TextView;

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
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #partyIdSessionId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #sessionMode()} starts, from the entry's start.
     */
    public static final int SESSION_MODE_OFFSET = 4;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the entry's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 5;

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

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
     * Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingFirm() {
        return partyExecutingFirmView.wrap(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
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
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
