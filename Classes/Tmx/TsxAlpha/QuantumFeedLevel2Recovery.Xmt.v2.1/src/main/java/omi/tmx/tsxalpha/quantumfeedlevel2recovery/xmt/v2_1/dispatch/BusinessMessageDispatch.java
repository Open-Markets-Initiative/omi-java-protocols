package omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.dispatch;

import java.util.Optional;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.MarketStateUpdateMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.OrderBookMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.OrderBookedMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.OrderCancelledMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.OrderPriceTimeAssignedMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.StockStatusMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.SymbolStatusMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.TradeCancelledMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.TradeCancelledTermsMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.TradeCorrectionMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.TradeCorrectionTermsMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.TradeReportMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application.TradeReportTermsMessage;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.Message;

/**
 * Selects the message a Business Message branch holds by its Msg Type.
 */
public final class BusinessMessageDispatch {

    private BusinessMessageDispatch() {
    }

    /**
     * Decodes the message a Msg Type selects.
     *
     * @param msgType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char msgType, byte[] data, int offset, int end) {
        Message message;
        if (msgType == 'J') {
            message = new SymbolStatusMessage();
        } else if (msgType == 'G') {
            message = new OrderBookMessage();
        } else if (msgType == 'E') {
            message = new MarketStateUpdateMessage();
        } else if (msgType == 'P') {
            message = new OrderBookedMessage();
        } else if (msgType == 'Q') {
            message = new OrderCancelledMessage();
        } else if (msgType == 'R') {
            message = new OrderPriceTimeAssignedMessage();
        } else if (msgType == 'I') {
            message = new StockStatusMessage();
        } else if (msgType == 'S') {
            message = new TradeReportMessage();
        } else if (msgType == 'p') {
            message = new TradeReportTermsMessage();
        } else if (msgType == 'T') {
            message = new TradeCancelledMessage();
        } else if (msgType == 'q') {
            message = new TradeCancelledTermsMessage();
        } else if (msgType == 'U') {
            message = new TradeCorrectionMessage();
        } else if (msgType == 'r') {
            message = new TradeCorrectionTermsMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
