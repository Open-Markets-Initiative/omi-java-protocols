package omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.messages.application;

import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.Flyweight;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.Message;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.TextView;

/**
 * Represents the HeartbeatResponseMessage message from the IntegratedFeedRequest protocol.
 *
 * <p>
 * Clients who remain connected to the Retransmission Server intraday must respond to a Heartbeat with a Heartbeat Response message within 5 seconds. If no timely client response is received, the connection will be closed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class HeartbeatResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Heartbeat Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #sourceId()} starts, from the message's start.
     */
    public static final int SOURCE_ID_OFFSET = 0;

    private final TextView sourceIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public HeartbeatResponseMessage() {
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
     * The ID of the client requesting this retransmission. All trailing characters should be NULL.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sourceId() {
        return sourceIdView.wrap(buffer, offset + SOURCE_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceId=").append(sourceId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
