package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.dispatch;

import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application.InstrumentMasterChangeMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application.ParticipantMasterChangeMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;

/**
 * Selects the message a Local Database Record branch holds by its Inner Transaction Code.
 *
 * <p>Messages it may select that this library does not decode: DownloadIndex, DownloadIndexMap, LocalDatabaseRecordBytes.</p>
 */
public final class LocalDatabaseRecordDispatch {

    private LocalDatabaseRecordDispatch() {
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
        if (innerTransactionCode == 7305L) {
            message = new SecurityMasterChangeMessage();
        } else if (innerTransactionCode == 7306L) {
            message = new ParticipantMasterChangeMessage();
        } else if (innerTransactionCode == 7320L) {
            message = new SecurityStatusChangeMessage();
        } else if (innerTransactionCode == 7324L) {
            message = new InstrumentMasterChangeMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
