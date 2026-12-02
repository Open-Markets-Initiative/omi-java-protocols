package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.dispatch;

import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.messages.application.AdjustedClosingPriceMessage;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.messages.application.OnExchangeTradeMessage;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.messages.application.OtcTradeMessage;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final AdjustedClosingPriceMessage adjustedClosingPriceMessage = new AdjustedClosingPriceMessage();

    private final OnExchangeTradeMessage onExchangeTradeMessage = new OnExchangeTradeMessage();

    private final OtcTradeMessage otcTradeMessage = new OtcTradeMessage();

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
     * @throws omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'G':
                adjustedClosingPriceMessage.wrap(buffer, offset, end);
                return adjustedClosingPriceMessage;
            case 'T':
                onExchangeTradeMessage.wrap(buffer, offset, end);
                return onExchangeTradeMessage;
            case 'Z':
                otcTradeMessage.wrap(buffer, offset, end);
                return otcTradeMessage;
            default:
                return null;
        }
    }
}
