package omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.dispatch;

import java.util.Optional;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.BlockBasketTradeDataMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.BrokersAcitityInformationMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.ClosingPriceTradingQuoteMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.EquitiesBatchDataMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.EquitiesSnapshotMmLpQuotesIncluded10LevelMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.EtpConstituentsMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.InvestorActivitiesPerAnIssueEodMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.InvestorActivitiesPerCommoditiesMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.IssueClosingMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.IssueEventMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.MarketOperationScheduleMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.MarketOperationTsMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.MemberFirmImposingLiftingSanctionsMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.MemberInformationMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.MmLpInformationMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.PollingDataMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.SecuritiesOrderFilledMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.SecuritiesQuoteMmLpQuotesIncluded10LevelMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.ShortSellingMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.TopFiveTradersActivitiesMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.TradingActivityBySessionPerAnIssueMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application.TriggeringRemovingViMessage;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.Message;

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
            message = new SecuritiesQuoteMmLpQuotesIncluded10LevelMessage();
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
        } else if ("B253S".equals(trCode)) {
            message = new EquitiesSnapshotMmLpQuotesIncluded10LevelMessage();
        } else if ("IC53S".equals(trCode)) {
            message = new InvestorActivitiesPerCommoditiesMessage();
        } else if ("V650S".equals(trCode)) {
            message = new EtpConstituentsMessage();
        } else if ("EA50S".equals(trCode)) {
            message = new EtpConstituentsMessage();
        } else if ("I753S".equals(trCode)) {
            message = new MmLpInformationMessage();
        } else if ("EB53S".equals(trCode)) {
            message = new MmLpInformationMessage();
        } else if ("M453S".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("R350S".equals(trCode)) {
            message = new MemberFirmImposingLiftingSanctionsMessage();
        } else if ("B953S".equals(trCode)) {
            message = new TopFiveTradersActivitiesMessage();
        } else if ("A053S".equals(trCode)) {
            message = new EquitiesBatchDataMessage();
        } else if ("E053S".equals(trCode)) {
            message = new EquitiesBatchDataMessage();
        } else if ("M950S".equals(trCode)) {
            message = new MemberInformationMessage();
        } else if ("E850S".equals(trCode)) {
            message = new MemberInformationMessage();
        } else if ("I653S".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("E653S".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("C453S".equals(trCode)) {
            message = new BlockBasketTradeDataMessage();
        } else if ("C153S".equals(trCode)) {
            message = new InvestorActivitiesPerAnIssueEodMessage();
        } else if ("I853S".equals(trCode)) {
            message = new ShortSellingMessage();
        } else if ("E253S".equals(trCode)) {
            message = new BrokersAcitityInformationMessage();
        } else if ("E353S".equals(trCode)) {
            message = new TradingActivityBySessionPerAnIssueMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
