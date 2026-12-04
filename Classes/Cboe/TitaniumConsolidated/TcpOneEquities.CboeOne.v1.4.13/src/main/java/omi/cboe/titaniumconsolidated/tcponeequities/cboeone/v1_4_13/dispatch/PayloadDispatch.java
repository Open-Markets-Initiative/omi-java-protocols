package omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.dispatch;

import java.util.Optional;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.BestQuoteUpdateMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.CboeMarketStatusMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.CboeOneLoginMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ClearQuoteMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedBestQuoteUpdateMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedClearQuoteMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalEndOfDaySummaryMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalSymbolSummaryMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalTradeBreakMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalTradeMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedOpeningClosingPriceMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedTradingStatusMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalEndOfDaySummaryMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalSymbolSummaryMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalTradeBreakMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalTradeMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.LoginResponseMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.OpeningClosingPriceMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ReplayCompleteMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.RpiMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.TradingStatusMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 *
 * <p>Messages it may select that this library does not decode: AdapMessage, ExpandedAdapMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 160L) {
            message = new CboeOneLoginMessage();
        } else if (messageType == 2L) {
            message = new LoginResponseMessage();
        } else if (messageType == 161L) {
            message = new ReplayCompleteMessage();
        } else if (messageType == 162L) {
            message = new ClearQuoteMessage();
        } else if (messageType == 240L) {
            message = new ExpandedClearQuoteMessage();
        } else if (messageType == 231L) {
            message = new FractionalSymbolSummaryMessage();
        } else if (messageType == 235L) {
            message = new ExpandedFractionalSymbolSummaryMessage();
        } else if (messageType == 165L) {
            message = new BestQuoteUpdateMessage();
        } else if (messageType == 242L) {
            message = new ExpandedBestQuoteUpdateMessage();
        } else if (messageType == 166L) {
            message = new CboeMarketStatusMessage();
        } else if (messageType == 168L) {
            message = new RpiMessage();
        } else if (messageType == 232L) {
            message = new FractionalTradeMessage();
        } else if (messageType == 236L) {
            message = new ExpandedFractionalTradeMessage();
        } else if (messageType == 233L) {
            message = new FractionalTradeBreakMessage();
        } else if (messageType == 237L) {
            message = new ExpandedFractionalTradeBreakMessage();
        } else if (messageType == 171L) {
            message = new TradingStatusMessage();
        } else if (messageType == 246L) {
            message = new ExpandedTradingStatusMessage();
        } else if (messageType == 176L) {
            message = new OpeningClosingPriceMessage();
        } else if (messageType == 247L) {
            message = new ExpandedOpeningClosingPriceMessage();
        } else if (messageType == 234L) {
            message = new FractionalEndOfDaySummaryMessage();
        } else if (messageType == 239L) {
            message = new ExpandedFractionalEndOfDaySummaryMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
