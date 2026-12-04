package omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.dispatch;

import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.messages.application.BboTbtChannelEventMessage;
import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.messages.application.BooksL2TbtElpExponentUpdateEventMessage;
import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.messages.application.BooksL2TbtExponentUpdateEventMessage;
import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.messages.application.TradesChannelEventMessage;
import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final BboTbtChannelEventMessage bboTbtChannelEventMessage = new BboTbtChannelEventMessage();

    private final BooksL2TbtExponentUpdateEventMessage booksL2TbtExponentUpdateEventMessage = new BooksL2TbtExponentUpdateEventMessage();

    private final BooksL2TbtElpExponentUpdateEventMessage booksL2TbtElpExponentUpdateEventMessage = new BooksL2TbtElpExponentUpdateEventMessage();

    private final TradesChannelEventMessage tradesChannelEventMessage = new TradesChannelEventMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1000L) {
            bboTbtChannelEventMessage.wrap(buffer, offset, end);
            return bboTbtChannelEventMessage;
        }
        if (templateId == 1002L) {
            booksL2TbtExponentUpdateEventMessage.wrap(buffer, offset, end);
            return booksL2TbtExponentUpdateEventMessage;
        }
        if (templateId == 1004L) {
            booksL2TbtElpExponentUpdateEventMessage.wrap(buffer, offset, end);
            return booksL2TbtElpExponentUpdateEventMessage;
        }
        if (templateId == 1005L) {
            tradesChannelEventMessage.wrap(buffer, offset, end);
            return tradesChannelEventMessage;
        }
        return null;
    }
}
