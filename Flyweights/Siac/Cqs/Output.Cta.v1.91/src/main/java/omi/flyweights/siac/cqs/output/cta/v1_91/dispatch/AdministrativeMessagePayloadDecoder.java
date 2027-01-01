package omi.flyweights.siac.cqs.output.cta.v1_91.dispatch;

import omi.flyweights.siac.cqs.output.cta.v1_91.messages.application.AdministrativeUnformattedMessage;
import omi.flyweights.siac.cqs.output.cta.v1_91.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Administrative Message Payload selects by Administrative Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class AdministrativeMessagePayloadDecoder {

    private final AdministrativeUnformattedMessage administrativeUnformattedMessage = new AdministrativeUnformattedMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public AdministrativeMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param administrativeMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.cqs.output.cta.v1_91.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char administrativeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (administrativeMessageType) {
            case 'H':
                administrativeUnformattedMessage.wrap(buffer, offset, end);
                return administrativeUnformattedMessage;
            default:
                return null;
        }
    }
}
