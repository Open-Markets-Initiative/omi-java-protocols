package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.dispatch;

import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.BroadcastJournalVctMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.types.Message;

/**
 * Selects the message a Download Record branch holds by its Inner Transaction Code.
 *
 * <p>Messages it may select that this library does not decode: MarketStatusBody, DownloadReferencePrice, DownloadLogonRecord, DownloadRecordBytes.</p>
 */
public final class MessageDownloadDataDownloadRecordDispatch {

    private MessageDownloadDataDownloadRecordDispatch() {
    }

    /**
     * Decodes the message a Inner Transaction Code selects.
     *
     * @param innerTransactionCode the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long innerTransactionCode, byte[] data, int offset, int end) {
        Message message;
        if (innerTransactionCode == 6501L) {
            message = new BroadcastJournalVctMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
