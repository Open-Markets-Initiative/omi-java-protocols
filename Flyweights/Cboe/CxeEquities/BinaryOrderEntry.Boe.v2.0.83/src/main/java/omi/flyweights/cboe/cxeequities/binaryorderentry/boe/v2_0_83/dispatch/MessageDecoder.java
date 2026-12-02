package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.dispatch;

import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.LogoutMessage;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.MassCancelAcknowledgmentV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.PurgeRejectedV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageDecoder {

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final PurgeRejectedV2Message purgeRejectedV2Message = new PurgeRejectedV2Message();

    private final MassCancelAcknowledgmentV2Message massCancelAcknowledgmentV2Message = new MassCancelAcknowledgmentV2Message();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 8L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (messageType == 72L) {
            purgeRejectedV2Message.wrap(buffer, offset, end);
            return purgeRejectedV2Message;
        }
        if (messageType == 54L) {
            massCancelAcknowledgmentV2Message.wrap(buffer, offset, end);
            return massCancelAcknowledgmentV2Message;
        }
        return null;
    }
}
