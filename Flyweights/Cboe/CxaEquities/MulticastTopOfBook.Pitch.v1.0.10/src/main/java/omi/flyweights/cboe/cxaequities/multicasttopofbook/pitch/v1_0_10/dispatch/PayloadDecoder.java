package omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.dispatch;

import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application.AuctionUpdateMessage;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application.CalculatedValueMessage;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application.EndOfSessionMessage;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application.SingleSideUpdateMessage;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application.TopTradeMessage;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application.TwoSideUpdateMessage;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application.UnitClearMessage;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final UnitClearMessage unitClearMessage = new UnitClearMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final SingleSideUpdateMessage singleSideUpdateMessage = new SingleSideUpdateMessage();

    private final TwoSideUpdateMessage twoSideUpdateMessage = new TwoSideUpdateMessage();

    private final TopTradeMessage topTradeMessage = new TopTradeMessage();

    private final CalculatedValueMessage calculatedValueMessage = new CalculatedValueMessage();

    private final EndOfSessionMessage endOfSessionMessage = new EndOfSessionMessage();

    private final AuctionUpdateMessage auctionUpdateMessage = new AuctionUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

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
     * @throws omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 151L) {
            unitClearMessage.wrap(buffer, offset, end);
            return unitClearMessage;
        }
        if (messageType == 59L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 228L) {
            singleSideUpdateMessage.wrap(buffer, offset, end);
            return singleSideUpdateMessage;
        }
        if (messageType == 229L) {
            twoSideUpdateMessage.wrap(buffer, offset, end);
            return twoSideUpdateMessage;
        }
        if (messageType == 230L) {
            topTradeMessage.wrap(buffer, offset, end);
            return topTradeMessage;
        }
        if (messageType == 227L) {
            calculatedValueMessage.wrap(buffer, offset, end);
            return calculatedValueMessage;
        }
        if (messageType == 45L) {
            endOfSessionMessage.wrap(buffer, offset, end);
            return endOfSessionMessage;
        }
        if (messageType == 149L) {
            auctionUpdateMessage.wrap(buffer, offset, end);
            return auctionUpdateMessage;
        }
        if (messageType == 150L) {
            auctionSummaryMessage.wrap(buffer, offset, end);
            return auctionSummaryMessage;
        }
        return null;
    }
}
