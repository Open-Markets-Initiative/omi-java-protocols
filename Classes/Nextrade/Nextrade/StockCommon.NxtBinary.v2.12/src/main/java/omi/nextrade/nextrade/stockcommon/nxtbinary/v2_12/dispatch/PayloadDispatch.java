package omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.dispatch;

import java.util.Optional;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.BlockBasketTradeDataMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.BrokersAcitityInformationMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.ClosingPriceTradingQuoteMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.CurrentMovementMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.EquitiesBatchDataMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.EquitiesSnapshot10LevelMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.InvestorActivitiesPerAnIndustryMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.InvestorActivitiesPerAnIssueEodMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.IssueClosingMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.IssueEventMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.MarketOperationScheduleMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.MarketOperationTsMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.MemberFirmImposingLiftingSanctionsMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.MemberInformationMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.PollingDataMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.ProgramTradingActivityPerInvestorMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.ProgramTradingInformationOfTotalAggregatedInformationMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.ProgramTradingInformationPerIssueAggregatedInformationMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.SecuritiesOrderFilledMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.SecuritiesQuote10LevelMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.ShortSellingMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.TopFiveTradersActivitiesMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.TradingActivityBySessionPerAnIssueMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.TriggeringRemovingViMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.types.Message;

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
            message = new SecuritiesQuote10LevelMessage();
        } else if ("B651Q".equals(trCode)) {
            message = new SecuritiesQuote10LevelMessage();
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
        } else if ("B251S".equals(trCode)) {
            message = new EquitiesSnapshot10LevelMessage();
        } else if ("B251Q".equals(trCode)) {
            message = new EquitiesSnapshot10LevelMessage();
        } else if ("C051S".equals(trCode)) {
            message = new InvestorActivitiesPerAnIndustryMessage();
        } else if ("C051Q".equals(trCode)) {
            message = new InvestorActivitiesPerAnIndustryMessage();
        } else if ("B551S".equals(trCode)) {
            message = new CurrentMovementMessage();
        } else if ("B551Q".equals(trCode)) {
            message = new CurrentMovementMessage();
        } else if ("P051S".equals(trCode)) {
            message = new ProgramTradingActivityPerInvestorMessage();
        } else if ("P051Q".equals(trCode)) {
            message = new ProgramTradingActivityPerInvestorMessage();
        } else if ("C351S".equals(trCode)) {
            message = new ProgramTradingInformationPerIssueAggregatedInformationMessage();
        } else if ("C351Q".equals(trCode)) {
            message = new ProgramTradingInformationPerIssueAggregatedInformationMessage();
        } else if ("J051S".equals(trCode)) {
            message = new ProgramTradingInformationOfTotalAggregatedInformationMessage();
        } else if ("J051Q".equals(trCode)) {
            message = new ProgramTradingInformationOfTotalAggregatedInformationMessage();
        } else if ("M451S".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M451Q".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("R351T".equals(trCode)) {
            message = new MemberFirmImposingLiftingSanctionsMessage();
        } else if ("B951S".equals(trCode)) {
            message = new TopFiveTradersActivitiesMessage();
        } else if ("B951Q".equals(trCode)) {
            message = new TopFiveTradersActivitiesMessage();
        } else if ("A051S".equals(trCode)) {
            message = new EquitiesBatchDataMessage();
        } else if ("E051S".equals(trCode)) {
            message = new EquitiesBatchDataMessage();
        } else if ("A051Q".equals(trCode)) {
            message = new EquitiesBatchDataMessage();
        } else if ("E051Q".equals(trCode)) {
            message = new EquitiesBatchDataMessage();
        } else if ("M951T".equals(trCode)) {
            message = new MemberInformationMessage();
        } else if ("E851T".equals(trCode)) {
            message = new MemberInformationMessage();
        } else if ("I651S".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("E651S".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I651Q".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("E651Q".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("C451S".equals(trCode)) {
            message = new BlockBasketTradeDataMessage();
        } else if ("C451Q".equals(trCode)) {
            message = new BlockBasketTradeDataMessage();
        } else if ("C151S".equals(trCode)) {
            message = new InvestorActivitiesPerAnIssueEodMessage();
        } else if ("C151Q".equals(trCode)) {
            message = new InvestorActivitiesPerAnIssueEodMessage();
        } else if ("I851S".equals(trCode)) {
            message = new ShortSellingMessage();
        } else if ("I851Q".equals(trCode)) {
            message = new ShortSellingMessage();
        } else if ("E251S".equals(trCode)) {
            message = new BrokersAcitityInformationMessage();
        } else if ("E251Q".equals(trCode)) {
            message = new BrokersAcitityInformationMessage();
        } else if ("E351S".equals(trCode)) {
            message = new TradingActivityBySessionPerAnIssueMessage();
        } else if ("E351Q".equals(trCode)) {
            message = new TradingActivityBySessionPerAnIssueMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
