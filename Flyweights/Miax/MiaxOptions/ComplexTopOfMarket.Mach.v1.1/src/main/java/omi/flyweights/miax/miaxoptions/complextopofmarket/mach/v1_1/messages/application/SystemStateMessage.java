package omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application;

import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.enums.SystemStatus;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.Codec;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.Flyweight;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.Message;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.TextView;

/**
 * Represents the SystemStateMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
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
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #cToMVersion()} starts, from the message's start.
     */
    public static final int C_TO_M_VERSION_OFFSET = 4;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 12;

    /**
     * Where {@link #systemStatus()} starts, from the message's start.
     */
    public static final int SYSTEM_STATUS_OFFSET = 16;

    private final TextView cToMVersionView = new TextView(8, (byte) ' ', false, true);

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
     * Time at which this product is added/updated on MIAX system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Eg: CTOM01.01
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cToMVersion() {
        return cToMVersionView.wrap(buffer, offset + C_TO_M_VERSION_OFFSET);
    }

    /**
     * Eg: CTOM01.01
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cToMVersionRaw() {
        return Codec.getLongBE(buffer, offset + C_TO_M_VERSION_OFFSET);
    }

    /**
     * MIAX assigned ID for the current trading session
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current system status: “S” = Start of System hours “C” = End of System hours, “1” = Start of Test Session (sent before tests). “2” = End of Test Session.
     *
     * @return the value, or null when the protocol declares none for {@link #systemStatusRaw()}
     */
    public SystemStatus systemStatus() {
        return SystemStatus.get(systemStatusRaw());
    }

    /**
     * Current system status: “S” = Start of System hours “C” = End of System hours, “1” = Start of Test Session (sent before tests). “2” = End of Test Session.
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
        builder.append(", cToMVersion=").append(cToMVersion());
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
