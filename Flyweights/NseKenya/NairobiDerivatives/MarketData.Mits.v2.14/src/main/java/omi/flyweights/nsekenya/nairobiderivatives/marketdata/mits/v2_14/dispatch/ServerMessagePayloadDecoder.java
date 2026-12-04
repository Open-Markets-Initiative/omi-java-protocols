package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.dispatch;

import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.BusinessMessageRejectMessage;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.ExchangeAnnouncementsMessage;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.NotificationOfFailureMessage;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message Payload selects by Server Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerMessagePayloadDecoder {

    private final ExchangeAnnouncementsMessage exchangeAnnouncementsMessage = new ExchangeAnnouncementsMessage();

    private final NotificationOfFailureMessage notificationOfFailureMessage = new NotificationOfFailureMessage();

    private final BusinessMessageRejectMessage businessMessageRejectMessage = new BusinessMessageRejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param serverMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long serverMessageType, DirectBuffer buffer, int offset, int end) {
        if (serverMessageType == 125L) {
            exchangeAnnouncementsMessage.wrap(buffer, offset, end);
            return exchangeAnnouncementsMessage;
        }
        if (serverMessageType == 127L) {
            notificationOfFailureMessage.wrap(buffer, offset, end);
            return notificationOfFailureMessage;
        }
        if (serverMessageType == 132L) {
            businessMessageRejectMessage.wrap(buffer, offset, end);
            return businessMessageRejectMessage;
        }
        return null;
    }
}
