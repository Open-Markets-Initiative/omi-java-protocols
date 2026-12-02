package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.TransmissionStatus;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Message;

/**
 * Represents the TransmissionCompleteMessage message from the EnhancedNativeTradingRecovery protocol.
 *
 * <p>
 * Used by the server to indicate that the transmission of missed messages is complete.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TransmissionCompleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Transmission Complete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #transmissionStatus()} starts, from the message's start.
     */
    public static final int TRANSMISSION_STATUS_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TransmissionCompleteMessage() {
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
     * Outcome of the missed message transmission
     *
     * @return the value, or null when the protocol declares none for {@link #transmissionStatusRaw()}
     */
    public TransmissionStatus transmissionStatus() {
        return TransmissionStatus.get(transmissionStatusRaw());
    }

    /**
     * Outcome of the missed message transmission
     *
     * @return the value as it was sent
     */
    public short transmissionStatusRaw() {
        return (short) (buffer.getByte(offset + TRANSMISSION_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        TransmissionStatus transmissionStatus = transmissionStatus();
        if (transmissionStatus == null) {
            builder.append("transmissionStatus=").append(transmissionStatusRaw());
        }
        else {
            builder.append("transmissionStatus=").append(transmissionStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
