package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.session;

import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.enums.LoginResponseStatus;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.groups.UnitSequenceEntry;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.groups.UnitSequenceList;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Codec;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Flyweight;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Message;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.TextView;

/**
 * Represents the LoginResponseMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Login Response message is sent in response to a Login Request message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Response Message";

    /**
     * The least length of the message in bytes, with no Unit Sequence entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 66;

    /**
     * Where {@link #loginResponseStatus()} starts, from the message's start.
     */
    public static final int LOGIN_RESPONSE_STATUS_OFFSET = 0;

    /**
     * Where {@link #loginResponseText()} starts, from the message's start.
     */
    public static final int LOGIN_RESPONSE_TEXT_OFFSET = 1;

    /**
     * Where {@link #clientSequence()} starts, from the message's start.
     */
    public static final int CLIENT_SEQUENCE_OFFSET = 61;

    /**
     * Where {@link #numberOfUnits()} starts, from the message's start.
     */
    public static final int NUMBER_OF_UNITS_OFFSET = 65;

    /**
     * Where {@link #unitSequence()} starts, from the message's start.
     */
    public static final int UNIT_SEQUENCE_OFFSET = 66;

    private final TextView loginResponseTextView = new TextView(60, (byte) '\u0000', false, true);

    private final UnitSequenceList unitSequenceList = new UnitSequenceList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginResponseMessage() {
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
     * Accepted, or the reason for the rejection.
     *
     * @return the value, or null when the protocol declares none for {@link #loginResponseStatusRaw()}
     */
    public LoginResponseStatus loginResponseStatus() {
        return LoginResponseStatus.get(loginResponseStatusRaw());
    }

    /**
     * Accepted, or the reason for the rejection.
     *
     * @return the value as it was sent
     */
    public char loginResponseStatusRaw() {
        return (char) (buffer.getByte(offset + LOGIN_RESPONSE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Human-readable text with additional information about the reason for rejection.  ASCII NUL (0x00) filled on the right, if necessary.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView loginResponseText() {
        return loginResponseTextView.wrap(buffer, offset + LOGIN_RESPONSE_TEXT_OFFSET);
    }

    /**
     * Last inbound (TPH to CFE) message sequence number processed by CFE on this port.
     *
     * @return the value
     */
    public long clientSequence() {
        return Codec.getIntLE(buffer, offset + CLIENT_SEQUENCE_OFFSET) & 0xFFFFFFFFL;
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
        LoginResponseStatus loginResponseStatus = loginResponseStatus();
        if (loginResponseStatus == null) {
            builder.append("loginResponseStatus=").append(loginResponseStatusRaw());
        }
        else {
            builder.append("loginResponseStatus=").append(loginResponseStatus.name());
        }
        builder.append(", loginResponseText=").append(loginResponseText());
        builder.append(", clientSequence=").append(clientSequence());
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
