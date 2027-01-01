package omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_0.enums.MassCancelAcceptedScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.TextView;

/**
 * Represents the MassCancelAcceptedMessage message from the Seed protocol.
 *
 * <p>
 * The Mass Cancel has been accepted and is being processed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelAcceptedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Accepted Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 27;

    /**
     * Where {@link #massCancelAcceptedPresenceBits()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ACCEPTED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 1;

    /**
     * Where {@link #massCancelRequestId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_ID_OFFSET = 9;

    /**
     * Where {@link #massCancelAcceptedScope()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ACCEPTED_SCOPE_OFFSET = 17;

    /**
     * Where {@link #massCancelAcceptedBitFields()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ACCEPTED_BIT_FIELDS_OFFSET = 18;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 19;

    /**
     * Where {@link #massCancelAcceptedMpid()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ACCEPTED_MPID_OFFSET = 27;

    private final TextView massCancelAcceptedMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView massCancelAcceptedSenderCompView = new TextView(8, (byte) ' ', false, true);

    private final TextView massCancelAcceptedMemberGroupView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelAcceptedMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelAcceptedMpid()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelAcceptedSenderComp()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelAcceptedMemberGroup()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelAcceptedClOrdId()) {
            length += 8;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Presence bit flags for optional fields in the enclosing message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte massCancelAcceptedPresenceBits() {
        return buffer.getByte(offset + MASS_CANCEL_ACCEPTED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when massCancelAcceptedMpid is present.
     *
     * @return bit 0 of {@link #massCancelAcceptedPresenceBits()}
     */
    public boolean massCancelAcceptedPresenceBitsHasMassCancelAcceptedMpid() {
        return (massCancelAcceptedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when massCancelAcceptedSenderComp is present.
     *
     * @return bit 1 of {@link #massCancelAcceptedPresenceBits()}
     */
    public boolean massCancelAcceptedPresenceBitsHasMassCancelAcceptedSenderComp() {
        return ((massCancelAcceptedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when massCancelAcceptedMemberGroup is present.
     *
     * @return bit 2 of {@link #massCancelAcceptedPresenceBits()}
     */
    public boolean massCancelAcceptedPresenceBitsHasMassCancelAcceptedMemberGroup() {
        return ((massCancelAcceptedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when massCancelAcceptedClOrdId is present.
     *
     * @return bit 3 of {@link #massCancelAcceptedPresenceBits()}
     */
    public boolean massCancelAcceptedPresenceBitsHasMassCancelAcceptedClOrdId() {
        return ((massCancelAcceptedPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 4 through 7 of {@link #massCancelAcceptedPresenceBits()}
     */
    public int massCancelAcceptedPresenceBitsReserved() {
        return (int) ((massCancelAcceptedPresenceBits() >>> 4) & 0xFL);
    }

    /**
     * Transaction time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Unique identifier assigned by the Member for this mass cancel request.
     *
     * @return the value
     */
    public long massCancelRequestId() {
        return Codec.getLongLE(buffer, offset + MASS_CANCEL_REQUEST_ID_OFFSET);
    }

    /**
     * Enum MassCancelAcceptedScope.
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelAcceptedScopeRaw()}
     */
    public MassCancelAcceptedScope massCancelAcceptedScope() {
        return MassCancelAcceptedScope.get(massCancelAcceptedScopeRaw());
    }

    /**
     * Enum MassCancelAcceptedScope.
     *
     * @return the value as it was sent
     */
    public byte massCancelAcceptedScopeRaw() {
        return buffer.getByte(offset + MASS_CANCEL_ACCEPTED_SCOPE_OFFSET);
    }

    /**
     * Bitfield used in MassCancel, MassCancelAccepted, and MassCancelRejected messages.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte massCancelAcceptedBitFields() {
        return buffer.getByte(offset + MASS_CANCEL_ACCEPTED_BIT_FIELDS_OFFSET);
    }

    /**
     * When set, auction orders are excluded from the mass cancel scope.
     *
     * @return bit 0 of {@link #massCancelAcceptedBitFields()}
     */
    public boolean massCancelAcceptedBitFieldsExcludeAuctionOrders() {
        return (massCancelAcceptedBitFields() & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 1 through 7 of {@link #massCancelAcceptedBitFields()}
     */
    public int massCancelAcceptedBitFieldsReserved() {
        return (int) ((massCancelAcceptedBitFields() >>> 1) & 0x7FL);
    }

    /**
     * An identifier assigned by the Exchange for this Mass Cancel request.
     *
     * @return the value
     */
    public long massCancelId() {
        return Codec.getLongLE(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * Gets whether {@link #massCancelAcceptedMpid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelAcceptedMpid() {
        return massCancelAcceptedPresenceBitsHasMassCancelAcceptedMpid();
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelAcceptedMpid()} says it is not on the wire
     */
    public TextView massCancelAcceptedMpid() {
        if (!hasMassCancelAcceptedMpid()) {
            throw new IllegalStateException("Mass Cancel Accepted Mpid is not on the wire");
        }
        return massCancelAcceptedMpidView.wrap(buffer, offset + MASS_CANCEL_ACCEPTED_MPID_OFFSET);
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMassCancelAcceptedMpid()} says it is not on the wire
     */
    public long massCancelAcceptedMpidRaw() {
        if (!hasMassCancelAcceptedMpid()) {
            throw new IllegalStateException("Mass Cancel Accepted Mpid is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + MASS_CANCEL_ACCEPTED_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Gets whether {@link #massCancelAcceptedSenderComp()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelAcceptedSenderComp() {
        return massCancelAcceptedPresenceBitsHasMassCancelAcceptedSenderComp();
    }

    /**
     * Narrows the cancel to orders entered on the specified order entry port.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelAcceptedSenderComp()} says it is not on the wire
     */
    public TextView massCancelAcceptedSenderComp() {
        if (!hasMassCancelAcceptedSenderComp()) {
            throw new IllegalStateException("Mass Cancel Accepted Sender Comp is not on the wire");
        }
        return massCancelAcceptedSenderCompView.wrap(buffer, offset + offsetOfMassCancelAcceptedSenderComp());
    }

    /**
     * Narrows the cancel to orders entered on the specified order entry port.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMassCancelAcceptedSenderComp()} says it is not on the wire
     */
    public long massCancelAcceptedSenderCompRaw() {
        if (!hasMassCancelAcceptedSenderComp()) {
            throw new IllegalStateException("Mass Cancel Accepted Sender Comp is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfMassCancelAcceptedSenderComp());
    }

    private int offsetOfMassCancelAcceptedSenderComp() {
        return 27 + (hasMassCancelAcceptedMpid() ? 4 : 0);
    }

    /**
     * Gets whether {@link #massCancelAcceptedMemberGroup()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelAcceptedMemberGroup() {
        return massCancelAcceptedPresenceBitsHasMassCancelAcceptedMemberGroup();
    }

    /**
     * Member supplied grouping.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelAcceptedMemberGroup()} says it is not on the wire
     */
    public TextView massCancelAcceptedMemberGroup() {
        if (!hasMassCancelAcceptedMemberGroup()) {
            throw new IllegalStateException("Mass Cancel Accepted Member Group is not on the wire");
        }
        return massCancelAcceptedMemberGroupView.wrap(buffer, offset + offsetOfMassCancelAcceptedMemberGroup());
    }

    /**
     * Member supplied grouping.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMassCancelAcceptedMemberGroup()} says it is not on the wire
     */
    public long massCancelAcceptedMemberGroupRaw() {
        if (!hasMassCancelAcceptedMemberGroup()) {
            throw new IllegalStateException("Mass Cancel Accepted Member Group is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfMassCancelAcceptedMemberGroup()) & 0xFFFFL);
    }

    private int offsetOfMassCancelAcceptedMemberGroup() {
        return 27 + (hasMassCancelAcceptedMpid() ? 4 : 0) + (hasMassCancelAcceptedSenderComp() ? 8 : 0);
    }

    /**
     * Gets whether {@link #massCancelAcceptedClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelAcceptedClOrdId() {
        return massCancelAcceptedPresenceBitsHasMassCancelAcceptedClOrdId();
    }

    /**
     * Scopes the mass cancel to this specific order.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMassCancelAcceptedClOrdId()} says it is not on the wire
     */
    public long massCancelAcceptedClOrdId() {
        if (!hasMassCancelAcceptedClOrdId()) {
            throw new IllegalStateException("Mass Cancel Accepted Cl Ord Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfMassCancelAcceptedClOrdId());
    }

    private int offsetOfMassCancelAcceptedClOrdId() {
        return 27 + (hasMassCancelAcceptedMpid() ? 4 : 0) + (hasMassCancelAcceptedSenderComp() ? 8 : 0) + (hasMassCancelAcceptedMemberGroup() ? 2 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("massCancelAcceptedPresenceBits=").append(massCancelAcceptedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", massCancelRequestId=").append(massCancelRequestId());
        MassCancelAcceptedScope massCancelAcceptedScope = massCancelAcceptedScope();
        if (massCancelAcceptedScope == null) {
            builder.append(", massCancelAcceptedScope=").append(massCancelAcceptedScopeRaw());
        }
        else {
            builder.append(", massCancelAcceptedScope=").append(massCancelAcceptedScope.name());
        }
        builder.append(", massCancelAcceptedBitFields=").append(massCancelAcceptedBitFields());
        builder.append(", massCancelId=").append(massCancelId());
        if (hasMassCancelAcceptedMpid()) {
            builder.append(", massCancelAcceptedMpid=").append(massCancelAcceptedMpid());
        }
        if (hasMassCancelAcceptedSenderComp()) {
            builder.append(", massCancelAcceptedSenderComp=").append(massCancelAcceptedSenderComp());
        }
        if (hasMassCancelAcceptedMemberGroup()) {
            builder.append(", massCancelAcceptedMemberGroup=").append(massCancelAcceptedMemberGroup());
        }
        if (hasMassCancelAcceptedClOrdId()) {
            builder.append(", massCancelAcceptedClOrdId=").append(massCancelAcceptedClOrdId());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
