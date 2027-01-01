package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.dispatch;

import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderModifyCancelRequestTrimmedMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderModifyCancelResponseTrimmedMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.QuickAcknowledgementMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.TradeConfirmationTrimmedMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Trimmed Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class TrimmedMessageTrimmedMessagePayloadDecoder {

    private final OrderModifyCancelRequestTrimmedMessage orderModifyCancelRequestTrimmedMessage = new OrderModifyCancelRequestTrimmedMessage();

    private final OrderModifyCancelResponseTrimmedMessage orderModifyCancelResponseTrimmedMessage = new OrderModifyCancelResponseTrimmedMessage();

    private final TradeConfirmationTrimmedMessage tradeConfirmationTrimmedMessage = new TradeConfirmationTrimmedMessage();

    private final QuickAcknowledgementMessage quickAcknowledgementMessage = new QuickAcknowledgementMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public TrimmedMessageTrimmedMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 20040L) {
            orderModifyCancelRequestTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelRequestTrimmedMessage;
        }
        if (transactionCode == 20070L) {
            orderModifyCancelRequestTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelRequestTrimmedMessage;
        }
        if (transactionCode == 20402L) {
            orderModifyCancelRequestTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelRequestTrimmedMessage;
        }
        if (transactionCode == 20404L) {
            orderModifyCancelRequestTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelRequestTrimmedMessage;
        }
        if (transactionCode == 20012L) {
            orderModifyCancelResponseTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelResponseTrimmedMessage;
        }
        if (transactionCode == 20042L) {
            orderModifyCancelResponseTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelResponseTrimmedMessage;
        }
        if (transactionCode == 20072L) {
            orderModifyCancelResponseTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelResponseTrimmedMessage;
        }
        if (transactionCode == 20073L) {
            orderModifyCancelResponseTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelResponseTrimmedMessage;
        }
        if (transactionCode == 20074L) {
            orderModifyCancelResponseTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelResponseTrimmedMessage;
        }
        if (transactionCode == 20075L) {
            orderModifyCancelResponseTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelResponseTrimmedMessage;
        }
        if (transactionCode == 20231L) {
            orderModifyCancelResponseTrimmedMessage.wrap(buffer, offset, end);
            return orderModifyCancelResponseTrimmedMessage;
        }
        if (transactionCode == 20222L) {
            tradeConfirmationTrimmedMessage.wrap(buffer, offset, end);
            return tradeConfirmationTrimmedMessage;
        }
        if (transactionCode == 20401L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        if (transactionCode == 20403L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        if (transactionCode == 20405L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        return null;
    }
}
