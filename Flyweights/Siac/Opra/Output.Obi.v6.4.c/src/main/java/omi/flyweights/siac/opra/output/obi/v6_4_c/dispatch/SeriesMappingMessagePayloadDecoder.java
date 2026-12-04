package omi.flyweights.siac.opra.output.obi.v6_4_c.dispatch;

import omi.flyweights.siac.opra.output.obi.v6_4_c.messages.application.SeriesMappingMessage;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Series Mapping Message Payload selects by Series Mapping Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SeriesMappingMessagePayloadDecoder {

    private final SeriesMappingMessage seriesMappingMessage = new SeriesMappingMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SeriesMappingMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param seriesMappingMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.opra.output.obi.v6_4_c.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char seriesMappingMessageType, DirectBuffer buffer, int offset, int end) {
        switch (seriesMappingMessageType) {
            case ' ':
                seriesMappingMessage.wrap(buffer, offset, end);
                return seriesMappingMessage;
            default:
                return null;
        }
    }
}
