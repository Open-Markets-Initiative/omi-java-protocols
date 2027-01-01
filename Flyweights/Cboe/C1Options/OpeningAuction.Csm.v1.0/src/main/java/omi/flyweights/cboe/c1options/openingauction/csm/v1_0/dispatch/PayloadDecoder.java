package omi.flyweights.cboe.c1options.openingauction.csm.v1_0.dispatch;

import omi.flyweights.cboe.c1options.openingauction.csm.v1_0.messages.application.CurrentMarketUpdateMessage;
import omi.flyweights.cboe.c1options.openingauction.csm.v1_0.messages.application.ExpectedOpeningPriceAndSizeMessage;
import omi.flyweights.cboe.c1options.openingauction.csm.v1_0.messages.application.MarketDataRefreshMessage;
import omi.flyweights.cboe.c1options.openingauction.csm.v1_0.messages.application.SecurityDefinitionMessage;
import omi.flyweights.cboe.c1options.openingauction.csm.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecurityDefinitionMessage securityDefinitionMessage = new SecurityDefinitionMessage();

    private final MarketDataRefreshMessage marketDataRefreshMessage = new MarketDataRefreshMessage();

    private final CurrentMarketUpdateMessage currentMarketUpdateMessage = new CurrentMarketUpdateMessage();

    private final ExpectedOpeningPriceAndSizeMessage expectedOpeningPriceAndSizeMessage = new ExpectedOpeningPriceAndSizeMessage();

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
     * @throws omi.flyweights.cboe.c1options.openingauction.csm.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 13L) {
            securityDefinitionMessage.wrap(buffer, offset, end);
            return securityDefinitionMessage;
        }
        if (templateId == 20L) {
            marketDataRefreshMessage.wrap(buffer, offset, end);
            return marketDataRefreshMessage;
        }
        if (templateId == 12L) {
            currentMarketUpdateMessage.wrap(buffer, offset, end);
            return currentMarketUpdateMessage;
        }
        if (templateId == 15L) {
            expectedOpeningPriceAndSizeMessage.wrap(buffer, offset, end);
            return expectedOpeningPriceAndSizeMessage;
        }
        return null;
    }
}
