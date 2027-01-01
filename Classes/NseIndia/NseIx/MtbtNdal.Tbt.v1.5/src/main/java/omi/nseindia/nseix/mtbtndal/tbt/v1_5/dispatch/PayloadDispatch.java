package omi.nseindia.nseix.mtbtndal.tbt.v1_5.dispatch;

import java.util.Optional;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.ContractInformationMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.HeartbeatMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.IndicativePriceAndQuantityMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.MarketStatisticsInformationMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.MarketStatusMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.NewOrderMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.NewSpreadOrderMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.OpenInterestMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.OrderCancellationMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.OrderModificationMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.SpreadContractInformationMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.SpreadOrderCancellationMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.SpreadOrderModificationMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.SpreadTradeMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application.TradeMessage;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.types.Message;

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
    public static Optional<Message> decode(char messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 'c') {
            message = new ContractInformationMessage();
        } else if (messageType == 'd') {
            message = new SpreadContractInformationMessage();
        } else if (messageType == 'N') {
            message = new NewOrderMessage();
        } else if (messageType == 'M') {
            message = new OrderModificationMessage();
        } else if (messageType == 'X') {
            message = new OrderCancellationMessage();
        } else if (messageType == 'T') {
            message = new TradeMessage();
        } else if (messageType == 'G') {
            message = new NewSpreadOrderMessage();
        } else if (messageType == 'H') {
            message = new SpreadOrderModificationMessage();
        } else if (messageType == 'J') {
            message = new SpreadOrderCancellationMessage();
        } else if (messageType == 'K') {
            message = new SpreadTradeMessage();
        } else if (messageType == 'S') {
            message = new MarketStatusMessage();
        } else if (messageType == 'P') {
            message = new IndicativePriceAndQuantityMessage();
        } else if (messageType == 'f') {
            message = new MarketStatisticsInformationMessage();
        } else if (messageType == 'o') {
            message = new OpenInterestMessage();
        } else if (messageType == 'Z') {
            message = new HeartbeatMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
