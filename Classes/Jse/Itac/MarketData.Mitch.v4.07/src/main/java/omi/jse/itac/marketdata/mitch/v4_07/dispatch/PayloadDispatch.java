package omi.jse.itac.marketdata.mitch.v4_07.dispatch;

import java.util.Optional;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.AddAttributedOrderMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.AddOrderMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.AuctionInfoMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.AuctionTradeMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.ExtendedStatisticsMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.IndicativeQuoteInfoMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.LoginRequestMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.LoginResponseMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.LogoutRequestMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.NewsMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.OffBookTradeMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.OrderBookClearMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.OrderDeletedMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.OrderExecutedMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.OrderExecutedWithPriceSizeMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.OrderModifiedMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.RecoveryTradeMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.ReplayRequestMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.ReplayResponseMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.SnapshotCompleteMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.SnapshotRequestMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.SnapshotResponseMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.StatisticsMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.SymbolStatusMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.SystemEventMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.TimeMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.TopOfBookMessage;
import omi.jse.itac.marketdata.mitch.v4_07.messages.application.TradeMessage;
import omi.jse.itac.marketdata.mitch.v4_07.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 *
 * <p>Messages it may select that this library does not decode: SymbolDirectoryMessage.</p>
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
        if (messageType == 1L) {
            message = new LoginRequestMessage();
        } else if (messageType == 3L) {
            message = new ReplayRequestMessage();
        } else if (messageType == 129L) {
            message = new SnapshotRequestMessage();
        } else if (messageType == 5L) {
            message = new LogoutRequestMessage();
        } else if (messageType == 2L) {
            message = new LoginResponseMessage();
        } else if (messageType == 4L) {
            message = new ReplayResponseMessage();
        } else if (messageType == 130L) {
            message = new SnapshotResponseMessage();
        } else if (messageType == 131L) {
            message = new SnapshotCompleteMessage();
        } else if (messageType == 84L) {
            message = new TimeMessage();
        } else if (messageType == 83L) {
            message = new SystemEventMessage();
        } else if (messageType == 72L) {
            message = new SymbolStatusMessage();
        } else if (messageType == 65L) {
            message = new AddOrderMessage();
        } else if (messageType == 70L) {
            message = new AddAttributedOrderMessage();
        } else if (messageType == 68L) {
            message = new OrderDeletedMessage();
        } else if (messageType == 85L) {
            message = new OrderModifiedMessage();
        } else if (messageType == 121L) {
            message = new OrderBookClearMessage();
        } else if (messageType == 69L) {
            message = new OrderExecutedMessage();
        } else if (messageType == 67L) {
            message = new OrderExecutedWithPriceSizeMessage();
        } else if (messageType == 80L) {
            message = new TradeMessage();
        } else if (messageType == 81L) {
            message = new AuctionTradeMessage();
        } else if (messageType == 120L) {
            message = new OffBookTradeMessage();
        } else if (messageType == 118L) {
            message = new RecoveryTradeMessage();
        } else if (messageType == 73L) {
            message = new AuctionInfoMessage();
        } else if (messageType == 119L) {
            message = new StatisticsMessage();
        } else if (messageType == 128L) {
            message = new ExtendedStatisticsMessage();
        } else if (messageType == 117L) {
            message = new NewsMessage();
        } else if (messageType == 113L) {
            message = new TopOfBookMessage();
        } else if (messageType == 105L) {
            message = new IndicativeQuoteInfoMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
