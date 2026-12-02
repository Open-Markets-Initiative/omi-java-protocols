package omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.dispatch;

import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.messages.application.LogoutMessage;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.messages.application.MassCancelAcknowledgmentMessage;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageDecoder {

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final MassCancelAcknowledgmentMessage massCancelAcknowledgmentMessage = new MassCancelAcknowledgmentMessage();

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
     * @throws omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 8L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (messageType == 54L) {
            massCancelAcknowledgmentMessage.wrap(buffer, offset, end);
            return massCancelAcknowledgmentMessage;
        }
        return null;
    }
}
