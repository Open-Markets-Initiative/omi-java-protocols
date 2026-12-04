package omi.flyweights.omi.sbe.example.sbe.v1.dispatch;

import omi.flyweights.omi.sbe.example.sbe.v1.messages.application.BoatMessage;
import omi.flyweights.omi.sbe.example.sbe.v1.messages.application.DroneMessage;
import omi.flyweights.omi.sbe.example.sbe.v1.messages.application.OpraNbboQuoteMessage;
import omi.flyweights.omi.sbe.example.sbe.v1.messages.application.Sleigh2Message;
import omi.flyweights.omi.sbe.example.sbe.v1.messages.application.SleighMessage;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final BoatMessage boatMessage = new BoatMessage();

    private final SleighMessage sleighMessage = new SleighMessage();

    private final Sleigh2Message sleigh2Message = new Sleigh2Message();

    private final DroneMessage droneMessage = new DroneMessage();

    private final OpraNbboQuoteMessage opraNbboQuoteMessage = new OpraNbboQuoteMessage();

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
     * @throws omi.flyweights.omi.sbe.example.sbe.v1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 3L) {
            boatMessage.wrap(buffer, offset, end);
            return boatMessage;
        }
        if (templateId == 10L) {
            sleighMessage.wrap(buffer, offset, end);
            return sleighMessage;
        }
        if (templateId == 11L) {
            sleigh2Message.wrap(buffer, offset, end);
            return sleigh2Message;
        }
        if (templateId == 15L) {
            droneMessage.wrap(buffer, offset, end);
            return droneMessage;
        }
        if (templateId == 16L) {
            opraNbboQuoteMessage.wrap(buffer, offset, end);
            return opraNbboQuoteMessage;
        }
        return null;
    }
}
