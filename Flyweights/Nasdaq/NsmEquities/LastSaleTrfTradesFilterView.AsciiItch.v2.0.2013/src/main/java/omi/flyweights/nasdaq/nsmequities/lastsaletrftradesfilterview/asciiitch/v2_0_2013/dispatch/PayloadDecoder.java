package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v2_0_2013.dispatch;

import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v2_0_2013.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v2_0_2013.messages.application.TradeCancelErrorMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v2_0_2013.messages.application.TradeCorrectionMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v2_0_2013.messages.application.TradeReportMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v2_0_2013.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

    private final TradeCancelErrorMessage tradeCancelErrorMessage = new TradeCancelErrorMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v2_0_2013.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'T':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
            case 'X':
                tradeCancelErrorMessage.wrap(buffer, offset, end);
                return tradeCancelErrorMessage;
            case 'C':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            default:
                return null;
        }
    }
}
