package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.dispatch;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.BroadcastJournalVctMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Download Record selects by Inner Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageDownloadDataDownloadRecordDecoder {

    private final BroadcastJournalVctMessage broadcastJournalVctMessage = new BroadcastJournalVctMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessageDownloadDataDownloadRecordDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param innerTransactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long innerTransactionCode, DirectBuffer buffer, int offset, int end) {
        if (innerTransactionCode == 6501L) {
            broadcastJournalVctMessage.wrap(buffer, offset, end);
            return broadcastJournalVctMessage;
        }
        return null;
    }
}
