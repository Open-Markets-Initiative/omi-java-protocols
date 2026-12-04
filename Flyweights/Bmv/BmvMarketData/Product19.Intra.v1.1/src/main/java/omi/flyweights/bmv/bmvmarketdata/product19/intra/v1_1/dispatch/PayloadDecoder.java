package omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.DepthMessage;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.DerivativesMarketTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.EventsSystemMessage;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.OpenInterestMessage;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.StatisticsOfInstrumentsMessage;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.StatusChangesMessage;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.TradeCancellationMessage;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.WeightedAveragePriceSettlementPricesMessage;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final EventsSystemMessage eventsSystemMessage = new EventsSystemMessage();

    private final TradeCancellationMessage tradeCancellationMessage = new TradeCancellationMessage();

    private final StatusChangesMessage statusChangesMessage = new StatusChangesMessage();

    private final WeightedAveragePriceSettlementPricesMessage weightedAveragePriceSettlementPricesMessage = new WeightedAveragePriceSettlementPricesMessage();

    private final DepthMessage depthMessage = new DepthMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final DerivativesMarketTradesMessage derivativesMarketTradesMessage = new DerivativesMarketTradesMessage();

    private final StatisticsOfInstrumentsMessage statisticsOfInstrumentsMessage = new StatisticsOfInstrumentsMessage();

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
     * @throws omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 83L) {
            eventsSystemMessage.wrap(buffer, offset, end);
            return eventsSystemMessage;
        }
        if (messageType == 72L) {
            tradeCancellationMessage.wrap(buffer, offset, end);
            return tradeCancellationMessage;
        }
        if (messageType == 52L) {
            statusChangesMessage.wrap(buffer, offset, end);
            return statusChangesMessage;
        }
        if (messageType == 77L) {
            weightedAveragePriceSettlementPricesMessage.wrap(buffer, offset, end);
            return weightedAveragePriceSettlementPricesMessage;
        }
        if (messageType == 49L) {
            depthMessage.wrap(buffer, offset, end);
            return depthMessage;
        }
        if (messageType == 73L) {
            openInterestMessage.wrap(buffer, offset, end);
            return openInterestMessage;
        }
        if (messageType == 81L) {
            derivativesMarketTradesMessage.wrap(buffer, offset, end);
            return derivativesMarketTradesMessage;
        }
        if (messageType == 82L) {
            statisticsOfInstrumentsMessage.wrap(buffer, offset, end);
            return statisticsOfInstrumentsMessage;
        }
        return null;
    }
}
