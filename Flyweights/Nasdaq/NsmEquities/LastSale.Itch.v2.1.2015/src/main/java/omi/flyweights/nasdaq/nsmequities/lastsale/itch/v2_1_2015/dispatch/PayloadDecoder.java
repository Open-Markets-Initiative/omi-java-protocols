package omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.dispatch;

import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.AdjustedClosingPriceMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.EtmfTradeCancelErrorMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.EtmfTradeCorrectionMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.EtmfTradeReportMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.IpoQuotingPeriodUpdateMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.MwcbDeclineLevelMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.MwcbStatusMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.TradeCancelErrorMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.TradeCorrectionMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.messages.application.TradeReportMessage;
import omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

    private final EtmfTradeReportMessage etmfTradeReportMessage = new EtmfTradeReportMessage();

    private final TradeCancelErrorMessage tradeCancelErrorMessage = new TradeCancelErrorMessage();

    private final EtmfTradeCancelErrorMessage etmfTradeCancelErrorMessage = new EtmfTradeCancelErrorMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final EtmfTradeCorrectionMessage etmfTradeCorrectionMessage = new EtmfTradeCorrectionMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final AdjustedClosingPriceMessage adjustedClosingPriceMessage = new AdjustedClosingPriceMessage();

    private final MwcbDeclineLevelMessage mwcbDeclineLevelMessage = new MwcbDeclineLevelMessage();

    private final MwcbStatusMessage mwcbStatusMessage = new MwcbStatusMessage();

    private final IpoQuotingPeriodUpdateMessage ipoQuotingPeriodUpdateMessage = new IpoQuotingPeriodUpdateMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.lastsale.itch.v2_1_2015.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'T':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
            case 'M':
                etmfTradeReportMessage.wrap(buffer, offset, end);
                return etmfTradeReportMessage;
            case 'X':
                tradeCancelErrorMessage.wrap(buffer, offset, end);
                return tradeCancelErrorMessage;
            case 'O':
                etmfTradeCancelErrorMessage.wrap(buffer, offset, end);
                return etmfTradeCancelErrorMessage;
            case 'C':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            case 'Z':
                etmfTradeCorrectionMessage.wrap(buffer, offset, end);
                return etmfTradeCorrectionMessage;
            case 'H':
                stockTradingActionMessage.wrap(buffer, offset, end);
                return stockTradingActionMessage;
            case 'Y':
                regShoShortSalePriceTestRestrictedIndicatorMessage.wrap(buffer, offset, end);
                return regShoShortSalePriceTestRestrictedIndicatorMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'G':
                adjustedClosingPriceMessage.wrap(buffer, offset, end);
                return adjustedClosingPriceMessage;
            case 'V':
                mwcbDeclineLevelMessage.wrap(buffer, offset, end);
                return mwcbDeclineLevelMessage;
            case 'W':
                mwcbStatusMessage.wrap(buffer, offset, end);
                return mwcbStatusMessage;
            case 'K':
                ipoQuotingPeriodUpdateMessage.wrap(buffer, offset, end);
                return ipoQuotingPeriodUpdateMessage;
            default:
                return null;
        }
    }
}
