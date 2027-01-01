package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.messages.application;

import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.enums.SystemStatus;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.types.Codec;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.types.Flyweight;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.types.Message;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.types.TextView;

/**
 * Represents the SystemStateMessage message from the DepthOfMarketRetransmission protocol.
 *
 * <p>
 * System State
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemStateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System State Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #doMVersion()} starts, from the message's start.
     */
    public static final int DO_M_VERSION_OFFSET = 8;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 16;

    /**
     * Where {@link #systemStatus()} starts, from the message's start.
     */
    public static final int SYSTEM_STATUS_OFFSET = 17;

    private final TextView doMVersionView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemStateMessage() {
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
     * Matching Engine time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * e.g.: DoM1.0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView doMVersion() {
        return doMVersionView.wrap(buffer, offset + DO_M_VERSION_OFFSET);
    }

    /**
     * e.g.: DoM1.0
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long doMVersionRaw() {
        return Codec.getLongBE(buffer, offset + DO_M_VERSION_OFFSET);
    }

    /**
     * Current trading session identifier
     *
     * @return the value
     */
    public short sessionId() {
        return (short) (buffer.getByte(offset + SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * System Status
     *
     * @return the value, or null when the protocol declares none for {@link #systemStatusRaw()}
     */
    public SystemStatus systemStatus() {
        return SystemStatus.get(systemStatusRaw());
    }

    /**
     * System Status
     *
     * @return the value as it was sent
     */
    public char systemStatusRaw() {
        return (char) (buffer.getByte(offset + SYSTEM_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", doMVersion=").append(doMVersion());
        builder.append(", sessionId=").append(sessionId());
        SystemStatus systemStatus = systemStatus();
        if (systemStatus == null) {
            builder.append(", systemStatus=").append(systemStatusRaw());
        }
        else {
            builder.append(", systemStatus=").append(systemStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
