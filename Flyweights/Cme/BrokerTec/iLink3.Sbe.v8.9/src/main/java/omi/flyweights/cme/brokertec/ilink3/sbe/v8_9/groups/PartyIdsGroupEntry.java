package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Party Ids Group.
 *
 * <p>
 * Number of PartyID (448), PartyIDSource (447), and PartyRole (452) entries. Applicable only if specific PartyDetailsDefinitions are being requested otherwise set to 0
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class PartyIdsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #partyId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_OFFSET = 0;

    /**
     * Where {@link #partyIdSource()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SOURCE_OFFSET = 8;

    /**
     * Where {@link #partyRole()} starts, from the entry's start.
     */
    public static final int PARTY_ROLE_OFFSET = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public PartyIdsGroupEntry() {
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
     * Required if NoPartyIDs(453) is greater than 0. Identification of the PartyDetailsListRequestID of PartyDetailsDefinitionRequestAck
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyId() {
        return Codec.getLongLE(buffer, offset + PARTY_ID_OFFSET);
    }

    /**
     * Required if NoPartyIDs(453) is greater than 0. Used to identify classification source. Constant value
     *
     * @return the character
     */
    public char partyIdSource() {
        return (char) (buffer.getByte(offset + PARTY_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Required if NoPartyIDs(453) is greater than 0. Identifies the type of PartyID(448)
     *
     * @return the value
     */
    public int partyRole() {
        return Codec.getShortLE(buffer, offset + PARTY_ROLE_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("partyId=").append(Long.toUnsignedString(partyId()));
        builder.append(", partyIdSource=").append(partyIdSource());
        builder.append(", partyRole=").append(partyRole());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
