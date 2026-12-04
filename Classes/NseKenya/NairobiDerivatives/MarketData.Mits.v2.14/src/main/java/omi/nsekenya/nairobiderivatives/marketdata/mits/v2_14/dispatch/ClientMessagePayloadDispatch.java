package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.dispatch;

import java.util.Optional;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.FutureContractSubscriptionMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.HeartBeatsMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.LogInMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.LogOutMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.OptionContractSubscriptionMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.OptionStatisticsRequestMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.ReRequestMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.RequestDailyTrendMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.RequestDataRetrievalMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.SubscribingToIndicesServiceMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.UnsubscribeContractMessage;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;

/**
 * Selects the message a Client Message Payload branch holds by its Client Message Type.
 */
public final class ClientMessagePayloadDispatch {

    private ClientMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Client Message Type selects.
     *
     * @param clientMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long clientMessageType, byte[] data, int offset, int end) {
        Message message;
        if (clientMessageType == 0L) {
            message = new LogInMessage();
        } else if (clientMessageType == 3L) {
            message = new ReRequestMessage();
        } else if (clientMessageType == 4L) {
            message = new LogOutMessage();
        } else if (clientMessageType == 36L) {
            message = new RequestDataRetrievalMessage();
        } else if (clientMessageType == 37L) {
            message = new RequestDataRetrievalMessage();
        } else if (clientMessageType == 42L) {
            message = new UnsubscribeContractMessage();
        } else if (clientMessageType == 61L) {
            message = new RequestDailyTrendMessage();
        } else if (clientMessageType == 67L) {
            message = new OptionContractSubscriptionMessage();
        } else if (clientMessageType == 84L) {
            message = new HeartBeatsMessage();
        } else if (clientMessageType == 98L) {
            message = new SubscribingToIndicesServiceMessage();
        } else if (clientMessageType == 99L) {
            message = new FutureContractSubscriptionMessage();
        } else if (clientMessageType == 135L) {
            message = new OptionStatisticsRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
