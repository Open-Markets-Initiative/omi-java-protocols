package omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.AssignCopNoOrdersMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.AssignCopOrdersMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.AssignLimitMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.MarketStateUpdateMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.MocImbalanceMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookedMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookedTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderCancelledMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderCancelledTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderPriceTimeAssignedMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderPriceTimeAssignedTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.StockStatusMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.SymbolStatusMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCancelledMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCancelledTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCorrectionMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCorrectionTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeReportMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeReportTermsMessage;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.session.HeartbeatBody;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.session.LoginRequest;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.session.LoginResponse;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.session.Logout;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.session.Reject;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.session.ReplayRequest;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.session.SequenceJump;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AssignCopNoOrdersMessage::new);
        check(AssignCopOrdersMessage::new);
        check(AssignLimitMessage::new);
        checkGrouped(HeartbeatBody::new, RoundTrip::wire0, true, false, false, 1, 0);
        check(LoginRequest::new);
        check(LoginResponse::new);
        check(Logout::new);
        check(MarketStateUpdateMessage::new);
        check(MocImbalanceMessage::new);
        check(OrderBookMessage::new);
        check(OrderBookTermsMessage::new);
        check(OrderBookedMessage::new);
        check(OrderBookedTermsMessage::new);
        check(OrderCancelledMessage::new);
        check(OrderCancelledTermsMessage::new);
        check(OrderPriceTimeAssignedMessage::new);
        check(OrderPriceTimeAssignedTermsMessage::new);
        checkGrouped(Reject::new, RoundTrip::wire1, true, false, false, 1, 0);
        checkGrouped(ReplayRequest::new, RoundTrip::wire2, true, false, false, 1, 0);
        checkGrouped(SequenceJump::new, RoundTrip::wire3, true, false, false, 1, 0);
        check(StockStatusMessage::new);
        check(SymbolStatusMessage::new);
        check(TradeCancelledMessage::new);
        check(TradeCancelledTermsMessage::new);
        check(TradeCorrectionMessage::new);
        check(TradeCorrectionTermsMessage::new);
        check(TradeReportMessage::new);
        check(TradeReportTermsMessage::new);
        checkGiven(HeartbeatBody::new, RoundTrip::wire0, (message, entries, length) -> { message.numBodyInput(entries); }, true);
        checkGiven(Reject::new, RoundTrip::wire1, (message, entries, length) -> { message.numBodyInput(entries); }, true);
        checkGiven(ReplayRequest::new, RoundTrip::wire2, (message, entries, length) -> { message.numBodyInput(entries); }, true);
        checkGiven(SequenceJump::new, RoundTrip::wire3, (message, entries, length) -> { message.numBodyInput(entries); }, true);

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
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 1);
            random(wire, random, 2);
            random(wire, random, 1);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 30);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 2);
            random(wire, random, 1);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 1);
            random(wire, random, 2);
            random(wire, random, 1);
            random(wire, random, 4);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 1);
            random(wire, random, 2);
            random(wire, random, 1);
            random(wire, random, 4);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private interface Give<M> {
        void give(M message, long entries, long length);
    }

    private static <M extends Message> void checkGiven(Supplier<M> create, Wire wire, Give<M> give, boolean counted) {
        String name = create.get().getClass().getSimpleName();
        Random random = new Random(name.hashCode() + 1);
        for (int entries : new int[] { 0, 1, 3 }) {
            byte[] bytes = wire.build(random, entries, entries);
            M message = create.get();
            give.give(message, entries, bytes.length);
            String label = name + " given its inputs, with " + entries + " entries";
            expect(label + " decodes", message.parseFrom(bytes, 0, bytes.length) && message.isDecoded());
            expect(label + " has its length", message.byteLength() == bytes.length);
            expect(label + " encodes to its bytes", Arrays.equals(message.toBytes(), bytes));
        }
        if (counted) {
            byte[] bytes = wire.build(random, 1, 1);
            M message = create.get();
            give.give(message, 2, bytes.length);
            expect(name + " refuses a given count beyond its entries", !message.parseFrom(bytes, 0, bytes.length));
        }
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
