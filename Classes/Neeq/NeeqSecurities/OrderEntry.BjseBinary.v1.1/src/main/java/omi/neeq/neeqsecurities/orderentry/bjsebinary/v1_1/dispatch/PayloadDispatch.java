package omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.dispatch;

import java.util.Optional;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.AfterHoursBlockTradeTradeCaptureReportAckMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.AfterHoursBlockTradeTradeCaptureReportConfirmationMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.AfterHoursBlockTradeTradeCaptureReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotMatchingExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotMatchingNewOrderMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotMatchingTradeExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeCaptureReportAckMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeCaptureReportConfirmationMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeCaptureReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BusinessRejectMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.CancelRejectMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.CentralizedAuctionExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.CentralizedAuctionNewOrderMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.CentralizedAuctionTradeExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.ConversionExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.ConversionNewOrderMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.HeartbeatMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.InquiryExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.InquiryNewOrderMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.LogonMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.LogoutMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MarketMakingMutualTradeConfirmationTradeCaptureReportAckMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MarketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MarketMakingMutualTradeConfirmationTradeCaptureReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MutualTradeConfirmationTradeCaptureReportAckMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MutualTradeConfirmationTradeCaptureReportConfirmationMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MutualTradeConfirmationTradeCaptureReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.OrderCancelRequestMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.PlatformInfoMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.PlatformStateInfoMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.PutBackExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.PutBackNewOrderMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingAgreedTradeCaptureReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingNonAgreedExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingNonAgreedNewOrderMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.ReportFinishedMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.ReportSynchronizationMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.SubscriptionExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.SubscriptionNewOrderMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.TenderOfferAcceptanceExecutionReportMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.TenderOfferAcceptanceNewOrderMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.TradingSessionStatusMessage;
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.types.Message;

/**
 * Selects the message a Payload branch holds by its Msg Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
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
    public static Optional<Message> decode(long msgType, byte[] data, int offset, int end) {
        Message message;
        if (msgType == 1L) {
            message = new LogonMessage();
        } else if (msgType == 2L) {
            message = new LogoutMessage();
        } else if (msgType == 3L) {
            message = new HeartbeatMessage();
        } else if (msgType == 4L) {
            message = new BusinessRejectMessage();
        } else if (msgType == 5L) {
            message = new ReportSynchronizationMessage();
        } else if (msgType == 6L) {
            message = new PlatformStateInfoMessage();
        } else if (msgType == 7L) {
            message = new ReportFinishedMessage();
        } else if (msgType == 9L) {
            message = new PlatformInfoMessage();
        } else if (msgType == 10L) {
            message = new TradingSessionStatusMessage();
        } else if (msgType == 101010L) {
            message = new BondSpotMatchingNewOrderMessage();
        } else if (msgType == 101040L) {
            message = new CentralizedAuctionNewOrderMessage();
        } else if (msgType == 101041L) {
            message = new ConversionNewOrderMessage();
        } else if (msgType == 101042L) {
            message = new InquiryNewOrderMessage();
        } else if (msgType == 101043L) {
            message = new SubscriptionNewOrderMessage();
        } else if (msgType == 101044L) {
            message = new PutBackNewOrderMessage();
        } else if (msgType == 101045L) {
            message = new TenderOfferAcceptanceNewOrderMessage();
        } else if (msgType == 101050L) {
            message = new RefinancingSecuritiesLendingNonAgreedNewOrderMessage();
        } else if (msgType == 102000L) {
            message = new OrderCancelRequestMessage();
        } else if (msgType == 201000L) {
            message = new CancelRejectMessage();
        } else if (msgType == 202010L) {
            message = new BondSpotMatchingExecutionReportMessage();
        } else if (msgType == 202040L) {
            message = new CentralizedAuctionExecutionReportMessage();
        } else if (msgType == 202041L) {
            message = new ConversionExecutionReportMessage();
        } else if (msgType == 202042L) {
            message = new InquiryExecutionReportMessage();
        } else if (msgType == 202043L) {
            message = new SubscriptionExecutionReportMessage();
        } else if (msgType == 202044L) {
            message = new PutBackExecutionReportMessage();
        } else if (msgType == 202045L) {
            message = new TenderOfferAcceptanceExecutionReportMessage();
        } else if (msgType == 202050L) {
            message = new RefinancingSecuritiesLendingNonAgreedExecutionReportMessage();
        } else if (msgType == 203010L) {
            message = new BondSpotMatchingTradeExecutionReportMessage();
        } else if (msgType == 203040L) {
            message = new CentralizedAuctionTradeExecutionReportMessage();
        } else if (msgType == 203050L) {
            message = new RefinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage();
        } else if (msgType == 103031L) {
            message = new BondSpotNegotiatedTradeCaptureReportMessage();
        } else if (msgType == 103051L) {
            message = new RefinancingSecuritiesLendingAgreedTradeCaptureReportMessage();
        } else if (msgType == 103060L) {
            message = new MutualTradeConfirmationTradeCaptureReportMessage();
        } else if (msgType == 103061L) {
            message = new MarketMakingMutualTradeConfirmationTradeCaptureReportMessage();
        } else if (msgType == 103062L) {
            message = new AfterHoursBlockTradeTradeCaptureReportMessage();
        } else if (msgType == 204031L) {
            message = new BondSpotNegotiatedTradeCaptureReportAckMessage();
        } else if (msgType == 204051L) {
            message = new RefinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage();
        } else if (msgType == 204060L) {
            message = new MutualTradeConfirmationTradeCaptureReportAckMessage();
        } else if (msgType == 204061L) {
            message = new MarketMakingMutualTradeConfirmationTradeCaptureReportAckMessage();
        } else if (msgType == 204062L) {
            message = new AfterHoursBlockTradeTradeCaptureReportAckMessage();
        } else if (msgType == 205031L) {
            message = new BondSpotNegotiatedTradeCaptureReportConfirmationMessage();
        } else if (msgType == 205051L) {
            message = new RefinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage();
        } else if (msgType == 205060L) {
            message = new MutualTradeConfirmationTradeCaptureReportConfirmationMessage();
        } else if (msgType == 205061L) {
            message = new MarketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage();
        } else if (msgType == 205062L) {
            message = new AfterHoursBlockTradeTradeCaptureReportConfirmationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
