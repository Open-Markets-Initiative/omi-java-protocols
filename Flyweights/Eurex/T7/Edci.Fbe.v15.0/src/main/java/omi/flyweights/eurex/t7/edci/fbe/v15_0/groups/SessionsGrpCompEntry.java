package omi.flyweights.eurex.t7.edci.fbe.v15_0.groups;

import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.SessionMode;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.TextView;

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
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #partyIdSessionId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #partyIdExecutingUnit()} starts, from the entry's start.
     */
    public static final int PARTY_ID_EXECUTING_UNIT_OFFSET = 4;

    /**
     * Where {@link #partyIdSponsoredAccessUnit()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET = 8;

    /**
     * Where {@link #sessionMode()} starts, from the entry's start.
     */
    public static final int SESSION_MODE_OFFSET = 12;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the entry's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 13;

    /**
     * Where {@link #partySponsoredAccessUnit()} starts, from the entry's start.
     */
    public static final int PARTY_SPONSORED_ACCESS_UNIT_OFFSET = 18;

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partySponsoredAccessUnitView = new TextView(30, (byte) ' ', false, true);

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
     * Party Id Executing Unit
     *
     * @return the value
     */
    public long partyIdExecutingUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_EXECUTING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Sponsored Access Unit
     *
     * @return the value
     */
    public long partyIdSponsoredAccessUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET) & 0xFFFFFFFFL;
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
     * Party Sponsored Access Unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partySponsoredAccessUnit() {
        return partySponsoredAccessUnitView.wrap(buffer, offset + PARTY_SPONSORED_ACCESS_UNIT_OFFSET);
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
        builder.append(", partyIdExecutingUnit=").append(partyIdExecutingUnit());
        builder.append(", partyIdSponsoredAccessUnit=").append(partyIdSponsoredAccessUnit());
        SessionMode sessionMode = sessionMode();
        if (sessionMode == null) {
            builder.append(", sessionMode=").append(sessionModeRaw());
        }
        else {
            builder.append(", sessionMode=").append(sessionMode.name());
        }
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partySponsoredAccessUnit=").append(partySponsoredAccessUnit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
