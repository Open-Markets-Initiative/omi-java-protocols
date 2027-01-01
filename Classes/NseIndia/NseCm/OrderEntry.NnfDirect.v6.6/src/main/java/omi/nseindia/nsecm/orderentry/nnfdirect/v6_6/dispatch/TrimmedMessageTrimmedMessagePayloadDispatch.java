package omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.dispatch;

import java.util.Optional;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderEntryRequestTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderModifyCancelRequestTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderModifyCancelResponseTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.QuickAcknowledgementMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.TradeConfirmationTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.Message;

/**
 * Selects the message a Trimmed Message Payload branch holds by its Transaction Code.
 */
public final class TrimmedMessageTrimmedMessagePayloadDispatch {

    private TrimmedMessageTrimmedMessagePayloadDispatch() {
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
            message = new OrderEntryRequestTrimmedMessage();
        } else if (transactionCode == 20400L) {
            message = new OrderEntryRequestTrimmedMessage();
        } else if (transactionCode == 20040L) {
            message = new OrderModifyCancelRequestTrimmedMessage();
        } else if (transactionCode == 20070L) {
            message = new OrderModifyCancelRequestTrimmedMessage();
        } else if (transactionCode == 20402L) {
            message = new OrderModifyCancelRequestTrimmedMessage();
        } else if (transactionCode == 20404L) {
            message = new OrderModifyCancelRequestTrimmedMessage();
        } else if (transactionCode == 20012L) {
            message = new OrderModifyCancelResponseTrimmedMessage();
        } else if (transactionCode == 20042L) {
            message = new OrderModifyCancelResponseTrimmedMessage();
        } else if (transactionCode == 20072L) {
            message = new OrderModifyCancelResponseTrimmedMessage();
        } else if (transactionCode == 20073L) {
            message = new OrderModifyCancelResponseTrimmedMessage();
        } else if (transactionCode == 20074L) {
            message = new OrderModifyCancelResponseTrimmedMessage();
        } else if (transactionCode == 20075L) {
            message = new OrderModifyCancelResponseTrimmedMessage();
        } else if (transactionCode == 20231L) {
            message = new OrderModifyCancelResponseTrimmedMessage();
        } else if (transactionCode == 20222L) {
            message = new TradeConfirmationTrimmedMessage();
        } else if (transactionCode == 20401L) {
            message = new QuickAcknowledgementMessage();
        } else if (transactionCode == 20403L) {
            message = new QuickAcknowledgementMessage();
        } else if (transactionCode == 20405L) {
            message = new QuickAcknowledgementMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
