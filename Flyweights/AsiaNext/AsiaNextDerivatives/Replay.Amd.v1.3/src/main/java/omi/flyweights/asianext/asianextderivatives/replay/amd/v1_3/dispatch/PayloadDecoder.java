package omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.dispatch;

import omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.messages.application.LoginMessage;
import omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.messages.application.ReplayRequestMessage;
import omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.messages.application.ReplayResponseMessage;
import omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginMessage loginMessage = new LoginMessage();

    private final ReplayRequestMessage replayRequestMessage = new ReplayRequestMessage();

    private final ReplayResponseMessage replayResponseMessage = new ReplayResponseMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 13L) {
            loginMessage.wrap(buffer, offset, end);
            return loginMessage;
        }
        if (msgType == 14L) {
            replayRequestMessage.wrap(buffer, offset, end);
            return replayRequestMessage;
        }
        if (msgType == 15L) {
            replayResponseMessage.wrap(buffer, offset, end);
            return replayResponseMessage;
        }
        return null;
    }
}
