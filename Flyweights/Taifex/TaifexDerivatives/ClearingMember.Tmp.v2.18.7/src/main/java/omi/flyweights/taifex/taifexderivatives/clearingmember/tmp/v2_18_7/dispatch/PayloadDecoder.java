package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.dispatch;

import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.ActivateApplicationSystemConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.ActivateApplicationSystemMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.ClearingMemberInitiateOperationConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.ClearingMemberInitiateOperationMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.ConfirmConnectionMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.ConnectionConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.FinalSequentialNumberNotificationForGroupMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.FlexClearingMemberInitiateOperationConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.FlexClearingMemberInitiateOperationMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.LogonNoticeMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.LogoutConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.RequestLogonMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.WakeUpCallConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application.WakeUpCallMessage;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final WakeUpCallMessage wakeUpCallMessage = new WakeUpCallMessage();

    private final WakeUpCallConfirmedMessage wakeUpCallConfirmedMessage = new WakeUpCallConfirmedMessage();

    private final LogonNoticeMessage logonNoticeMessage = new LogonNoticeMessage();

    private final FinalSequentialNumberNotificationForGroupMessage finalSequentialNumberNotificationForGroupMessage = new FinalSequentialNumberNotificationForGroupMessage();

    private final RequestLogonMessage requestLogonMessage = new RequestLogonMessage();

    private final ActivateApplicationSystemMessage activateApplicationSystemMessage = new ActivateApplicationSystemMessage();

    private final ActivateApplicationSystemConfirmedMessage activateApplicationSystemConfirmedMessage = new ActivateApplicationSystemConfirmedMessage();

    private final LogoutConfirmedMessage logoutConfirmedMessage = new LogoutConfirmedMessage();

    private final ConfirmConnectionMessage confirmConnectionMessage = new ConfirmConnectionMessage();

    private final ConnectionConfirmedMessage connectionConfirmedMessage = new ConnectionConfirmedMessage();

    private final ClearingMemberInitiateOperationMessage clearingMemberInitiateOperationMessage = new ClearingMemberInitiateOperationMessage();

    private final ClearingMemberInitiateOperationConfirmedMessage clearingMemberInitiateOperationConfirmedMessage = new ClearingMemberInitiateOperationConfirmedMessage();

    private final FlexClearingMemberInitiateOperationMessage flexClearingMemberInitiateOperationMessage = new FlexClearingMemberInitiateOperationMessage();

    private final FlexClearingMemberInitiateOperationConfirmedMessage flexClearingMemberInitiateOperationConfirmedMessage = new FlexClearingMemberInitiateOperationConfirmedMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 10L) {
            wakeUpCallMessage.wrap(buffer, offset, end);
            return wakeUpCallMessage;
        }
        if (messageType == 20L) {
            wakeUpCallConfirmedMessage.wrap(buffer, offset, end);
            return wakeUpCallConfirmedMessage;
        }
        if (messageType == 30L) {
            logonNoticeMessage.wrap(buffer, offset, end);
            return logonNoticeMessage;
        }
        if (messageType == 230L) {
            finalSequentialNumberNotificationForGroupMessage.wrap(buffer, offset, end);
            return finalSequentialNumberNotificationForGroupMessage;
        }
        if (messageType == 40L) {
            requestLogonMessage.wrap(buffer, offset, end);
            return requestLogonMessage;
        }
        if (messageType == 50L) {
            activateApplicationSystemMessage.wrap(buffer, offset, end);
            return activateApplicationSystemMessage;
        }
        if (messageType == 60L) {
            activateApplicationSystemConfirmedMessage.wrap(buffer, offset, end);
            return activateApplicationSystemConfirmedMessage;
        }
        if (messageType == 80L) {
            logoutConfirmedMessage.wrap(buffer, offset, end);
            return logoutConfirmedMessage;
        }
        if (messageType == 104L) {
            confirmConnectionMessage.wrap(buffer, offset, end);
            return confirmConnectionMessage;
        }
        if (messageType == 105L) {
            connectionConfirmedMessage.wrap(buffer, offset, end);
            return connectionConfirmedMessage;
        }
        if (messageType == 115L) {
            clearingMemberInitiateOperationMessage.wrap(buffer, offset, end);
            return clearingMemberInitiateOperationMessage;
        }
        if (messageType == 116L) {
            clearingMemberInitiateOperationConfirmedMessage.wrap(buffer, offset, end);
            return clearingMemberInitiateOperationConfirmedMessage;
        }
        if (messageType == 215L) {
            flexClearingMemberInitiateOperationMessage.wrap(buffer, offset, end);
            return flexClearingMemberInitiateOperationMessage;
        }
        if (messageType == 216L) {
            flexClearingMemberInitiateOperationConfirmedMessage.wrap(buffer, offset, end);
            return flexClearingMemberInitiateOperationConfirmedMessage;
        }
        return null;
    }
}
