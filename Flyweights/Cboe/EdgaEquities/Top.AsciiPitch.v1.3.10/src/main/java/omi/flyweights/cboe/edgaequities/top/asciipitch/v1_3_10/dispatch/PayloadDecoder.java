package omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.dispatch;

import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.messages.application.LogonMessage;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.messages.application.LogonRejectedMessage;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonRejectedMessage logonRejectedMessage = new LogonRejectedMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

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
     * @throws omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'L':
                logonMessage.wrap(buffer, offset, end);
                return logonMessage;
            case 'J':
                logonRejectedMessage.wrap(buffer, offset, end);
                return logonRejectedMessage;
            case 't':
                tradingStatusMessage.wrap(buffer, offset, end);
                return tradingStatusMessage;
            default:
                return null;
        }
    }
}
