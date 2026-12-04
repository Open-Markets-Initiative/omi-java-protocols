package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.dispatch;

import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.messages.application.RiskNotificationMessage;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.messages.application.SystemState;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.messages.application.TradeMessage;
import omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemState systemState = new SystemState();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final RiskNotificationMessage riskNotificationMessage = new RiskNotificationMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemState.wrap(buffer, offset, end);
                return systemState;
            case 'T':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'R':
                riskNotificationMessage.wrap(buffer, offset, end);
                return riskNotificationMessage;
            default:
                return null;
        }
    }
}
