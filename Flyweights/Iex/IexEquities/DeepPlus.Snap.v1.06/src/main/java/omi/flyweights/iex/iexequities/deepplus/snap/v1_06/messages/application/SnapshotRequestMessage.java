package omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application;

import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Codec;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Flyweight;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Message;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.TextView;

/**
 * Represents the SnapshotRequestMessage message from the DeepPlus protocol.
 *
 * <p>
 * The Snapshot Request message is sent from the client to the Deep Plus Snap server to authenticate and request a Snapshot Response
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #authenticationToken()} starts, from the message's start.
     */
    public static final int AUTHENTICATION_TOKEN_OFFSET = 0;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 40;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 44;

    /**
     * Where {@link #minimumSequenceNumber()} starts, from the message's start.
     */
    public static final int MINIMUM_SEQUENCE_NUMBER_OFFSET = 48;

    private final TextView authenticationTokenView = new TextView(40, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotRequestMessage() {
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
     * Token supplied by Iex Market Ops, left justified and space padded on the right
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView authenticationToken() {
        return authenticationTokenView.wrap(buffer, offset + AUTHENTICATION_TOKEN_OFFSET);
    }

    /**
     * Channel identifier from the Deep Plus feed IexTp header
     *
     * @return the value
     */
    public long channelId() {
        return Codec.getIntLE(buffer, offset + CHANNEL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Session identifier from the Deep Plus feed IexTp header
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum sequence number useable by the client, zero returns the latest snapshot available
     *
     * @return the value
     */
    public long minimumSequenceNumber() {
        return Codec.getLongLE(buffer, offset + MINIMUM_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("authenticationToken=").append(authenticationToken());
        builder.append(", channelId=").append(channelId());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", minimumSequenceNumber=").append(minimumSequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
