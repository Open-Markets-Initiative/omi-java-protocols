package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.session;

import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums.ReplayUnspecifiedUnit;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.groups.UnitSequenceEntry;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.groups.UnitSequenceList;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Codec;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Flyweight;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Message;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.TextView;

/**
 * Represents the LoginRequestMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Login Request message must be sent as the first message upon connection
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Request Message";

    /**
     * The least length of the message in bytes, with no Unit Sequence entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #sessionSubId()} starts, from the message's start.
     */
    public static final int SESSION_SUB_ID_OFFSET = 4;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 8;

    /**
     * Where {@link #replayUnspecifiedUnit()} starts, from the message's start.
     */
    public static final int REPLAY_UNSPECIFIED_UNIT_OFFSET = 18;

    /**
     * Where {@link #numberOfUnits()} starts, from the message's start.
     */
    public static final int NUMBER_OF_UNITS_OFFSET = 19;

    /**
     * Where {@link #unitSequence()} starts, from the message's start.
     */
    public static final int UNIT_SEQUENCE_OFFSET = 20;

    private final TextView sessionIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView sessionSubIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView passwordView = new TextView(10, (byte) '\u0000', false, true);

    private final UnitSequenceList unitSequenceList = new UnitSequenceList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRequestMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Unit Sequence entries as {@link #numberOfUnits()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = UNIT_SEQUENCE_OFFSET + (long) numberOfUnits() * UnitSequenceEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Session Id as supplied by CFE
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionId() {
        return sessionIdView.wrap(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * Session Id as supplied by CFE
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionIdRaw() {
        return (Codec.getIntBE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Session Sub Id as supplied by CFE
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionSubId() {
        return sessionSubIdView.wrap(buffer, offset + SESSION_SUB_ID_OFFSET);
    }

    /**
     * Session Sub Id as supplied by CFE
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionSubIdRaw() {
        return (Codec.getIntBE(buffer, offset + SESSION_SUB_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The password associated with the SessionId and SessionSubId.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Controls replay behavior for unknown units.
     *
     * @return the value, or null when the protocol declares none for {@link #replayUnspecifiedUnitRaw()}
     */
    public ReplayUnspecifiedUnit replayUnspecifiedUnit() {
        return ReplayUnspecifiedUnit.get(replayUnspecifiedUnitRaw());
    }

    /**
     * Controls replay behavior for unknown units.
     *
     * @return the value as it was sent
     */
    public char replayUnspecifiedUnitRaw() {
        return (char) (buffer.getByte(offset + REPLAY_UNSPECIFIED_UNIT_OFFSET) & 0xFF);
    }

    /**
     * The number (possibly 0) of unit/sequence pairs to follow, one per unit from which the TPH has received messages over this port. The value must be 0 or 1 since all BOEv3 ports are associated to a single unit.
     *
     * @return the value
     */
    public short numberOfUnits() {
        return (short) (buffer.getByte(offset + NUMBER_OF_UNITS_OFFSET) & 0xFF);
    }

    /**
     * Unit Sequence
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfUnits()} counts
     */
    public UnitSequenceList unitSequence() {
        return unitSequenceList.wrap(buffer, offset + UNIT_SEQUENCE_OFFSET, (int) numberOfUnits());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", sessionSubId=").append(sessionSubId());
        builder.append(", password=").append(password());
        ReplayUnspecifiedUnit replayUnspecifiedUnit = replayUnspecifiedUnit();
        if (replayUnspecifiedUnit == null) {
            builder.append(", replayUnspecifiedUnit=").append(replayUnspecifiedUnitRaw());
        }
        else {
            builder.append(", replayUnspecifiedUnit=").append(replayUnspecifiedUnit.name());
        }
        builder.append(", numberOfUnits=").append(numberOfUnits());
        builder.append(", unitSequence=[");
        UnitSequenceList entries = unitSequence();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
