package omi.flyweights.bmv.bmvmarketdata.product32.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.product32.intra.v1_1.messages.application.EffectiveSpreadMessage;
import omi.flyweights.bmv.bmvmarketdata.product32.intra.v1_1.messages.application.PriceLeaderboardMessage;
import omi.flyweights.bmv.bmvmarketdata.product32.intra.v1_1.messages.application.QuotesQualityMessage;
import omi.flyweights.bmv.bmvmarketdata.product32.intra.v1_1.messages.application.SpreadQualityMessage;
import omi.flyweights.bmv.bmvmarketdata.product32.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final EffectiveSpreadMessage effectiveSpreadMessage = new EffectiveSpreadMessage();

    private final SpreadQualityMessage spreadQualityMessage = new SpreadQualityMessage();

    private final PriceLeaderboardMessage priceLeaderboardMessage = new PriceLeaderboardMessage();

    private final QuotesQualityMessage quotesQualityMessage = new QuotesQualityMessage();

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
     * @throws omi.flyweights.bmv.bmvmarketdata.product32.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 61L) {
            effectiveSpreadMessage.wrap(buffer, offset, end);
            return effectiveSpreadMessage;
        }
        if (messageType == 123L) {
            spreadQualityMessage.wrap(buffer, offset, end);
            return spreadQualityMessage;
        }
        if (messageType == 64L) {
            priceLeaderboardMessage.wrap(buffer, offset, end);
            return priceLeaderboardMessage;
        }
        if (messageType == 124L) {
            quotesQualityMessage.wrap(buffer, offset, end);
            return quotesQualityMessage;
        }
        return null;
    }
}
