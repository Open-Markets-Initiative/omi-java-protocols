package omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_1.dispatch;

import omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_1.messages.application.OrderCloseMessage;
import omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_1.messages.application.OrderMessage;
import omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_1.messages.application.SeriesUpdateMessage;
import omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_1.messages.application.SystemStateMessage;
import omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_1.messages.application.SystemTimeMessage;
import omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_1.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ApplicationMessageDataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SeriesUpdateMessage seriesUpdateMessage = new SeriesUpdateMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final UnderlyingTradingStatusNotificationMessage underlyingTradingStatusNotificationMessage = new UnderlyingTradingStatusNotificationMessage();

    private final OrderMessage orderMessage = new OrderMessage();

    private final OrderCloseMessage orderCloseMessage = new OrderCloseMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ApplicationMessageDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case '1':
                systemTimeMessage.wrap(buffer, offset, end);
                return systemTimeMessage;
            case 'P':
                seriesUpdateMessage.wrap(buffer, offset, end);
                return seriesUpdateMessage;
            case 'S':
                systemStateMessage.wrap(buffer, offset, end);
                return systemStateMessage;
            case 'H':
                underlyingTradingStatusNotificationMessage.wrap(buffer, offset, end);
                return underlyingTradingStatusNotificationMessage;
            case 'F':
                orderMessage.wrap(buffer, offset, end);
                return orderMessage;
            case 'x':
                orderCloseMessage.wrap(buffer, offset, end);
                return orderCloseMessage;
            default:
                return null;
        }
    }
}
