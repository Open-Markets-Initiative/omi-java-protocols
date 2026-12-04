package omi.flyweights.omi.sbe.example.sbe.v2.dispatch;

import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.BookOrderMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.BookTopMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.BookTradeMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.EquityNbboQuoteMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.EquityTradeMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.IndexValueMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.MarketStateMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.OpraAdministrativeMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.OpraControlMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.OpraEndOfDaySummaryMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.OpraLastSaleMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.OpraNbboQuoteMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.OpraOpenInterestMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.OpraUnderlyingValueMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.OrderMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.SecurityGroupStatusMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.SymbolUniverseMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.messages.application.TradingDayMessage;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final OpraNbboQuoteMessage opraNbboQuoteMessage = new OpraNbboQuoteMessage();

    private final OpraLastSaleMessage opraLastSaleMessage = new OpraLastSaleMessage();

    private final OpraOpenInterestMessage opraOpenInterestMessage = new OpraOpenInterestMessage();

    private final OpraEndOfDaySummaryMessage opraEndOfDaySummaryMessage = new OpraEndOfDaySummaryMessage();

    private final OrderMessage orderMessage = new OrderMessage();

    private final MarketStateMessage marketStateMessage = new MarketStateMessage();

    private final OpraAdministrativeMessage opraAdministrativeMessage = new OpraAdministrativeMessage();

    private final OpraControlMessage opraControlMessage = new OpraControlMessage();

    private final OpraUnderlyingValueMessage opraUnderlyingValueMessage = new OpraUnderlyingValueMessage();

    private final EquityTradeMessage equityTradeMessage = new EquityTradeMessage();

    private final EquityNbboQuoteMessage equityNbboQuoteMessage = new EquityNbboQuoteMessage();

    private final BookTopMessage bookTopMessage = new BookTopMessage();

    private final SecurityGroupStatusMessage securityGroupStatusMessage = new SecurityGroupStatusMessage();

    private final BookOrderMessage bookOrderMessage = new BookOrderMessage();

    private final BookTradeMessage bookTradeMessage = new BookTradeMessage();

    private final IndexValueMessage indexValueMessage = new IndexValueMessage();

    private final SymbolUniverseMessage symbolUniverseMessage = new SymbolUniverseMessage();

    private final TradingDayMessage tradingDayMessage = new TradingDayMessage();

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
     * @throws omi.flyweights.omi.sbe.example.sbe.v2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 16L) {
            opraNbboQuoteMessage.wrap(buffer, offset, end);
            return opraNbboQuoteMessage;
        }
        if (templateId == 17L) {
            opraLastSaleMessage.wrap(buffer, offset, end);
            return opraLastSaleMessage;
        }
        if (templateId == 18L) {
            opraOpenInterestMessage.wrap(buffer, offset, end);
            return opraOpenInterestMessage;
        }
        if (templateId == 19L) {
            opraEndOfDaySummaryMessage.wrap(buffer, offset, end);
            return opraEndOfDaySummaryMessage;
        }
        if (templateId == 20L) {
            orderMessage.wrap(buffer, offset, end);
            return orderMessage;
        }
        if (templateId == 22L) {
            marketStateMessage.wrap(buffer, offset, end);
            return marketStateMessage;
        }
        if (templateId == 25L) {
            opraAdministrativeMessage.wrap(buffer, offset, end);
            return opraAdministrativeMessage;
        }
        if (templateId == 26L) {
            opraControlMessage.wrap(buffer, offset, end);
            return opraControlMessage;
        }
        if (templateId == 27L) {
            opraUnderlyingValueMessage.wrap(buffer, offset, end);
            return opraUnderlyingValueMessage;
        }
        if (templateId == 28L) {
            equityTradeMessage.wrap(buffer, offset, end);
            return equityTradeMessage;
        }
        if (templateId == 29L) {
            equityNbboQuoteMessage.wrap(buffer, offset, end);
            return equityNbboQuoteMessage;
        }
        if (templateId == 31L) {
            bookTopMessage.wrap(buffer, offset, end);
            return bookTopMessage;
        }
        if (templateId == 30L) {
            securityGroupStatusMessage.wrap(buffer, offset, end);
            return securityGroupStatusMessage;
        }
        if (templateId == 32L) {
            bookOrderMessage.wrap(buffer, offset, end);
            return bookOrderMessage;
        }
        if (templateId == 33L) {
            bookTradeMessage.wrap(buffer, offset, end);
            return bookTradeMessage;
        }
        if (templateId == 34L) {
            indexValueMessage.wrap(buffer, offset, end);
            return indexValueMessage;
        }
        if (templateId == 35L) {
            symbolUniverseMessage.wrap(buffer, offset, end);
            return symbolUniverseMessage;
        }
        if (templateId == 36L) {
            tradingDayMessage.wrap(buffer, offset, end);
            return tradingDayMessage;
        }
        return null;
    }
}
