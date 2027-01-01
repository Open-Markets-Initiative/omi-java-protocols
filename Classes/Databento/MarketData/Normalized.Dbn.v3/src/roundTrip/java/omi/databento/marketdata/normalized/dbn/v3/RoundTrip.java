package omi.databento.marketdata.normalized.dbn.v3;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.databento.marketdata.normalized.dbn.v3.frames.AuthenticationResponse;
import omi.databento.marketdata.normalized.dbn.v3.frames.ChallengeRequest;
import omi.databento.marketdata.normalized.dbn.v3.frames.Greeting;
import omi.databento.marketdata.normalized.dbn.v3.frames.Metadata;
import omi.databento.marketdata.normalized.dbn.v3.frames.RecordFrame;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.BboMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.CbboMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.Cmbp1Msg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.ErrorMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.ImbalanceMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.InstrumentDefMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.MboMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.Mbp10Msg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.Mbp1Msg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.OhlcvMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.StatMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.StatusMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.SymbolMappingMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.SystemMsg;
import omi.databento.marketdata.normalized.dbn.v3.messages.application.TradeMsg;
import omi.databento.marketdata.normalized.dbn.v3.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BboMsg::new);
        check(CbboMsg::new);
        check(Cmbp1Msg::new);
        check(ErrorMsg::new);
        check(ImbalanceMsg::new);
        check(InstrumentDefMsg::new);
        check(MboMsg::new);
        check(Mbp1Msg::new);
        check(Mbp10Msg::new);
        check(OhlcvMsg::new);
        check(StatMsg::new);
        check(StatusMsg::new);
        check(SymbolMappingMsg::new);
        check(SystemMsg::new);
        check(TradeMsg::new);
        checkGrouped(Metadata::new, RoundTrip::wire0, true, false, true, 1, 0, (message, entries, length) -> { });
        checkGrouped(RecordFrame::new, RoundTrip::wire1, true, false, false, 8, 0, (message, entries, length) -> { ((RecordFrame) message).tsOutStored(entries > 0 ? 1L : 0L); });
        checkGrouped(Greeting::new, RoundTrip::wire2, true, true, false, 1, 0, (message, entries, length) -> { });
        checkGrouped(ChallengeRequest::new, RoundTrip::wire3, true, true, false, 1, 0, (message, entries, length) -> { });
        checkGrouped(AuthenticationResponse::new, RoundTrip::wire4, true, true, false, 1, 0, (message, entries, length) -> { });
        checkGiven(RecordFrame::new, RoundTrip::wire1, (message, entries, length) -> { message.tsOutStored(entries > 0 ? 1L : 0L); }, false);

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

    private static void checkGrouped(Supplier<Message> create, Wire wire, boolean variable, boolean bounded, boolean counted, int builds, int leaves, Give<Message> give) {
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

                give.give(message, entries, bytes.length);
                expect(label + " decodes", message.parseFrom(shifted, offset, offset + bytes.length + leaves) && message.isDecoded());
                expect(label + " has its length", message.byteLength() == bytes.length);
                expect(label + " keeps its bytes", message.raw().map(raw -> Arrays.equals(raw, bytes)).orElse(false));
                expect(label + " encodes to its bytes", Arrays.equals(message.toBytes(), bytes));
                Arrays.fill(shifted, (byte) 0x5A);
                expect(label + " keeps its bytes when the buffer is reused", Arrays.equals(message.toBytes(), bytes) && message.raw().map(raw -> Arrays.equals(raw, bytes)).orElse(false));

                Message again = create.get();
                give.give(again, entries, bytes.length);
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

    private static void terminated(ByteArrayOutputStream wire, Random random, int length, byte terminator) {
        for (int index = 0; index < length; index++) {
            int value = random.nextInt(255);
            wire.write(value < (terminator & 0xFF) ? value : value + 1);
        }
        wire.write(terminator);
    }

    private static void put(byte[] bytes, int at, long value, int width, boolean littleEndian) {
        for (int index = 0; index < width; index++) {
            bytes[at + index] = (byte) (value >>> (8 * (littleEndian ? index : width - 1 - index)));
        }
    }

    private static void count(ByteArrayOutputStream wire, long count, int width, boolean littleEndian) {
        for (int index = 0; index < width; index++) {
            wire.write((int) (count >>> (8 * (littleEndian ? index : width - 1 - index))));
        }
    }

    private static byte[] wire0(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        ByteArrayOutputStream outer0 = wire;
        wire = new ByteArrayOutputStream();
        random(wire, random, 3);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 16);
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 53);
        count(wire, count, 4, true);
        random(wire, random, entries);
        count(wire, count, 4, true);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 71);
        }
        count(wire, count, 4, true);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 71);
        }
        count(wire, count, 4, true);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 71);
        }
        count(wire, count, 4, true);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 71);
            count(wire, count, 4, true);
            for (int entry1 = 0; entry1 < entries; entry1++) {
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 71);
            }
        }
        random(wire, random, entries);
        byte[] measured0 = wire.toByteArray();
        wire = outer0;
        put(measured0, 4, measured0.length - 8L, 4, true);
        wire.writeBytes(measured0);
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick0 = random.nextInt(16);
        ByteArrayOutputStream outer1 = wire;
        wire = new ByteArrayOutputStream();
        if (pick0 == 0) {
            random(wire, random, 32);
        } else if (pick0 == 1) {
            random(wire, random, 64);
        } else if (pick0 == 2) {
            random(wire, random, 352);
        } else if (pick0 == 3) {
            random(wire, random, 40);
        } else if (pick0 == 4) {
            random(wire, random, 24);
        } else if (pick0 == 5) {
            random(wire, random, 504);
        } else if (pick0 == 6) {
            random(wire, random, 96);
        } else if (pick0 == 7) {
            random(wire, random, 304);
        } else if (pick0 == 8) {
            random(wire, random, 160);
        } else if (pick0 == 9) {
            random(wire, random, 304);
        } else if (pick0 == 10) {
            random(wire, random, 64);
        } else if (pick0 == 11) {
            random(wire, random, 40);
        } else if (pick0 == 12) {
            random(wire, random, 64);
        } else if (pick0 == 13) {
            random(wire, random, 64);
        } else if (pick0 == 14) {
            random(wire, random, 64);
        } else {
            random(wire, random, 4);
        }
        byte[] measured1 = wire.toByteArray();
        wire = outer1;
        count(wire, (16L + measured1.length + (entries > 0 ? 8L : 0L) - 0L) / 4, 1, false);
        count(wire, new long[] { 0L, 1L, 10L, 17L, 18L, 19L, 20L, 21L, 22L, 23L, 24L, 160L, 177L, 192L, 195L, 2L }[pick0], 1, false);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 8);
        wire.writeBytes(measured1);
        if (entries > 0) {
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        terminated(wire, random, entries, (byte) 10);
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        terminated(wire, random, entries, (byte) 10);
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        terminated(wire, random, entries, (byte) 10);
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
