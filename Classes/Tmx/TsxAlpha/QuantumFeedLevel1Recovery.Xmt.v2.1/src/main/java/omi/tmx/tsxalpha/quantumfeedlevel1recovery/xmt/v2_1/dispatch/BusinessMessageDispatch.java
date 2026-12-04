package omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.dispatch;

import java.util.Optional;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.messages.application.EquityQuoteMessage;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.messages.application.StockStatusMessage;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.messages.application.SymbolStatusMessage;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.messages.application.TradeCancelledMessage;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.messages.application.TradeMessage;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.types.Message;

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
            message = new TradeMessage();
        } else if (msgType == 't') {
            message = new TradeCancelledMessage();
        } else if (msgType == 'v') {
            message = new StockStatusMessage();
        } else if (msgType == 'w') {
            message = new EquityQuoteMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
