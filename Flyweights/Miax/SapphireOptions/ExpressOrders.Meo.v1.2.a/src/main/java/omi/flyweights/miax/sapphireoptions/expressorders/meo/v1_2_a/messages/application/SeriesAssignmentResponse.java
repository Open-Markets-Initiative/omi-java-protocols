package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.messages.application;

import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.enums.AssignmentSettingsStatus;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.types.Message;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.types.TextView;

/**
 * Represents the SeriesAssignmentResponse message from the ExpressOrders protocol.
 *
 * <p>
 * Sapphire uses this format to respond to the firm assignment request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesAssignmentResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Assignment Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #assignmentSettingsStatus()} starts, from the message's start.
     */
    public static final int ASSIGNMENT_SETTINGS_STATUS_OFFSET = 8;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesAssignmentResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sapphire assigned ID of the Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Sapphire assigned ID of the Member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Assignment settings status
     *
     * @return the value, or null when the protocol declares none for {@link #assignmentSettingsStatusRaw()}
     */
    public AssignmentSettingsStatus assignmentSettingsStatus() {
        return AssignmentSettingsStatus.get(assignmentSettingsStatusRaw());
    }

    /**
     * Assignment settings status
     *
     * @return the value as it was sent
     */
    public char assignmentSettingsStatusRaw() {
        return (char) (buffer.getByte(offset + ASSIGNMENT_SETTINGS_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        AssignmentSettingsStatus assignmentSettingsStatus = assignmentSettingsStatus();
        if (assignmentSettingsStatus == null) {
            builder.append(", assignmentSettingsStatus=").append(assignmentSettingsStatusRaw());
        }
        else {
            builder.append(", assignmentSettingsStatus=").append(assignmentSettingsStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
