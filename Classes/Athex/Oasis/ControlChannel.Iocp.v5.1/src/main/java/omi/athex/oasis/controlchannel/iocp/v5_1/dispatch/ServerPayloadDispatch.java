package omi.athex.oasis.controlchannel.iocp.v5_1.dispatch;

import java.util.Optional;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ServerAuthenticationChallengeMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ServerChannelStatusMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ServerCloseConnectionMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ServerGeneralErrorMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ServerGeneralNotificationMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ServerLoginMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ServerRetransmissionMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ServerTransmissionMessage;
import omi.athex.oasis.controlchannel.iocp.v5_1.types.Message;

/**
 * Selects the message a Server Payload branch holds by its Server Message Type.
 */
public final class ServerPayloadDispatch {

    private ServerPayloadDispatch() {
    }

    /**
     * Decodes the message a Server Message Type selects.
     *
     * @param serverMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String serverMessageType, byte[] data, int offset, int end) {
        Message message;
        if ("SL".equals(serverMessageType)) {
            message = new ServerLoginMessage();
        } else if ("SC".equals(serverMessageType)) {
            message = new ServerCloseConnectionMessage();
        } else if ("SS".equals(serverMessageType)) {
            message = new ServerChannelStatusMessage();
        } else if ("ST".equals(serverMessageType)) {
            message = new ServerTransmissionMessage();
        } else if ("SR".equals(serverMessageType)) {
            message = new ServerRetransmissionMessage();
        } else if ("AC".equals(serverMessageType)) {
            message = new ServerAuthenticationChallengeMessage();
        } else if ("GE".equals(serverMessageType)) {
            message = new ServerGeneralErrorMessage();
        } else if ("GN".equals(serverMessageType)) {
            message = new ServerGeneralNotificationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
