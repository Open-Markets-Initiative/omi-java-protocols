package omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.dispatch;

import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.HeartbeatResponseMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.MessageUnavailableMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.RefreshRequestMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.RequestResponseMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.RetransmissionRequestMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.SecurityStatusMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.SourceTimeReferenceMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.StockSummaryMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.SymbolClearMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.SymbolIndexMappingMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.SymbolIndexMappingRequestMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.TradeCancelMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.TradeCorrectionMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.TradeMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.TrfFractionalPriorDayTradeCancelMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.TrfFractionalPriorDayTradeMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.TrfFractionalTradeCorrectionMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.TrfFractionalTradeMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.messages.application.TrfTradeCancelMessage;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceNumberResetMessage sequenceNumberResetMessage = new SequenceNumberResetMessage();

    private final SourceTimeReferenceMessage sourceTimeReferenceMessage = new SourceTimeReferenceMessage();

    private final SymbolIndexMappingMessage symbolIndexMappingMessage = new SymbolIndexMappingMessage();

    private final SymbolClearMessage symbolClearMessage = new SymbolClearMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final SymbolIndexMappingRequestMessage symbolIndexMappingRequestMessage = new SymbolIndexMappingRequestMessage();

    private final RefreshRequestMessage refreshRequestMessage = new RefreshRequestMessage();

    private final MessageUnavailableMessage messageUnavailableMessage = new MessageUnavailableMessage();

    private final RequestResponseMessage requestResponseMessage = new RequestResponseMessage();

    private final HeartbeatResponseMessage heartbeatResponseMessage = new HeartbeatResponseMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final StockSummaryMessage stockSummaryMessage = new StockSummaryMessage();

    private final TrfFractionalTradeMessage trfFractionalTradeMessage = new TrfFractionalTradeMessage();

    private final TrfTradeCancelMessage trfTradeCancelMessage = new TrfTradeCancelMessage();

    private final TrfFractionalTradeCorrectionMessage trfFractionalTradeCorrectionMessage = new TrfFractionalTradeCorrectionMessage();

    private final TrfFractionalPriorDayTradeMessage trfFractionalPriorDayTradeMessage = new TrfFractionalPriorDayTradeMessage();

    private final TrfFractionalPriorDayTradeCancelMessage trfFractionalPriorDayTradeCancelMessage = new TrfFractionalPriorDayTradeCancelMessage();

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
     * @throws omi.flyweights.nyse.nationalequities.trades.pillar.v2_6_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            sequenceNumberResetMessage.wrap(buffer, offset, end);
            return sequenceNumberResetMessage;
        }
        if (messageType == 2L) {
            sourceTimeReferenceMessage.wrap(buffer, offset, end);
            return sourceTimeReferenceMessage;
        }
        if (messageType == 3L) {
            symbolIndexMappingMessage.wrap(buffer, offset, end);
            return symbolIndexMappingMessage;
        }
        if (messageType == 32L) {
            symbolClearMessage.wrap(buffer, offset, end);
            return symbolClearMessage;
        }
        if (messageType == 34L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (messageType == 10L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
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
        if (messageType == 11L) {
            requestResponseMessage.wrap(buffer, offset, end);
            return requestResponseMessage;
        }
        if (messageType == 12L) {
            heartbeatResponseMessage.wrap(buffer, offset, end);
            return heartbeatResponseMessage;
        }
        if (messageType == 220L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 221L) {
            tradeCancelMessage.wrap(buffer, offset, end);
            return tradeCancelMessage;
        }
        if (messageType == 222L) {
            tradeCorrectionMessage.wrap(buffer, offset, end);
            return tradeCorrectionMessage;
        }
        if (messageType == 223L) {
            stockSummaryMessage.wrap(buffer, offset, end);
            return stockSummaryMessage;
        }
        if (messageType == 210L) {
            trfFractionalTradeMessage.wrap(buffer, offset, end);
            return trfFractionalTradeMessage;
        }
        if (messageType == 216L) {
            trfTradeCancelMessage.wrap(buffer, offset, end);
            return trfTradeCancelMessage;
        }
        if (messageType == 212L) {
            trfFractionalTradeCorrectionMessage.wrap(buffer, offset, end);
            return trfFractionalTradeCorrectionMessage;
        }
        if (messageType == 213L) {
            trfFractionalPriorDayTradeMessage.wrap(buffer, offset, end);
            return trfFractionalPriorDayTradeMessage;
        }
        if (messageType == 214L) {
            trfFractionalPriorDayTradeCancelMessage.wrap(buffer, offset, end);
            return trfFractionalPriorDayTradeCancelMessage;
        }
        return null;
    }
}
