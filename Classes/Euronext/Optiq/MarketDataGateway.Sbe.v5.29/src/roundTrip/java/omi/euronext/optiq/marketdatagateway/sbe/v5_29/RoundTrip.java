package omi.euronext.optiq.marketdatagateway.sbe.v5_29;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.ApaFullTradeInformationMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.ApaQuotesMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.ApaStandingDataMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.BfInstrumentReferenceMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.BfInstrumentSuspensionMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.BfTradeMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.BfnavMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.ContractStandingDataMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.EndOfDayMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.EndOfSnapshotMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.HealthStatusMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.IndexSummaryMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.LisPackageStructureMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.LongOrderUpdateMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.MarketStatusChangeMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.MarketUpdateMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.OrderUpdateMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.OutrightStandingDataMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.PriceUpdateMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.RealTimeIndexMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.StandingDataMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.StartOfDayMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.StartOfSnapshotMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.StatisticsMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.StrategyStandingDataMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.TechnicalNotificationMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application.TimetableMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_29.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(ApaFullTradeInformationMessage::new);
        check(ApaQuotesMessage::new);
        check(ApaStandingDataMessage::new);
        checkGrouped(BfInstrumentReferenceMessage::new, RoundTrip::wire0, true, true, true, 1, 0);
        check(BfInstrumentSuspensionMessage::new);
        check(BfTradeMessage::new);
        check(BfnavMessage::new);
        checkGrouped(ContractStandingDataMessage::new, RoundTrip::wire1, true, true, true, 1, 0);
        check(EndOfDayMessage::new);
        check(EndOfSnapshotMessage::new);
        check(HealthStatusMessage::new);
        check(IndexSummaryMessage::new);
        checkGrouped(LisPackageStructureMessage::new, RoundTrip::wire2, true, true, true, 1, 0);
        checkGrouped(LongOrderUpdateMessage::new, RoundTrip::wire3, true, true, true, 1, 0);
        checkGrouped(MarketStatusChangeMessage::new, RoundTrip::wire4, true, true, true, 1, 0);
        checkGrouped(MarketUpdateMessage::new, RoundTrip::wire5, true, true, true, 1, 0);
        checkGrouped(OrderUpdateMessage::new, RoundTrip::wire6, true, true, true, 1, 0);
        checkGrouped(OutrightStandingDataMessage::new, RoundTrip::wire7, true, true, true, 1, 0);
        checkGrouped(PriceUpdateMessage::new, RoundTrip::wire8, true, true, true, 1, 0);
        check(RealTimeIndexMessage::new);
        checkGrouped(StandingDataMessage::new, RoundTrip::wire9, true, true, true, 1, 0);
        check(StartOfDayMessage::new);
        check(StartOfSnapshotMessage::new);
        checkGrouped(StatisticsMessage::new, RoundTrip::wire10, true, true, true, 1, 0);
        checkGrouped(StrategyStandingDataMessage::new, RoundTrip::wire11, true, true, true, 1, 0);
        check(TechnicalNotificationMessage::new);
        checkGrouped(TimetableMessage::new, RoundTrip::wire12, true, true, true, 1, 0);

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
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 12);
        random(wire, random, 7);
        random(wire, random, 250);
        random(wire, random, 250);
        random(wire, random, 3);
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 3);
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 3);
        random(wire, random, 6);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        count(wire, 2L + delta(2), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2 + delta(2));
        }
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 60);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 3);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 12);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 3);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 12);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        count(wire, 27L + delta(27), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 27 + delta(27));
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 52);
        random(wire, random, 1);
        count(wire, 24L + delta(24), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 24 + delta(24));
        }
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        count(wire, 49L + delta(49), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 49 + delta(49));
        }
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        count(wire, 33L + delta(33), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 33 + delta(33));
        }
        return wire.toByteArray();
    }

    private static byte[] wire5(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        count(wire, 23L + delta(23), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 23 + delta(23));
        }
        return wire.toByteArray();
    }

    private static byte[] wire6(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        count(wire, 40L + delta(40), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 40 + delta(40));
        }
        return wire.toByteArray();
    }

    private static byte[] wire7(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 12);
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 18);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 18);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        count(wire, 1L + delta(1), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 1 + delta(1));
        }
        return wire.toByteArray();
    }

    private static byte[] wire8(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        count(wire, 31L + delta(31), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 31 + delta(31));
        }
        return wire.toByteArray();
    }

    private static byte[] wire9(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 102);
        random(wire, random, 18);
        random(wire, random, 15);
        random(wire, random, 2);
        random(wire, random, 12);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 6);
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 20);
        random(wire, random, 5);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 16);
        random(wire, random, 3);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 20);
        random(wire, random, 3);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 12);
        random(wire, random, 3);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 3);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 3);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 3);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 4);
        count(wire, 16L + delta(16), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 16 + delta(16));
        }
        return wire.toByteArray();
    }

    private static byte[] wire10(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        count(wire, 9L + delta(9), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 9 + delta(9));
        }
        return wire.toByteArray();
    }

    private static byte[] wire11(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 18);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 6);
        count(wire, 17L + delta(17), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 17 + delta(17));
        }
        return wire.toByteArray();
    }

    private static byte[] wire12(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 4);
        count(wire, 15L + delta(15), 1, false);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 15 + delta(15));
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
