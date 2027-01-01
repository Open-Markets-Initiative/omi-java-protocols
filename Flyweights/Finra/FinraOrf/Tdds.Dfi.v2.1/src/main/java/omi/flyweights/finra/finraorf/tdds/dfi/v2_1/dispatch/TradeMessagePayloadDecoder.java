package omi.flyweights.finra.finraorf.tdds.dfi.v2_1.dispatch;

import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application.TradeCancelErrorMessage;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application.TradeReportLongFormMessage;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application.TradeReportShortFormMessage;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Trade Message Payload selects by Trade Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class TradeMessagePayloadDecoder {

    private final TradeReportShortFormMessage tradeReportShortFormMessage = new TradeReportShortFormMessage();

    private final TradeReportLongFormMessage tradeReportLongFormMessage = new TradeReportLongFormMessage();

    private final TradeCancelErrorMessage tradeCancelErrorMessage = new TradeCancelErrorMessage();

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
     * @throws omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char tradeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (tradeMessageType) {
            case '5':
                tradeReportShortFormMessage.wrap(buffer, offset, end);
                return tradeReportShortFormMessage;
            case '6':
                tradeReportLongFormMessage.wrap(buffer, offset, end);
                return tradeReportLongFormMessage;
            case '7':
                tradeCancelErrorMessage.wrap(buffer, offset, end);
                return tradeCancelErrorMessage;
            default:
                return null;
        }
    }
}
