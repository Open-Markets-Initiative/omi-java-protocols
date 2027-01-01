package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.PartyRole;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Parties Group.
 *
 * <p>
 * Parties
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class PartiesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #partyId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_OFFSET = 0;

    /**
     * Where {@link #partyIdSource()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SOURCE_OFFSET = 16;

    /**
     * Where {@link #partyRole()} starts, from the entry's start.
     */
    public static final int PARTY_ROLE_OFFSET = 17;

    private final TextView partyIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public PartiesGroupEntry() {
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
     * Party identifier/code. Printable characters only (ascii HEX 0x20 to 0x7E), with the exception of &amp;, &lt;, &gt;, ” and ’.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyId() {
        return partyIdView.wrap(buffer, offset + PARTY_ID_OFFSET);
    }

    /**
     * Class or source of the PartyID (448) value. The exchange currently accepts the following values for this field: - 'D' for Proprietary/Custom Code
     *
     * @return the character
     */
    public char partyIdSource() {
        return (char) (buffer.getByte(offset + PARTY_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Type or role of the PartyID (448) specified.
     *
     * @return the value, or null when the protocol declares none for {@link #partyRoleRaw()}
     */
    public PartyRole partyRole() {
        return PartyRole.get(partyRoleRaw());
    }

    /**
     * Type or role of the PartyID (448) specified.
     *
     * @return the value as it was sent
     */
    public short partyRoleRaw() {
        return (short) (buffer.getByte(offset + PARTY_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("partyId=").append(partyId());
        builder.append(", partyIdSource=").append(partyIdSource());
        PartyRole partyRole = partyRole();
        if (partyRole == null) {
            builder.append(", partyRole=").append(partyRoleRaw());
        }
        else {
            builder.append(", partyRole=").append(partyRole.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
