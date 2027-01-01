package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.PartyDetailRole;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Party Details Group.
 *
 * <p>
 * Number of party details. More than one occurrence of the same party role is not allowed and will be rejected
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class PartyDetailsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #partyDetailId()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_ID_OFFSET = 0;

    /**
     * Where {@link #partyDetailRole()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_ROLE_OFFSET = 20;

    private final TextView partyDetailIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public PartyDetailsGroupEntry() {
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
     * The identification of the party. Required when NoPartyDetails(1671) &gt; 0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyDetailId() {
        return partyDetailIdView.wrap(buffer, offset + PARTY_DETAIL_ID_OFFSET);
    }

    /**
     * Identifies the type of PartyDetailID. Required when NoPartyDetails(1671) &gt; 0
     *
     * @return the value, or null when the protocol declares none for {@link #partyDetailRoleRaw()}
     */
    public PartyDetailRole partyDetailRole() {
        return PartyDetailRole.get(partyDetailRoleRaw());
    }

    /**
     * Identifies the type of PartyDetailID. Required when NoPartyDetails(1671) &gt; 0
     *
     * @return the value as it was sent
     */
    public int partyDetailRoleRaw() {
        return Codec.getShortLE(buffer, offset + PARTY_DETAIL_ROLE_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("partyDetailId=").append(partyDetailId());
        PartyDetailRole partyDetailRole = partyDetailRole();
        if (partyDetailRole == null) {
            builder.append(", partyDetailRole=").append(partyDetailRoleRaw());
        }
        else {
            builder.append(", partyDetailRole=").append(partyDetailRole.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
