package omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.dispatch;

import java.util.Optional;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.AssignCopNoOrdersMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.AssignCopOrdersMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.AssignLimitMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.MarketStateUpdateMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.MocImbalanceMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookedMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookedTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderCancelledMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderCancelledTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderPriceTimeAssignedMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderPriceTimeAssignedTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.StockStatusMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.SymbolStatusMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCancelledMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCancelledTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCorrectionMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCorrectionTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeReportMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeReportTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Message;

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
        } else if (msgType == 'j') {
            message = new OrderBookTermsMessage();
        } else if (msgType == 'A') {
            message = new AssignCopOrdersMessage();
        } else if (msgType == 'B') {
            message = new AssignCopNoOrdersMessage();
        } else if (msgType == 'C') {
            message = new AssignLimitMessage();
        } else if (msgType == 'E') {
            message = new MarketStateUpdateMessage();
        } else if (msgType == 'F') {
            message = new MocImbalanceMessage();
        } else if (msgType == 'P') {
            message = new OrderBookedMessage();
        } else if (msgType == 'm') {
            message = new OrderBookedTermsMessage();
        } else if (msgType == 'Q') {
            message = new OrderCancelledMessage();
        } else if (msgType == 'n') {
            message = new OrderCancelledTermsMessage();
        } else if (msgType == 'R') {
            message = new OrderPriceTimeAssignedMessage();
        } else if (msgType == 'o') {
            message = new OrderPriceTimeAssignedTermsMessage();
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
