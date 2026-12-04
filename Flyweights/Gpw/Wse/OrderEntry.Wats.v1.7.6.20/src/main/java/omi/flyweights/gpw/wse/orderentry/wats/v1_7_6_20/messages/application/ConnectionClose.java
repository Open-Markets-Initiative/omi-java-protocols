package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.ConnectionCloseReason;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;

/**
 * Represents the ConnectionClose message from the OrderEntry protocol.
 *
 * <p>
 * The ConnectionClose message confirms the termination of a session through the trading port service
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConnectionClose extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Connection Close";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #connectionCloseReason()} starts, from the message's start.
     */
    public static final int CONNECTION_CLOSE_REASON_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConnectionClose() {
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
     * Connection close reason
     *
     * @return the value, or null when the protocol declares none for {@link #connectionCloseReasonRaw()}
     */
    public ConnectionCloseReason connectionCloseReason() {
        return ConnectionCloseReason.get(connectionCloseReasonRaw());
    }

    /**
     * Connection close reason
     *
     * @return the value as it was sent
     */
    public short connectionCloseReasonRaw() {
        return (short) (buffer.getByte(offset + CONNECTION_CLOSE_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ConnectionCloseReason connectionCloseReason = connectionCloseReason();
        if (connectionCloseReason == null) {
            builder.append("connectionCloseReason=").append(connectionCloseReasonRaw());
        }
        else {
            builder.append("connectionCloseReason=").append(connectionCloseReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
