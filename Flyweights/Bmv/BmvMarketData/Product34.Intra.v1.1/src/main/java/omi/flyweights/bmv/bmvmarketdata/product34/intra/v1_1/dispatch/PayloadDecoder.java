package omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.messages.application.BenchmarkTradeMessage;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.messages.application.BigPictureMessage;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.messages.application.HourTrackerMessage;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.messages.application.MessageRatioMessage;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final BigPictureMessage bigPictureMessage = new BigPictureMessage();

    private final BenchmarkTradeMessage benchmarkTradeMessage = new BenchmarkTradeMessage();

    private final HourTrackerMessage hourTrackerMessage = new HourTrackerMessage();

    private final MessageRatioMessage messageRatioMessage = new MessageRatioMessage();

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
     * @throws omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 39L) {
            bigPictureMessage.wrap(buffer, offset, end);
            return bigPictureMessage;
        }
        if (messageType == 58L) {
            benchmarkTradeMessage.wrap(buffer, offset, end);
            return benchmarkTradeMessage;
        }
        if (messageType == 47L) {
            hourTrackerMessage.wrap(buffer, offset, end);
            return hourTrackerMessage;
        }
        if (messageType == 125L) {
            messageRatioMessage.wrap(buffer, offset, end);
            return messageRatioMessage;
        }
        return null;
    }
}
