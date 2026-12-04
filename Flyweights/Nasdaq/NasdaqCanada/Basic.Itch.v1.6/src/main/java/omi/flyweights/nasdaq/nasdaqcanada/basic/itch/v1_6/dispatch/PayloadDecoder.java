package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.dispatch;

import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.AdjustedClosingPriceMessage;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.EndOfDayTradeSummaryMessage;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.QuotationMessage;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.StockStatusMessage;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.TradeBreakMessage;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.TradeCorrectionMessage;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.TradeReportMessage;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final QuotationMessage quotationMessage = new QuotationMessage();

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final StockStatusMessage stockStatusMessage = new StockStatusMessage();

    private final EndOfDayTradeSummaryMessage endOfDayTradeSummaryMessage = new EndOfDayTradeSummaryMessage();

    private final AdjustedClosingPriceMessage adjustedClosingPriceMessage = new AdjustedClosingPriceMessage();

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
     * @throws omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'C':
                quotationMessage.wrap(buffer, offset, end);
                return quotationMessage;
            case 'T':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
            case 'X':
                tradeBreakMessage.wrap(buffer, offset, end);
                return tradeBreakMessage;
            case 'Z':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'H':
                stockStatusMessage.wrap(buffer, offset, end);
                return stockStatusMessage;
            case 'D':
                endOfDayTradeSummaryMessage.wrap(buffer, offset, end);
                return endOfDayTradeSummaryMessage;
            case 'G':
                adjustedClosingPriceMessage.wrap(buffer, offset, end);
                return adjustedClosingPriceMessage;
            default:
                return null;
        }
    }
}
