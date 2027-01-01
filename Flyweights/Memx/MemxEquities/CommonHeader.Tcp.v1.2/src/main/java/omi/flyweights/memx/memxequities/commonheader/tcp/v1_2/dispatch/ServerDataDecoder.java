package omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.dispatch;

import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session.LoginAcceptedMessage;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session.LoginRejectedMessage;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session.ReplayBeginMessage;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session.ReplayCompleteMessage;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session.ReplayRejectedMessage;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session.SequencedMessage;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session.StartOfSessionMessage;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session.StreamBeginMessage;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session.StreamCompleteMessage;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session.StreamRejectedMessage;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerDataDecoder {

    private final LoginAcceptedMessage loginAcceptedMessage = new LoginAcceptedMessage();

    private final LoginRejectedMessage loginRejectedMessage = new LoginRejectedMessage();

    private final StartOfSessionMessage startOfSessionMessage = new StartOfSessionMessage();

    private final ReplayBeginMessage replayBeginMessage = new ReplayBeginMessage();

    private final ReplayRejectedMessage replayRejectedMessage = new ReplayRejectedMessage();

    private final ReplayCompleteMessage replayCompleteMessage = new ReplayCompleteMessage();

    private final StreamBeginMessage streamBeginMessage = new StreamBeginMessage();

    private final StreamRejectedMessage streamRejectedMessage = new StreamRejectedMessage();

    private final StreamCompleteMessage streamCompleteMessage = new StreamCompleteMessage();

    private final SequencedMessage sequencedMessage = new SequencedMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            loginAcceptedMessage.wrap(buffer, offset, end);
            return loginAcceptedMessage;
        }
        if (messageType == 2L) {
            loginRejectedMessage.wrap(buffer, offset, end);
            return loginRejectedMessage;
        }
        if (messageType == 3L) {
            startOfSessionMessage.wrap(buffer, offset, end);
            return startOfSessionMessage;
        }
        if (messageType == 5L) {
            replayBeginMessage.wrap(buffer, offset, end);
            return replayBeginMessage;
        }
        if (messageType == 6L) {
            replayRejectedMessage.wrap(buffer, offset, end);
            return replayRejectedMessage;
        }
        if (messageType == 7L) {
            replayCompleteMessage.wrap(buffer, offset, end);
            return replayCompleteMessage;
        }
        if (messageType == 8L) {
            streamBeginMessage.wrap(buffer, offset, end);
            return streamBeginMessage;
        }
        if (messageType == 9L) {
            streamRejectedMessage.wrap(buffer, offset, end);
            return streamRejectedMessage;
        }
        if (messageType == 10L) {
            streamCompleteMessage.wrap(buffer, offset, end);
            return streamCompleteMessage;
        }
        if (messageType == 11L) {
            sequencedMessage.wrap(buffer, offset, end);
            return sequencedMessage;
        }
        return null;
    }
}
