package omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.dispatch;

import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.messages.application.AuctionSummaryMessage;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.messages.application.PriceUpdateMessage;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.messages.application.TradeFullInformationMessage;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.messages.application.TradePublicationMessage;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.messages.application.VwapClosingPriceMessage;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TradeFullInformationMessage tradeFullInformationMessage = new TradeFullInformationMessage();

    private final PriceUpdateMessage priceUpdateMessage = new PriceUpdateMessage();

    private final TradePublicationMessage tradePublicationMessage = new TradePublicationMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

    private final VwapClosingPriceMessage vwapClosingPriceMessage = new VwapClosingPriceMessage();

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
     * @throws omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 240L) {
            tradeFullInformationMessage.wrap(buffer, offset, end);
            return tradeFullInformationMessage;
        }
        if (messageType == 241L) {
            priceUpdateMessage.wrap(buffer, offset, end);
            return priceUpdateMessage;
        }
        if (messageType == 243L) {
            tradePublicationMessage.wrap(buffer, offset, end);
            return tradePublicationMessage;
        }
        if (messageType == 245L) {
            auctionSummaryMessage.wrap(buffer, offset, end);
            return auctionSummaryMessage;
        }
        if (messageType == 247L) {
            vwapClosingPriceMessage.wrap(buffer, offset, end);
            return vwapClosingPriceMessage;
        }
        return null;
    }
}
