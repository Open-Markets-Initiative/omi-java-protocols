package omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.dispatch;

import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.messages.application.ComplexOrderMessage;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.messages.application.ComplexStrategyDefinitionUpdateMessage;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.messages.application.OrderCloseMessage;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.messages.application.SeriesUpdateMessage;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.messages.application.SimpleOrderMessage;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.messages.application.SystemStateMessage;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.messages.application.SystemTimeMessage;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.types.Message;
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

    private final SimpleOrderMessage simpleOrderMessage = new SimpleOrderMessage();

    private final ComplexStrategyDefinitionUpdateMessage complexStrategyDefinitionUpdateMessage = new ComplexStrategyDefinitionUpdateMessage();

    private final ComplexOrderMessage complexOrderMessage = new ComplexOrderMessage();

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
     * @throws omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.types.DecodeException when the bytes are too few for the message selected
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
                simpleOrderMessage.wrap(buffer, offset, end);
                return simpleOrderMessage;
            case 'C':
                complexStrategyDefinitionUpdateMessage.wrap(buffer, offset, end);
                return complexStrategyDefinitionUpdateMessage;
            case 'R':
                complexOrderMessage.wrap(buffer, offset, end);
                return complexOrderMessage;
            case 'x':
                orderCloseMessage.wrap(buffer, offset, end);
                return orderCloseMessage;
            default:
                return null;
        }
    }
}
