package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.dispatch;

import java.util.Optional;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.BusinessMessageRejectMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.CompletedTradeMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.ExchangeAnnouncementsMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.HeartBeatMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.IndicesMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.NotificationOfFailureMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.SessionKeyChallengeMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.SuccessfulLogInResponseMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;

/**
 * Selects the message a Server Message Payload branch holds by its Server Message Type.
 *
 * <p>Messages it may select that this library does not decode: DownloadDataResponseMessage, DisplayUpdateMessage, DailyTrendReplyMessage, PriceUpdateMessage, DataUpdateMessage.</p>
 */
public final class ServerMessagePayloadDispatch {

    private ServerMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Server Message Type selects.
     *
     * @param serverMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long serverMessageType, byte[] data, int offset, int end) {
        Message message;
        if (serverMessageType == 1L) {
            message = new SuccessfulLogInResponseMessage();
        } else if (serverMessageType == 10L) {
            message = new HeartBeatMessage();
        } else if (serverMessageType == 16L) {
            message = new SessionKeyChallengeMessage();
        } else if (serverMessageType == 58L) {
            message = new CompletedTradeMessage();
        } else if (serverMessageType == 60L) {
            message = new IndicesMessage();
        } else if (serverMessageType == 125L) {
            message = new ExchangeAnnouncementsMessage();
        } else if (serverMessageType == 127L) {
            message = new NotificationOfFailureMessage();
        } else if (serverMessageType == 132L) {
            message = new BusinessMessageRejectMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
