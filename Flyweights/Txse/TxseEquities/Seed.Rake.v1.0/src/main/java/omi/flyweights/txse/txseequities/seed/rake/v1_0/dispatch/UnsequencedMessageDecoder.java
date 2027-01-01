package omi.flyweights.txse.txseequities.seed.rake.v1_0.dispatch;

import omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application.CancelOrderMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application.LimitOrderMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application.MarketOrderMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application.MassCancelMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application.ModifyOrderMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application.ReplaceOrderMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Unsequenced Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class UnsequencedMessageDecoder {

    private final LimitOrderMessage limitOrderMessage = new LimitOrderMessage();

    private final MarketOrderMessage marketOrderMessage = new MarketOrderMessage();

    private final CancelOrderMessage cancelOrderMessage = new CancelOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final ReplaceOrderMessage replaceOrderMessage = new ReplaceOrderMessage();

    private final MassCancelMessage massCancelMessage = new MassCancelMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public UnsequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.txse.txseequities.seed.rake.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 76L) {
            limitOrderMessage.wrap(buffer, offset, end);
            return limitOrderMessage;
        }
        if (messageType == 65L) {
            marketOrderMessage.wrap(buffer, offset, end);
            return marketOrderMessage;
        }
        if (messageType == 67L) {
            cancelOrderMessage.wrap(buffer, offset, end);
            return cancelOrderMessage;
        }
        if (messageType == 77L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (messageType == 82L) {
            replaceOrderMessage.wrap(buffer, offset, end);
            return replaceOrderMessage;
        }
        if (messageType == 86L) {
            massCancelMessage.wrap(buffer, offset, end);
            return massCancelMessage;
        }
        return null;
    }
}
