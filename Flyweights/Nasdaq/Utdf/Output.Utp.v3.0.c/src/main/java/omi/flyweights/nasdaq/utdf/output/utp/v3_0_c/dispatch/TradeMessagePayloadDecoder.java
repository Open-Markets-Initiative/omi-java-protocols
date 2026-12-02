package omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.dispatch;

import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.FractionalAsOfTradeMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.FractionalTradeCancelErrorMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.FractionalTradeCorrectionMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.FractionalTradeReportMessageLongFormMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.FractionalTradeReportMessageShortFormMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.PriorDayAsOfTradeMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.TradeCancelErrorMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.TradeCorrectionMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.TradeReportMessageLongFormMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.TradeReportMessageShortFormMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.Message;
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

    private final FractionalTradeReportMessageShortFormMessage fractionalTradeReportMessageShortFormMessage = new FractionalTradeReportMessageShortFormMessage();

    private final FractionalTradeReportMessageLongFormMessage fractionalTradeReportMessageLongFormMessage = new FractionalTradeReportMessageLongFormMessage();

    private final FractionalTradeCancelErrorMessage fractionalTradeCancelErrorMessage = new FractionalTradeCancelErrorMessage();

    private final FractionalTradeCorrectionMessage fractionalTradeCorrectionMessage = new FractionalTradeCorrectionMessage();

    private final FractionalAsOfTradeMessage fractionalAsOfTradeMessage = new FractionalAsOfTradeMessage();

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
     * @throws omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char tradeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (tradeMessageType) {
            case 'A':
                tradeReportMessageShortFormMessage.wrap(buffer, offset, end);
                return tradeReportMessageShortFormMessage;
            case 'W':
                tradeReportMessageLongFormMessage.wrap(buffer, offset, end);
                return tradeReportMessageLongFormMessage;
            case 'Z':
                tradeCancelErrorMessage.wrap(buffer, offset, end);
                return tradeCancelErrorMessage;
            case 'Y':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            case 'H':
                priorDayAsOfTradeMessage.wrap(buffer, offset, end);
                return priorDayAsOfTradeMessage;
            case 'M':
                fractionalTradeReportMessageShortFormMessage.wrap(buffer, offset, end);
                return fractionalTradeReportMessageShortFormMessage;
            case 'N':
                fractionalTradeReportMessageLongFormMessage.wrap(buffer, offset, end);
                return fractionalTradeReportMessageLongFormMessage;
            case 'O':
                fractionalTradeCancelErrorMessage.wrap(buffer, offset, end);
                return fractionalTradeCancelErrorMessage;
            case 'P':
                fractionalTradeCorrectionMessage.wrap(buffer, offset, end);
                return fractionalTradeCorrectionMessage;
            case 'Q':
                fractionalAsOfTradeMessage.wrap(buffer, offset, end);
                return fractionalAsOfTradeMessage;
            default:
                return null;
        }
    }
}
