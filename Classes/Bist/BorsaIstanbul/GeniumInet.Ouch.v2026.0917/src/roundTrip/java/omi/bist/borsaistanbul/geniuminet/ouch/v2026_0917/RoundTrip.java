package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.CancelByOrderId;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.CancelOrder;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.EnterOrder;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.MassQuote;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.MassQuoteAcknowledgement;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.MassQuoteRejection;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.OrderAccepted;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.OrderCanceled;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.OrderExecuted;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.OrderRejected;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.OrderReplaced;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application.ReplaceOrder;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.session.ClientHeartbeat;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.session.DebugPacket;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.session.EndOfSession;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.session.LoginAcceptedPacket;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.session.LoginRejectedPacket;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.session.LoginRequestPacket;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.session.LogoutRequest;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.session.SequencedDataPacket;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.session.ServerHeartbeat;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.session.UnsequencedDataPacket;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(CancelByOrderId::new);
        check(CancelOrder::new);
        checkGrouped(DebugPacket::new, RoundTrip::wire0, true, false, false, 1, 0);
        check(EnterOrder::new);
        check(LoginAcceptedPacket::new);
        check(LoginRejectedPacket::new);
        check(LoginRequestPacket::new);
        checkGrouped(MassQuote::new, RoundTrip::wire1, true, true, true, 1, 0);
        check(MassQuoteAcknowledgement::new);
        check(MassQuoteRejection::new);
        check(OrderAccepted::new);
        check(OrderCanceled::new);
        check(OrderExecuted::new);
        check(OrderRejected::new);
        check(OrderReplaced::new);
        check(ReplaceOrder::new);
        checkGrouped(SequencedDataPacket::new, RoundTrip::wire2, true, false, false, 8, 0);
        checkGrouped(UnsequencedDataPacket::new, RoundTrip::wire3, true, false, true, 8, 0);
        check(ClientHeartbeat::new);
        check(LogoutRequest::new);
        check(ServerHeartbeat::new);
        check(EndOfSession::new);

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
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 14);
        random(wire, random, 1);
        random(wire, random, 16);
        random(wire, random, 16);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 8);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick0 = random.nextInt(8);
        ByteArrayOutputStream outer0 = wire;
        wire = new ByteArrayOutputStream();
        if (pick0 == 0) {
            random(wire, random, 136);
        } else if (pick0 == 1) {
            random(wire, random, 26);
        } else if (pick0 == 2) {
            random(wire, random, 144);
        } else if (pick0 == 3) {
            random(wire, random, 36);
        } else if (pick0 == 4) {
            random(wire, random, 67);
        } else if (pick0 == 5) {
            random(wire, random, 51);
        } else if (pick0 == 6) {
            random(wire, random, 30);
        } else {
            random(wire, random, 3);
        }
        byte[] measured0 = wire.toByteArray();
        wire = outer0;
        count(wire, new long[] { 65L, 74L, 85L, 67L, 69L, 75L, 82L, 32L }[pick0], 1, false);
        wire.writeBytes(measured0);
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick1 = random.nextInt(6);
        ByteArrayOutputStream outer1 = wire;
        wire = new ByteArrayOutputStream();
        if (pick1 == 0) {
            random(wire, random, 113);
        } else if (pick1 == 1) {
            random(wire, random, 121);
        } else if (pick1 == 2) {
            random(wire, random, 14);
        } else if (pick1 == 3) {
            random(wire, random, 13);
        } else if (pick1 == 4) {
            wire.writeBytes(wire1(random, entries, entries));
        } else {
            random(wire, random, 3);
        }
        byte[] measured1 = wire.toByteArray();
        wire = outer1;
        count(wire, new long[] { 79L, 85L, 88L, 89L, 81L, 32L }[pick1], 1, false);
        wire.writeBytes(measured1);
        return wire.toByteArray();
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
