package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.dispatch;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.messages.session.LoginRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.messages.session.ReplayAllRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.messages.session.ReplayRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.messages.session.StreamRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientDataDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final ReplayRequestMessage replayRequestMessage = new ReplayRequestMessage();

    private final ReplayAllRequestMessage replayAllRequestMessage = new ReplayAllRequestMessage();

    private final StreamRequestMessage streamRequestMessage = new StreamRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 100L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (messageType == 101L) {
            replayRequestMessage.wrap(buffer, offset, end);
            return replayRequestMessage;
        }
        if (messageType == 102L) {
            replayAllRequestMessage.wrap(buffer, offset, end);
            return replayAllRequestMessage;
        }
        if (messageType == 103L) {
            streamRequestMessage.wrap(buffer, offset, end);
            return streamRequestMessage;
        }
        return null;
    }
}
