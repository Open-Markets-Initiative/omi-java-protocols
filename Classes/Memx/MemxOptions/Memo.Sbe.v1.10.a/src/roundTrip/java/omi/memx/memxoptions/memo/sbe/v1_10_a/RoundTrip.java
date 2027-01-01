package omi.memx.memxoptions.memo.sbe.v1_10_a;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportBulkQuoteComponentNewMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportBulkQuotePendingNewMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportCanceledMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportNewMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportPendingCancelMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportPendingReplaceMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportRejectedMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportReplacedMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportRestatementMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportTradeBreakMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportTradeCorrectionMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportTradeMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.LongOneSidedBulkQuoteMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.LongTwoSidedBulkQuoteMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearAllLockoutsRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearLockoutAcceptedMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearLockoutRejectMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelClearLockoutDoneMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelClearLockoutRejectMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelClearLockoutRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelDoneMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelRejectMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.NewOrderSingleMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.OrderCancelRejectMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.OrderCancelReplaceRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.OrderCancelRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.PendingMassCancelMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ShortOneSidedBulkQuoteMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ShortTwoSidedBulkQuoteMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.UserNotificationMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.EndOfSessionMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.HeartbeatMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.LoginAcceptedMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.LoginRejectedMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.LoginRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.ReplayAllRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.ReplayBeginMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.ReplayCompleteMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.ReplayRejectedMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.ReplayRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.StartOfSessionMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.StreamBeginMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.StreamCompleteMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.StreamRejectedMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.session.StreamRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(ExecutionReportBulkQuoteComponentNewMessage::new);
        checkGrouped(ExecutionReportBulkQuotePendingNewMessage::new, RoundTrip::wire0, true, true, true, 1, 0);
        check(ExecutionReportCanceledMessage::new);
        checkGrouped(ExecutionReportNewMessage::new, RoundTrip::wire1, true, true, true, 1, 0);
        check(ExecutionReportPendingCancelMessage::new);
        check(ExecutionReportPendingReplaceMessage::new);
        check(ExecutionReportRejectedMessage::new);
        check(ExecutionReportReplacedMessage::new);
        check(ExecutionReportRestatementMessage::new);
        check(ExecutionReportTradeBreakMessage::new);
        check(ExecutionReportTradeCorrectionMessage::new);
        checkGrouped(ExecutionReportTradeMessage::new, RoundTrip::wire2, true, true, true, 1, 0);
        check(LoginAcceptedMessage::new);
        check(LoginRejectedMessage::new);
        checkGrouped(LoginRequestMessage::new, RoundTrip::wire3, true, false, false, 1, 0);
        checkGrouped(LongOneSidedBulkQuoteMessage::new, RoundTrip::wire4, true, true, true, 1, 0);
        checkGrouped(LongTwoSidedBulkQuoteMessage::new, RoundTrip::wire5, true, true, true, 1, 0);
        check(MassCancelBulkClearAllLockoutsRequestMessage::new);
        check(MassCancelBulkClearLockoutAcceptedMessage::new);
        check(MassCancelBulkClearLockoutRejectMessage::new);
        check(MassCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage::new);
        check(MassCancelClearLockoutDoneMessage::new);
        check(MassCancelClearLockoutRejectMessage::new);
        check(MassCancelClearLockoutRequestMessage::new);
        check(MassCancelDoneMessage::new);
        check(MassCancelRejectMessage::new);
        check(MassCancelRequestMessage::new);
        checkGrouped(NewOrderSingleMessage::new, RoundTrip::wire6, true, true, true, 1, 0);
        check(OrderCancelRejectMessage::new);
        check(OrderCancelReplaceRequestMessage::new);
        check(OrderCancelRequestMessage::new);
        check(PendingMassCancelMessage::new);
        check(ReplayAllRequestMessage::new);
        check(ReplayBeginMessage::new);
        check(ReplayCompleteMessage::new);
        check(ReplayRejectedMessage::new);
        check(ReplayRequestMessage::new);
        checkGrouped(ShortOneSidedBulkQuoteMessage::new, RoundTrip::wire7, true, true, true, 1, 0);
        checkGrouped(ShortTwoSidedBulkQuoteMessage::new, RoundTrip::wire8, true, true, true, 1, 0);
        check(StartOfSessionMessage::new);
        check(StreamBeginMessage::new);
        check(StreamCompleteMessage::new);
        check(StreamRejectedMessage::new);
        check(StreamRequestMessage::new);
        check(UserNotificationMessage::new);
        check(HeartbeatMessage::new);
        check(EndOfSessionMessage::new);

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
        random(wire, random, 20);
        random(wire, random, 6);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 1);
        count(wire, 18L + delta(18), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 18 + delta(18));
        }
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 20);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        count(wire, 18L + delta(18), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 18 + delta(18));
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 20);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        count(wire, 18L + delta(18), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 18 + delta(18));
        }
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 20);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        count(wire, 18L + delta(18), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 18 + delta(18));
        }
        count(wire, 22L + delta(22), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 22 + delta(22));
        }
        return wire.toByteArray();
    }

    private static byte[] wire5(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 20);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        count(wire, 18L + delta(18), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 18 + delta(18));
        }
        count(wire, 33L + delta(33), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 33 + delta(33));
        }
        return wire.toByteArray();
    }

    private static byte[] wire6(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 20);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        count(wire, 18L + delta(18), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 18 + delta(18));
        }
        return wire.toByteArray();
    }

    private static byte[] wire7(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 20);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        count(wire, 18L + delta(18), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 18 + delta(18));
        }
        count(wire, 14L + delta(14), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 14 + delta(14));
        }
        return wire.toByteArray();
    }

    private static byte[] wire8(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 20);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        count(wire, 18L + delta(18), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 18 + delta(18));
        }
        count(wire, 17L + delta(17), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 17 + delta(17));
        }
        return wire.toByteArray();
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
