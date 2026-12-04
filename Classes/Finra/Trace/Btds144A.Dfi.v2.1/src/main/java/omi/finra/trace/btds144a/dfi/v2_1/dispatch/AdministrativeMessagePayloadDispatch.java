package omi.finra.trace.btds144a.dfi.v2_1.dispatch;

import java.util.Optional;
import omi.finra.trace.btds144a.dfi.v2_1.messages.application.DailyTradeSummaryMessage;
import omi.finra.trace.btds144a.dfi.v2_1.messages.application.GeneralAdministrativeMessage;
import omi.finra.trace.btds144a.dfi.v2_1.messages.application.MarketBreadthMessage;
import omi.finra.trace.btds144a.dfi.v2_1.messages.application.MarketSentimentAllSecuritiesMessage;
import omi.finra.trace.btds144a.dfi.v2_1.messages.application.MarketSentimentChurchBondsMessage;
import omi.finra.trace.btds144a.dfi.v2_1.messages.application.MarketSentimentConvertibleBondsMessage;
import omi.finra.trace.btds144a.dfi.v2_1.messages.application.MarketSentimentEquityLinkedNotesMessage;
import omi.finra.trace.btds144a.dfi.v2_1.messages.application.MarketSentimentHighYieldMessage;
import omi.finra.trace.btds144a.dfi.v2_1.messages.application.MarketSentimentInvestmentGradeMessage;
import omi.finra.trace.btds144a.dfi.v2_1.messages.application.TradingHaltMessage;
import omi.finra.trace.btds144a.dfi.v2_1.types.Message;

/**
 * Selects the message a Administrative Message Payload branch holds by its Administrative Message Type.
 */
public final class AdministrativeMessagePayloadDispatch {

    private AdministrativeMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Administrative Message Type selects.
     *
     * @param administrativeMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char administrativeMessageType, byte[] data, int offset, int end) {
        Message message;
        if (administrativeMessageType == 'E') {
            message = new DailyTradeSummaryMessage();
        } else if (administrativeMessageType == 'H') {
            message = new TradingHaltMessage();
        } else if (administrativeMessageType == 'A') {
            message = new GeneralAdministrativeMessage();
        } else if (administrativeMessageType == '1') {
            message = new MarketBreadthMessage();
        } else if (administrativeMessageType == '2') {
            message = new MarketSentimentAllSecuritiesMessage();
        } else if (administrativeMessageType == '3') {
            message = new MarketSentimentInvestmentGradeMessage();
        } else if (administrativeMessageType == '4') {
            message = new MarketSentimentHighYieldMessage();
        } else if (administrativeMessageType == '5') {
            message = new MarketSentimentConvertibleBondsMessage();
        } else if (administrativeMessageType == '6') {
            message = new MarketSentimentChurchBondsMessage();
        } else if (administrativeMessageType == '7') {
            message = new MarketSentimentEquityLinkedNotesMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
