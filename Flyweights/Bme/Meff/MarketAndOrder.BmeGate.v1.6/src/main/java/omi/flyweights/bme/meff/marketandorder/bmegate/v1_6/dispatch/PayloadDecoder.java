package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.dispatch;

import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.BusinessMessageRejectMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.DeltaProtectionParametersAckNackMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.DeltaProtectionParametersMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.ExecutionPrivateInformation1LegBuyMarketOrderMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.ExecutionPrivateInformation1LegSellMarketOrderMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.ExecutionPrivateInformation2LegsMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.FamilyStatusMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.HeartbeatMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.IndicationOfInterestMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.LogonMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.LogonResponseMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.LogoutResponseMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.MassOrderquoteCancellationCompletionMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.MassOrderquoteCancellationMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.MassOrderquoteCancellationRejectMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.NetworkStatusMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.NewQuoteMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.NewsMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.OrderAndQuoteClientDataMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.OrderAndQuoteClientDataParametersAckNackMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.OrderBookClearMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.OrderCancelRejectMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.OrderCancellationMarketMemberMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.OrderCancellationRequestMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.OrderMarketPreTransparencyInformationMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.QuoteCancellationMarketMemberMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.QuoteCancellationRequestMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.QuoteMarketPreTransparencyInformationMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.QuoteModificationRequestMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.QuoteStatusMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.RejectMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.RfqMarketPreTransparencyInformationMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.SecurityListCancellationReportMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.SecurityListMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.SecurityListUpdateReportMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.SecurityStatusMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.SimpleNewOrderMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.SimpleNewOrderWithClientDataMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.SimpleOrderModificationMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.SimpleOrderModificationWithClientDataMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.SimpleOrderStatusMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.StatisticsMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.TopOfBookMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.TradeMarketPostTransparencyInformationFullDepthMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.TradeMarketPostTransparencyInformationTopOfBookMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.TradeTradeAmendmentOrCancellationMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application.TradingSessionStatusMessage;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LogonResponseMessage logonResponseMessage = new LogonResponseMessage();

    private final LogoutResponseMessage logoutResponseMessage = new LogoutResponseMessage();

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

    private final NetworkStatusMessage networkStatusMessage = new NetworkStatusMessage();

    private final LogonMessage logonMessage = new LogonMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final NewsMessage newsMessage = new NewsMessage();

    private final SecurityListCancellationReportMessage securityListCancellationReportMessage = new SecurityListCancellationReportMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

    private final SecurityListMessage securityListMessage = new SecurityListMessage();

    private final SecurityListUpdateReportMessage securityListUpdateReportMessage = new SecurityListUpdateReportMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final FamilyStatusMessage familyStatusMessage = new FamilyStatusMessage();

    private final OrderBookClearMessage orderBookClearMessage = new OrderBookClearMessage();

    private final OrderMarketPreTransparencyInformationMessage orderMarketPreTransparencyInformationMessage = new OrderMarketPreTransparencyInformationMessage();

    private final QuoteMarketPreTransparencyInformationMessage quoteMarketPreTransparencyInformationMessage = new QuoteMarketPreTransparencyInformationMessage();

    private final OrderCancellationMarketMemberMessage orderCancellationMarketMemberMessage = new OrderCancellationMarketMemberMessage();

    private final QuoteCancellationMarketMemberMessage quoteCancellationMarketMemberMessage = new QuoteCancellationMarketMemberMessage();

    private final TradeMarketPostTransparencyInformationTopOfBookMessage tradeMarketPostTransparencyInformationTopOfBookMessage = new TradeMarketPostTransparencyInformationTopOfBookMessage();

    private final TradeTradeAmendmentOrCancellationMessage tradeTradeAmendmentOrCancellationMessage = new TradeTradeAmendmentOrCancellationMessage();

    private final TradeMarketPostTransparencyInformationFullDepthMessage tradeMarketPostTransparencyInformationFullDepthMessage = new TradeMarketPostTransparencyInformationFullDepthMessage();

    private final IndicationOfInterestMessage indicationOfInterestMessage = new IndicationOfInterestMessage();

    private final RfqMarketPreTransparencyInformationMessage rfqMarketPreTransparencyInformationMessage = new RfqMarketPreTransparencyInformationMessage();

    private final TopOfBookMessage topOfBookMessage = new TopOfBookMessage();

    private final OrderAndQuoteClientDataMessage orderAndQuoteClientDataMessage = new OrderAndQuoteClientDataMessage();

    private final DeltaProtectionParametersMessage deltaProtectionParametersMessage = new DeltaProtectionParametersMessage();

    private final SimpleNewOrderMessage simpleNewOrderMessage = new SimpleNewOrderMessage();

    private final SimpleNewOrderWithClientDataMessage simpleNewOrderWithClientDataMessage = new SimpleNewOrderWithClientDataMessage();

    private final SimpleOrderModificationMessage simpleOrderModificationMessage = new SimpleOrderModificationMessage();

    private final SimpleOrderModificationWithClientDataMessage simpleOrderModificationWithClientDataMessage = new SimpleOrderModificationWithClientDataMessage();

    private final OrderCancellationRequestMessage orderCancellationRequestMessage = new OrderCancellationRequestMessage();

    private final NewQuoteMessage newQuoteMessage = new NewQuoteMessage();

    private final QuoteModificationRequestMessage quoteModificationRequestMessage = new QuoteModificationRequestMessage();

    private final QuoteCancellationRequestMessage quoteCancellationRequestMessage = new QuoteCancellationRequestMessage();

    private final MassOrderquoteCancellationMessage massOrderquoteCancellationMessage = new MassOrderquoteCancellationMessage();

    private final OrderAndQuoteClientDataParametersAckNackMessage orderAndQuoteClientDataParametersAckNackMessage = new OrderAndQuoteClientDataParametersAckNackMessage();

    private final DeltaProtectionParametersAckNackMessage deltaProtectionParametersAckNackMessage = new DeltaProtectionParametersAckNackMessage();

    private final SimpleOrderStatusMessage simpleOrderStatusMessage = new SimpleOrderStatusMessage();

    private final QuoteStatusMessage quoteStatusMessage = new QuoteStatusMessage();

    private final OrderCancelRejectMessage orderCancelRejectMessage = new OrderCancelRejectMessage();

    private final MassOrderquoteCancellationCompletionMessage massOrderquoteCancellationCompletionMessage = new MassOrderquoteCancellationCompletionMessage();

    private final MassOrderquoteCancellationRejectMessage massOrderquoteCancellationRejectMessage = new MassOrderquoteCancellationRejectMessage();

    private final BusinessMessageRejectMessage businessMessageRejectMessage = new BusinessMessageRejectMessage();

    private final ExecutionPrivateInformation2LegsMessage executionPrivateInformation2LegsMessage = new ExecutionPrivateInformation2LegsMessage();

    private final TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage tradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage = new TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage();

    private final TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage tradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage = new TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage();

    private final TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage tradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage = new TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage();

    private final ExecutionPrivateInformation1LegBuyMarketOrderMessage executionPrivateInformation1LegBuyMarketOrderMessage = new ExecutionPrivateInformation1LegBuyMarketOrderMessage();

    private final ExecutionPrivateInformation1LegSellMarketOrderMessage executionPrivateInformation1LegSellMarketOrderMessage = new ExecutionPrivateInformation1LegSellMarketOrderMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 8L) {
            logonResponseMessage.wrap(buffer, offset, end);
            return logonResponseMessage;
        }
        if (messageType == 11L) {
            logoutResponseMessage.wrap(buffer, offset, end);
            return logoutResponseMessage;
        }
        if (messageType == 48L) {
            heartbeatMessage.wrap(buffer, offset, end);
            return heartbeatMessage;
        }
        if (messageType == 10L) {
            networkStatusMessage.wrap(buffer, offset, end);
            return networkStatusMessage;
        }
        if (messageType == 65L) {
            logonMessage.wrap(buffer, offset, end);
            return logonMessage;
        }
        if (messageType == 13L) {
            rejectMessage.wrap(buffer, offset, end);
            return rejectMessage;
        }
        if (messageType == 104L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (messageType == 66L) {
            newsMessage.wrap(buffer, offset, end);
            return newsMessage;
        }
        if (messageType == 120L) {
            securityListCancellationReportMessage.wrap(buffer, offset, end);
            return securityListCancellationReportMessage;
        }
        if (messageType == 132L) {
            statisticsMessage.wrap(buffer, offset, end);
            return statisticsMessage;
        }
        if (messageType == 121L) {
            securityListMessage.wrap(buffer, offset, end);
            return securityListMessage;
        }
        if (messageType == 128L) {
            securityListUpdateReportMessage.wrap(buffer, offset, end);
            return securityListUpdateReportMessage;
        }
        if (messageType == 102L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (messageType == 137L) {
            familyStatusMessage.wrap(buffer, offset, end);
            return familyStatusMessage;
        }
        if (messageType == 129L) {
            orderBookClearMessage.wrap(buffer, offset, end);
            return orderBookClearMessage;
        }
        if (messageType == 3L) {
            orderMarketPreTransparencyInformationMessage.wrap(buffer, offset, end);
            return orderMarketPreTransparencyInformationMessage;
        }
        if (messageType == 7L) {
            quoteMarketPreTransparencyInformationMessage.wrap(buffer, offset, end);
            return quoteMarketPreTransparencyInformationMessage;
        }
        if (messageType == 1L) {
            orderCancellationMarketMemberMessage.wrap(buffer, offset, end);
            return orderCancellationMarketMemberMessage;
        }
        if (messageType == 5L) {
            quoteCancellationMarketMemberMessage.wrap(buffer, offset, end);
            return quoteCancellationMarketMemberMessage;
        }
        if (messageType == 16L) {
            tradeMarketPostTransparencyInformationTopOfBookMessage.wrap(buffer, offset, end);
            return tradeMarketPostTransparencyInformationTopOfBookMessage;
        }
        if (messageType == 24L) {
            tradeTradeAmendmentOrCancellationMessage.wrap(buffer, offset, end);
            return tradeTradeAmendmentOrCancellationMessage;
        }
        if (messageType == 17L) {
            tradeMarketPostTransparencyInformationFullDepthMessage.wrap(buffer, offset, end);
            return tradeMarketPostTransparencyInformationFullDepthMessage;
        }
        if (messageType == 54L) {
            indicationOfInterestMessage.wrap(buffer, offset, end);
            return indicationOfInterestMessage;
        }
        if (messageType == 133L) {
            rfqMarketPreTransparencyInformationMessage.wrap(buffer, offset, end);
            return rfqMarketPreTransparencyInformationMessage;
        }
        if (messageType == 130L) {
            topOfBookMessage.wrap(buffer, offset, end);
            return topOfBookMessage;
        }
        if (messageType == 111L) {
            orderAndQuoteClientDataMessage.wrap(buffer, offset, end);
            return orderAndQuoteClientDataMessage;
        }
        if (messageType == 134L) {
            deltaProtectionParametersMessage.wrap(buffer, offset, end);
            return deltaProtectionParametersMessage;
        }
        if (messageType == 68L) {
            simpleNewOrderMessage.wrap(buffer, offset, end);
            return simpleNewOrderMessage;
        }
        if (messageType == 69L) {
            simpleNewOrderWithClientDataMessage.wrap(buffer, offset, end);
            return simpleNewOrderWithClientDataMessage;
        }
        if (messageType == 71L) {
            simpleOrderModificationMessage.wrap(buffer, offset, end);
            return simpleOrderModificationMessage;
        }
        if (messageType == 72L) {
            simpleOrderModificationWithClientDataMessage.wrap(buffer, offset, end);
            return simpleOrderModificationWithClientDataMessage;
        }
        if (messageType == 70L) {
            orderCancellationRequestMessage.wrap(buffer, offset, end);
            return orderCancellationRequestMessage;
        }
        if (messageType == 83L) {
            newQuoteMessage.wrap(buffer, offset, end);
            return newQuoteMessage;
        }
        if (messageType == 97L) {
            quoteModificationRequestMessage.wrap(buffer, offset, end);
            return quoteModificationRequestMessage;
        }
        if (messageType == 90L) {
            quoteCancellationRequestMessage.wrap(buffer, offset, end);
            return quoteCancellationRequestMessage;
        }
        if (messageType == 113L) {
            massOrderquoteCancellationMessage.wrap(buffer, offset, end);
            return massOrderquoteCancellationMessage;
        }
        if (messageType == 135L) {
            orderAndQuoteClientDataParametersAckNackMessage.wrap(buffer, offset, end);
            return orderAndQuoteClientDataParametersAckNackMessage;
        }
        if (messageType == 136L) {
            deltaProtectionParametersAckNackMessage.wrap(buffer, offset, end);
            return deltaProtectionParametersAckNackMessage;
        }
        if (messageType == 2L) {
            simpleOrderStatusMessage.wrap(buffer, offset, end);
            return simpleOrderStatusMessage;
        }
        if (messageType == 6L) {
            quoteStatusMessage.wrap(buffer, offset, end);
            return quoteStatusMessage;
        }
        if (messageType == 57L) {
            orderCancelRejectMessage.wrap(buffer, offset, end);
            return orderCancelRejectMessage;
        }
        if (messageType == 114L) {
            massOrderquoteCancellationCompletionMessage.wrap(buffer, offset, end);
            return massOrderquoteCancellationCompletionMessage;
        }
        if (messageType == 115L) {
            massOrderquoteCancellationRejectMessage.wrap(buffer, offset, end);
            return massOrderquoteCancellationRejectMessage;
        }
        if (messageType == 106L) {
            businessMessageRejectMessage.wrap(buffer, offset, end);
            return businessMessageRejectMessage;
        }
        if (messageType == 23L) {
            executionPrivateInformation2LegsMessage.wrap(buffer, offset, end);
            return executionPrivateInformation2LegsMessage;
        }
        if (messageType == 26L) {
            tradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage.wrap(buffer, offset, end);
            return tradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage;
        }
        if (messageType == 28L) {
            tradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage.wrap(buffer, offset, end);
            return tradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage;
        }
        if (messageType == 30L) {
            tradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage.wrap(buffer, offset, end);
            return tradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage;
        }
        if (messageType == 19L) {
            executionPrivateInformation1LegBuyMarketOrderMessage.wrap(buffer, offset, end);
            return executionPrivateInformation1LegBuyMarketOrderMessage;
        }
        if (messageType == 21L) {
            executionPrivateInformation1LegSellMarketOrderMessage.wrap(buffer, offset, end);
            return executionPrivateInformation1LegSellMarketOrderMessage;
        }
        return null;
    }
}
