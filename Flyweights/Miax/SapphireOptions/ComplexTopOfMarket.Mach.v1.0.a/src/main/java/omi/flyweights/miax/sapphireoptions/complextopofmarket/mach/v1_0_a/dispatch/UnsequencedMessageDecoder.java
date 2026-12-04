package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.dispatch;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.application.EndOfRefreshNotificationMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.application.RefreshRequestMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Unsequenced Message selects by Unsequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class UnsequencedMessageDecoder {

    private final RefreshRequestMessage refreshRequestMessage = new RefreshRequestMessage();

    private final EndOfRefreshNotificationMessage endOfRefreshNotificationMessage = new EndOfRefreshNotificationMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public UnsequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param unsequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char unsequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (unsequencedMessageType) {
            case 'R':
                refreshRequestMessage.wrap(buffer, offset, end);
                return refreshRequestMessage;
            case 'E':
                endOfRefreshNotificationMessage.wrap(buffer, offset, end);
                return endOfRefreshNotificationMessage;
            default:
                return null;
        }
    }
}
