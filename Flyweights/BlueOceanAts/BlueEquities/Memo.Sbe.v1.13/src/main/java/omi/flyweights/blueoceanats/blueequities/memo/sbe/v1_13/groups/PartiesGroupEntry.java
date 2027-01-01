package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.groups;

import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.enums.PartyRole;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Parties Group.
 *
 * <p>
 * One party identifier associated with the order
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
     * Where {@link #partyIdNewOrderSinglePartyId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_NEW_ORDER_SINGLE_PARTY_ID_OFFSET = 0;

    /**
     * Where {@link #partyIdSource()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SOURCE_OFFSET = 16;

    /**
     * Where {@link #partyRole()} starts, from the entry's start.
     */
    public static final int PARTY_ROLE_OFFSET = 17;

    private final TextView partyIdNewOrderSinglePartyIdView = new TextView(16, (byte) '\u0000', false, true);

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
     * The Mpid as stated in the order, or the default Mpid for the account when the order did not specify one
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdNewOrderSinglePartyId() {
        return partyIdNewOrderSinglePartyIdView.wrap(buffer, offset + PARTY_ID_NEW_ORDER_SINGLE_PARTY_ID_OFFSET);
    }

    /**
     * Identifies the class or source of the Party Id; the exchange currently accepts C for a generally accepted Mpid
     *
     * @return the character
     */
    public char partyIdSource() {
        return (char) (buffer.getByte(offset + PARTY_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the type or role of the Party Id specified
     *
     * @return the value, or null when the protocol declares none for {@link #partyRoleRaw()}
     */
    public PartyRole partyRole() {
        return PartyRole.get(partyRoleRaw());
    }

    /**
     * Identifies the type or role of the Party Id specified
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
        builder.append("partyIdNewOrderSinglePartyId=").append(partyIdNewOrderSinglePartyId());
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
