package omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_10.dispatch;

import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_10.messages.application.CboeMarketStatusMessage;
import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_10.messages.application.ClearQuoteMessage;
import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_10.messages.application.RpiMessage;
import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_10.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_10.messages.application.TradeMessage;
import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_10.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_10.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final ClearQuoteMessage clearQuoteMessage = new ClearQuoteMessage();

    private final CboeMarketStatusMessage cboeMarketStatusMessage = new CboeMarketStatusMessage();

    private final RpiMessage rpiMessage = new RpiMessage();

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
     * @throws omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_10.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 162L) {
            clearQuoteMessage.wrap(buffer, offset, end);
            return clearQuoteMessage;
        }
        if (messageType == 166L) {
            cboeMarketStatusMessage.wrap(buffer, offset, end);
            return cboeMarketStatusMessage;
        }
        if (messageType == 168L) {
            rpiMessage.wrap(buffer, offset, end);
            return rpiMessage;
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
