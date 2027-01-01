package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.dispatch;

import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.LoginLogoutReject;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.LoginRequest;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.LogoutRequest;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Login Message selects by Login Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class LoginMessageDecoder {

    private final LoginRequest loginRequest = new LoginRequest();

    private final LogoutRequest logoutRequest = new LogoutRequest();

    private final LoginLogoutReject loginLogoutReject = new LoginLogoutReject();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public LoginMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param loginMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char loginMessageType, DirectBuffer buffer, int offset, int end) {
        switch (loginMessageType) {
            case 'L':
                loginRequest.wrap(buffer, offset, end);
                return loginRequest;
            case 'K':
                logoutRequest.wrap(buffer, offset, end);
                return logoutRequest;
            case 'R':
                loginLogoutReject.wrap(buffer, offset, end);
                return loginLogoutReject;
            default:
                return null;
        }
    }
}
