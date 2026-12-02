package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.enums.LogoutReason;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.groups.UnitsEntry;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.groups.UnitsList;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.types.Codec;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.types.Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.types.TextView;

/**
 * Represents the LogoutMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Logout Message.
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
     * The least length of the message in bytes, with no Units entries.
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
     * Where {@link #units()} starts, from the message's start.
     */
    public static final int UNITS_OFFSET = 66;

    private final TextView logoutReasonTextView = new TextView(60, (byte) '\u0000', false, true);

    private final UnitsList unitsList = new UnitsList();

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
     * Gets the message's length: its fixed members and as many Units entries as {@link #numberOfUnits()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = UNITS_OFFSET + (long) numberOfUnits() * UnitsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The reason why the Logout message was sent. U = User Requested E = End of Day A = Administrative ! = Protocol Violation
     *
     * @return the value, or null when the protocol declares none for {@link #logoutReasonRaw()}
     */
    public LogoutReason logoutReason() {
        return LogoutReason.get(logoutReasonRaw());
    }

    /**
     * The reason why the Logout message was sent. U = User Requested E = End of Day A = Administrative ! = Protocol Violation
     *
     * @return the value as it was sent
     */
    public char logoutReasonRaw() {
        return (char) (buffer.getByte(offset + LOGOUT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Human-readable text with additional informa- tion about the reason for logout. Particularly useful if LogoutReason = ! (Protocol Viola- tion).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView logoutReasonText() {
        return logoutReasonTextView.wrap(buffer, offset + LOGOUT_REASON_TEXT_OFFSET);
    }

    /**
     * Last inbound (Participant to Cboe) message se- quence number processed by Cboe.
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
     * Repeating group stated NumberOfUnits times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfUnits()} counts
     */
    public UnitsList units() {
        return unitsList.wrap(buffer, offset + UNITS_OFFSET, (int) numberOfUnits());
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
        builder.append(", units=[");
        UnitsList entries = units();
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
