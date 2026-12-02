package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.messages.application;

import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.enums.LogoutReason;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.groups.UnitSequencesEntry;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.groups.UnitSequencesList;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.types.Codec;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.types.Flyweight;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.types.Message;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.types.TextView;

/**
 * Represents the LogoutMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Logout message is usually sent in response to a Logout Request message. Any queued data is transmitted, a Logout message is sent, and Cboe will close the connection. A Logout may also be sent if the Member violates the protocol specification (e.g., by moving backwards in sequence number).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogoutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logout Message";

    /**
     * The least length of the message in bytes, with no Unit Sequences entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 66;

    /**
     * Where {@link #logoutReason()} starts, from the message's start.
     */
    public static final int LOGOUT_REASON_OFFSET = 0;

    /**
     * Where {@link #logoutReasonText()} starts, from the message's start.
     */
    public static final int LOGOUT_REASON_TEXT_OFFSET = 1;

    /**
     * Where {@link #lastReceivedSequenceNumber()} starts, from the message's start.
     */
    public static final int LAST_RECEIVED_SEQUENCE_NUMBER_OFFSET = 61;

    /**
     * Where {@link #numberOfUnits()} starts, from the message's start.
     */
    public static final int NUMBER_OF_UNITS_OFFSET = 65;

    /**
     * Where {@link #unitSequences()} starts, from the message's start.
     */
    public static final int UNIT_SEQUENCES_OFFSET = 66;

    private final TextView logoutReasonTextView = new TextView(60, (byte) '\u0000', false, true);

    private final UnitSequencesList unitSequencesList = new UnitSequencesList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogoutMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Unit Sequences entries as {@link #numberOfUnits()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = UNIT_SEQUENCES_OFFSET + (long) numberOfUnits() * UnitSequencesEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The reason why the Logout message was sent.
     *
     * @return the value, or null when the protocol declares none for {@link #logoutReasonRaw()}
     */
    public LogoutReason logoutReason() {
        return LogoutReason.get(logoutReasonRaw());
    }

    /**
     * The reason why the Logout message was sent.
     *
     * @return the value as it was sent
     */
    public char logoutReasonRaw() {
        return (char) (buffer.getByte(offset + LOGOUT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Human-readable text with additional information about the reason for logout. Particularly useful if LogoutReason = ! (Protocol Violation).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView logoutReasonText() {
        return logoutReasonTextView.wrap(buffer, offset + LOGOUT_REASON_TEXT_OFFSET);
    }

    /**
     * Last inbound (Member to Cboe) message sequence number processed by Cboe.
     *
     * @return the value
     */
    public long lastReceivedSequenceNumber() {
        return Codec.getIntLE(buffer, offset + LAST_RECEIVED_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A number, n, of unit/sequence pairs to follow, one per unit. A pair for every unit will be sent, even if no messages have been sent to this port today. For unsuccessful logins, this will be 0.
     *
     * @return the value
     */
    public short numberOfUnits() {
        return (short) (buffer.getByte(offset + NUMBER_OF_UNITS_OFFSET) & 0xFF);
    }

    /**
     * Repeating unit/sequence pair appended after NumberOfUnits in Login Response and Logout messages. NumberOfUnits instances follow (count may be 0). Each instance gives the highest Cboe to Member sequence number available for the named matching unit.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfUnits()} counts
     */
    public UnitSequencesList unitSequences() {
        return unitSequencesList.wrap(buffer, offset + UNIT_SEQUENCES_OFFSET, (int) numberOfUnits());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        LogoutReason logoutReason = logoutReason();
        if (logoutReason == null) {
            builder.append("logoutReason=").append(logoutReasonRaw());
        }
        else {
            builder.append("logoutReason=").append(logoutReason.name());
        }
        builder.append(", logoutReasonText=").append(logoutReasonText());
        builder.append(", lastReceivedSequenceNumber=").append(lastReceivedSequenceNumber());
        builder.append(", numberOfUnits=").append(numberOfUnits());
        builder.append(", unitSequences=[");
        UnitSequencesList entries = unitSequences();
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
