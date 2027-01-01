package omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.messages.application;

import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.types.Codec;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.types.Flyweight;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.types.Message;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.types.TextView;

/**
 * Represents the LoginRequestSnapshotMessage message from the MarketByOrder protocol.
 *
 * <p>
 * Tcp login request selecting snapshot, sent by the user. Same layout as the retransmission request; Number of System Reboots, Sequence Number and Requested Message Count are all set to 0.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRequestSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Request Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #multicastGroupNumber()} starts, from the message's start.
     */
    public static final int MULTICAST_GROUP_NUMBER_OFFSET = 6;

    /**
     * Where {@link #numberOfSystemReboots()} starts, from the message's start.
     */
    public static final int NUMBER_OF_SYSTEM_REBOOTS_OFFSET = 7;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 8;

    /**
     * Where {@link #requestedMessageCount()} starts, from the message's start.
     */
    public static final int REQUESTED_MESSAGE_COUNT_OFFSET = 12;

    private final TextView userIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRequestSnapshotMessage() {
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
     * User ID for login authentication
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userId() {
        return userIdView.wrap(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * User ID for login authentication
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long userIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Multicast Group Number for the request target
     *
     * @return the value
     */
    public short multicastGroupNumber() {
        return (short) (buffer.getByte(offset + MULTICAST_GROUP_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * For retransmission set to the number of times the system has been rebooted; for snapshot set to 0
     *
     * @return the value
     */
    public short numberOfSystemReboots() {
        return (short) (buffer.getByte(offset + NUMBER_OF_SYSTEM_REBOOTS_OFFSET) & 0xFF);
    }

    /**
     * For retransmission set to the first sequence number for the request; for snapshot set to 0
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntBE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For retransmission set to the number of messages from the first sequence number; for snapshot set to 0
     *
     * @return the value
     */
    public int requestedMessageCount() {
        return (int) Codec.getUnsigned3BE(buffer, offset + REQUESTED_MESSAGE_COUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        builder.append(", multicastGroupNumber=").append(multicastGroupNumber());
        builder.append(", numberOfSystemReboots=").append(numberOfSystemReboots());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", requestedMessageCount=").append(requestedMessageCount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
