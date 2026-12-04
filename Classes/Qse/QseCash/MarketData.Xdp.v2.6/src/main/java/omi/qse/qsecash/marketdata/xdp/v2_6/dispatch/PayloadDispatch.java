package omi.qse.qsecash.marketdata.xdp.v2_6.dispatch;

import java.util.Optional;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.AuctionSummaryMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.ClassStateChangeMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.CollarsMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.EndReferentialMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.EndRefreshMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.GlobalMarketActivitySummaryMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.IndexCompositionMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.IndexSummaryMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.IndicativeMatchingPriceMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.MailMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.OrderUpdateMarketSheetMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.OrderbookRetransmissionDelimiterMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.PriceUpdateMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.QuotesMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.RealTimeIndexMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.ReferentialMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.SessionTimetableMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.StartReferentialMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.StartRefreshMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.StockStateChangeMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.TradeCancellationMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.TradeCreationMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.TradeFullInformationMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.VwapClosingPriceMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 505L) {
            message = new StockStateChangeMessage();
        } else if (messageType == 516L) {
            message = new ClassStateChangeMessage();
        } else if (messageType == 523L) {
            message = new MailMessage();
        } else if (messageType == 530L) {
            message = new IndicativeMatchingPriceMessage();
        } else if (messageType == 537L) {
            message = new CollarsMessage();
        } else if (messageType == 539L) {
            message = new SessionTimetableMessage();
        } else if (messageType == 545L) {
            message = new GlobalMarketActivitySummaryMessage();
        } else if (messageType == 550L) {
            message = new StartReferentialMessage();
        } else if (messageType == 551L) {
            message = new EndReferentialMessage();
        } else if (messageType == 555L) {
            message = new ReferentialMessage();
        } else if (messageType == 220L) {
            message = new TradeCreationMessage();
        } else if (messageType == 221L) {
            message = new TradeCancellationMessage();
        } else if (messageType == 240L) {
            message = new TradeFullInformationMessage();
        } else if (messageType == 241L) {
            message = new PriceUpdateMessage();
        } else if (messageType == 245L) {
            message = new AuctionSummaryMessage();
        } else if (messageType == 247L) {
            message = new VwapClosingPriceMessage();
        } else if (messageType == 140L) {
            message = new QuotesMessage();
        } else if (messageType == 230L) {
            message = new OrderUpdateMarketSheetMessage();
        } else if (messageType == 231L) {
            message = new OrderbookRetransmissionDelimiterMessage();
        } else if (messageType == 542L) {
            message = new RealTimeIndexMessage();
        } else if (messageType == 543L) {
            message = new IndexSummaryMessage();
        } else if (messageType == 544L) {
            message = new IndexCompositionMessage();
        } else if (messageType == 580L) {
            message = new StartRefreshMessage();
        } else if (messageType == 581L) {
            message = new EndRefreshMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
