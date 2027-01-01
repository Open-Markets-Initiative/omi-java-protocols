package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.dispatch;

import java.util.Optional;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.ActivateApplicationSystemConfirmedMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.ActivateApplicationSystemMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.BulletinReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.BulletinRequestMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.CondensedVersionOrderStatusReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.ConfirmConnectionMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.ConnectionConfirmedMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.ErrorReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.ExecutionReportIncludingHeadOfficeAndBranchOfficesMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.FinalSequentialNumberNotificationForGroupMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.FlexBulletinReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.FlexBulletinRequestMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.FlexErrorReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.FlexProductDefinitionMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.FlexProductDefinitionRequestMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.LogonNoticeMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.LogoutConfirmedMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.LogoutMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.OrderInputLongFormatMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.OrderInputMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.OrderStatusReportLongFormatMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.OrderStatusReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.PriceInquiryInputLongFormatMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.PriceInquiryInputMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.PriceInquiryReplyLongFormatMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.PriceInquiryReplyMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.QuoteInputLongFormatMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.QuoteInputMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.RequestForSupplementaryFlexGroupReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.RequestLogonMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.ResendReportConfirmedMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.ResendReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.SendFlexGroupReportResendMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.SystemNotificationMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.SystemSettingMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.TemporarySuspensionOfSupplementaryFlexGroupReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.TradeSessionStatusReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.TradeSessionStatusRequestMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.WakeUpCallConfirmedMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application.WakeUpCallMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 *
 * <p>Messages it may select that this library does not decode: FlexOrderInputSingleMessage, FlexPriceInquiryInputMessage, FlexQuoteInputMessage, FlexOrderStatusReportMessage, FlexPriceInquiryReplyMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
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
        if (messageType == 10L) {
            message = new WakeUpCallMessage();
        } else if (messageType == 20L) {
            message = new WakeUpCallConfirmedMessage();
        } else if (messageType == 30L) {
            message = new LogonNoticeMessage();
        } else if (messageType == 230L) {
            message = new FinalSequentialNumberNotificationForGroupMessage();
        } else if (messageType == 40L) {
            message = new RequestLogonMessage();
        } else if (messageType == 41L) {
            message = new ResendReportMessage();
        } else if (messageType == 42L) {
            message = new ResendReportConfirmedMessage();
        } else if (messageType == 50L) {
            message = new ActivateApplicationSystemMessage();
        } else if (messageType == 60L) {
            message = new ActivateApplicationSystemConfirmedMessage();
        } else if (messageType == 70L) {
            message = new LogoutMessage();
        } else if (messageType == 80L) {
            message = new LogoutConfirmedMessage();
        } else if (messageType == 104L) {
            message = new ConfirmConnectionMessage();
        } else if (messageType == 105L) {
            message = new ConnectionConfirmedMessage();
        } else if (messageType == 111L) {
            message = new TradeSessionStatusRequestMessage();
        } else if (messageType == 112L) {
            message = new TradeSessionStatusReportMessage();
        } else if (messageType == 101L) {
            message = new OrderInputMessage();
        } else if (messageType == 131L) {
            message = new OrderInputLongFormatMessage();
        } else if (messageType == 102L) {
            message = new OrderStatusReportMessage();
        } else if (messageType == 132L) {
            message = new OrderStatusReportLongFormatMessage();
        } else if (messageType == 103L) {
            message = new ErrorReportMessage();
        } else if (messageType == 107L) {
            message = new PriceInquiryInputMessage();
        } else if (messageType == 137L) {
            message = new PriceInquiryInputLongFormatMessage();
        } else if (messageType == 108L) {
            message = new PriceInquiryReplyMessage();
        } else if (messageType == 138L) {
            message = new PriceInquiryReplyLongFormatMessage();
        } else if (messageType == 109L) {
            message = new QuoteInputMessage();
        } else if (messageType == 139L) {
            message = new QuoteInputLongFormatMessage();
        } else if (messageType == 122L) {
            message = new CondensedVersionOrderStatusReportMessage();
        } else if (messageType == 106L) {
            message = new ExecutionReportIncludingHeadOfficeAndBranchOfficesMessage();
        } else if (messageType == 113L) {
            message = new BulletinRequestMessage();
        } else if (messageType == 114L) {
            message = new BulletinReportMessage();
        } else if (messageType == 117L) {
            message = new SystemSettingMessage();
        } else if (messageType == 118L) {
            message = new SystemNotificationMessage();
        } else if (messageType == 240L) {
            message = new RequestForSupplementaryFlexGroupReportMessage();
        } else if (messageType == 242L) {
            message = new TemporarySuspensionOfSupplementaryFlexGroupReportMessage();
        } else if (messageType == 219L) {
            message = new FlexProductDefinitionRequestMessage();
        } else if (messageType == 203L) {
            message = new FlexErrorReportMessage();
        } else if (messageType == 241L) {
            message = new SendFlexGroupReportResendMessage();
        } else if (messageType == 220L) {
            message = new FlexProductDefinitionMessage();
        } else if (messageType == 213L) {
            message = new FlexBulletinRequestMessage();
        } else if (messageType == 214L) {
            message = new FlexBulletinReportMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
