package omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.dispatch;

import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.CloseResponse;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.Heartbeat;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.LoginResponse;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.OpenResponse;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.ServerSeqMsg;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session.StreamAvail;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerMessageDecoder {

    private final LoginResponse loginResponse = new LoginResponse();

    private final StreamAvail streamAvail = new StreamAvail();

    private final Heartbeat heartbeat = new Heartbeat();

    private final OpenResponse openResponse = new OpenResponse();

    private final CloseResponse closeResponse = new CloseResponse();

    private final ServerSeqMsg serverSeqMsg = new ServerSeqMsg();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerMessageDecoder() {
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
        if (msgType == 514L) {
            loginResponse.wrap(buffer, offset, end);
            return loginResponse;
        }
        if (msgType == 515L) {
            streamAvail.wrap(buffer, offset, end);
            return streamAvail;
        }
        if (msgType == 516L) {
            heartbeat.wrap(buffer, offset, end);
            return heartbeat;
        }
        if (msgType == 518L) {
            openResponse.wrap(buffer, offset, end);
            return openResponse;
        }
        if (msgType == 520L) {
            closeResponse.wrap(buffer, offset, end);
            return closeResponse;
        }
        if (msgType == 2309L) {
            serverSeqMsg.wrap(buffer, offset, end);
            return serverSeqMsg;
        }
        return null;
    }
}
