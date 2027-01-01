package omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.dispatch;

import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.messages.session.LoginRejectMessage;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.messages.session.SuccessfulLoginMessage;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Server Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final SuccessfulLoginMessage successfulLoginMessage = new SuccessfulLoginMessage();

    private final LoginRejectMessage loginRejectMessage = new LoginRejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param serverMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char serverMessageType, DirectBuffer buffer, int offset, int end) {
        switch (serverMessageType) {
            case 'A':
                successfulLoginMessage.wrap(buffer, offset, end);
                return successfulLoginMessage;
            case 'J':
                loginRejectMessage.wrap(buffer, offset, end);
                return loginRejectMessage;
            default:
                return null;
        }
    }
}
