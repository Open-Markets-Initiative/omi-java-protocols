package omi.flyweights.nasdaq.utp.input.utp.v4_0_b.dispatch;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.AsOfTradeReportMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.FractionalAsOfTradeReportMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.FractionalRegularTradeReportMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.FractionalTradeCancelErrorMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.FractionalTradeCorrectionMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.RegularTradeReportMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.TradeCancelErrorMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.TradeCorrectionMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Inbound Trade Messages Message Payload selects by Inbound Trade Messages Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class InboundTradeMessagesMessageInboundTradeMessagesMessagePayloadDecoder {

    private final RegularTradeReportMessage regularTradeReportMessage = new RegularTradeReportMessage();

    private final TradeCancelErrorMessage tradeCancelErrorMessage = new TradeCancelErrorMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final AsOfTradeReportMessage asOfTradeReportMessage = new AsOfTradeReportMessage();

    private final FractionalRegularTradeReportMessage fractionalRegularTradeReportMessage = new FractionalRegularTradeReportMessage();

    private final FractionalTradeCancelErrorMessage fractionalTradeCancelErrorMessage = new FractionalTradeCancelErrorMessage();

    private final FractionalTradeCorrectionMessage fractionalTradeCorrectionMessage = new FractionalTradeCorrectionMessage();

    private final FractionalAsOfTradeReportMessage fractionalAsOfTradeReportMessage = new FractionalAsOfTradeReportMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public InboundTradeMessagesMessageInboundTradeMessagesMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param inboundTradeMessagesMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char inboundTradeMessagesMessageType, DirectBuffer buffer, int offset, int end) {
        switch (inboundTradeMessagesMessageType) {
            case 'E':
                regularTradeReportMessage.wrap(buffer, offset, end);
                return regularTradeReportMessage;
            case 'I':
                tradeCancelErrorMessage.wrap(buffer, offset, end);
                return tradeCancelErrorMessage;
            case 'J':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            case 'H':
                asOfTradeReportMessage.wrap(buffer, offset, end);
                return asOfTradeReportMessage;
            case 'K':
                fractionalRegularTradeReportMessage.wrap(buffer, offset, end);
                return fractionalRegularTradeReportMessage;
            case 'O':
                fractionalTradeCancelErrorMessage.wrap(buffer, offset, end);
                return fractionalTradeCancelErrorMessage;
            case 'P':
                fractionalTradeCorrectionMessage.wrap(buffer, offset, end);
                return fractionalTradeCorrectionMessage;
            case 'Q':
                fractionalAsOfTradeReportMessage.wrap(buffer, offset, end);
                return fractionalAsOfTradeReportMessage;
            default:
                return null;
        }
    }
}
