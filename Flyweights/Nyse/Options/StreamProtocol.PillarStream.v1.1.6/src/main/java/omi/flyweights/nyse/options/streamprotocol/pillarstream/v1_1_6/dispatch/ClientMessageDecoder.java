package omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.dispatch;

import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.ClientSeqMsg;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.Close;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.Heartbeat;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.LoginMessage;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.Open;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientMessageDecoder {

    private final LoginMessage loginMessage = new LoginMessage();

    private final Heartbeat heartbeat = new Heartbeat();

    private final Open open = new Open();

    private final Close close = new Close();

    private final ClientSeqMsg clientSeqMsg = new ClientSeqMsg();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 513L) {
            loginMessage.wrap(buffer, offset, end);
            return loginMessage;
        }
        if (msgType == 516L) {
            heartbeat.wrap(buffer, offset, end);
            return heartbeat;
        }
        if (msgType == 517L) {
            open.wrap(buffer, offset, end);
            return open;
        }
        if (msgType == 519L) {
            close.wrap(buffer, offset, end);
            return close;
        }
        if (msgType == 2309L) {
            clientSeqMsg.wrap(buffer, offset, end);
            return clientSeqMsg;
        }
        return null;
    }
}
