package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.dispatch;

import java.util.Optional;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.AdjustedClosingPriceMessage;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.EndOfDayTradeSummaryMessage;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.QuotationMessage;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.StockDirectoryMessage;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.StockStatusMessage;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.SystemEventMessage;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.TradeBreakMessage;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.TradeCorrectionMessage;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application.TradeReportMessage;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;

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
        if (messageType == 'C') {
            message = new QuotationMessage();
        } else if (messageType == 'T') {
            message = new TradeReportMessage();
        } else if (messageType == 'X') {
            message = new TradeBreakMessage();
        } else if (messageType == 'Z') {
            message = new TradeCorrectionMessage();
        } else if (messageType == 'S') {
            message = new SystemEventMessage();
        } else if (messageType == 'R') {
            message = new StockDirectoryMessage();
        } else if (messageType == 'H') {
            message = new StockStatusMessage();
        } else if (messageType == 'D') {
            message = new EndOfDayTradeSummaryMessage();
        } else if (messageType == 'G') {
            message = new AdjustedClosingPriceMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
