package omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.dispatch;

import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.messages.application.IndicativeTradePriceMessage;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.messages.application.MarketDataOrderMessage;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.messages.application.MarketDataTradeMessage;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.messages.application.MarketStateProductMessage;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.messages.application.RefreshCompleteMessage;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.messages.application.SequenceResetMessage;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceResetMessage sequenceResetMessage = new SequenceResetMessage();

    private final MarketStateProductMessage marketStateProductMessage = new MarketStateProductMessage();

    private final MarketDataOrderMessage marketDataOrderMessage = new MarketDataOrderMessage();

    private final IndicativeTradePriceMessage indicativeTradePriceMessage = new IndicativeTradePriceMessage();

    private final MarketDataTradeMessage marketDataTradeMessage = new MarketDataTradeMessage();

    private final RefreshCompleteMessage refreshCompleteMessage = new RefreshCompleteMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 100L) {
            sequenceResetMessage.wrap(buffer, offset, end);
            return sequenceResetMessage;
        }
        if (msgType == 310L) {
            marketStateProductMessage.wrap(buffer, offset, end);
            return marketStateProductMessage;
        }
        if (msgType == 328L) {
            marketDataOrderMessage.wrap(buffer, offset, end);
            return marketDataOrderMessage;
        }
        if (msgType == 340L) {
            indicativeTradePriceMessage.wrap(buffer, offset, end);
            return indicativeTradePriceMessage;
        }
        if (msgType == 341L) {
            marketDataTradeMessage.wrap(buffer, offset, end);
            return marketDataTradeMessage;
        }
        if (msgType == 203L) {
            refreshCompleteMessage.wrap(buffer, offset, end);
            return refreshCompleteMessage;
        }
        return null;
    }
}
