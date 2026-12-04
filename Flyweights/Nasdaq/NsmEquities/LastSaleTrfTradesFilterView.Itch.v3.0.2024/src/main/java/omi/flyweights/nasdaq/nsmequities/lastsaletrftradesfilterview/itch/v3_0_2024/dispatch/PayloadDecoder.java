package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.dispatch;

import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.AdjustedClosingPriceMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.IpoQuotingPeriodUpdateMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.LongFormAdjustedClosingPriceMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.LongFormTradeCancelErrorMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.LongFormTradeCorrectionMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.LongFormTradeReportMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.MwcbDeclineLevelMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.MwcbStatusMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.NextSharesTradeCancelErrorMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.NextSharesTradeCorrectionMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.NextSharesTradeReportMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.OperationalHaltMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.TradeCancelErrorMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.TradeCorrectionMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.messages.application.TradeReportMessage;
import omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.types.Message;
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

    private final LongFormTradeReportMessage longFormTradeReportMessage = new LongFormTradeReportMessage();

    private final NextSharesTradeReportMessage nextSharesTradeReportMessage = new NextSharesTradeReportMessage();

    private final TradeCancelErrorMessage tradeCancelErrorMessage = new TradeCancelErrorMessage();

    private final LongFormTradeCancelErrorMessage longFormTradeCancelErrorMessage = new LongFormTradeCancelErrorMessage();

    private final NextSharesTradeCancelErrorMessage nextSharesTradeCancelErrorMessage = new NextSharesTradeCancelErrorMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final LongFormTradeCorrectionMessage longFormTradeCorrectionMessage = new LongFormTradeCorrectionMessage();

    private final NextSharesTradeCorrectionMessage nextSharesTradeCorrectionMessage = new NextSharesTradeCorrectionMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final AdjustedClosingPriceMessage adjustedClosingPriceMessage = new AdjustedClosingPriceMessage();

    private final LongFormAdjustedClosingPriceMessage longFormAdjustedClosingPriceMessage = new LongFormAdjustedClosingPriceMessage();

    private final MwcbDeclineLevelMessage mwcbDeclineLevelMessage = new MwcbDeclineLevelMessage();

    private final MwcbStatusMessage mwcbStatusMessage = new MwcbStatusMessage();

    private final IpoQuotingPeriodUpdateMessage ipoQuotingPeriodUpdateMessage = new IpoQuotingPeriodUpdateMessage();

    private final OperationalHaltMessage operationalHaltMessage = new OperationalHaltMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'T':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
            case 't':
                longFormTradeReportMessage.wrap(buffer, offset, end);
                return longFormTradeReportMessage;
            case 'M':
                nextSharesTradeReportMessage.wrap(buffer, offset, end);
                return nextSharesTradeReportMessage;
            case 'X':
                tradeCancelErrorMessage.wrap(buffer, offset, end);
                return tradeCancelErrorMessage;
            case 'x':
                longFormTradeCancelErrorMessage.wrap(buffer, offset, end);
                return longFormTradeCancelErrorMessage;
            case 'O':
                nextSharesTradeCancelErrorMessage.wrap(buffer, offset, end);
                return nextSharesTradeCancelErrorMessage;
            case 'C':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            case 'c':
                longFormTradeCorrectionMessage.wrap(buffer, offset, end);
                return longFormTradeCorrectionMessage;
            case 'Z':
                nextSharesTradeCorrectionMessage.wrap(buffer, offset, end);
                return nextSharesTradeCorrectionMessage;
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
            case 'g':
                longFormAdjustedClosingPriceMessage.wrap(buffer, offset, end);
                return longFormAdjustedClosingPriceMessage;
            case 'V':
                mwcbDeclineLevelMessage.wrap(buffer, offset, end);
                return mwcbDeclineLevelMessage;
            case 'W':
                mwcbStatusMessage.wrap(buffer, offset, end);
                return mwcbStatusMessage;
            case 'K':
                ipoQuotingPeriodUpdateMessage.wrap(buffer, offset, end);
                return ipoQuotingPeriodUpdateMessage;
            case 'h':
                operationalHaltMessage.wrap(buffer, offset, end);
                return operationalHaltMessage;
            default:
                return null;
        }
    }
}
