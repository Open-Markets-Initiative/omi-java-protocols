package omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.messages.application.CapitalTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.messages.application.EventsSystemMessage;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.messages.application.PublicOfferingsMessage;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.messages.application.RegistryOperationsMessage;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.messages.application.TradeCancellationMessage;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.types.Message;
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

    private final CapitalTradesMessage capitalTradesMessage = new CapitalTradesMessage();

    private final RegistryOperationsMessage registryOperationsMessage = new RegistryOperationsMessage();

    private final PublicOfferingsMessage publicOfferingsMessage = new PublicOfferingsMessage();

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
     * @throws omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 80L) {
            capitalTradesMessage.wrap(buffer, offset, end);
            return capitalTradesMessage;
        }
        if (messageType == 90L) {
            registryOperationsMessage.wrap(buffer, offset, end);
            return registryOperationsMessage;
        }
        if (messageType == 66L) {
            publicOfferingsMessage.wrap(buffer, offset, end);
            return publicOfferingsMessage;
        }
        return null;
    }
}
