package omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.dispatch;

import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.messages.application.BestBidAskStreamEventMessage;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.messages.application.DepthDiffStreamEventMessage;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.messages.application.DepthSnapshotStreamEventMessage;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final BestBidAskStreamEventMessage bestBidAskStreamEventMessage = new BestBidAskStreamEventMessage();

    private final DepthSnapshotStreamEventMessage depthSnapshotStreamEventMessage = new DepthSnapshotStreamEventMessage();

    private final DepthDiffStreamEventMessage depthDiffStreamEventMessage = new DepthDiffStreamEventMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10001L) {
            bestBidAskStreamEventMessage.wrap(buffer, offset, end);
            return bestBidAskStreamEventMessage;
        }
        if (templateId == 10002L) {
            depthSnapshotStreamEventMessage.wrap(buffer, offset, end);
            return depthSnapshotStreamEventMessage;
        }
        if (templateId == 10003L) {
            depthDiffStreamEventMessage.wrap(buffer, offset, end);
            return depthDiffStreamEventMessage;
        }
        return null;
    }
}
