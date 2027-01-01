package omi.flyweights.siac.cts.output.cta.v1_91.dispatch;

import omi.flyweights.siac.cts.output.cta.v1_91.messages.application.AuctionStatusMessage;
import omi.flyweights.siac.cts.output.cta.v1_91.messages.application.LongTradeMessage;
import omi.flyweights.siac.cts.output.cta.v1_91.messages.application.ShortTradeMessage;
import omi.flyweights.siac.cts.output.cta.v1_91.messages.application.TradeCancelErrorMessage;
import omi.flyweights.siac.cts.output.cta.v1_91.messages.application.TradingStatusMessage;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Trade Message Payload selects by Trade Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class TradeMessagePayloadDecoder {

    private final AuctionStatusMessage auctionStatusMessage = new AuctionStatusMessage();

    private final LongTradeMessage longTradeMessage = new LongTradeMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final ShortTradeMessage shortTradeMessage = new ShortTradeMessage();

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
     * @throws omi.flyweights.siac.cts.output.cta.v1_91.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char tradeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (tradeMessageType) {
            case 'A':
                auctionStatusMessage.wrap(buffer, offset, end);
                return auctionStatusMessage;
            case 'L':
                longTradeMessage.wrap(buffer, offset, end);
                return longTradeMessage;
            case 'S':
                tradingStatusMessage.wrap(buffer, offset, end);
                return tradingStatusMessage;
            case 'T':
                shortTradeMessage.wrap(buffer, offset, end);
                return shortTradeMessage;
            case 'X':
                tradeCancelErrorMessage.wrap(buffer, offset, end);
                return tradeCancelErrorMessage;
            default:
                return null;
        }
    }
}
