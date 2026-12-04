package omi.nasdaq.utp.input.utp.v4_0_b.dispatch;

import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.RejectMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.ReturnGeneralAdministrativeMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.ReturnMarketCenterTradingActionAcknowledgementMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.ReturnMarketClosedMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.ReturnMarketOpenMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.SequenceAcknowledgementMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Message;

/**
 * Selects the message a Return Administrative Messages Message Payload branch holds by its Return Administrative Messages Message Type.
 *
 * <p>Messages it may select that this library does not decode: ParticipantInputWarningMessage.</p>
 */
public final class ReturnAdministrativeMessagesMessageReturnAdministrativeMessagesMessagePayloadDispatch {

    private ReturnAdministrativeMessagesMessageReturnAdministrativeMessagesMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Return Administrative Messages Message Type selects.
     *
     * @param returnAdministrativeMessagesMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char returnAdministrativeMessagesMessageType, byte[] data, int offset, int end) {
        Message message;
        if (returnAdministrativeMessagesMessageType == 'A') {
            message = new ReturnGeneralAdministrativeMessage();
        } else if (returnAdministrativeMessagesMessageType == 'J') {
            message = new ReturnMarketCenterTradingActionAcknowledgementMessage();
        } else if (returnAdministrativeMessagesMessageType == 'X') {
            message = new ReturnMarketOpenMessage();
        } else if (returnAdministrativeMessagesMessageType == 'Y') {
            message = new ReturnMarketClosedMessage();
        } else if (returnAdministrativeMessagesMessageType == 'R') {
            message = new RejectMessage();
        } else if (returnAdministrativeMessagesMessageType == 'K') {
            message = new SequenceAcknowledgementMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
