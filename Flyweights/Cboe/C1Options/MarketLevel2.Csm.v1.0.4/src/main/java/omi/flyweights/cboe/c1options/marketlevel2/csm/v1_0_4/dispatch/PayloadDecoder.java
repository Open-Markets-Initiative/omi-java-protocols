package omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.dispatch;

import omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.messages.application.SecurityDefinitionMessage;
import omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.messages.application.SecurityStatusMessage;
import omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecurityDefinitionMessage securityDefinitionMessage = new SecurityDefinitionMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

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
     * @throws omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 13L) {
            securityDefinitionMessage.wrap(buffer, offset, end);
            return securityDefinitionMessage;
        }
        if (templateId == 19L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        return null;
    }
}
