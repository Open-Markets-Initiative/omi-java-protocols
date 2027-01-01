package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.UserConnectionOccurrenceEntry;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.UserConnectionOccurrenceList;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.DecodeException;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the UserConnection message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserConnection extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Connection";

    /**
     * The least length of the message in bytes, with no User Connection Occurrence entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 38;

    /**
     * Where {@link #protocolVersion()} starts, from the message's start.
     */
    public static final int PROTOCOL_VERSION_OFFSET = 0;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 2;

    /**
     * Where {@link #passwordMd5Encryption()} starts, from the message's start.
     */
    public static final int PASSWORD_MD_5_ENCRYPTION_OFFSET = 10;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 18;

    /**
     * Where {@link #timeHhmmss()} starts, from the message's start.
     */
    public static final int TIME_HHMMSS_OFFSET = 22;

    /**
     * Where {@link #exchangeMessageId()} starts, from the message's start.
     */
    public static final int EXCHANGE_MESSAGE_ID_OFFSET = 28;

    /**
     * Where {@link #inactivityInterval()} starts, from the message's start.
     */
    public static final int INACTIVITY_INTERVAL_OFFSET = 34;

    /**
     * Where {@link #numberOfMessageTypesToBeReceived()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MESSAGE_TYPES_TO_BE_RECEIVED_OFFSET = 36;

    /**
     * Where {@link #userConnectionOccurrence()} starts, from the message's start.
     */
    public static final int USER_CONNECTION_OCCURRENCE_OFFSET = 38;

    private final TextView protocolVersionView = new TextView(2, (byte) '0', true, false);

    private final TextView userIdView = new TextView(8, (byte) '0', true, false);

    private final TextView passwordMd5EncryptionView = new TextView(8, (byte) '0', true, false);

    private final TextView sessionIdView = new TextView(4, (byte) '0', true, false);

    private final TextView exchangeMessageIdView = new TextView(6, (byte) '0', true, false);

    private final UserConnectionOccurrenceList userConnectionOccurrenceList = new UserConnectionOccurrenceList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserConnection() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many User Connection Occurrence entries as {@link #numberOfMessageTypesToBeReceived()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = USER_CONNECTION_OCCURRENCE_OFFSET + userConnectionOccurrenceCount() * UserConnectionOccurrenceEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long userConnectionOccurrenceCount() {
        long count = numberOfMessageTypesToBeReceived();
        if (count < 0) {
            throw new DecodeException("User Connection counts its User Connection Occurrence entries in characters that are not digits");
        }
        return count;
    }

    /**
     * Protocol ID: Versions A0, A1, A2, and A5 are no longer supported. A6 (includes Complex Order), A7, A8, B1, B3
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView protocolVersion() {
        return protocolVersionView.wrap(buffer, offset + PROTOCOL_VERSION_OFFSET);
    }

    /**
     * Protocol ID: Versions A0, A1, A2, and A5 are no longer supported. A6 (includes Complex Order), A7, A8, B1, B3
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long protocolVersionRaw() {
        return (Codec.getShortBE(buffer, offset + PROTOCOL_VERSION_OFFSET) & 0xFFFFL);
    }

    /**
     * Identifies the User for a connection. The User ID must be referenced in the SOLA® configuration database.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userId() {
        return userIdView.wrap(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Identifies the User for a connection. The User ID must be referenced in the SOLA® configuration database.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long userIdRaw() {
        return Codec.getLongBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Contact Technical Help Desk for details Used when establishing a SAIL Logical connection See section 7 for details on how to encode it.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView passwordMd5Encryption() {
        return passwordMd5EncryptionView.wrap(buffer, offset + PASSWORD_MD_5_ENCRYPTION_OFFSET);
    }

    /**
     * Contact Technical Help Desk for details Used when establishing a SAIL Logical connection See section 7 for details on how to encode it.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long passwordMd5EncryptionRaw() {
        return Codec.getLongBE(buffer, offset + PASSWORD_MD_5_ENCRYPTION_OFFSET);
    }

    /**
     * Identifies current session ID If set to blank spaces, this means the Participant wants to connect to the current session ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionId() {
        return sessionIdView.wrap(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * Identifies current session ID If set to blank spaces, this means the Participant wants to connect to the current session ID.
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
     * HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeHhmmss() {
        return Codec.getClock(buffer, offset + TIME_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a Connection message as a retransmission starting point. If equal to zeroes: start from 1st message of the session. If equal to blanks: start from next message for Participant. If valid Exchange Message ID: start at this message ID or the next message for the Participant. If it contains spaces, it means that this field is not subject to re-transmission.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeMessageId() {
        return exchangeMessageIdView.wrap(buffer, offset + EXCHANGE_MESSAGE_ID_OFFSET);
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a Connection message as a retransmission starting point. If equal to zeroes: start from 1st message of the session. If equal to blanks: start from next message for Participant. If valid Exchange Message ID: start at this message ID or the next message for the Participant. If it contains spaces, it means that this field is not subject to re-transmission.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeMessageIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + EXCHANGE_MESSAGE_ID_OFFSET);
    }

    /**
     * Number of missed heartbeats before considering the user disconnected. If set to 0, the user is never considered as disconnected by the system.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long inactivityInterval() {
        return Codec.getDigits(buffer, offset + INACTIVITY_INTERVAL_OFFSET, 2);
    }

    /**
     * Indicates the number of message types (specified further in the message) the
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfMessageTypesToBeReceived() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_MESSAGE_TYPES_TO_BE_RECEIVED_OFFSET, 2);
    }

    /**
     * The guide states this block as (1 to 99 occurrences).
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfMessageTypesToBeReceived()} counts
     */
    public UserConnectionOccurrenceList userConnectionOccurrence() {
        return userConnectionOccurrenceList.wrap(buffer, offset + USER_CONNECTION_OCCURRENCE_OFFSET, (int) userConnectionOccurrenceCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("protocolVersion=").append(protocolVersion());
        builder.append(", userId=").append(userId());
        builder.append(", passwordMd5Encryption=").append(passwordMd5Encryption());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", timeHhmmss=");
        Codec.appendText(builder, buffer, offset + TIME_HHMMSS_OFFSET, 6);
        builder.append(", exchangeMessageId=").append(exchangeMessageId());
        builder.append(", inactivityInterval=");
        Codec.appendText(builder, buffer, offset + INACTIVITY_INTERVAL_OFFSET, 2);
        builder.append(", numberOfMessageTypesToBeReceived=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_MESSAGE_TYPES_TO_BE_RECEIVED_OFFSET, 2);
        builder.append(", userConnectionOccurrence=[");
        UserConnectionOccurrenceList entries = userConnectionOccurrence();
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
