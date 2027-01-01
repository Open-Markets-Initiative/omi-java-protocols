package omi.nseindia.nsecm.orderentry.nnfdirect.v6_9;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.AuctionInquiryRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.AuctionInquiryResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.BoxSignOffMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.BoxSignOnRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.BoxSignOnResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.BranchOrderValueLimitUpdateInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.BranchOrderValueLimitUpdateOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.CancelOnLogoutStatusRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.CancelOnLogoutStatusResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.ContingencyBroadcastMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.ControlMessageToTraderMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.ErrorResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.GatewayRouterRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.MarketIndexReportMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.MarketStatisticsReportMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.MessageDownloadRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderEntryInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderEntryOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderEntryRequestTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderEntryShortMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderLimitUpdateInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderLimitUpdateOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderModifyCancelRequestTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderModifyCancelResponseTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.PasswordResetInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.PasswordResetOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.QuickAcknowledgementMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.SecureBoxRegistrationRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.SignOnRequestInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.SignOnRequestOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.SignOnResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.SystemInformationMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.TradeConfirmationMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.TradeConfirmationTrimmedMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.TradeInquiryInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.TradeInquiryOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.TradeModificationCancellationStatusRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.TradeModificationCancellationStatusResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UpdateLocalDatabaseRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UserOrderValueLimitUpdateInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UserOrderValueLimitUpdateOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UserUnlockApprovalRejectionMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UserUnlockRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UserUnlockRequestedResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.session.HeaderRecordMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.session.HeartbeatMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.session.MessageRecordMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.session.SecureBoxRegistrationResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.session.SignOffConfirmationMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.session.SignOffRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.session.SystemInformationRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.session.TrailerRecordMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Message;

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
        check(ContingencyBroadcastMessage::new);
        check(ControlMessageToTraderMessage::new);
        check(ErrorResponseMessage::new);
        check(GatewayRouterRequestMessage::new);
        checkGrouped(MarketIndexReportMessage::new, RoundTrip::wire0, true, true, false, 8, 0);
        checkGrouped(MarketStatisticsReportMessage::new, RoundTrip::wire1, true, true, false, 8, 0);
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
        check(SignOffRequestMessage::new);
        check(HeartbeatMessage::new);
        check(SignOffConfirmationMessage::new);
        check(HeaderRecordMessage::new);
        check(MessageRecordMessage::new);
        check(TrailerRecordMessage::new);
        check(SecureBoxRegistrationResponseMessage::new);
        checkCase(OrderEntryInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderEntryInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderEntryOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderEntryOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderEntryRequestTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 42 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderEntryRequestTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 42 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderEntryShortMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderEntryShortMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 84 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TradeConfirmationMessage::new, message -> message.gtd().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.Gtd.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TradeConfirmationMessage::new, message -> message.gtd().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.Gtd.Case.GOOD_TILL_DAYS);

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

    private static int blockDelta;

    private static int delta(int root) {
        return blockDelta < 0 ? -Math.min(-blockDelta, root - 1) : blockDelta;
    }

    private interface Wire {
        byte[] build(Random random, int entries, long count);
    }

    private static void checkGrouped(Supplier<Message> create, Wire wire, boolean variable, boolean bounded, boolean counted, int builds, int leaves) {
        Message message = create.get();
        String name = message.getClass().getSimpleName();
        Random random = new Random(name.hashCode());

        for (int delta : new int[] { 0, 3, -1 }) {
            blockDelta = delta;
            for (int entries : new int[] { 0, 1, 3 }) {
                String label = name + " with " + entries + " entries, block " + blockDelta;
                byte[] bytes = wire.build(random, entries, entries);
                int offset = 1 + random.nextInt(7);
                byte[] shifted = new byte[offset + bytes.length + leaves + 3];
                random.nextBytes(shifted);
                System.arraycopy(bytes, 0, shifted, offset, bytes.length);

                expect(label + " decodes", message.parseFrom(shifted, offset, offset + bytes.length + leaves) && message.isDecoded());
                expect(label + " has its length", message.byteLength() == bytes.length);
                expect(label + " keeps its bytes", message.raw().map(raw -> Arrays.equals(raw, bytes)).orElse(false));
                expect(label + " encodes to its bytes", Arrays.equals(message.toBytes(), bytes));
                Arrays.fill(shifted, (byte) 0x5A);
                expect(label + " keeps its bytes when the buffer is reused", Arrays.equals(message.toBytes(), bytes) && message.raw().map(raw -> Arrays.equals(raw, bytes)).orElse(false));

                Message again = create.get();
                again.parseFrom(Arrays.copyOf(bytes, bytes.length + leaves), 0);
                expect(label + " equals a second decode", message.equals(again) && message.hashCode() == again.hashCode());

                expect(label + " refuses a short buffer", !bounded || bytes.length == 0 || !message.parseFrom(bytes, 0, bytes.length - 1));
                message.clear();
                expect(label + " clears", !message.isDecoded() && message.raw().isEmpty());
            }
        }
        blockDelta = 0;

        for (int build = 0; build < builds; build++) {
            if (counted && variable && bounded) {
                expect(name + " refuses a count beyond its entries", !message.parseFrom(wire.build(random, 1, 2), 0));
            }
            if (counted && bounded) {
                expect(name + " refuses an absurd count", !message.parseFrom(wire.build(random, 1, Long.MAX_VALUE), 0));
            }
        }
    }

    private static void random(ByteArrayOutputStream wire, Random random, int length) {
        byte[] bytes = new byte[length];
        random.nextBytes(bytes);
        wire.writeBytes(bytes);
    }

    private static void count(ByteArrayOutputStream wire, long count, int width, boolean littleEndian) {
        for (int index = 0; index < width; index++) {
            wire.write((int) (count >>> (8 * (littleEndian ? index : width - 1 - index))));
        }
    }

    private static byte[] wire0(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick0 = random.nextInt(3);
        count(wire, new long[] { 72L, 82L, 84L }[pick0], 1, false);
        if (pick0 == 0) {
            random(wire, random, 64);
        } else if (pick0 == 1) {
            random(wire, random, 1);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 7; entry1++) {
                random(wire, random, 24);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
            }
        } else if (pick0 == 2) {
            random(wire, random, 5);
        }
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick1 = random.nextInt(3);
        count(wire, new long[] { 72L, 82L, 84L }[pick1], 1, false);
        if (pick1 == 0) {
            random(wire, random, 64);
        } else if (pick1 == 1) {
            random(wire, random, 1);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 7; entry1++) {
                random(wire, random, 10);
                random(wire, random, 2);
                random(wire, random, 2);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 8);
                random(wire, random, 8);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
            }
        } else if (pick1 == 2) {
            random(wire, random, 5);
        }
        return wire.toByteArray();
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
