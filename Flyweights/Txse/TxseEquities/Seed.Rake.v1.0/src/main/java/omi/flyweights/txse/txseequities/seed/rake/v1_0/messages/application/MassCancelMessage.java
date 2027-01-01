package omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_0.enums.MassCancelScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.TextView;

/**
 * Represents the MassCancelMessage message from the Seed protocol.
 *
 * <p>
 * Cancels all resting orders matching the specified scope and optional filters.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 11;

    /**
     * Where {@link #massCancelPresenceBits()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #massCancelRequestId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_ID_OFFSET = 1;

    /**
     * Where {@link #massCancelScope()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_SCOPE_OFFSET = 9;

    /**
     * Where {@link #massCancelBitFields()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_BIT_FIELDS_OFFSET = 10;

    /**
     * Where {@link #massCancelMpid()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_MPID_OFFSET = 11;

    private final TextView massCancelMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView massCancelSenderCompView = new TextView(8, (byte) ' ', false, true);

    private final TextView massCancelMemberGroupView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelMessage() {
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
        if (hasMassCancelMpid()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelSenderComp()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelMemberGroup()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelClOrdId()) {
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
    public byte massCancelPresenceBits() {
        return buffer.getByte(offset + MASS_CANCEL_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when massCancelMpid is present.
     *
     * @return bit 0 of {@link #massCancelPresenceBits()}
     */
    public boolean massCancelPresenceBitsHasMassCancelMpid() {
        return (massCancelPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when massCancelSenderComp is present.
     *
     * @return bit 1 of {@link #massCancelPresenceBits()}
     */
    public boolean massCancelPresenceBitsHasMassCancelSenderComp() {
        return ((massCancelPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when massCancelMemberGroup is present.
     *
     * @return bit 2 of {@link #massCancelPresenceBits()}
     */
    public boolean massCancelPresenceBitsHasMassCancelMemberGroup() {
        return ((massCancelPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when massCancelClOrdId is present.
     *
     * @return bit 3 of {@link #massCancelPresenceBits()}
     */
    public boolean massCancelPresenceBitsHasMassCancelClOrdId() {
        return ((massCancelPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 4 through 7 of {@link #massCancelPresenceBits()}
     */
    public int massCancelPresenceBitsReserved() {
        return (int) ((massCancelPresenceBits() >>> 4) & 0xFL);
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
     * Enum MassCancelScope.
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelScopeRaw()}
     */
    public MassCancelScope massCancelScope() {
        return MassCancelScope.get(massCancelScopeRaw());
    }

    /**
     * Enum MassCancelScope.
     *
     * @return the value as it was sent
     */
    public byte massCancelScopeRaw() {
        return buffer.getByte(offset + MASS_CANCEL_SCOPE_OFFSET);
    }

    /**
     * Bitfield used in MassCancel, MassCancelAccepted, and MassCancelRejected messages.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte massCancelBitFields() {
        return buffer.getByte(offset + MASS_CANCEL_BIT_FIELDS_OFFSET);
    }

    /**
     * When set, auction orders are excluded from the mass cancel scope.
     *
     * @return bit 0 of {@link #massCancelBitFields()}
     */
    public boolean massCancelBitFieldsExcludeAuctionOrders() {
        return (massCancelBitFields() & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 1 through 7 of {@link #massCancelBitFields()}
     */
    public int massCancelBitFieldsReserved() {
        return (int) ((massCancelBitFields() >>> 1) & 0x7FL);
    }

    /**
     * Gets whether {@link #massCancelMpid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelMpid() {
        return massCancelPresenceBitsHasMassCancelMpid();
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelMpid()} says it is not on the wire
     */
    public TextView massCancelMpid() {
        if (!hasMassCancelMpid()) {
            throw new IllegalStateException("Mass Cancel Mpid is not on the wire");
        }
        return massCancelMpidView.wrap(buffer, offset + MASS_CANCEL_MPID_OFFSET);
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMassCancelMpid()} says it is not on the wire
     */
    public long massCancelMpidRaw() {
        if (!hasMassCancelMpid()) {
            throw new IllegalStateException("Mass Cancel Mpid is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + MASS_CANCEL_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Gets whether {@link #massCancelSenderComp()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelSenderComp() {
        return massCancelPresenceBitsHasMassCancelSenderComp();
    }

    /**
     * Narrows the cancel to orders entered on the specified order entry port (SenderComp).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelSenderComp()} says it is not on the wire
     */
    public TextView massCancelSenderComp() {
        if (!hasMassCancelSenderComp()) {
            throw new IllegalStateException("Mass Cancel Sender Comp is not on the wire");
        }
        return massCancelSenderCompView.wrap(buffer, offset + offsetOfMassCancelSenderComp());
    }

    /**
     * Narrows the cancel to orders entered on the specified order entry port (SenderComp).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMassCancelSenderComp()} says it is not on the wire
     */
    public long massCancelSenderCompRaw() {
        if (!hasMassCancelSenderComp()) {
            throw new IllegalStateException("Mass Cancel Sender Comp is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfMassCancelSenderComp());
    }

    private int offsetOfMassCancelSenderComp() {
        return 11 + (hasMassCancelMpid() ? 4 : 0);
    }

    /**
     * Gets whether {@link #massCancelMemberGroup()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelMemberGroup() {
        return massCancelPresenceBitsHasMassCancelMemberGroup();
    }

    /**
     * Member supplied grouping.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelMemberGroup()} says it is not on the wire
     */
    public TextView massCancelMemberGroup() {
        if (!hasMassCancelMemberGroup()) {
            throw new IllegalStateException("Mass Cancel Member Group is not on the wire");
        }
        return massCancelMemberGroupView.wrap(buffer, offset + offsetOfMassCancelMemberGroup());
    }

    /**
     * Member supplied grouping.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMassCancelMemberGroup()} says it is not on the wire
     */
    public long massCancelMemberGroupRaw() {
        if (!hasMassCancelMemberGroup()) {
            throw new IllegalStateException("Mass Cancel Member Group is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfMassCancelMemberGroup()) & 0xFFFFL);
    }

    private int offsetOfMassCancelMemberGroup() {
        return 11 + (hasMassCancelMpid() ? 4 : 0) + (hasMassCancelSenderComp() ? 8 : 0);
    }

    /**
     * Gets whether {@link #massCancelClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelClOrdId() {
        return massCancelPresenceBitsHasMassCancelClOrdId();
    }

    /**
     * Scopes the mass cancel to this specific order. SenderComp is required when ClOrdId is supplied.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMassCancelClOrdId()} says it is not on the wire
     */
    public long massCancelClOrdId() {
        if (!hasMassCancelClOrdId()) {
            throw new IllegalStateException("Mass Cancel Cl Ord Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfMassCancelClOrdId());
    }

    private int offsetOfMassCancelClOrdId() {
        return 11 + (hasMassCancelMpid() ? 4 : 0) + (hasMassCancelSenderComp() ? 8 : 0) + (hasMassCancelMemberGroup() ? 2 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("massCancelPresenceBits=").append(massCancelPresenceBits());
        builder.append(", massCancelRequestId=").append(massCancelRequestId());
        MassCancelScope massCancelScope = massCancelScope();
        if (massCancelScope == null) {
            builder.append(", massCancelScope=").append(massCancelScopeRaw());
        }
        else {
            builder.append(", massCancelScope=").append(massCancelScope.name());
        }
        builder.append(", massCancelBitFields=").append(massCancelBitFields());
        if (hasMassCancelMpid()) {
            builder.append(", massCancelMpid=").append(massCancelMpid());
        }
        if (hasMassCancelSenderComp()) {
            builder.append(", massCancelSenderComp=").append(massCancelSenderComp());
        }
        if (hasMassCancelMemberGroup()) {
            builder.append(", massCancelMemberGroup=").append(massCancelMemberGroup());
        }
        if (hasMassCancelClOrdId()) {
            builder.append(", massCancelClOrdId=").append(massCancelClOrdId());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
