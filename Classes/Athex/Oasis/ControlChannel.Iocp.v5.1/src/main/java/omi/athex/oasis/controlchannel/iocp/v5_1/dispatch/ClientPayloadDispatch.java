package omi.athex.oasis.controlchannel.iocp.v5_1.dispatch;

import java.util.Optional;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ClientChannelStatusMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ClientCloseConnectionMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ClientLoginMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ClientRetransmissionMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ClientTransmissionMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.types.Message;

/**
 * Selects the message a Client Payload branch holds by its Client Message Type.
 */
public final class ClientPayloadDispatch {

    private ClientPayloadDispatch() {
    }

    /**
     * Decodes the message a Client Message Type selects.
     *
     * @param clientMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String clientMessageType, byte[] data, int offset, int end) {
        Message message;
        if ("CL".equals(clientMessageType)) {
            message = new ClientLoginMessage();
        } else if ("CC".equals(clientMessageType)) {
            message = new ClientCloseConnectionMessage();
        } else if ("CS".equals(clientMessageType)) {
            message = new ClientChannelStatusMessage();
        } else if ("CT".equals(clientMessageType)) {
            message = new ClientTransmissionMessage();
        } else if ("CR".equals(clientMessageType)) {
            message = new ClientRetransmissionMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
