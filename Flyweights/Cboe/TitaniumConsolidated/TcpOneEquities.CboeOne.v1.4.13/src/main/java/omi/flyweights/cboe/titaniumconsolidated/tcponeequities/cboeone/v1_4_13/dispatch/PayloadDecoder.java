package omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.dispatch;

import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.BestQuoteUpdateMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.CboeMarketStatusMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.CboeOneLoginMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ClearQuoteMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedBestQuoteUpdateMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedClearQuoteMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalEndOfDaySummaryMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalSymbolSummaryMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalTradeBreakMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalTradeMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedOpeningClosingPriceMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedTradingStatusMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalEndOfDaySummaryMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalSymbolSummaryMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalTradeBreakMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalTradeMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.LoginResponseMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.OpeningClosingPriceMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ReplayCompleteMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.RpiMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final CboeOneLoginMessage cboeOneLoginMessage = new CboeOneLoginMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final ReplayCompleteMessage replayCompleteMessage = new ReplayCompleteMessage();

    private final ClearQuoteMessage clearQuoteMessage = new ClearQuoteMessage();

    private final ExpandedClearQuoteMessage expandedClearQuoteMessage = new ExpandedClearQuoteMessage();

    private final FractionalSymbolSummaryMessage fractionalSymbolSummaryMessage = new FractionalSymbolSummaryMessage();

    private final ExpandedFractionalSymbolSummaryMessage expandedFractionalSymbolSummaryMessage = new ExpandedFractionalSymbolSummaryMessage();

    private final BestQuoteUpdateMessage bestQuoteUpdateMessage = new BestQuoteUpdateMessage();

    private final ExpandedBestQuoteUpdateMessage expandedBestQuoteUpdateMessage = new ExpandedBestQuoteUpdateMessage();

    private final CboeMarketStatusMessage cboeMarketStatusMessage = new CboeMarketStatusMessage();

    private final RpiMessage rpiMessage = new RpiMessage();

    private final FractionalTradeMessage fractionalTradeMessage = new FractionalTradeMessage();

    private final ExpandedFractionalTradeMessage expandedFractionalTradeMessage = new ExpandedFractionalTradeMessage();

    private final FractionalTradeBreakMessage fractionalTradeBreakMessage = new FractionalTradeBreakMessage();

    private final ExpandedFractionalTradeBreakMessage expandedFractionalTradeBreakMessage = new ExpandedFractionalTradeBreakMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final ExpandedTradingStatusMessage expandedTradingStatusMessage = new ExpandedTradingStatusMessage();

    private final OpeningClosingPriceMessage openingClosingPriceMessage = new OpeningClosingPriceMessage();

    private final ExpandedOpeningClosingPriceMessage expandedOpeningClosingPriceMessage = new ExpandedOpeningClosingPriceMessage();

    private final FractionalEndOfDaySummaryMessage fractionalEndOfDaySummaryMessage = new FractionalEndOfDaySummaryMessage();

    private final ExpandedFractionalEndOfDaySummaryMessage expandedFractionalEndOfDaySummaryMessage = new ExpandedFractionalEndOfDaySummaryMessage();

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
     * @throws omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 160L) {
            cboeOneLoginMessage.wrap(buffer, offset, end);
            return cboeOneLoginMessage;
        }
        if (messageType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 161L) {
            replayCompleteMessage.wrap(buffer, offset, end);
            return replayCompleteMessage;
        }
        if (messageType == 162L) {
            clearQuoteMessage.wrap(buffer, offset, end);
            return clearQuoteMessage;
        }
        if (messageType == 240L) {
            expandedClearQuoteMessage.wrap(buffer, offset, end);
            return expandedClearQuoteMessage;
        }
        if (messageType == 231L) {
            fractionalSymbolSummaryMessage.wrap(buffer, offset, end);
            return fractionalSymbolSummaryMessage;
        }
        if (messageType == 235L) {
            expandedFractionalSymbolSummaryMessage.wrap(buffer, offset, end);
            return expandedFractionalSymbolSummaryMessage;
        }
        if (messageType == 165L) {
            bestQuoteUpdateMessage.wrap(buffer, offset, end);
            return bestQuoteUpdateMessage;
        }
        if (messageType == 242L) {
            expandedBestQuoteUpdateMessage.wrap(buffer, offset, end);
            return expandedBestQuoteUpdateMessage;
        }
        if (messageType == 166L) {
            cboeMarketStatusMessage.wrap(buffer, offset, end);
            return cboeMarketStatusMessage;
        }
        if (messageType == 168L) {
            rpiMessage.wrap(buffer, offset, end);
            return rpiMessage;
        }
        if (messageType == 232L) {
            fractionalTradeMessage.wrap(buffer, offset, end);
            return fractionalTradeMessage;
        }
        if (messageType == 236L) {
            expandedFractionalTradeMessage.wrap(buffer, offset, end);
            return expandedFractionalTradeMessage;
        }
        if (messageType == 233L) {
            fractionalTradeBreakMessage.wrap(buffer, offset, end);
            return fractionalTradeBreakMessage;
        }
        if (messageType == 237L) {
            expandedFractionalTradeBreakMessage.wrap(buffer, offset, end);
            return expandedFractionalTradeBreakMessage;
        }
        if (messageType == 171L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 246L) {
            expandedTradingStatusMessage.wrap(buffer, offset, end);
            return expandedTradingStatusMessage;
        }
        if (messageType == 176L) {
            openingClosingPriceMessage.wrap(buffer, offset, end);
            return openingClosingPriceMessage;
        }
        if (messageType == 247L) {
            expandedOpeningClosingPriceMessage.wrap(buffer, offset, end);
            return expandedOpeningClosingPriceMessage;
        }
        if (messageType == 234L) {
            fractionalEndOfDaySummaryMessage.wrap(buffer, offset, end);
            return fractionalEndOfDaySummaryMessage;
        }
        if (messageType == 239L) {
            expandedFractionalEndOfDaySummaryMessage.wrap(buffer, offset, end);
            return expandedFractionalEndOfDaySummaryMessage;
        }
        return null;
    }
}
