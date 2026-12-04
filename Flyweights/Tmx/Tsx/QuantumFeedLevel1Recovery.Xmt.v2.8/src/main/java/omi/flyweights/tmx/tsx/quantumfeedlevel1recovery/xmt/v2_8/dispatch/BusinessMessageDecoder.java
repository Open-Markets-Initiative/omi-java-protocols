package omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.dispatch;

import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.messages.application.MocImbalanceMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.messages.application.QuoteMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.messages.application.StockStatusMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.messages.application.SymbolStatusMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.messages.application.TradeCancelledMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.messages.application.TradeReportMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Business Message selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class BusinessMessageDecoder {

    private final SymbolStatusMessage symbolStatusMessage = new SymbolStatusMessage();

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

    private final TradeCancelledMessage tradeCancelledMessage = new TradeCancelledMessage();

    private final MocImbalanceMessage mocImbalanceMessage = new MocImbalanceMessage();

    private final StockStatusMessage stockStatusMessage = new StockStatusMessage();

    private final QuoteMessage quoteMessage = new QuoteMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public BusinessMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char msgType, DirectBuffer buffer, int offset, int end) {
        switch (msgType) {
            case 'J':
                symbolStatusMessage.wrap(buffer, offset, end);
                return symbolStatusMessage;
            case 's':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
            case 't':
                tradeCancelledMessage.wrap(buffer, offset, end);
                return tradeCancelledMessage;
            case 'u':
                mocImbalanceMessage.wrap(buffer, offset, end);
                return mocImbalanceMessage;
            case 'v':
                stockStatusMessage.wrap(buffer, offset, end);
                return stockStatusMessage;
            case 'w':
                quoteMessage.wrap(buffer, offset, end);
                return quoteMessage;
            default:
                return null;
        }
    }
}
