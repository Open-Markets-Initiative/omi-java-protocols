package omi.athex.athexderivatives.realtime.ids.v5_2.dispatch;

import java.util.Optional;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.CancelledOrderMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.CancelledTradeMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.ClosingPriceMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.ControlMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.ExchangeNotificationsMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.HighLowLimitModificationMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.IndexMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.InstrumentStateMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.InstrumentSummaryMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.MarketStatusMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.OrderMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.ProjectedAuctionAuctionOpenProjectedClosePriceMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.QuoteMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.TradeMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Message;

/**
 * Selects the message a Message Text branch holds by its Message Category.
 */
public final class MessageTextDispatch {

    private MessageTextDispatch() {
    }

    /**
     * Decodes the message a Message Category selects.
     *
     * @param messageCategory the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char messageCategory, byte[] data, int offset, int end) {
        Message message;
        if (messageCategory == 'K') {
            message = new ControlMessage();
        } else if (messageCategory == 'A') {
            message = new TradeMessage();
        } else if (messageCategory == 'B') {
            message = new QuoteMessage();
        } else if (messageCategory == 'C') {
            message = new IndexMessage();
        } else if (messageCategory == 'G') {
            message = new InstrumentSummaryMessage();
        } else if (messageCategory == 'I') {
            message = new CancelledTradeMessage();
        } else if (messageCategory == 'L') {
            message = new ClosingPriceMessage();
        } else if (messageCategory == 'M') {
            message = new ProjectedAuctionAuctionOpenProjectedClosePriceMessage();
        } else if (messageCategory == 'N') {
            message = new HighLowLimitModificationMessage();
        } else if (messageCategory == 'O') {
            message = new InstrumentStateMessage();
        } else if (messageCategory == 'P') {
            message = new MarketStatusMessage();
        } else if (messageCategory == 'Q') {
            message = new OrderMessage();
        } else if (messageCategory == 'R') {
            message = new CancelledOrderMessage();
        } else if (messageCategory == 'S') {
            message = new ExchangeNotificationsMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
