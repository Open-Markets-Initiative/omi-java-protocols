package omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.dispatch;

import java.util.Optional;
import omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.messages.application.ClosingPriceTradingQuoteMessage;
import omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.messages.application.IssueClosingMessage;
import omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.messages.application.MarketOperationTsMessage;
import omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.messages.application.MarketOperationTsPlusQuote3LevelMessage;
import omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.messages.application.PollingDataMessage;
import omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.messages.application.SecuritiesOrderFilledMessage;
import omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.messages.application.SecuritiesOrderFilledPlusQuote3LevelMessage;
import omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.messages.application.SecuritiesQuote3LevelMessage;
import omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.messages.application.TriggeringRemovingViMessage;
import omi.nextrade.nextrade.stock3level.nxtbinary.v2_12.types.Message;

/**
 * Selects the message a Payload branch holds by its TR Code.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a TR Code selects.
     *
     * @param trCode the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String trCode, byte[] data, int offset, int end) {
        Message message;
        if ("I2500".equals(trCode)) {
            message = new PollingDataMessage();
        } else if ("B651S".equals(trCode)) {
            message = new SecuritiesQuote3LevelMessage();
        } else if ("B651Q".equals(trCode)) {
            message = new SecuritiesQuote3LevelMessage();
        } else if ("G751S".equals(trCode)) {
            message = new SecuritiesOrderFilledPlusQuote3LevelMessage();
        } else if ("G751Q".equals(trCode)) {
            message = new SecuritiesOrderFilledPlusQuote3LevelMessage();
        } else if ("R151S".equals(trCode)) {
            message = new MarketOperationTsPlusQuote3LevelMessage();
        } else if ("R151Q".equals(trCode)) {
            message = new MarketOperationTsPlusQuote3LevelMessage();
        } else if ("A351S".equals(trCode)) {
            message = new SecuritiesOrderFilledMessage();
        } else if ("A351Q".equals(trCode)) {
            message = new SecuritiesOrderFilledMessage();
        } else if ("A751S".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A751Q".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A651S".equals(trCode)) {
            message = new IssueClosingMessage();
        } else if ("A651Q".equals(trCode)) {
            message = new IssueClosingMessage();
        } else if ("R851S".equals(trCode)) {
            message = new TriggeringRemovingViMessage();
        } else if ("R851Q".equals(trCode)) {
            message = new TriggeringRemovingViMessage();
        } else if ("E151S".equals(trCode)) {
            message = new ClosingPriceTradingQuoteMessage();
        } else if ("E151Q".equals(trCode)) {
            message = new ClosingPriceTradingQuoteMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
