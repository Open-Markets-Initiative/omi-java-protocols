package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.dispatch;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.ContextMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.EndOfConflationMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.EstablishMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.FinishedSendingMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.HeartbeatMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.MarketDataRequestMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.MarketDataRequestRejectionMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.NegotiateMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.SecurityDefinitionMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.SecurityDefinitionRequestMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.SecurityStatusMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.SessionRejectMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.TerminateMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.TopicMessage;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final NegotiateMessage negotiateMessage = new NegotiateMessage();

    private final EstablishMessage establishMessage = new EstablishMessage();

    private final SessionRejectMessage sessionRejectMessage = new SessionRejectMessage();

    private final TerminateMessage terminateMessage = new TerminateMessage();

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

    private final TopicMessage topicMessage = new TopicMessage();

    private final ContextMessage contextMessage = new ContextMessage();

    private final FinishedSendingMessage finishedSendingMessage = new FinishedSendingMessage();

    private final SecurityDefinitionRequestMessage securityDefinitionRequestMessage = new SecurityDefinitionRequestMessage();

    private final MarketDataRequestMessage marketDataRequestMessage = new MarketDataRequestMessage();

    private final MarketDataRequestRejectionMessage marketDataRequestRejectionMessage = new MarketDataRequestRejectionMessage();

    private final SecurityDefinitionMessage securityDefinitionMessage = new SecurityDefinitionMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final EndOfConflationMessage endOfConflationMessage = new EndOfConflationMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 500L) {
            negotiateMessage.wrap(buffer, offset, end);
            return negotiateMessage;
        }
        if (templateId == 501L) {
            establishMessage.wrap(buffer, offset, end);
            return establishMessage;
        }
        if (templateId == 502L) {
            sessionRejectMessage.wrap(buffer, offset, end);
            return sessionRejectMessage;
        }
        if (templateId == 503L) {
            terminateMessage.wrap(buffer, offset, end);
            return terminateMessage;
        }
        if (templateId == 504L) {
            heartbeatMessage.wrap(buffer, offset, end);
            return heartbeatMessage;
        }
        if (templateId == 510L) {
            topicMessage.wrap(buffer, offset, end);
            return topicMessage;
        }
        if (templateId == 511L) {
            contextMessage.wrap(buffer, offset, end);
            return contextMessage;
        }
        if (templateId == 512L) {
            finishedSendingMessage.wrap(buffer, offset, end);
            return finishedSendingMessage;
        }
        if (templateId == 2L) {
            securityDefinitionRequestMessage.wrap(buffer, offset, end);
            return securityDefinitionRequestMessage;
        }
        if (templateId == 3L) {
            marketDataRequestMessage.wrap(buffer, offset, end);
            return marketDataRequestMessage;
        }
        if (templateId == 6L) {
            marketDataRequestRejectionMessage.wrap(buffer, offset, end);
            return marketDataRequestRejectionMessage;
        }
        if (templateId == 7L) {
            securityDefinitionMessage.wrap(buffer, offset, end);
            return securityDefinitionMessage;
        }
        if (templateId == 10L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (templateId == 11L) {
            endOfConflationMessage.wrap(buffer, offset, end);
            return endOfConflationMessage;
        }
        return null;
    }
}
