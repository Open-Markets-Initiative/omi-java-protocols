package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.dispatch;

import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoardLotInTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderConfirmationTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderModifyCancelTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.QuickAcknowledgementMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.TradeConfirmationTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.types.Message;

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
            message = new BoardLotInTrimmedMessage();
        } else if (transactionCode == 20400L) {
            message = new BoardLotInTrimmedMessage();
        } else if (transactionCode == 20040L) {
            message = new OrderModifyCancelTrimmedMessage();
        } else if (transactionCode == 20060L) {
            message = new OrderModifyCancelTrimmedMessage();
        } else if (transactionCode == 20070L) {
            message = new OrderModifyCancelTrimmedMessage();
        } else if (transactionCode == 20402L) {
            message = new OrderModifyCancelTrimmedMessage();
        } else if (transactionCode == 20404L) {
            message = new OrderModifyCancelTrimmedMessage();
        } else if (transactionCode == 20073L) {
            message = new OrderConfirmationTrimmedMessage();
        } else if (transactionCode == 20074L) {
            message = new OrderConfirmationTrimmedMessage();
        } else if (transactionCode == 20075L) {
            message = new OrderConfirmationTrimmedMessage();
        } else if (transactionCode == 20222L) {
            message = new TradeConfirmationTrimmedMessage();
        } else if (transactionCode == 20401L) {
            message = new QuickAcknowledgementMessage();
        } else if (transactionCode == 20403L) {
            message = new QuickAcknowledgementMessage();
        } else if (transactionCode == 20405L) {
            message = new QuickAcknowledgementMessage();
        } else if (transactionCode == 20407L) {
            message = new QuickAcknowledgementMessage();
        } else if (transactionCode == 20409L) {
            message = new QuickAcknowledgementMessage();
        } else if (transactionCode == 20411L) {
            message = new QuickAcknowledgementMessage();
        } else if (transactionCode == 20413L) {
            message = new QuickAcknowledgementMessage();
        } else if (transactionCode == 20415L) {
            message = new QuickAcknowledgementMessage();
        } else if (transactionCode == 20417L) {
            message = new QuickAcknowledgementMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
