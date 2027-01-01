package omi.flyweights.finra.trace.spds.dfi.v2_1.dispatch;

import omi.flyweights.finra.trace.spds.dfi.v2_1.messages.application.MbsTradeCancelMessage;
import omi.flyweights.finra.trace.spds.dfi.v2_1.messages.application.MbsTradeReportMessage;
import omi.flyweights.finra.trace.spds.dfi.v2_1.messages.application.TradeCancelMessage;
import omi.flyweights.finra.trace.spds.dfi.v2_1.messages.application.TradeReportMessage;
import omi.flyweights.finra.trace.spds.dfi.v2_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Trade Message Payload selects by Trade Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class TradeMessagePayloadDecoder {

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

    private final MbsTradeReportMessage mbsTradeReportMessage = new MbsTradeReportMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    private final MbsTradeCancelMessage mbsTradeCancelMessage = new MbsTradeCancelMessage();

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
     * @throws omi.flyweights.finra.trace.spds.dfi.v2_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char tradeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (tradeMessageType) {
            case 'M':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
            case 'P':
                mbsTradeReportMessage.wrap(buffer, offset, end);
                return mbsTradeReportMessage;
            case 'N':
                tradeCancelMessage.wrap(buffer, offset, end);
                return tradeCancelMessage;
            case 'Q':
                mbsTradeCancelMessage.wrap(buffer, offset, end);
                return mbsTradeCancelMessage;
            default:
                return null;
        }
    }
}
