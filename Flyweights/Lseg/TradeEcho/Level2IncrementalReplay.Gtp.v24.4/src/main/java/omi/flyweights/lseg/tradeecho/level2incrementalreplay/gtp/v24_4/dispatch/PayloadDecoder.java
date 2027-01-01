package omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.dispatch;

import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.application.InstrumentDirectoryMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.application.InstrumentStatusMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.application.OrderBookClearMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.application.OrderDeleteMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.application.SystemEventMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.application.SystematicInternaliserQuotesMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.session.LoginRequestMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.session.LoginResponseMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.session.ReplayAndRecoveryCompleteMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.session.ReplayRequestMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.messages.session.ReplayResponseMessage;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final ReplayRequestMessage replayRequestMessage = new ReplayRequestMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final ReplayResponseMessage replayResponseMessage = new ReplayResponseMessage();

    private final ReplayAndRecoveryCompleteMessage replayAndRecoveryCompleteMessage = new ReplayAndRecoveryCompleteMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final InstrumentDirectoryMessage instrumentDirectoryMessage = new InstrumentDirectoryMessage();

    private final InstrumentStatusMessage instrumentStatusMessage = new InstrumentStatusMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderBookClearMessage orderBookClearMessage = new OrderBookClearMessage();

    private final SystematicInternaliserQuotesMessage systematicInternaliserQuotesMessage = new SystematicInternaliserQuotesMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (messageType == 3L) {
            replayRequestMessage.wrap(buffer, offset, end);
            return replayRequestMessage;
        }
        if (messageType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 4L) {
            replayResponseMessage.wrap(buffer, offset, end);
            return replayResponseMessage;
        }
        if (messageType == 131L) {
            replayAndRecoveryCompleteMessage.wrap(buffer, offset, end);
            return replayAndRecoveryCompleteMessage;
        }
        if (messageType == 83L) {
            systemEventMessage.wrap(buffer, offset, end);
            return systemEventMessage;
        }
        if (messageType == 112L) {
            instrumentDirectoryMessage.wrap(buffer, offset, end);
            return instrumentDirectoryMessage;
        }
        if (messageType == 72L) {
            instrumentStatusMessage.wrap(buffer, offset, end);
            return instrumentStatusMessage;
        }
        if (messageType == 68L) {
            orderDeleteMessage.wrap(buffer, offset, end);
            return orderDeleteMessage;
        }
        if (messageType == 121L) {
            orderBookClearMessage.wrap(buffer, offset, end);
            return orderBookClearMessage;
        }
        if (messageType == 71L) {
            systematicInternaliserQuotesMessage.wrap(buffer, offset, end);
            return systematicInternaliserQuotesMessage;
        }
        return null;
    }
}
