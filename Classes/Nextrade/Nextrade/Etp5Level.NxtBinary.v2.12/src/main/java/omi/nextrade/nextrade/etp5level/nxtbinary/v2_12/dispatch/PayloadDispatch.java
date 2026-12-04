package omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.dispatch;

import java.util.Optional;
import omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.messages.application.ClosingPriceTradingQuoteMessage;
import omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.messages.application.IssueClosingMessage;
import omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.messages.application.MarketOperationTsMessage;
import omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.messages.application.MarketOperationTsPlusQuoteMmLpQuotesIncluded5LevelMessage;
import omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.messages.application.PollingDataMessage;
import omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.messages.application.SecuritiesOrderFilledMessage;
import omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.messages.application.SecuritiesOrderFilledPlusQuoteMmLpQuotesIncluded5LevelMessage;
import omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.messages.application.SecuritiesQuoteMmLpQuotesIncluded5LevelMessage;
import omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.messages.application.TriggeringRemovingViMessage;
import omi.nextrade.nextrade.etp5level.nxtbinary.v2_12.types.Message;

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
        } else if ("B753S".equals(trCode)) {
            message = new SecuritiesQuoteMmLpQuotesIncluded5LevelMessage();
        } else if ("G753S".equals(trCode)) {
            message = new SecuritiesOrderFilledPlusQuoteMmLpQuotesIncluded5LevelMessage();
        } else if ("R153S".equals(trCode)) {
            message = new MarketOperationTsPlusQuoteMmLpQuotesIncluded5LevelMessage();
        } else if ("A353S".equals(trCode)) {
            message = new SecuritiesOrderFilledMessage();
        } else if ("A753S".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A653S".equals(trCode)) {
            message = new IssueClosingMessage();
        } else if ("R853S".equals(trCode)) {
            message = new TriggeringRemovingViMessage();
        } else if ("E153S".equals(trCode)) {
            message = new ClosingPriceTradingQuoteMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
