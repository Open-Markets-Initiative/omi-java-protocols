package omi.six.sixswissexchange.totalview.itch.v1_24_0.dispatch;

import java.util.Optional;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.AddOrderMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.BrokenTradeMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.ExecutionSummaryMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.IndicativePriceQuantityMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderDeleteMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderExecutedMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderExecutedWithPriceMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderReplaceMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderbookDirectoryMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderbookTradingActionMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.PriceTickSizeMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.QuantityTickSizeMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.SystemEventMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.TimeStampSecondsMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.TradeMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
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
    public static Optional<Message> decode(char messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 'T') {
            message = new TimeStampSecondsMessage();
        } else if (messageType == 'S') {
            message = new SystemEventMessage();
        } else if (messageType == 'M') {
            message = new QuantityTickSizeMessage();
        } else if (messageType == 'L') {
            message = new PriceTickSizeMessage();
        } else if (messageType == 'R') {
            message = new OrderbookDirectoryMessage();
        } else if (messageType == 'H') {
            message = new OrderbookTradingActionMessage();
        } else if (messageType == 'A') {
            message = new AddOrderMessage();
        } else if (messageType == 'E') {
            message = new OrderExecutedMessage();
        } else if (messageType == 'C') {
            message = new OrderExecutedWithPriceMessage();
        } else if (messageType == 'Y') {
            message = new ExecutionSummaryMessage();
        } else if (messageType == 'P') {
            message = new TradeMessage();
        } else if (messageType == 'B') {
            message = new BrokenTradeMessage();
        } else if (messageType == 'D') {
            message = new OrderDeleteMessage();
        } else if (messageType == 'U') {
            message = new OrderReplaceMessage();
        } else if (messageType == 'I') {
            message = new IndicativePriceQuantityMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
