package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.dispatch;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.CurrentMarketRefreshMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.CurrentMarketUpdateMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.ExpectedOpeningPriceAndSizeMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.IndexValueMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.MarketDataControlMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.MarketDataRefreshMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.RecapUpdateMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.SecurityDefinitionMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.SettlementValueMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application.SummaryMessage;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecurityDefinitionMessage securityDefinitionMessage = new SecurityDefinitionMessage();

    private final CurrentMarketRefreshMessage currentMarketRefreshMessage = new CurrentMarketRefreshMessage();

    private final MarketDataRefreshMessage marketDataRefreshMessage = new MarketDataRefreshMessage();

    private final CurrentMarketUpdateMessage currentMarketUpdateMessage = new CurrentMarketUpdateMessage();

    private final RecapUpdateMessage recapUpdateMessage = new RecapUpdateMessage();

    private final ExpectedOpeningPriceAndSizeMessage expectedOpeningPriceAndSizeMessage = new ExpectedOpeningPriceAndSizeMessage();

    private final IndexValueMessage indexValueMessage = new IndexValueMessage();

    private final SettlementValueMessage settlementValueMessage = new SettlementValueMessage();

    private final SummaryMessage summaryMessage = new SummaryMessage();

    private final MarketDataControlMessage marketDataControlMessage = new MarketDataControlMessage();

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
     * @throws omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 13L) {
            securityDefinitionMessage.wrap(buffer, offset, end);
            return securityDefinitionMessage;
        }
        if (templateId == 11L) {
            currentMarketRefreshMessage.wrap(buffer, offset, end);
            return currentMarketRefreshMessage;
        }
        if (templateId == 20L) {
            marketDataRefreshMessage.wrap(buffer, offset, end);
            return marketDataRefreshMessage;
        }
        if (templateId == 12L) {
            currentMarketUpdateMessage.wrap(buffer, offset, end);
            return currentMarketUpdateMessage;
        }
        if (templateId == 21L) {
            recapUpdateMessage.wrap(buffer, offset, end);
            return recapUpdateMessage;
        }
        if (templateId == 15L) {
            expectedOpeningPriceAndSizeMessage.wrap(buffer, offset, end);
            return expectedOpeningPriceAndSizeMessage;
        }
        if (templateId == 22L) {
            indexValueMessage.wrap(buffer, offset, end);
            return indexValueMessage;
        }
        if (templateId == 23L) {
            settlementValueMessage.wrap(buffer, offset, end);
            return settlementValueMessage;
        }
        if (templateId == 24L) {
            summaryMessage.wrap(buffer, offset, end);
            return summaryMessage;
        }
        if (templateId == 25L) {
            marketDataControlMessage.wrap(buffer, offset, end);
            return marketDataControlMessage;
        }
        return null;
    }
}
