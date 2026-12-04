package omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.dispatch;

import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.AfterHoursBlockTradeTradeCaptureReportAckMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.AfterHoursBlockTradeTradeCaptureReportConfirmationMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.AfterHoursBlockTradeTradeCaptureReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotMatchingExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotMatchingNewOrderMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotMatchingTradeExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeCaptureReportAckMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeCaptureReportConfirmationMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeCaptureReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.BusinessRejectMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.CancelRejectMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.CentralizedAuctionExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.CentralizedAuctionNewOrderMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.CentralizedAuctionTradeExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.ConversionExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.ConversionNewOrderMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.InquiryExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.InquiryNewOrderMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.LogonMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.LogoutMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MarketMakingMutualTradeConfirmationTradeCaptureReportAckMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MarketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MarketMakingMutualTradeConfirmationTradeCaptureReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MutualTradeConfirmationTradeCaptureReportAckMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MutualTradeConfirmationTradeCaptureReportConfirmationMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.MutualTradeConfirmationTradeCaptureReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.OrderCancelRequestMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.PlatformStateInfoMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.PutBackExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.PutBackNewOrderMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingAgreedTradeCaptureReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingNonAgreedExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingNonAgreedNewOrderMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.ReportFinishedMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.SubscriptionExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.SubscriptionNewOrderMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.TenderOfferAcceptanceExecutionReportMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.TenderOfferAcceptanceNewOrderMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.TradingSessionStatusMessage;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final BusinessRejectMessage businessRejectMessage = new BusinessRejectMessage();

    private final PlatformStateInfoMessage platformStateInfoMessage = new PlatformStateInfoMessage();

    private final ReportFinishedMessage reportFinishedMessage = new ReportFinishedMessage();

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final BondSpotMatchingNewOrderMessage bondSpotMatchingNewOrderMessage = new BondSpotMatchingNewOrderMessage();

    private final CentralizedAuctionNewOrderMessage centralizedAuctionNewOrderMessage = new CentralizedAuctionNewOrderMessage();

    private final ConversionNewOrderMessage conversionNewOrderMessage = new ConversionNewOrderMessage();

    private final InquiryNewOrderMessage inquiryNewOrderMessage = new InquiryNewOrderMessage();

    private final SubscriptionNewOrderMessage subscriptionNewOrderMessage = new SubscriptionNewOrderMessage();

    private final PutBackNewOrderMessage putBackNewOrderMessage = new PutBackNewOrderMessage();

    private final TenderOfferAcceptanceNewOrderMessage tenderOfferAcceptanceNewOrderMessage = new TenderOfferAcceptanceNewOrderMessage();

    private final RefinancingSecuritiesLendingNonAgreedNewOrderMessage refinancingSecuritiesLendingNonAgreedNewOrderMessage = new RefinancingSecuritiesLendingNonAgreedNewOrderMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final CancelRejectMessage cancelRejectMessage = new CancelRejectMessage();

    private final BondSpotMatchingExecutionReportMessage bondSpotMatchingExecutionReportMessage = new BondSpotMatchingExecutionReportMessage();

    private final CentralizedAuctionExecutionReportMessage centralizedAuctionExecutionReportMessage = new CentralizedAuctionExecutionReportMessage();

    private final ConversionExecutionReportMessage conversionExecutionReportMessage = new ConversionExecutionReportMessage();

    private final InquiryExecutionReportMessage inquiryExecutionReportMessage = new InquiryExecutionReportMessage();

    private final SubscriptionExecutionReportMessage subscriptionExecutionReportMessage = new SubscriptionExecutionReportMessage();

    private final PutBackExecutionReportMessage putBackExecutionReportMessage = new PutBackExecutionReportMessage();

    private final TenderOfferAcceptanceExecutionReportMessage tenderOfferAcceptanceExecutionReportMessage = new TenderOfferAcceptanceExecutionReportMessage();

    private final RefinancingSecuritiesLendingNonAgreedExecutionReportMessage refinancingSecuritiesLendingNonAgreedExecutionReportMessage = new RefinancingSecuritiesLendingNonAgreedExecutionReportMessage();

    private final BondSpotMatchingTradeExecutionReportMessage bondSpotMatchingTradeExecutionReportMessage = new BondSpotMatchingTradeExecutionReportMessage();

    private final CentralizedAuctionTradeExecutionReportMessage centralizedAuctionTradeExecutionReportMessage = new CentralizedAuctionTradeExecutionReportMessage();

    private final RefinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage refinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage = new RefinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage();

    private final BondSpotNegotiatedTradeCaptureReportMessage bondSpotNegotiatedTradeCaptureReportMessage = new BondSpotNegotiatedTradeCaptureReportMessage();

    private final RefinancingSecuritiesLendingAgreedTradeCaptureReportMessage refinancingSecuritiesLendingAgreedTradeCaptureReportMessage = new RefinancingSecuritiesLendingAgreedTradeCaptureReportMessage();

    private final MutualTradeConfirmationTradeCaptureReportMessage mutualTradeConfirmationTradeCaptureReportMessage = new MutualTradeConfirmationTradeCaptureReportMessage();

    private final MarketMakingMutualTradeConfirmationTradeCaptureReportMessage marketMakingMutualTradeConfirmationTradeCaptureReportMessage = new MarketMakingMutualTradeConfirmationTradeCaptureReportMessage();

    private final AfterHoursBlockTradeTradeCaptureReportMessage afterHoursBlockTradeTradeCaptureReportMessage = new AfterHoursBlockTradeTradeCaptureReportMessage();

    private final BondSpotNegotiatedTradeCaptureReportAckMessage bondSpotNegotiatedTradeCaptureReportAckMessage = new BondSpotNegotiatedTradeCaptureReportAckMessage();

    private final RefinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage refinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage = new RefinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage();

    private final MutualTradeConfirmationTradeCaptureReportAckMessage mutualTradeConfirmationTradeCaptureReportAckMessage = new MutualTradeConfirmationTradeCaptureReportAckMessage();

    private final MarketMakingMutualTradeConfirmationTradeCaptureReportAckMessage marketMakingMutualTradeConfirmationTradeCaptureReportAckMessage = new MarketMakingMutualTradeConfirmationTradeCaptureReportAckMessage();

    private final AfterHoursBlockTradeTradeCaptureReportAckMessage afterHoursBlockTradeTradeCaptureReportAckMessage = new AfterHoursBlockTradeTradeCaptureReportAckMessage();

    private final BondSpotNegotiatedTradeCaptureReportConfirmationMessage bondSpotNegotiatedTradeCaptureReportConfirmationMessage = new BondSpotNegotiatedTradeCaptureReportConfirmationMessage();

    private final RefinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage refinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage = new RefinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage();

    private final MutualTradeConfirmationTradeCaptureReportConfirmationMessage mutualTradeConfirmationTradeCaptureReportConfirmationMessage = new MutualTradeConfirmationTradeCaptureReportConfirmationMessage();

    private final MarketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage marketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage = new MarketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage();

    private final AfterHoursBlockTradeTradeCaptureReportConfirmationMessage afterHoursBlockTradeTradeCaptureReportConfirmationMessage = new AfterHoursBlockTradeTradeCaptureReportConfirmationMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 1L) {
            logonMessage.wrap(buffer, offset, end);
            return logonMessage;
        }
        if (msgType == 2L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (msgType == 4L) {
            businessRejectMessage.wrap(buffer, offset, end);
            return businessRejectMessage;
        }
        if (msgType == 6L) {
            platformStateInfoMessage.wrap(buffer, offset, end);
            return platformStateInfoMessage;
        }
        if (msgType == 7L) {
            reportFinishedMessage.wrap(buffer, offset, end);
            return reportFinishedMessage;
        }
        if (msgType == 10L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (msgType == 101010L) {
            bondSpotMatchingNewOrderMessage.wrap(buffer, offset, end);
            return bondSpotMatchingNewOrderMessage;
        }
        if (msgType == 101040L) {
            centralizedAuctionNewOrderMessage.wrap(buffer, offset, end);
            return centralizedAuctionNewOrderMessage;
        }
        if (msgType == 101041L) {
            conversionNewOrderMessage.wrap(buffer, offset, end);
            return conversionNewOrderMessage;
        }
        if (msgType == 101042L) {
            inquiryNewOrderMessage.wrap(buffer, offset, end);
            return inquiryNewOrderMessage;
        }
        if (msgType == 101043L) {
            subscriptionNewOrderMessage.wrap(buffer, offset, end);
            return subscriptionNewOrderMessage;
        }
        if (msgType == 101044L) {
            putBackNewOrderMessage.wrap(buffer, offset, end);
            return putBackNewOrderMessage;
        }
        if (msgType == 101045L) {
            tenderOfferAcceptanceNewOrderMessage.wrap(buffer, offset, end);
            return tenderOfferAcceptanceNewOrderMessage;
        }
        if (msgType == 101050L) {
            refinancingSecuritiesLendingNonAgreedNewOrderMessage.wrap(buffer, offset, end);
            return refinancingSecuritiesLendingNonAgreedNewOrderMessage;
        }
        if (msgType == 102000L) {
            orderCancelRequestMessage.wrap(buffer, offset, end);
            return orderCancelRequestMessage;
        }
        if (msgType == 201000L) {
            cancelRejectMessage.wrap(buffer, offset, end);
            return cancelRejectMessage;
        }
        if (msgType == 202010L) {
            bondSpotMatchingExecutionReportMessage.wrap(buffer, offset, end);
            return bondSpotMatchingExecutionReportMessage;
        }
        if (msgType == 202040L) {
            centralizedAuctionExecutionReportMessage.wrap(buffer, offset, end);
            return centralizedAuctionExecutionReportMessage;
        }
        if (msgType == 202041L) {
            conversionExecutionReportMessage.wrap(buffer, offset, end);
            return conversionExecutionReportMessage;
        }
        if (msgType == 202042L) {
            inquiryExecutionReportMessage.wrap(buffer, offset, end);
            return inquiryExecutionReportMessage;
        }
        if (msgType == 202043L) {
            subscriptionExecutionReportMessage.wrap(buffer, offset, end);
            return subscriptionExecutionReportMessage;
        }
        if (msgType == 202044L) {
            putBackExecutionReportMessage.wrap(buffer, offset, end);
            return putBackExecutionReportMessage;
        }
        if (msgType == 202045L) {
            tenderOfferAcceptanceExecutionReportMessage.wrap(buffer, offset, end);
            return tenderOfferAcceptanceExecutionReportMessage;
        }
        if (msgType == 202050L) {
            refinancingSecuritiesLendingNonAgreedExecutionReportMessage.wrap(buffer, offset, end);
            return refinancingSecuritiesLendingNonAgreedExecutionReportMessage;
        }
        if (msgType == 203010L) {
            bondSpotMatchingTradeExecutionReportMessage.wrap(buffer, offset, end);
            return bondSpotMatchingTradeExecutionReportMessage;
        }
        if (msgType == 203040L) {
            centralizedAuctionTradeExecutionReportMessage.wrap(buffer, offset, end);
            return centralizedAuctionTradeExecutionReportMessage;
        }
        if (msgType == 203050L) {
            refinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage.wrap(buffer, offset, end);
            return refinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage;
        }
        if (msgType == 103031L) {
            bondSpotNegotiatedTradeCaptureReportMessage.wrap(buffer, offset, end);
            return bondSpotNegotiatedTradeCaptureReportMessage;
        }
        if (msgType == 103051L) {
            refinancingSecuritiesLendingAgreedTradeCaptureReportMessage.wrap(buffer, offset, end);
            return refinancingSecuritiesLendingAgreedTradeCaptureReportMessage;
        }
        if (msgType == 103060L) {
            mutualTradeConfirmationTradeCaptureReportMessage.wrap(buffer, offset, end);
            return mutualTradeConfirmationTradeCaptureReportMessage;
        }
        if (msgType == 103061L) {
            marketMakingMutualTradeConfirmationTradeCaptureReportMessage.wrap(buffer, offset, end);
            return marketMakingMutualTradeConfirmationTradeCaptureReportMessage;
        }
        if (msgType == 103062L) {
            afterHoursBlockTradeTradeCaptureReportMessage.wrap(buffer, offset, end);
            return afterHoursBlockTradeTradeCaptureReportMessage;
        }
        if (msgType == 204031L) {
            bondSpotNegotiatedTradeCaptureReportAckMessage.wrap(buffer, offset, end);
            return bondSpotNegotiatedTradeCaptureReportAckMessage;
        }
        if (msgType == 204051L) {
            refinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage.wrap(buffer, offset, end);
            return refinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage;
        }
        if (msgType == 204060L) {
            mutualTradeConfirmationTradeCaptureReportAckMessage.wrap(buffer, offset, end);
            return mutualTradeConfirmationTradeCaptureReportAckMessage;
        }
        if (msgType == 204061L) {
            marketMakingMutualTradeConfirmationTradeCaptureReportAckMessage.wrap(buffer, offset, end);
            return marketMakingMutualTradeConfirmationTradeCaptureReportAckMessage;
        }
        if (msgType == 204062L) {
            afterHoursBlockTradeTradeCaptureReportAckMessage.wrap(buffer, offset, end);
            return afterHoursBlockTradeTradeCaptureReportAckMessage;
        }
        if (msgType == 205031L) {
            bondSpotNegotiatedTradeCaptureReportConfirmationMessage.wrap(buffer, offset, end);
            return bondSpotNegotiatedTradeCaptureReportConfirmationMessage;
        }
        if (msgType == 205051L) {
            refinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage.wrap(buffer, offset, end);
            return refinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage;
        }
        if (msgType == 205060L) {
            mutualTradeConfirmationTradeCaptureReportConfirmationMessage.wrap(buffer, offset, end);
            return mutualTradeConfirmationTradeCaptureReportConfirmationMessage;
        }
        if (msgType == 205061L) {
            marketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage.wrap(buffer, offset, end);
            return marketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage;
        }
        if (msgType == 205062L) {
            afterHoursBlockTradeTradeCaptureReportConfirmationMessage.wrap(buffer, offset, end);
            return afterHoursBlockTradeTradeCaptureReportConfirmationMessage;
        }
        return null;
    }
}
