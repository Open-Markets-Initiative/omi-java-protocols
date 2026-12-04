package omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.messages.application.BenchmarkTradeMessage;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.messages.application.DepthAtBestPricesMessage;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.messages.application.LastQuoteMessage;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.messages.application.PriceLeaderboardMessage;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.messages.application.TradingSniperMessage;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LastQuoteMessage lastQuoteMessage = new LastQuoteMessage();

    private final BenchmarkTradeMessage benchmarkTradeMessage = new BenchmarkTradeMessage();

    private final PriceLeaderboardMessage priceLeaderboardMessage = new PriceLeaderboardMessage();

    private final TradingSniperMessage tradingSniperMessage = new TradingSniperMessage();

    private final DepthAtBestPricesMessage depthAtBestPricesMessage = new DepthAtBestPricesMessage();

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
     * @throws omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 109L) {
            lastQuoteMessage.wrap(buffer, offset, end);
            return lastQuoteMessage;
        }
        if (messageType == 58L) {
            benchmarkTradeMessage.wrap(buffer, offset, end);
            return benchmarkTradeMessage;
        }
        if (messageType == 64L) {
            priceLeaderboardMessage.wrap(buffer, offset, end);
            return priceLeaderboardMessage;
        }
        if (messageType == 60L) {
            tradingSniperMessage.wrap(buffer, offset, end);
            return tradingSniperMessage;
        }
        if (messageType == 94L) {
            depthAtBestPricesMessage.wrap(buffer, offset, end);
            return depthAtBestPricesMessage;
        }
        return null;
    }
}
