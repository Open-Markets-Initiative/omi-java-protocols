package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Requesting Party Ids Group.
 *
 * <p>
 * Number of requesting party identifiers. Will be zero if specific PartyDetailsDefinitionID's are being requested. Will be populated only if all PartyDetailsDefinitions are being requested for a specific Firm
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RequestingPartyIdsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 7;

    /**
     * Where {@link #requestingPartyId()} starts, from the entry's start.
     */
    public static final int REQUESTING_PARTY_ID_OFFSET = 0;

    /**
     * Where {@link #requestingPartyIdSource()} starts, from the entry's start.
     */
    public static final int REQUESTING_PARTY_ID_SOURCE_OFFSET = 5;

    /**
     * Where {@link #requestingPartyRole()} starts, from the entry's start.
     */
    public static final int REQUESTING_PARTY_ROLE_OFFSET = 6;

    private final TextView requestingPartyIdView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RequestingPartyIdsGroupEntry() {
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
     * Party identifier for the requesting party. Required when NoRequestingPartyIDs(1657) is greater than 0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView requestingPartyId() {
        return requestingPartyIdView.wrap(buffer, offset + REQUESTING_PARTY_ID_OFFSET);
    }

    /**
     * Party identifier for the requesting party. Required when NoRequestingPartyIDs(1657) is greater than 0
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long requestingPartyIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + REQUESTING_PARTY_ID_OFFSET);
    }

    /**
     * Identifies the source of the RequestingPartyID(1658) value. Required when NoRequestingPartyIDs(1657) is greater than 0. Constant value
     *
     * @return the character
     */
    public char requestingPartyIdSource() {
        return (char) (buffer.getByte(offset + REQUESTING_PARTY_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the type or role of the RequestingPartyID(1658) specified. Constant value
     *
     * @return the character
     */
    public char requestingPartyRole() {
        return (char) (buffer.getByte(offset + REQUESTING_PARTY_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("requestingPartyId=").append(requestingPartyId());
        builder.append(", requestingPartyIdSource=").append(requestingPartyIdSource());
        builder.append(", requestingPartyRole=").append(requestingPartyRole());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
