package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.LoginResponseStatus;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.NoUnspecifiedUnitReplay;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups.ParamGroupEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups.ParamGroupList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups.UnitSequenceEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups.UnitSequenceList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the LoginResponseMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Login Response message is sent in response to a Login Request message. On a successful login, the LoginResponseStatus will be set to ‘A’. On a failed login, LoginResponseStatus will be set to a value other than ‘A’, and LoginResponseText will be set to an appropriate failure description.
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
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 68;

    /**
     * Where {@link #loginResponseStatus()} starts, from the message's start.
     */
    public static final int LOGIN_RESPONSE_STATUS_OFFSET = 0;

    /**
     * Where {@link #loginResponseText()} starts, from the message's start.
     */
    public static final int LOGIN_RESPONSE_TEXT_OFFSET = 1;

    /**
     * Where {@link #noUnspecifiedUnitReplay()} starts, from the message's start.
     */
    public static final int NO_UNSPECIFIED_UNIT_REPLAY_OFFSET = 61;

    /**
     * Where {@link #lastReceivedSequenceNumber()} starts, from the message's start.
     */
    public static final int LAST_RECEIVED_SEQUENCE_NUMBER_OFFSET = 62;

    /**
     * Where {@link #numberOfUnits()} starts, from the message's start.
     */
    public static final int NUMBER_OF_UNITS_OFFSET = 66;

    /**
     * Where {@link #unitSequence()} starts, from the message's start.
     */
    public static final int UNIT_SEQUENCE_OFFSET = 67;

    private final TextView loginResponseTextView = new TextView(60, (byte) '\u0000', false, true);

    private final UnitSequenceList unitSequenceList = new UnitSequenceList();

    private final ParamGroupList paramGroupList = new ParamGroupList();

    private int unitSequenceStart;

    private int unitSequenceCount;

    private int unitSequenceStride;

    private int unitSequenceEnd;

    private int paramGroupStart;

    private int paramGroupCount;

    private int paramGroupStride;

    private int paramGroupEnd;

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
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = UNIT_SEQUENCE_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = numberOfUnits();
        stride = UnitSequenceEntry.BYTE_LENGTH;
        unitSequenceStart = (int) at;
        unitSequenceCount = (int) count;
        unitSequenceStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        unitSequenceEnd = (int) at;

        at = unitSequenceEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = numberOfParamGroups();
        stride = ParamGroupEntry.BYTE_LENGTH;
        paramGroupStart = (int) at;
        paramGroupCount = (int) count;
        paramGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        paramGroupEnd = (int) at;

        return (int) at;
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
     * Human-readable text with additional information about the reason for rejection. ASCII NUL (0x00) filled on the right, if necessary.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView loginResponseText() {
        return loginResponseTextView.wrap(buffer, offset + LOGIN_RESPONSE_TEXT_OFFSET);
    }

    /**
     * Echoed back from the original Login Request message.
     *
     * @return the value, or null when the protocol declares none for {@link #noUnspecifiedUnitReplayRaw()}
     */
    public NoUnspecifiedUnitReplay noUnspecifiedUnitReplay() {
        return NoUnspecifiedUnitReplay.get(noUnspecifiedUnitReplayRaw());
    }

    /**
     * Echoed back from the original Login Request message.
     *
     * @return the value as it was sent
     */
    public short noUnspecifiedUnitReplayRaw() {
        return (short) (buffer.getByte(offset + NO_UNSPECIFIED_UNIT_REPLAY_OFFSET) & 0xFF);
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
     * A number, n (possibly 0), of parameter groups to follow.
     *
     * @return the value
     */
    public short numberOfParamGroups() {
        return (short) (buffer.getByte(offset + offsetOfNumberOfParamGroups()) & 0xFF);
    }

    private int offsetOfNumberOfParamGroups() {
        return unitSequenceEnd;
    }

    /**
     * Unit Sequence
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfUnits()} counts
     */
    public UnitSequenceList unitSequence() {
        return unitSequenceList.wrap(buffer, offset + unitSequenceStart, unitSequenceCount);
    }

    /**
     * Parameter group header
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfParamGroups()} counts
     */
    public ParamGroupList paramGroup() {
        return paramGroupList.wrap(buffer, offset + paramGroupStart, paramGroupCount);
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
        NoUnspecifiedUnitReplay noUnspecifiedUnitReplay = noUnspecifiedUnitReplay();
        if (noUnspecifiedUnitReplay == null) {
            builder.append(", noUnspecifiedUnitReplay=").append(noUnspecifiedUnitReplayRaw());
        }
        else {
            builder.append(", noUnspecifiedUnitReplay=").append(noUnspecifiedUnitReplay.name());
        }
        builder.append(", lastReceivedSequenceNumber=").append(lastReceivedSequenceNumber());
        builder.append(", numberOfUnits=").append(numberOfUnits());
        builder.append(", numberOfParamGroups=").append(numberOfParamGroups());
        builder.append(", unitSequence=[");
        UnitSequenceList entries = unitSequence();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", paramGroup=[");
        ParamGroupList entries1 = paramGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
