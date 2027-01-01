package omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.dispatch;

import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.messages.session.LoginMessage;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Client Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final LoginMessage loginMessage = new LoginMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param clientMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char clientMessageType, DirectBuffer buffer, int offset, int end) {
        switch (clientMessageType) {
            case 'L':
                loginMessage.wrap(buffer, offset, end);
                return loginMessage;
            default:
                return null;
        }
    }
}
