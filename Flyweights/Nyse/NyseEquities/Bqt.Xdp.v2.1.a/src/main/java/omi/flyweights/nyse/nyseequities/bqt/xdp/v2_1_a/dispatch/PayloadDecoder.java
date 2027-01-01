package omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.dispatch;

import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.BqtMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.ConsolidatedSecurityStatusMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.ConsolidatedSingleSidedQuoteMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.ConsolidatedStockSummaryMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.ConsolidatedSymbolClearMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.ConsolidatedTradeCancelBustMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.ConsolidatedTradeCorrectionMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.ConsolidatedTradeMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.ConsolidatedTradingSessionChangeMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.ConsolidatedVolumeMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.HeartbeatResponseMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.MessageUnavailableMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.RefreshRequestMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.RequestResponseMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.RetransmissionRequestMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.SymbolIndexMappingMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application.SymbolIndexMappingRequestMessage;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceNumberResetMessage sequenceNumberResetMessage = new SequenceNumberResetMessage();

    private final SymbolIndexMappingMessage symbolIndexMappingMessage = new SymbolIndexMappingMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RequestResponseMessage requestResponseMessage = new RequestResponseMessage();

    private final HeartbeatResponseMessage heartbeatResponseMessage = new HeartbeatResponseMessage();

    private final SymbolIndexMappingRequestMessage symbolIndexMappingRequestMessage = new SymbolIndexMappingRequestMessage();

    private final RefreshRequestMessage refreshRequestMessage = new RefreshRequestMessage();

    private final MessageUnavailableMessage messageUnavailableMessage = new MessageUnavailableMessage();

    private final ConsolidatedSymbolClearMessage consolidatedSymbolClearMessage = new ConsolidatedSymbolClearMessage();

    private final ConsolidatedTradingSessionChangeMessage consolidatedTradingSessionChangeMessage = new ConsolidatedTradingSessionChangeMessage();

    private final ConsolidatedSecurityStatusMessage consolidatedSecurityStatusMessage = new ConsolidatedSecurityStatusMessage();

    private final BqtMessage bqtMessage = new BqtMessage();

    private final ConsolidatedSingleSidedQuoteMessage consolidatedSingleSidedQuoteMessage = new ConsolidatedSingleSidedQuoteMessage();

    private final ConsolidatedTradeMessage consolidatedTradeMessage = new ConsolidatedTradeMessage();

    private final ConsolidatedTradeCancelBustMessage consolidatedTradeCancelBustMessage = new ConsolidatedTradeCancelBustMessage();

    private final ConsolidatedTradeCorrectionMessage consolidatedTradeCorrectionMessage = new ConsolidatedTradeCorrectionMessage();

    private final ConsolidatedStockSummaryMessage consolidatedStockSummaryMessage = new ConsolidatedStockSummaryMessage();

    private final ConsolidatedVolumeMessage consolidatedVolumeMessage = new ConsolidatedVolumeMessage();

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
     * @throws omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            sequenceNumberResetMessage.wrap(buffer, offset, end);
            return sequenceNumberResetMessage;
        }
        if (messageType == 3L) {
            symbolIndexMappingMessage.wrap(buffer, offset, end);
            return symbolIndexMappingMessage;
        }
        if (messageType == 10L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (messageType == 11L) {
            requestResponseMessage.wrap(buffer, offset, end);
            return requestResponseMessage;
        }
        if (messageType == 12L) {
            heartbeatResponseMessage.wrap(buffer, offset, end);
            return heartbeatResponseMessage;
        }
        if (messageType == 13L) {
            symbolIndexMappingRequestMessage.wrap(buffer, offset, end);
            return symbolIndexMappingRequestMessage;
        }
        if (messageType == 15L) {
            refreshRequestMessage.wrap(buffer, offset, end);
            return refreshRequestMessage;
        }
        if (messageType == 31L) {
            messageUnavailableMessage.wrap(buffer, offset, end);
            return messageUnavailableMessage;
        }
        if (messageType == 32L) {
            consolidatedSymbolClearMessage.wrap(buffer, offset, end);
            return consolidatedSymbolClearMessage;
        }
        if (messageType == 33L) {
            consolidatedTradingSessionChangeMessage.wrap(buffer, offset, end);
            return consolidatedTradingSessionChangeMessage;
        }
        if (messageType == 34L) {
            consolidatedSecurityStatusMessage.wrap(buffer, offset, end);
            return consolidatedSecurityStatusMessage;
        }
        if (messageType == 142L) {
            bqtMessage.wrap(buffer, offset, end);
            return bqtMessage;
        }
        if (messageType == 143L) {
            consolidatedSingleSidedQuoteMessage.wrap(buffer, offset, end);
            return consolidatedSingleSidedQuoteMessage;
        }
        if (messageType == 220L) {
            consolidatedTradeMessage.wrap(buffer, offset, end);
            return consolidatedTradeMessage;
        }
        if (messageType == 221L) {
            consolidatedTradeCancelBustMessage.wrap(buffer, offset, end);
            return consolidatedTradeCancelBustMessage;
        }
        if (messageType == 222L) {
            consolidatedTradeCorrectionMessage.wrap(buffer, offset, end);
            return consolidatedTradeCorrectionMessage;
        }
        if (messageType == 229L) {
            consolidatedStockSummaryMessage.wrap(buffer, offset, end);
            return consolidatedStockSummaryMessage;
        }
        if (messageType == 240L) {
            consolidatedVolumeMessage.wrap(buffer, offset, end);
            return consolidatedVolumeMessage;
        }
        return null;
    }
}
