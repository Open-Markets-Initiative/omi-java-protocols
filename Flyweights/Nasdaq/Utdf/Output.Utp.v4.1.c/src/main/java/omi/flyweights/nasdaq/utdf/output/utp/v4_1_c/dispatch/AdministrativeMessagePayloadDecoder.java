package omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.dispatch;

import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.AuctionCollarMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.ClosingTradeSummaryReportMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.CrossSroTradingActionMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.CurrentSymbolDirectoryMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.EnhancedSymbolDirectoryMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.GeneralAdministrativeMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.LimitUpLimitDownPriceBandMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.MarketCenterTradingActionMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.MarketWideCircuitBreakerDeclineLevelMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.MarketWideCircuitBreakerStatusMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Administrative Message Payload selects by Administrative Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class AdministrativeMessagePayloadDecoder {

    private final GeneralAdministrativeMessage generalAdministrativeMessage = new GeneralAdministrativeMessage();

    private final CrossSroTradingActionMessage crossSroTradingActionMessage = new CrossSroTradingActionMessage();

    private final MarketCenterTradingActionMessage marketCenterTradingActionMessage = new MarketCenterTradingActionMessage();

    private final CurrentSymbolDirectoryMessage currentSymbolDirectoryMessage = new CurrentSymbolDirectoryMessage();

    private final EnhancedSymbolDirectoryMessage enhancedSymbolDirectoryMessage = new EnhancedSymbolDirectoryMessage();

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final LimitUpLimitDownPriceBandMessage limitUpLimitDownPriceBandMessage = new LimitUpLimitDownPriceBandMessage();

    private final MarketWideCircuitBreakerDeclineLevelMessage marketWideCircuitBreakerDeclineLevelMessage = new MarketWideCircuitBreakerDeclineLevelMessage();

    private final MarketWideCircuitBreakerStatusMessage marketWideCircuitBreakerStatusMessage = new MarketWideCircuitBreakerStatusMessage();

    private final AuctionCollarMessage auctionCollarMessage = new AuctionCollarMessage();

    private final ClosingTradeSummaryReportMessage closingTradeSummaryReportMessage = new ClosingTradeSummaryReportMessage();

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
     * @throws omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char administrativeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (administrativeMessageType) {
            case 'A':
                generalAdministrativeMessage.wrap(buffer, offset, end);
                return generalAdministrativeMessage;
            case 'H':
                crossSroTradingActionMessage.wrap(buffer, offset, end);
                return crossSroTradingActionMessage;
            case 'K':
                marketCenterTradingActionMessage.wrap(buffer, offset, end);
                return marketCenterTradingActionMessage;
            case 'B':
                currentSymbolDirectoryMessage.wrap(buffer, offset, end);
                return currentSymbolDirectoryMessage;
            case 'F':
                enhancedSymbolDirectoryMessage.wrap(buffer, offset, end);
                return enhancedSymbolDirectoryMessage;
            case 'V':
                regShoShortSalePriceTestRestrictedIndicatorMessage.wrap(buffer, offset, end);
                return regShoShortSalePriceTestRestrictedIndicatorMessage;
            case 'P':
                limitUpLimitDownPriceBandMessage.wrap(buffer, offset, end);
                return limitUpLimitDownPriceBandMessage;
            case 'C':
                marketWideCircuitBreakerDeclineLevelMessage.wrap(buffer, offset, end);
                return marketWideCircuitBreakerDeclineLevelMessage;
            case 'D':
                marketWideCircuitBreakerStatusMessage.wrap(buffer, offset, end);
                return marketWideCircuitBreakerStatusMessage;
            case 'E':
                auctionCollarMessage.wrap(buffer, offset, end);
                return auctionCollarMessage;
            case 'U':
                closingTradeSummaryReportMessage.wrap(buffer, offset, end);
                return closingTradeSummaryReportMessage;
            default:
                return null;
        }
    }
}
