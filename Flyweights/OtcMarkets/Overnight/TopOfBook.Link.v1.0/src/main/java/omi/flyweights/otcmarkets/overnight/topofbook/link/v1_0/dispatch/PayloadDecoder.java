package omi.flyweights.otcmarkets.overnight.topofbook.link.v1_0.dispatch;

import omi.flyweights.otcmarkets.overnight.topofbook.link.v1_0.messages.application.EndOfSpinMessage;
import omi.flyweights.otcmarkets.overnight.topofbook.link.v1_0.messages.application.ImbalanceMessage;
import omi.flyweights.otcmarkets.overnight.topofbook.link.v1_0.messages.application.SecurityMessage;
import omi.flyweights.otcmarkets.overnight.topofbook.link.v1_0.messages.application.StartOfSpinMessage;
import omi.flyweights.otcmarkets.overnight.topofbook.link.v1_0.messages.application.SystemRecoveryEventMessage;
import omi.flyweights.otcmarkets.overnight.topofbook.link.v1_0.messages.application.TopOfBookMessage;
import omi.flyweights.otcmarkets.overnight.topofbook.link.v1_0.messages.application.TradingSessionMessage;
import omi.flyweights.otcmarkets.overnight.topofbook.link.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final StartOfSpinMessage startOfSpinMessage = new StartOfSpinMessage();

    private final EndOfSpinMessage endOfSpinMessage = new EndOfSpinMessage();

    private final TradingSessionMessage tradingSessionMessage = new TradingSessionMessage();

    private final SecurityMessage securityMessage = new SecurityMessage();

    private final TopOfBookMessage topOfBookMessage = new TopOfBookMessage();

    private final ImbalanceMessage imbalanceMessage = new ImbalanceMessage();

    private final SystemRecoveryEventMessage systemRecoveryEventMessage = new SystemRecoveryEventMessage();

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
     * @throws omi.flyweights.otcmarkets.overnight.topofbook.link.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 11L) {
            startOfSpinMessage.wrap(buffer, offset, end);
            return startOfSpinMessage;
        }
        if (messageType == 12L) {
            endOfSpinMessage.wrap(buffer, offset, end);
            return endOfSpinMessage;
        }
        if (messageType == 20L) {
            tradingSessionMessage.wrap(buffer, offset, end);
            return tradingSessionMessage;
        }
        if (messageType == 9L) {
            securityMessage.wrap(buffer, offset, end);
            return securityMessage;
        }
        if (messageType == 27L) {
            topOfBookMessage.wrap(buffer, offset, end);
            return topOfBookMessage;
        }
        if (messageType == 28L) {
            imbalanceMessage.wrap(buffer, offset, end);
            return imbalanceMessage;
        }
        if (messageType == 74L) {
            systemRecoveryEventMessage.wrap(buffer, offset, end);
            return systemRecoveryEventMessage;
        }
        return null;
    }
}
