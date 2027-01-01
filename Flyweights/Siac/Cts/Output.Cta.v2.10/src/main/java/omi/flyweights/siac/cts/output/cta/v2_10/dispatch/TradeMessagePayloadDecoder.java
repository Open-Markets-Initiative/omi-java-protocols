package omi.flyweights.siac.cts.output.cta.v2_10.dispatch;

import omi.flyweights.siac.cts.output.cta.v2_10.messages.application.AuctionStatusMessage;
import omi.flyweights.siac.cts.output.cta.v2_10.messages.application.FractionalLongTradeMessage;
import omi.flyweights.siac.cts.output.cta.v2_10.messages.application.FractionalShortTradeMessage;
import omi.flyweights.siac.cts.output.cta.v2_10.messages.application.FractionalTradeCancelErrorMessage;
import omi.flyweights.siac.cts.output.cta.v2_10.messages.application.LongTradeMessage;
import omi.flyweights.siac.cts.output.cta.v2_10.messages.application.ShortTradeMessage;
import omi.flyweights.siac.cts.output.cta.v2_10.messages.application.TradeCancelErrorMessage;
import omi.flyweights.siac.cts.output.cta.v2_10.messages.application.TradingStatusMessage;
import omi.flyweights.siac.cts.output.cta.v2_10.types.Message;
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

    private final FractionalLongTradeMessage fractionalLongTradeMessage = new FractionalLongTradeMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final ShortTradeMessage shortTradeMessage = new ShortTradeMessage();

    private final FractionalShortTradeMessage fractionalShortTradeMessage = new FractionalShortTradeMessage();

    private final TradeCancelErrorMessage tradeCancelErrorMessage = new TradeCancelErrorMessage();

    private final FractionalTradeCancelErrorMessage fractionalTradeCancelErrorMessage = new FractionalTradeCancelErrorMessage();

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
     * @throws omi.flyweights.siac.cts.output.cta.v2_10.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char tradeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (tradeMessageType) {
            case 'A':
                auctionStatusMessage.wrap(buffer, offset, end);
                return auctionStatusMessage;
            case 'L':
                longTradeMessage.wrap(buffer, offset, end);
                return longTradeMessage;
            case 'R':
                fractionalLongTradeMessage.wrap(buffer, offset, end);
                return fractionalLongTradeMessage;
            case 'S':
                tradingStatusMessage.wrap(buffer, offset, end);
                return tradingStatusMessage;
            case 'T':
                shortTradeMessage.wrap(buffer, offset, end);
                return shortTradeMessage;
            case 'H':
                fractionalShortTradeMessage.wrap(buffer, offset, end);
                return fractionalShortTradeMessage;
            case 'X':
                tradeCancelErrorMessage.wrap(buffer, offset, end);
                return tradeCancelErrorMessage;
            case 'E':
                fractionalTradeCancelErrorMessage.wrap(buffer, offset, end);
                return fractionalTradeCancelErrorMessage;
            default:
                return null;
        }
    }
}
