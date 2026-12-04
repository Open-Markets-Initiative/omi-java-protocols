package omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_6.dispatch;

import java.util.Optional;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_6.messages.application.MocImbalanceMessage;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_6.messages.application.QuoteMessage;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_6.messages.application.StockStatusMessage;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_6.messages.application.SymbolStatusMessage;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_6.messages.application.TradeCancelledMessage;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_6.messages.application.TradeReportMessage;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_6.types.Message;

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
        } else if (msgType == 's') {
            message = new TradeReportMessage();
        } else if (msgType == 't') {
            message = new TradeCancelledMessage();
        } else if (msgType == 'u') {
            message = new MocImbalanceMessage();
        } else if (msgType == 'v') {
            message = new StockStatusMessage();
        } else if (msgType == 'w') {
            message = new QuoteMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
