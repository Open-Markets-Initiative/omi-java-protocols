package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.dispatch;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ActivateApplicationSystemConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ActivateApplicationSystemMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.BulletinReportMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.BulletinRequestMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ConfirmConnectionMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ConnectionConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ErrorReportMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FinalSequentialNumberNotificationForGroupMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FlexBulletinReportMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FlexBulletinRequestMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FlexErrorReportMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FlexProductDefinitionMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FlexProductDefinitionRequestMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.LogonNoticeMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.LogoutConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.RequestForSupplementaryFlexGroupReportMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.RequestLogonMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ResendReportConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ResendReportMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.SendFlexGroupReportResendMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.SystemNotificationMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.SystemSettingMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.TemporarySuspensionOfSupplementaryFlexGroupReportMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.TradeSessionStatusReportMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.TradeSessionStatusRequestMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.WakeUpCallConfirmedMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.WakeUpCallMessage;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;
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

    private final ResendReportMessage resendReportMessage = new ResendReportMessage();

    private final ResendReportConfirmedMessage resendReportConfirmedMessage = new ResendReportConfirmedMessage();

    private final ActivateApplicationSystemMessage activateApplicationSystemMessage = new ActivateApplicationSystemMessage();

    private final ActivateApplicationSystemConfirmedMessage activateApplicationSystemConfirmedMessage = new ActivateApplicationSystemConfirmedMessage();

    private final LogoutConfirmedMessage logoutConfirmedMessage = new LogoutConfirmedMessage();

    private final ConfirmConnectionMessage confirmConnectionMessage = new ConfirmConnectionMessage();

    private final ConnectionConfirmedMessage connectionConfirmedMessage = new ConnectionConfirmedMessage();

    private final TradeSessionStatusRequestMessage tradeSessionStatusRequestMessage = new TradeSessionStatusRequestMessage();

    private final TradeSessionStatusReportMessage tradeSessionStatusReportMessage = new TradeSessionStatusReportMessage();

    private final ErrorReportMessage errorReportMessage = new ErrorReportMessage();

    private final BulletinRequestMessage bulletinRequestMessage = new BulletinRequestMessage();

    private final BulletinReportMessage bulletinReportMessage = new BulletinReportMessage();

    private final SystemSettingMessage systemSettingMessage = new SystemSettingMessage();

    private final SystemNotificationMessage systemNotificationMessage = new SystemNotificationMessage();

    private final RequestForSupplementaryFlexGroupReportMessage requestForSupplementaryFlexGroupReportMessage = new RequestForSupplementaryFlexGroupReportMessage();

    private final TemporarySuspensionOfSupplementaryFlexGroupReportMessage temporarySuspensionOfSupplementaryFlexGroupReportMessage = new TemporarySuspensionOfSupplementaryFlexGroupReportMessage();

    private final FlexProductDefinitionRequestMessage flexProductDefinitionRequestMessage = new FlexProductDefinitionRequestMessage();

    private final FlexErrorReportMessage flexErrorReportMessage = new FlexErrorReportMessage();

    private final SendFlexGroupReportResendMessage sendFlexGroupReportResendMessage = new SendFlexGroupReportResendMessage();

    private final FlexProductDefinitionMessage flexProductDefinitionMessage = new FlexProductDefinitionMessage();

    private final FlexBulletinRequestMessage flexBulletinRequestMessage = new FlexBulletinRequestMessage();

    private final FlexBulletinReportMessage flexBulletinReportMessage = new FlexBulletinReportMessage();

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
     * @throws omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 41L) {
            resendReportMessage.wrap(buffer, offset, end);
            return resendReportMessage;
        }
        if (messageType == 42L) {
            resendReportConfirmedMessage.wrap(buffer, offset, end);
            return resendReportConfirmedMessage;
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
        if (messageType == 111L) {
            tradeSessionStatusRequestMessage.wrap(buffer, offset, end);
            return tradeSessionStatusRequestMessage;
        }
        if (messageType == 112L) {
            tradeSessionStatusReportMessage.wrap(buffer, offset, end);
            return tradeSessionStatusReportMessage;
        }
        if (messageType == 103L) {
            errorReportMessage.wrap(buffer, offset, end);
            return errorReportMessage;
        }
        if (messageType == 113L) {
            bulletinRequestMessage.wrap(buffer, offset, end);
            return bulletinRequestMessage;
        }
        if (messageType == 114L) {
            bulletinReportMessage.wrap(buffer, offset, end);
            return bulletinReportMessage;
        }
        if (messageType == 117L) {
            systemSettingMessage.wrap(buffer, offset, end);
            return systemSettingMessage;
        }
        if (messageType == 118L) {
            systemNotificationMessage.wrap(buffer, offset, end);
            return systemNotificationMessage;
        }
        if (messageType == 240L) {
            requestForSupplementaryFlexGroupReportMessage.wrap(buffer, offset, end);
            return requestForSupplementaryFlexGroupReportMessage;
        }
        if (messageType == 242L) {
            temporarySuspensionOfSupplementaryFlexGroupReportMessage.wrap(buffer, offset, end);
            return temporarySuspensionOfSupplementaryFlexGroupReportMessage;
        }
        if (messageType == 219L) {
            flexProductDefinitionRequestMessage.wrap(buffer, offset, end);
            return flexProductDefinitionRequestMessage;
        }
        if (messageType == 203L) {
            flexErrorReportMessage.wrap(buffer, offset, end);
            return flexErrorReportMessage;
        }
        if (messageType == 241L) {
            sendFlexGroupReportResendMessage.wrap(buffer, offset, end);
            return sendFlexGroupReportResendMessage;
        }
        if (messageType == 220L) {
            flexProductDefinitionMessage.wrap(buffer, offset, end);
            return flexProductDefinitionMessage;
        }
        if (messageType == 213L) {
            flexBulletinRequestMessage.wrap(buffer, offset, end);
            return flexBulletinRequestMessage;
        }
        if (messageType == 214L) {
            flexBulletinReportMessage.wrap(buffer, offset, end);
            return flexBulletinReportMessage;
        }
        return null;
    }
}
