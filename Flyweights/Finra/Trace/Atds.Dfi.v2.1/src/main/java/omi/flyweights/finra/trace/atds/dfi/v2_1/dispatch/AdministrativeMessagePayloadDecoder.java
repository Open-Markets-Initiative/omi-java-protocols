package omi.flyweights.finra.trace.atds.dfi.v2_1.dispatch;

import omi.flyweights.finra.trace.atds.dfi.v2_1.messages.application.DailyTradeSummaryMessage;
import omi.flyweights.finra.trace.atds.dfi.v2_1.messages.application.GeneralAdministrativeMessage;
import omi.flyweights.finra.trace.atds.dfi.v2_1.messages.application.MarketBreadthMessage;
import omi.flyweights.finra.trace.atds.dfi.v2_1.messages.application.MarketSentimentAllSecuritiesMessage;
import omi.flyweights.finra.trace.atds.dfi.v2_1.messages.application.MarketSentimentFannieMaeMessage;
import omi.flyweights.finra.trace.atds.dfi.v2_1.messages.application.MarketSentimentFhlbMessage;
import omi.flyweights.finra.trace.atds.dfi.v2_1.messages.application.MarketSentimentFreddieMacMessage;
import omi.flyweights.finra.trace.atds.dfi.v2_1.messages.application.TradingHaltMessage;
import omi.flyweights.finra.trace.atds.dfi.v2_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Administrative Message Payload selects by Administrative Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class AdministrativeMessagePayloadDecoder {

    private final DailyTradeSummaryMessage dailyTradeSummaryMessage = new DailyTradeSummaryMessage();

    private final TradingHaltMessage tradingHaltMessage = new TradingHaltMessage();

    private final GeneralAdministrativeMessage generalAdministrativeMessage = new GeneralAdministrativeMessage();

    private final MarketBreadthMessage marketBreadthMessage = new MarketBreadthMessage();

    private final MarketSentimentAllSecuritiesMessage marketSentimentAllSecuritiesMessage = new MarketSentimentAllSecuritiesMessage();

    private final MarketSentimentFannieMaeMessage marketSentimentFannieMaeMessage = new MarketSentimentFannieMaeMessage();

    private final MarketSentimentFhlbMessage marketSentimentFhlbMessage = new MarketSentimentFhlbMessage();

    private final MarketSentimentFreddieMacMessage marketSentimentFreddieMacMessage = new MarketSentimentFreddieMacMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public AdministrativeMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param administrativeMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.finra.trace.atds.dfi.v2_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char administrativeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (administrativeMessageType) {
            case 'E':
                dailyTradeSummaryMessage.wrap(buffer, offset, end);
                return dailyTradeSummaryMessage;
            case 'H':
                tradingHaltMessage.wrap(buffer, offset, end);
                return tradingHaltMessage;
            case 'A':
                generalAdministrativeMessage.wrap(buffer, offset, end);
                return generalAdministrativeMessage;
            case '1':
                marketBreadthMessage.wrap(buffer, offset, end);
                return marketBreadthMessage;
            case '2':
                marketSentimentAllSecuritiesMessage.wrap(buffer, offset, end);
                return marketSentimentAllSecuritiesMessage;
            case '3':
                marketSentimentFannieMaeMessage.wrap(buffer, offset, end);
                return marketSentimentFannieMaeMessage;
            case '4':
                marketSentimentFhlbMessage.wrap(buffer, offset, end);
                return marketSentimentFhlbMessage;
            case '5':
                marketSentimentFreddieMacMessage.wrap(buffer, offset, end);
                return marketSentimentFreddieMacMessage;
            default:
                return null;
        }
    }
}
