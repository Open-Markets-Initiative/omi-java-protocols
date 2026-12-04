package omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.dispatch;

import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.PriorDayAsOfTradeMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.TradeCancelErrorMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.TradeCorrectionMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.TradeReportMessageLongFormMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.TradeReportMessageShortFormMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Trade Message Payload selects by Trade Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class TradeMessagePayloadDecoder {

    private final TradeReportMessageShortFormMessage tradeReportMessageShortFormMessage = new TradeReportMessageShortFormMessage();

    private final TradeReportMessageLongFormMessage tradeReportMessageLongFormMessage = new TradeReportMessageLongFormMessage();

    private final TradeCancelErrorMessage tradeCancelErrorMessage = new TradeCancelErrorMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final PriorDayAsOfTradeMessage priorDayAsOfTradeMessage = new PriorDayAsOfTradeMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public TradeMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param tradeMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char tradeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (tradeMessageType) {
            case 'M':
                tradeReportMessageShortFormMessage.wrap(buffer, offset, end);
                return tradeReportMessageShortFormMessage;
            case 'N':
                tradeReportMessageLongFormMessage.wrap(buffer, offset, end);
                return tradeReportMessageLongFormMessage;
            case 'O':
                tradeCancelErrorMessage.wrap(buffer, offset, end);
                return tradeCancelErrorMessage;
            case 'P':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            case 'Q':
                priorDayAsOfTradeMessage.wrap(buffer, offset, end);
                return priorDayAsOfTradeMessage;
            default:
                return null;
        }
    }
}
