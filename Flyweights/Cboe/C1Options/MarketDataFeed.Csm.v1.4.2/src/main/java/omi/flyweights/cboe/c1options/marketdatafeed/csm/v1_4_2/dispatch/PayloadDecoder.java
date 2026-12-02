package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.dispatch;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.MarketDataControlMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final MarketDataControlMessage marketDataControlMessage = new MarketDataControlMessage();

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
     * @throws omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 25L) {
            marketDataControlMessage.wrap(buffer, offset, end);
            return marketDataControlMessage;
        }
        return null;
    }
}
