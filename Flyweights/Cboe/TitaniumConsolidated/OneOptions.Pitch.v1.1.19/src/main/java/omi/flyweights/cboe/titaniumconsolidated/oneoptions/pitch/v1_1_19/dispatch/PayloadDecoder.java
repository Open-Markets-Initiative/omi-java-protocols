package omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.dispatch;

import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.messages.application.BestQuoteUpdateMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.messages.application.CboeMarketStatusMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.messages.application.LongSymbolSummaryMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.messages.application.ShortSymbolSummaryMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.messages.application.TradeMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final ShortSymbolSummaryMessage shortSymbolSummaryMessage = new ShortSymbolSummaryMessage();

    private final LongSymbolSummaryMessage longSymbolSummaryMessage = new LongSymbolSummaryMessage();

    private final BestQuoteUpdateMessage bestQuoteUpdateMessage = new BestQuoteUpdateMessage();

    private final CboeMarketStatusMessage cboeMarketStatusMessage = new CboeMarketStatusMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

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
     * @throws omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 164L) {
            shortSymbolSummaryMessage.wrap(buffer, offset, end);
            return shortSymbolSummaryMessage;
        }
        if (messageType == 163L) {
            longSymbolSummaryMessage.wrap(buffer, offset, end);
            return longSymbolSummaryMessage;
        }
        if (messageType == 165L) {
            bestQuoteUpdateMessage.wrap(buffer, offset, end);
            return bestQuoteUpdateMessage;
        }
        if (messageType == 166L) {
            cboeMarketStatusMessage.wrap(buffer, offset, end);
            return cboeMarketStatusMessage;
        }
        if (messageType == 169L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 170L) {
            tradeBreakMessage.wrap(buffer, offset, end);
            return tradeBreakMessage;
        }
        if (messageType == 171L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        return null;
    }
}
