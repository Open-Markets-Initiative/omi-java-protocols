package omi.ltse.commonheader.tcp.v1_2.dispatch;

import java.util.Optional;
import omi.ltse.commonheader.tcp.v1_2.messages.session.EndOfSessionMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.HeartbeatMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.LoginAcceptedMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.LoginRejectedMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.LoginRequestMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.ReplayAllRequestMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.ReplayBeginMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.ReplayCompleteMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.ReplayRejectedMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.ReplayRequestMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.StartOfSessionMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.StreamBeginMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.StreamCompleteMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.StreamRejectedMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.StreamRequestMessage;
import omi.ltse.commonheader.tcp.v1_2.types.Message;

/**
 * Selects the message a Data branch holds by its Message Type.
 *
 * <p>Messages it may select that this library does not decode: UnsequencedMessage, SequencedMessage.</p>
 */
public final class DataDispatch {

    private DataDispatch() {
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
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 0L) {
            message = new HeartbeatMessage();
        } else if (messageType == 100L) {
            message = new LoginRequestMessage();
        } else if (messageType == 101L) {
            message = new ReplayRequestMessage();
        } else if (messageType == 102L) {
            message = new ReplayAllRequestMessage();
        } else if (messageType == 103L) {
            message = new StreamRequestMessage();
        } else if (messageType == 1L) {
            message = new LoginAcceptedMessage();
        } else if (messageType == 2L) {
            message = new LoginRejectedMessage();
        } else if (messageType == 3L) {
            message = new StartOfSessionMessage();
        } else if (messageType == 4L) {
            message = new EndOfSessionMessage();
        } else if (messageType == 5L) {
            message = new ReplayBeginMessage();
        } else if (messageType == 6L) {
            message = new ReplayRejectedMessage();
        } else if (messageType == 7L) {
            message = new ReplayCompleteMessage();
        } else if (messageType == 8L) {
            message = new StreamBeginMessage();
        } else if (messageType == 9L) {
            message = new StreamRejectedMessage();
        } else if (messageType == 10L) {
            message = new StreamCompleteMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
