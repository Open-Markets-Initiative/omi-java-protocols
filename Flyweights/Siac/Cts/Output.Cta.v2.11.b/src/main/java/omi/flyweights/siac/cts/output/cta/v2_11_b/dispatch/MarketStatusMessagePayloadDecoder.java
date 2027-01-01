package omi.flyweights.siac.cts.output.cta.v2_11_b.dispatch;

import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.ApproximateAdjustedVolumeMarketCenterMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.ApproximateTradesAndTotalDollarValueMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.CrossingSessionSummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.FractionalApproximateAdjustedVolumeMarketCenterMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.MarketWideCircuitBreakerDeclineLevelStatusMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.MarketWideCircuitBreakerStatusMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Market Status Message Payload selects by Market Status Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MarketStatusMessagePayloadDecoder {

    private final MarketWideCircuitBreakerDeclineLevelStatusMessage marketWideCircuitBreakerDeclineLevelStatusMessage = new MarketWideCircuitBreakerDeclineLevelStatusMessage();

    private final MarketWideCircuitBreakerStatusMessage marketWideCircuitBreakerStatusMessage = new MarketWideCircuitBreakerStatusMessage();

    private final ApproximateAdjustedVolumeMarketCenterMessage approximateAdjustedVolumeMarketCenterMessage = new ApproximateAdjustedVolumeMarketCenterMessage();

    private final FractionalApproximateAdjustedVolumeMarketCenterMessage fractionalApproximateAdjustedVolumeMarketCenterMessage = new FractionalApproximateAdjustedVolumeMarketCenterMessage();

    private final ApproximateTradesAndTotalDollarValueMessage approximateTradesAndTotalDollarValueMessage = new ApproximateTradesAndTotalDollarValueMessage();

    private final CrossingSessionSummaryMessage crossingSessionSummaryMessage = new CrossingSessionSummaryMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MarketStatusMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param marketStatusMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.cts.output.cta.v2_11_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char marketStatusMessageType, DirectBuffer buffer, int offset, int end) {
        switch (marketStatusMessageType) {
            case 'K':
                marketWideCircuitBreakerDeclineLevelStatusMessage.wrap(buffer, offset, end);
                return marketWideCircuitBreakerDeclineLevelStatusMessage;
            case 'L':
                marketWideCircuitBreakerStatusMessage.wrap(buffer, offset, end);
                return marketWideCircuitBreakerStatusMessage;
            case 'N':
                approximateAdjustedVolumeMarketCenterMessage.wrap(buffer, offset, end);
                return approximateAdjustedVolumeMarketCenterMessage;
            case 'V':
                fractionalApproximateAdjustedVolumeMarketCenterMessage.wrap(buffer, offset, end);
                return fractionalApproximateAdjustedVolumeMarketCenterMessage;
            case 'O':
                approximateTradesAndTotalDollarValueMessage.wrap(buffer, offset, end);
                return approximateTradesAndTotalDollarValueMessage;
            case 'P':
                crossingSessionSummaryMessage.wrap(buffer, offset, end);
                return crossingSessionSummaryMessage;
            default:
                return null;
        }
    }
}
