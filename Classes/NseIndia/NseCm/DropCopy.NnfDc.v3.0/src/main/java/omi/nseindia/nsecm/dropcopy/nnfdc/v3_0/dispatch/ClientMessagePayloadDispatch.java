package omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.dispatch;

import java.util.Optional;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.DcOntSubscriptionRequestMessage;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.DcSignonInMessage;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.DcTrdSubscriptionRequestMessage;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.session.GrRequestMessage;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.session.GrSecureUserRegistrationRequestMessage;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.session.HeartbeatMessage;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Message;

/**
 * Selects the message a Client Message Payload branch holds by its Transaction Code.
 */
public final class ClientMessagePayloadDispatch {

    private ClientMessagePayloadDispatch() {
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
        if (transactionCode == 2400L) {
            message = new GrRequestMessage();
        } else if (transactionCode == 23008L) {
            message = new GrSecureUserRegistrationRequestMessage();
        } else if (transactionCode == 23506L) {
            message = new HeartbeatMessage();
        } else if (transactionCode == 2500L) {
            message = new DcSignonInMessage();
        } else if (transactionCode == 8000L) {
            message = new DcTrdSubscriptionRequestMessage();
        } else if (transactionCode == 9000L) {
            message = new DcOntSubscriptionRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
