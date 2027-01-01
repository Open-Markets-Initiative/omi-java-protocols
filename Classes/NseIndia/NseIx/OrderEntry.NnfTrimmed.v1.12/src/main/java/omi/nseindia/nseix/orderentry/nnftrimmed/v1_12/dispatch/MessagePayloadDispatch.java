package omi.nseindia.nseix.orderentry.nnftrimmed.v1_12.dispatch;

import java.util.Optional;
import omi.nseindia.nseix.orderentry.nnftrimmed.v1_12.messages.application.BoardLotInTrimmedMessage;
import omi.nseindia.nseix.orderentry.nnftrimmed.v1_12.messages.application.OrderModifyCancelTrimmedMessage;
import omi.nseindia.nseix.orderentry.nnftrimmed.v1_12.messages.application.OrderResponseTrimmedMessage;
import omi.nseindia.nseix.orderentry.nnftrimmed.v1_12.messages.application.TradeConfirmationTrimmedMessage;
import omi.nseindia.nseix.orderentry.nnftrimmed.v1_12.types.Message;

/**
 * Selects the message a Message Payload branch holds by its Transaction Code.
 */
public final class MessagePayloadDispatch {

    private MessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Transaction Code selects.
     *
     * @param transactionCode the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long transactionCode, byte[] data, int offset, int end) {
        Message message;
        if (transactionCode == 20000L) {
            message = new BoardLotInTrimmedMessage();
        } else if (transactionCode == 20040L) {
            message = new OrderModifyCancelTrimmedMessage();
        } else if (transactionCode == 20060L) {
            message = new OrderModifyCancelTrimmedMessage();
        } else if (transactionCode == 20070L) {
            message = new OrderModifyCancelTrimmedMessage();
        } else if (transactionCode == 20012L) {
            message = new OrderResponseTrimmedMessage();
        } else if (transactionCode == 20042L) {
            message = new OrderResponseTrimmedMessage();
        } else if (transactionCode == 20072L) {
            message = new OrderResponseTrimmedMessage();
        } else if (transactionCode == 20073L) {
            message = new OrderResponseTrimmedMessage();
        } else if (transactionCode == 20074L) {
            message = new OrderResponseTrimmedMessage();
        } else if (transactionCode == 20075L) {
            message = new OrderResponseTrimmedMessage();
        } else if (transactionCode == 20231L) {
            message = new OrderResponseTrimmedMessage();
        } else if (transactionCode == 20222L) {
            message = new TradeConfirmationTrimmedMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
