package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.dispatch;

import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.AddOrderMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.AddOrderRefreshMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.CrossCorrectionMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.CrossTradeMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.DeleteOrderMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.ImbalanceMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.MessageUnavailableMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.ModifyOrderMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.NonDisplayedTradeMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.OrderExecutionMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.ReplaceOrderMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.RetailPriceImprovementMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.SecurityStatusMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.SourceTimeReferenceMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.SymbolClearMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.SymbolIndexMappingMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application.TradeCancelMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.types.Message;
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

    private final MessageUnavailableMessage messageUnavailableMessage = new MessageUnavailableMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final OrderExecutionMessage orderExecutionMessage = new OrderExecutionMessage();

    private final ReplaceOrderMessage replaceOrderMessage = new ReplaceOrderMessage();

    private final ImbalanceMessage imbalanceMessage = new ImbalanceMessage();

    private final AddOrderRefreshMessage addOrderRefreshMessage = new AddOrderRefreshMessage();

    private final NonDisplayedTradeMessage nonDisplayedTradeMessage = new NonDisplayedTradeMessage();

    private final CrossTradeMessage crossTradeMessage = new CrossTradeMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    private final CrossCorrectionMessage crossCorrectionMessage = new CrossCorrectionMessage();

    private final RetailPriceImprovementMessage retailPriceImprovementMessage = new RetailPriceImprovementMessage();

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
     * @throws omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 31L) {
            messageUnavailableMessage.wrap(buffer, offset, end);
            return messageUnavailableMessage;
        }
        if (messageType == 100L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (messageType == 101L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (messageType == 102L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (messageType == 103L) {
            orderExecutionMessage.wrap(buffer, offset, end);
            return orderExecutionMessage;
        }
        if (messageType == 104L) {
            replaceOrderMessage.wrap(buffer, offset, end);
            return replaceOrderMessage;
        }
        if (messageType == 105L) {
            imbalanceMessage.wrap(buffer, offset, end);
            return imbalanceMessage;
        }
        if (messageType == 106L) {
            addOrderRefreshMessage.wrap(buffer, offset, end);
            return addOrderRefreshMessage;
        }
        if (messageType == 110L) {
            nonDisplayedTradeMessage.wrap(buffer, offset, end);
            return nonDisplayedTradeMessage;
        }
        if (messageType == 111L) {
            crossTradeMessage.wrap(buffer, offset, end);
            return crossTradeMessage;
        }
        if (messageType == 112L) {
            tradeCancelMessage.wrap(buffer, offset, end);
            return tradeCancelMessage;
        }
        if (messageType == 113L) {
            crossCorrectionMessage.wrap(buffer, offset, end);
            return crossCorrectionMessage;
        }
        if (messageType == 114L) {
            retailPriceImprovementMessage.wrap(buffer, offset, end);
            return retailPriceImprovementMessage;
        }
        return null;
    }
}
