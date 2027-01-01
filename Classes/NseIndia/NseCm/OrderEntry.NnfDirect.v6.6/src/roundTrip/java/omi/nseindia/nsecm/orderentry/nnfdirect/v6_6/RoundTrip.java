package omi.nseindia.nsecm.orderentry.nnfdirect.v6_6;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.AuctionInquiryRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.AuctionInquiryResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.BoxSignOffMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.BoxSignOnRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.BoxSignOnResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.BranchOrderValueLimitUpdateInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.BranchOrderValueLimitUpdateOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.CancelOnLogoutStatusRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.CancelOnLogoutStatusResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.ControlMessageToTraderMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.ErrorResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.GatewayRouterRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.MessageDownloadRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderEntryInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderEntryOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderEntryRequestTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderEntryShortMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderLimitUpdateInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderLimitUpdateOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderModifyCancelRequestTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.OrderModifyCancelResponseTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.PasswordResetInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.PasswordResetOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.QuickAcknowledgementMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.SecureBoxRegistrationRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.SignOnRequestInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.SignOnRequestOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.SignOnResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.SystemInformationMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.TradeConfirmationMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.TradeConfirmationTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.TradeInquiryInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.TradeInquiryOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.TradeModificationCancellationStatusRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.TradeModificationCancellationStatusResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.UpdateLocalDatabaseRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.UserOrderValueLimitUpdateInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.UserOrderValueLimitUpdateOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.UserUnlockApprovalRejectionMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.UserUnlockRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application.UserUnlockRequestedResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.session.HeaderRecordMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.session.MessageRecordMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.session.SecureBoxRegistrationResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.session.SignOffConfirmationMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.session.SystemInformationRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.session.TrailerRecordMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AuctionInquiryRequestMessage::new);
        check(AuctionInquiryResponseMessage::new);
        check(BoxSignOffMessage::new);
        check(BoxSignOnRequestMessage::new);
        check(BoxSignOnResponseMessage::new);
        check(BranchOrderValueLimitUpdateInMessage::new);
        check(BranchOrderValueLimitUpdateOutMessage::new);
        check(CancelOnLogoutStatusRequestMessage::new);
        check(CancelOnLogoutStatusResponseMessage::new);
        check(ControlMessageToTraderMessage::new);
        check(ErrorResponseMessage::new);
        check(GatewayRouterRequestMessage::new);
        check(MessageDownloadRequestMessage::new);
        check(OrderEntryInMessage::new);
        check(OrderEntryOutMessage::new);
        check(OrderEntryRequestTrimmedMessage::new);
        check(OrderEntryShortMessage::new);
        check(OrderLimitUpdateInMessage::new);
        check(OrderLimitUpdateOutMessage::new);
        check(OrderModifyCancelRequestTrimmedMessage::new);
        check(OrderModifyCancelResponseTrimmedMessage::new);
        check(PasswordResetInMessage::new);
        check(PasswordResetOutMessage::new);
        check(QuickAcknowledgementMessage::new);
        check(SecureBoxRegistrationRequestMessage::new);
        check(SecurityMasterChangeMessage::new);
        check(SecurityStatusChangeMessage::new);
        check(SignOnRequestInMessage::new);
        check(SignOnRequestOutMessage::new);
        check(SignOnResponseMessage::new);
        check(SystemInformationMessage::new);
        check(TradeConfirmationMessage::new);
        check(TradeConfirmationTrimmedMessage::new);
        check(TradeInquiryInMessage::new);
        check(TradeInquiryOutMessage::new);
        check(TradeModificationCancellationStatusRequestMessage::new);
        check(TradeModificationCancellationStatusResponseMessage::new);
        check(UpdateLocalDatabaseHeaderMessage::new);
        check(UpdateLocalDatabaseRequestMessage::new);
        check(UpdateLocalDatabaseTrailerMessage::new);
        check(UserOrderValueLimitUpdateInMessage::new);
        check(UserOrderValueLimitUpdateOutMessage::new);
        check(UserUnlockApprovalRejectionMessage::new);
        check(UserUnlockRequestMessage::new);
        check(UserUnlockRequestedResponseMessage::new);
        check(SystemInformationRequestMessage::new);
        check(SignOffConfirmationMessage::new);
        check(HeaderRecordMessage::new);
        check(MessageRecordMessage::new);
        check(TrailerRecordMessage::new);
        check(SecureBoxRegistrationResponseMessage::new);
        checkCase(OrderEntryInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderEntryInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderEntryOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderEntryOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderEntryRequestTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 42 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderEntryRequestTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 42 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderEntryShortMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderEntryShortMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TradeConfirmationMessage::new, message -> message.gtd().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.branches.Gtd.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TradeConfirmationMessage::new, message -> message.gtd().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.branches.Gtd.Case.GOOD_TILL_DAYS);

        if (failures > 0) {
            System.out.println(failures + " FAILED");
            System.exit(1);
        }
        System.out.println("PASS");
    }

    private static void check(Supplier<Message> create) {
        Message message = create.get();
        String name = message.getClass().getSimpleName();
        int length = message.byteLength();
        Random random = new Random(name.hashCode());
        int offset = 1 + random.nextInt(7);
        byte[] wire = new byte[offset + length + 3];
        random.nextBytes(wire);
        byte[] bytes = Arrays.copyOfRange(wire, offset, offset + length);

        expect(name + " decodes", message.parseFrom(wire, offset) && message.isDecoded());
        expect(name + " keeps its bytes", message.raw().map(raw -> Arrays.equals(raw, bytes)).orElse(false));
        expect(name + " encodes to its bytes", Arrays.equals(message.toBytes(), bytes));
        Arrays.fill(wire, (byte) 0x5A);
        expect(name + " keeps its bytes when the buffer is reused", Arrays.equals(message.toBytes(), bytes) && message.raw().map(raw -> Arrays.equals(raw, bytes)).orElse(false));

        Message again = create.get();
        again.parseFrom(bytes, 0);
        expect(name + " equals a second decode", message.equals(again) && message.hashCode() == again.hashCode());

        message.clear();
        expect(name + " clears", !message.isDecoded() && message.raw().isEmpty());
        expect(name + " refuses a short buffer", length == 0 || !message.parseFrom(bytes, 1));
    }

    private static <M extends Message> void checkCase(Supplier<M> create, Function<M, Object> selected, Consumer<M> select, int[] at, String[] spelled, Object expected) {
        M message = create.get();
        String label = message.getClass().getSimpleName() + " selects " + expected + " by " + Arrays.toString(spelled);
        byte[] bytes = new byte[message.byteLength()];
        new Random(label.hashCode()).nextBytes(bytes);
        for (int index = 0; index < at.length; index++) {
            for (int character = 0; character < spelled[index].length(); character++) {
                bytes[at[index] + character] = (byte) spelled[index].charAt(character);
            }
        }
        expect(label + " decodes", message.parseFrom(bytes, 0));
        expect(label, selected.apply(message) == expected);
        expect(label + " encodes to its bytes", Arrays.equals(message.toBytes(), bytes));
        if (select != null) {
            M chosen = create.get();
            select.accept(chosen);
            M again = create.get();
            again.parseFrom(chosen.toBytes(), 0);
            expect(label + " when chosen", selected.apply(again) == expected);
        }
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
