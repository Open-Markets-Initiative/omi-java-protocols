package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.messages.application;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.enums.SystemStatus;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.types.Codec;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.types.Flyweight;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.types.Message;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.types.TextView;

/**
 * Represents the SystemStateMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to notify firms of the state changes of the system. This is a notification that applies to all symbols on the feed. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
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
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #doMVersion()} starts, from the message's start.
     */
    public static final int DO_M_VERSION_OFFSET = 4;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 12;

    /**
     * Where {@link #systemStatus()} starts, from the message's start.
     */
    public static final int SYSTEM_STATUS_OFFSET = 13;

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
     * Nanoseconds part of the time that applies to this message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Eg: DoM1.0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView doMVersion() {
        return doMVersionView.wrap(buffer, offset + DO_M_VERSION_OFFSET);
    }

    /**
     * Eg: DoM1.0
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
     * Current trading session identifier.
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
        builder.append("nanoseconds=").append(nanoseconds());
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
