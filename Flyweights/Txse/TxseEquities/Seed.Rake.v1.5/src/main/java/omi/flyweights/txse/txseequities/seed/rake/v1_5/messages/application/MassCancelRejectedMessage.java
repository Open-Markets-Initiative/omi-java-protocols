package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.MassCancelRejectedReason;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.MassCancelRejectedScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the MassCancelRejectedMessage message from the Seed protocol.
 *
 * <p>
 * The Mass Cancel has been rejected.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Rejected Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

    /**
     * Where {@link #massCancelRejectedPresenceBits()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECTED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 1;

    /**
     * Where {@link #massCancelRequestId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_ID_OFFSET = 9;

    /**
     * Where {@link #massCancelRejectedScope()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECTED_SCOPE_OFFSET = 17;

    /**
     * Where {@link #massCancelRejectedBitFields()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECTED_BIT_FIELDS_OFFSET = 18;

    /**
     * Where {@link #massCancelRejectedReason()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECTED_REASON_OFFSET = 19;

    /**
     * Where {@link #massCancelRejectedMpid()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECTED_MPID_OFFSET = 20;

    private final TextView massCancelRejectedMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView massCancelRejectedSenderCompView = new TextView(8, (byte) ' ', false, true);

    private final TextView massCancelRejectedMemberGroupView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelRejectedMessage() {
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
        if (hasMassCancelRejectedMpid()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelRejectedSenderComp()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelRejectedMemberGroup()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelRejectedClOrdId()) {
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
    public byte massCancelRejectedPresenceBits() {
        return buffer.getByte(offset + MASS_CANCEL_REJECTED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when massCancelRejectedMpid is present.
     *
     * @return bit 0 of {@link #massCancelRejectedPresenceBits()}
     */
    public boolean massCancelRejectedPresenceBitsHasMassCancelRejectedMpid() {
        return (massCancelRejectedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when massCancelRejectedSenderComp is present.
     *
     * @return bit 1 of {@link #massCancelRejectedPresenceBits()}
     */
    public boolean massCancelRejectedPresenceBitsHasMassCancelRejectedSenderComp() {
        return ((massCancelRejectedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when massCancelRejectedMemberGroup is present.
     *
     * @return bit 2 of {@link #massCancelRejectedPresenceBits()}
     */
    public boolean massCancelRejectedPresenceBitsHasMassCancelRejectedMemberGroup() {
        return ((massCancelRejectedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when massCancelRejectedClOrdId is present.
     *
     * @return bit 3 of {@link #massCancelRejectedPresenceBits()}
     */
    public boolean massCancelRejectedPresenceBitsHasMassCancelRejectedClOrdId() {
        return ((massCancelRejectedPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 4 through 7 of {@link #massCancelRejectedPresenceBits()}
     */
    public int massCancelRejectedPresenceBitsReserved() {
        return (int) ((massCancelRejectedPresenceBits() >>> 4) & 0xFL);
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
     * Enum MassCancelRejectedScope.
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRejectedScopeRaw()}
     */
    public MassCancelRejectedScope massCancelRejectedScope() {
        return MassCancelRejectedScope.get(massCancelRejectedScopeRaw());
    }

    /**
     * Enum MassCancelRejectedScope.
     *
     * @return the value as it was sent
     */
    public byte massCancelRejectedScopeRaw() {
        return buffer.getByte(offset + MASS_CANCEL_REJECTED_SCOPE_OFFSET);
    }

    /**
     * Bitfield used in MassCancel, MassCancelAccepted, and MassCancelRejected messages.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte massCancelRejectedBitFields() {
        return buffer.getByte(offset + MASS_CANCEL_REJECTED_BIT_FIELDS_OFFSET);
    }

    /**
     * When set, auction orders are excluded from the mass cancel scope.
     *
     * @return bit 0 of {@link #massCancelRejectedBitFields()}
     */
    public boolean massCancelRejectedBitFieldsExcludeAuctionOrders() {
        return (massCancelRejectedBitFields() & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 1 through 7 of {@link #massCancelRejectedBitFields()}
     */
    public int massCancelRejectedBitFieldsReserved() {
        return (int) ((massCancelRejectedBitFields() >>> 1) & 0x7FL);
    }

    /**
     * Enum MassCancelRejectedReason.
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRejectedReasonRaw()}
     */
    public MassCancelRejectedReason massCancelRejectedReason() {
        return MassCancelRejectedReason.get(massCancelRejectedReasonRaw());
    }

    /**
     * Enum MassCancelRejectedReason.
     *
     * @return the value as it was sent
     */
    public byte massCancelRejectedReasonRaw() {
        return buffer.getByte(offset + MASS_CANCEL_REJECTED_REASON_OFFSET);
    }

    /**
     * Gets whether {@link #massCancelRejectedMpid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelRejectedMpid() {
        return massCancelRejectedPresenceBitsHasMassCancelRejectedMpid();
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelRejectedMpid()} says it is not on the wire
     */
    public TextView massCancelRejectedMpid() {
        if (!hasMassCancelRejectedMpid()) {
            throw new IllegalStateException("Mass Cancel Rejected Mpid is not on the wire");
        }
        return massCancelRejectedMpidView.wrap(buffer, offset + MASS_CANCEL_REJECTED_MPID_OFFSET);
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMassCancelRejectedMpid()} says it is not on the wire
     */
    public long massCancelRejectedMpidRaw() {
        if (!hasMassCancelRejectedMpid()) {
            throw new IllegalStateException("Mass Cancel Rejected Mpid is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + MASS_CANCEL_REJECTED_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Gets whether {@link #massCancelRejectedSenderComp()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelRejectedSenderComp() {
        return massCancelRejectedPresenceBitsHasMassCancelRejectedSenderComp();
    }

    /**
     * Narrows the cancel to orders entered on the specified order entry port.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelRejectedSenderComp()} says it is not on the wire
     */
    public TextView massCancelRejectedSenderComp() {
        if (!hasMassCancelRejectedSenderComp()) {
            throw new IllegalStateException("Mass Cancel Rejected Sender Comp is not on the wire");
        }
        return massCancelRejectedSenderCompView.wrap(buffer, offset + offsetOfMassCancelRejectedSenderComp());
    }

    /**
     * Narrows the cancel to orders entered on the specified order entry port.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMassCancelRejectedSenderComp()} says it is not on the wire
     */
    public long massCancelRejectedSenderCompRaw() {
        if (!hasMassCancelRejectedSenderComp()) {
            throw new IllegalStateException("Mass Cancel Rejected Sender Comp is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfMassCancelRejectedSenderComp());
    }

    private int offsetOfMassCancelRejectedSenderComp() {
        return 20 + (hasMassCancelRejectedMpid() ? 4 : 0);
    }

    /**
     * Gets whether {@link #massCancelRejectedMemberGroup()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelRejectedMemberGroup() {
        return massCancelRejectedPresenceBitsHasMassCancelRejectedMemberGroup();
    }

    /**
     * Member supplied grouping.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelRejectedMemberGroup()} says it is not on the wire
     */
    public TextView massCancelRejectedMemberGroup() {
        if (!hasMassCancelRejectedMemberGroup()) {
            throw new IllegalStateException("Mass Cancel Rejected Member Group is not on the wire");
        }
        return massCancelRejectedMemberGroupView.wrap(buffer, offset + offsetOfMassCancelRejectedMemberGroup());
    }

    /**
     * Member supplied grouping.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMassCancelRejectedMemberGroup()} says it is not on the wire
     */
    public long massCancelRejectedMemberGroupRaw() {
        if (!hasMassCancelRejectedMemberGroup()) {
            throw new IllegalStateException("Mass Cancel Rejected Member Group is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfMassCancelRejectedMemberGroup()) & 0xFFFFL);
    }

    private int offsetOfMassCancelRejectedMemberGroup() {
        return 20 + (hasMassCancelRejectedMpid() ? 4 : 0) + (hasMassCancelRejectedSenderComp() ? 8 : 0);
    }

    /**
     * Gets whether {@link #massCancelRejectedClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelRejectedClOrdId() {
        return massCancelRejectedPresenceBitsHasMassCancelRejectedClOrdId();
    }

    /**
     * Scopes the mass cancel to this specific order.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMassCancelRejectedClOrdId()} says it is not on the wire
     */
    public long massCancelRejectedClOrdId() {
        if (!hasMassCancelRejectedClOrdId()) {
            throw new IllegalStateException("Mass Cancel Rejected Cl Ord Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfMassCancelRejectedClOrdId());
    }

    private int offsetOfMassCancelRejectedClOrdId() {
        return 20 + (hasMassCancelRejectedMpid() ? 4 : 0) + (hasMassCancelRejectedSenderComp() ? 8 : 0) + (hasMassCancelRejectedMemberGroup() ? 2 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("massCancelRejectedPresenceBits=").append(massCancelRejectedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", massCancelRequestId=").append(massCancelRequestId());
        MassCancelRejectedScope massCancelRejectedScope = massCancelRejectedScope();
        if (massCancelRejectedScope == null) {
            builder.append(", massCancelRejectedScope=").append(massCancelRejectedScopeRaw());
        }
        else {
            builder.append(", massCancelRejectedScope=").append(massCancelRejectedScope.name());
        }
        builder.append(", massCancelRejectedBitFields=").append(massCancelRejectedBitFields());
        MassCancelRejectedReason massCancelRejectedReason = massCancelRejectedReason();
        if (massCancelRejectedReason == null) {
            builder.append(", massCancelRejectedReason=").append(massCancelRejectedReasonRaw());
        }
        else {
            builder.append(", massCancelRejectedReason=").append(massCancelRejectedReason.name());
        }
        if (hasMassCancelRejectedMpid()) {
            builder.append(", massCancelRejectedMpid=").append(massCancelRejectedMpid());
        }
        if (hasMassCancelRejectedSenderComp()) {
            builder.append(", massCancelRejectedSenderComp=").append(massCancelRejectedSenderComp());
        }
        if (hasMassCancelRejectedMemberGroup()) {
            builder.append(", massCancelRejectedMemberGroup=").append(massCancelRejectedMemberGroup());
        }
        if (hasMassCancelRejectedClOrdId()) {
            builder.append(", massCancelRejectedClOrdId=").append(massCancelRejectedClOrdId());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
