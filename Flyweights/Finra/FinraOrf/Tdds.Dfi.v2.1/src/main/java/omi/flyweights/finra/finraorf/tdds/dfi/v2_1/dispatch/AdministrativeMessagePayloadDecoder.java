package omi.flyweights.finra.finraorf.tdds.dfi.v2_1.dispatch;

import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application.ClosingTradeSummaryReportMessage;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application.GeneralAdministrativeMessage;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application.MarketWideCircuitBreakerEventMessage;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application.TradingActionMessage;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Administrative Message Payload selects by Administrative Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class AdministrativeMessagePayloadDecoder {

    private final GeneralAdministrativeMessage generalAdministrativeMessage = new GeneralAdministrativeMessage();

    private final ClosingTradeSummaryReportMessage closingTradeSummaryReportMessage = new ClosingTradeSummaryReportMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final MarketWideCircuitBreakerEventMessage marketWideCircuitBreakerEventMessage = new MarketWideCircuitBreakerEventMessage();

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
     * @throws omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char administrativeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (administrativeMessageType) {
            case 'A':
                generalAdministrativeMessage.wrap(buffer, offset, end);
                return generalAdministrativeMessage;
            case '2':
                closingTradeSummaryReportMessage.wrap(buffer, offset, end);
                return closingTradeSummaryReportMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'M':
                marketWideCircuitBreakerEventMessage.wrap(buffer, offset, end);
                return marketWideCircuitBreakerEventMessage;
            default:
                return null;
        }
    }
}
