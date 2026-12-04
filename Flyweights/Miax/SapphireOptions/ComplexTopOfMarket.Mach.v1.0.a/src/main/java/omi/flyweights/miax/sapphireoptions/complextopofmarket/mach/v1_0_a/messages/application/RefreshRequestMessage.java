package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.application;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums.RefreshMessageType;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Message;

/**
 * Represents the RefreshRequestMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * Sent by the firm over the cToM Retransmission Interface (SesM Unsequenced Data Packet) to request a Last Value Refresh of a particular data set identified by Refresh Message Type.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RefreshRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Refresh Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #refreshMessageType()} starts, from the message's start.
     */
    public static final int REFRESH_MESSAGE_TYPE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RefreshRequestMessage() {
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
     * Identifies the data set the firm is requesting a refresh of.
     *
     * @return the value, or null when the protocol declares none for {@link #refreshMessageTypeRaw()}
     */
    public RefreshMessageType refreshMessageType() {
        return RefreshMessageType.get(refreshMessageTypeRaw());
    }

    /**
     * Identifies the data set the firm is requesting a refresh of.
     *
     * @return the value as it was sent
     */
    public char refreshMessageTypeRaw() {
        return (char) (buffer.getByte(offset + REFRESH_MESSAGE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        RefreshMessageType refreshMessageType = refreshMessageType();
        if (refreshMessageType == null) {
            builder.append("refreshMessageType=").append(refreshMessageTypeRaw());
        }
        else {
            builder.append("refreshMessageType=").append(refreshMessageType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
