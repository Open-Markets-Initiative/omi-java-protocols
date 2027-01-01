package omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.dispatch;

import java.util.Optional;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.LoginLogoutAck;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.LoginLogoutReject;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.LoginRequest;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.LogoutRequest;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Message;

/**
 * Selects the message a Login Message branch holds by its Login Message Type.
 */
public final class LoginMessageDispatch {

    private LoginMessageDispatch() {
    }

    /**
     * Decodes the message a Login Message Type selects.
     *
     * @param loginMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char loginMessageType, byte[] data, int offset, int end) {
        Message message;
        if (loginMessageType == 'L') {
            message = new LoginRequest();
        } else if (loginMessageType == 'K') {
            message = new LogoutRequest();
        } else if (loginMessageType == 'A') {
            message = new LoginLogoutAck();
        } else if (loginMessageType == 'R') {
            message = new LoginLogoutReject();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
