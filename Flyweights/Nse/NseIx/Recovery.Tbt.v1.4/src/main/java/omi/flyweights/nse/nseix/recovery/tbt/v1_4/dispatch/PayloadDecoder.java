package omi.flyweights.nse.nseix.recovery.tbt.v1_4.dispatch;

import omi.flyweights.nse.nseix.recovery.tbt.v1_4.messages.application.HeartbeatMessage;
import omi.flyweights.nse.nseix.recovery.tbt.v1_4.messages.application.IndicativePriceAndQuantityMessage;
import omi.flyweights.nse.nseix.recovery.tbt.v1_4.messages.application.MarketStatusMessage;
import omi.flyweights.nse.nseix.recovery.tbt.v1_4.messages.application.TickDataRecoveryResponseMessage;
import omi.flyweights.nse.nseix.recovery.tbt.v1_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final MarketStatusMessage marketStatusMessage = new MarketStatusMessage();

    private final IndicativePriceAndQuantityMessage indicativePriceAndQuantityMessage = new IndicativePriceAndQuantityMessage();

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

    private final TickDataRecoveryResponseMessage tickDataRecoveryResponseMessage = new TickDataRecoveryResponseMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nse.nseix.recovery.tbt.v1_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                marketStatusMessage.wrap(buffer, offset, end);
                return marketStatusMessage;
            case 'P':
                indicativePriceAndQuantityMessage.wrap(buffer, offset, end);
                return indicativePriceAndQuantityMessage;
            case 'Z':
                heartbeatMessage.wrap(buffer, offset, end);
                return heartbeatMessage;
            case 'Y':
                tickDataRecoveryResponseMessage.wrap(buffer, offset, end);
                return tickDataRecoveryResponseMessage;
            default:
                return null;
        }
    }
}
