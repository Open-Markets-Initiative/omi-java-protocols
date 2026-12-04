package omi.binance.binancespot.fixapi.sbe.v1_2;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.ExecutionReportAckMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.HeartbeatMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.InstrumentListRequestMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.LimitQueryMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.LimitResponseMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.LogonAckMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.LogonMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.LogoutMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataIncrementalBookTickerMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataIncrementalDepthMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataIncrementalTradeMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataRequestRejectMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataSnapshotMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.NewOrderSingleMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.NewsMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderAmendKeepPriorityRequestMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderAmendRejectMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderCancelRejectMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderCancelRequestAndNewOrderSingleMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderCancelRequestMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderMassCancelReportMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderMassCancelRequestMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.RejectMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.TestRequestMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        checkGrouped(ExecutionReportAckMessage::new, RoundTrip::wire0, true, true, true, 1, 0);
        checkGrouped(HeartbeatMessage::new, RoundTrip::wire1, true, true, true, 1, 0);
        checkGrouped(InstrumentListRequestMessage::new, RoundTrip::wire2, true, true, true, 1, 0);
        checkGrouped(LimitQueryMessage::new, RoundTrip::wire3, true, true, true, 1, 0);
        checkGrouped(LimitResponseMessage::new, RoundTrip::wire4, true, true, true, 1, 0);
        checkGrouped(LogonAckMessage::new, RoundTrip::wire5, true, true, true, 1, 0);
        checkGrouped(LogonMessage::new, RoundTrip::wire6, true, true, true, 1, 0);
        checkGrouped(LogoutMessage::new, RoundTrip::wire7, true, true, true, 1, 0);
        checkGrouped(MarketDataIncrementalBookTickerMessage::new, RoundTrip::wire8, true, true, true, 1, 0);
        checkGrouped(MarketDataIncrementalDepthMessage::new, RoundTrip::wire9, true, true, true, 1, 0);
        checkGrouped(MarketDataIncrementalTradeMessage::new, RoundTrip::wire10, true, true, true, 1, 0);
        checkGrouped(MarketDataRequestRejectMessage::new, RoundTrip::wire11, true, true, true, 1, 0);
        checkGrouped(MarketDataSnapshotMessage::new, RoundTrip::wire12, true, true, true, 1, 0);
        checkGrouped(NewOrderSingleMessage::new, RoundTrip::wire13, true, true, true, 1, 0);
        checkGrouped(NewsMessage::new, RoundTrip::wire14, true, true, true, 1, 0);
        checkGrouped(OrderAmendKeepPriorityRequestMessage::new, RoundTrip::wire15, true, true, true, 1, 0);
        checkGrouped(OrderAmendRejectMessage::new, RoundTrip::wire16, true, true, true, 1, 0);
        checkGrouped(OrderCancelRejectMessage::new, RoundTrip::wire17, true, true, true, 1, 0);
        checkGrouped(OrderCancelRequestAndNewOrderSingleMessage::new, RoundTrip::wire18, true, true, true, 1, 0);
        checkGrouped(OrderCancelRequestMessage::new, RoundTrip::wire19, true, true, true, 1, 0);
        checkGrouped(OrderMassCancelReportMessage::new, RoundTrip::wire20, true, true, true, 1, 0);
        checkGrouped(OrderMassCancelRequestMessage::new, RoundTrip::wire21, true, true, true, 1, 0);
        checkGrouped(RejectMessage::new, RoundTrip::wire22, true, true, true, 1, 0);
        checkGrouped(TestRequestMessage::new, RoundTrip::wire23, true, true, true, 1, 0);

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
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 2, true);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        count(wire, 22L + delta(22), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 22 + delta(22));
        }
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire5(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 1);
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire6(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 2, true);
        random(wire, random, entries);
        count(wire, count, 2, true);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire7(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        count(wire, count, 2, true);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire8(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        count(wire, 16L + delta(16), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 16 + delta(16));
        }
        count(wire, 16L + delta(16), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 16 + delta(16));
        }
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire9(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        count(wire, 16L + delta(16), 1, false);
        count(wire, count, 2, true);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 16 + delta(16));
        }
        count(wire, 16L + delta(16), 1, false);
        count(wire, count, 2, true);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 16 + delta(16));
        }
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire10(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        count(wire, 25L + delta(25), 2, true);
        count(wire, count, 4, true);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 25 + delta(25));
        }
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire11(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, 4);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 2, true);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire12(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        count(wire, 16L + delta(16), 1, false);
        count(wire, count, 2, true);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 16 + delta(16));
        }
        count(wire, 16L + delta(16), 1, false);
        count(wire, count, 2, true);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 16 + delta(16));
        }
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire13(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire14(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        count(wire, count, 2, true);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire15(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 8);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire16(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 4);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 2, true);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire17(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 2, true);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire18(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 8);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire19(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire20(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 4);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 2, true);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire21(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire22(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 4);
        count(wire, count, 1, false);
        random(wire, random, entries);
        count(wire, count, 2, true);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire23(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        count(wire, count, 1, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
