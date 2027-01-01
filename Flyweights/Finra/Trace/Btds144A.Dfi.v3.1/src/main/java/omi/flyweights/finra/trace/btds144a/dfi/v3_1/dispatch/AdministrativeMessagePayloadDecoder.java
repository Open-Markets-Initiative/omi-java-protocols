package omi.flyweights.finra.trace.btds144a.dfi.v3_1.dispatch;

import omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application.DailyTradeSummaryMessage;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application.GeneralAdministrativeMessage;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application.MarketBreadthMessage;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application.MarketSentimentAllSecuritiesMessage;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application.MarketSentimentChurchBondsMessage;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application.MarketSentimentConvertibleBondsMessage;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application.MarketSentimentEquityLinkedNotesMessage;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application.MarketSentimentHighYieldMessage;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application.MarketSentimentInvestmentGradeMessage;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application.TradingHaltMessage;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.types.Message;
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

    private final MarketSentimentInvestmentGradeMessage marketSentimentInvestmentGradeMessage = new MarketSentimentInvestmentGradeMessage();

    private final MarketSentimentHighYieldMessage marketSentimentHighYieldMessage = new MarketSentimentHighYieldMessage();

    private final MarketSentimentConvertibleBondsMessage marketSentimentConvertibleBondsMessage = new MarketSentimentConvertibleBondsMessage();

    private final MarketSentimentChurchBondsMessage marketSentimentChurchBondsMessage = new MarketSentimentChurchBondsMessage();

    private final MarketSentimentEquityLinkedNotesMessage marketSentimentEquityLinkedNotesMessage = new MarketSentimentEquityLinkedNotesMessage();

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
     * @throws omi.flyweights.finra.trace.btds144a.dfi.v3_1.types.DecodeException when the bytes are too few for the message selected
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
                marketSentimentInvestmentGradeMessage.wrap(buffer, offset, end);
                return marketSentimentInvestmentGradeMessage;
            case '4':
                marketSentimentHighYieldMessage.wrap(buffer, offset, end);
                return marketSentimentHighYieldMessage;
            case '5':
                marketSentimentConvertibleBondsMessage.wrap(buffer, offset, end);
                return marketSentimentConvertibleBondsMessage;
            case '6':
                marketSentimentChurchBondsMessage.wrap(buffer, offset, end);
                return marketSentimentChurchBondsMessage;
            case '7':
                marketSentimentEquityLinkedNotesMessage.wrap(buffer, offset, end);
                return marketSentimentEquityLinkedNotesMessage;
            default:
                return null;
        }
    }
}
