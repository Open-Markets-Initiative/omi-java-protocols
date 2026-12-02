package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.dispatch;

import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application.AddOrderMessage;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application.CommunicationControlMessage;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application.ExecutionSummaryMessage;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application.OrderDeleteMessage;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application.OrderExecutedMessage;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application.ResetMessage;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application.SecondsTimestampMessage;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application.TradingStatusMessage;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecondsTimestampMessage secondsTimestampMessage = new SecondsTimestampMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final ExecutionSummaryMessage executionSummaryMessage = new ExecutionSummaryMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final ResetMessage resetMessage = new ResetMessage();

    private final CommunicationControlMessage communicationControlMessage = new CommunicationControlMessage();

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
     * @throws omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsTimestampMessage.wrap(buffer, offset, end);
                return secondsTimestampMessage;
            case 'O':
                tradingStatusMessage.wrap(buffer, offset, end);
                return tradingStatusMessage;
            case 'K':
                executionSummaryMessage.wrap(buffer, offset, end);
                return executionSummaryMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'R':
                resetMessage.wrap(buffer, offset, end);
                return resetMessage;
            case 'L':
                communicationControlMessage.wrap(buffer, offset, end);
                return communicationControlMessage;
            default:
                return null;
        }
    }
}
