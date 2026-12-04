package omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.dispatch;

import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.messages.application.EquityQuoteMessage;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.messages.application.StockStatusMessage;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.messages.application.SymbolStatusMessage;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.messages.application.TradeCancelledMessage;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.messages.application.TradeMessage;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Business Message selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class BusinessMessageDecoder {

    private final SymbolStatusMessage symbolStatusMessage = new SymbolStatusMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeCancelledMessage tradeCancelledMessage = new TradeCancelledMessage();

    private final StockStatusMessage stockStatusMessage = new StockStatusMessage();

    private final EquityQuoteMessage equityQuoteMessage = new EquityQuoteMessage();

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
     * @throws omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char msgType, DirectBuffer buffer, int offset, int end) {
        switch (msgType) {
            case 'J':
                symbolStatusMessage.wrap(buffer, offset, end);
                return symbolStatusMessage;
            case 's':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 't':
                tradeCancelledMessage.wrap(buffer, offset, end);
                return tradeCancelledMessage;
            case 'v':
                stockStatusMessage.wrap(buffer, offset, end);
                return stockStatusMessage;
            case 'w':
                equityQuoteMessage.wrap(buffer, offset, end);
                return equityQuoteMessage;
            default:
                return null;
        }
    }
}
