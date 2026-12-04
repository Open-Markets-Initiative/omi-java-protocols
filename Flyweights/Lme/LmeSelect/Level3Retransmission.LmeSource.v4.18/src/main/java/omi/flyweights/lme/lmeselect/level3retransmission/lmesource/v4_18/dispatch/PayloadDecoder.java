package omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.dispatch;

import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.CrossRequestMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.IndicativeOpeningPriceMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.LogonMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.LogonResponseMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.MarketStateContractMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.MarketStateInstrumentMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.OrderAddMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.OrderAmendMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.OrderBookClearMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.OrderCancelMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.QuoteRequestMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.RetransmissionRequestMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.RetransmissionResponseMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.SequenceResetMessage;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceResetMessage sequenceResetMessage = new SequenceResetMessage();

    private final MarketStateContractMessage marketStateContractMessage = new MarketStateContractMessage();

    private final MarketStateInstrumentMessage marketStateInstrumentMessage = new MarketStateInstrumentMessage();

    private final IndicativeOpeningPriceMessage indicativeOpeningPriceMessage = new IndicativeOpeningPriceMessage();

    private final QuoteRequestMessage quoteRequestMessage = new QuoteRequestMessage();

    private final OrderBookClearMessage orderBookClearMessage = new OrderBookClearMessage();

    private final CrossRequestMessage crossRequestMessage = new CrossRequestMessage();

    private final OrderAddMessage orderAddMessage = new OrderAddMessage();

    private final OrderAmendMessage orderAmendMessage = new OrderAmendMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonResponseMessage logonResponseMessage = new LogonResponseMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RetransmissionResponseMessage retransmissionResponseMessage = new RetransmissionResponseMessage();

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
     * @throws omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 100L) {
            sequenceResetMessage.wrap(buffer, offset, end);
            return sequenceResetMessage;
        }
        if (msgType == 311L) {
            marketStateContractMessage.wrap(buffer, offset, end);
            return marketStateContractMessage;
        }
        if (msgType == 312L) {
            marketStateInstrumentMessage.wrap(buffer, offset, end);
            return marketStateInstrumentMessage;
        }
        if (msgType == 320L) {
            indicativeOpeningPriceMessage.wrap(buffer, offset, end);
            return indicativeOpeningPriceMessage;
        }
        if (msgType == 329L) {
            quoteRequestMessage.wrap(buffer, offset, end);
            return quoteRequestMessage;
        }
        if (msgType == 327L) {
            orderBookClearMessage.wrap(buffer, offset, end);
            return orderBookClearMessage;
        }
        if (msgType == 330L) {
            crossRequestMessage.wrap(buffer, offset, end);
            return crossRequestMessage;
        }
        if (msgType == 323L) {
            orderAddMessage.wrap(buffer, offset, end);
            return orderAddMessage;
        }
        if (msgType == 324L) {
            orderAmendMessage.wrap(buffer, offset, end);
            return orderAmendMessage;
        }
        if (msgType == 325L) {
            orderCancelMessage.wrap(buffer, offset, end);
            return orderCancelMessage;
        }
        if (msgType == 101L) {
            logonMessage.wrap(buffer, offset, end);
            return logonMessage;
        }
        if (msgType == 102L) {
            logonResponseMessage.wrap(buffer, offset, end);
            return logonResponseMessage;
        }
        if (msgType == 201L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (msgType == 202L) {
            retransmissionResponseMessage.wrap(buffer, offset, end);
            return retransmissionResponseMessage;
        }
        return null;
    }
}
