package omi.tmx.mx.solaorderentry.sail.v1_21;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkCommandAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuote;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuoteAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuoteData;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuoteDataAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuoteParticipantBqpProtectionSubscription;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice10Quantity2;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice10Quantity4;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice10Quantity6;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice4Quantity2;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice4Quantity4;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice4Quantity6;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice4Quantity8;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice6Quantity2;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice6Quantity4;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice6Quantity6;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice6Quantity8;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice8Quantity2;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice8Quantity4;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice8Quantity6;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice8Quantity8;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.CancellationOfAllQuotesNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.ConnectionAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.CrossEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.DisconnectionAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.DisconnectionInstruction;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.DisconnectionInstructionAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.EndOfTransmission;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.ErrorNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.ExcludedInstrumentNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.ExecutionCancellationNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.ExecutionNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.FirmRiskConfig;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.GlobalCancellation;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.GlobalCancellationConfirmation;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.GroupStateChange;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.HeartbeatQuestion;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.HeartbeatResponse;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.InstrumentStateChange;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.LegExecutionCancellationNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.LegExecutionNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.NewStrategyInstrument;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.NewStrategyInstrumentAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderCancellation;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderCancellationAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderCancellationNoticeByModOrSystem;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderModification;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderModificationAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderReply;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderRequest;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OutOfSequence;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OversteppedOrderOrQuoteNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.RequestForQuote;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.RequestForQuoteWithSideAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.RiskLimitsUsage;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.SailRequestForQuoteWithSide;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.SetGlobalRiskLimits;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.SetGroupRiskLimits;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.StandardAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.TechnicalErrorNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.UserConnection;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.UserDisconnection;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.UserGlobalCancellation;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        checkGrouped(BulkCommandAcknowledgement::new, RoundTrip::wire0, true, true, true, 1, 0);
        checkGrouped(BulkQuote::new, RoundTrip::wire1, true, true, true, 1, 0);
        checkGrouped(BulkQuoteAcknowledgement::new, RoundTrip::wire2, true, true, true, 1, 0);
        check(BulkQuoteData::new);
        check(BulkQuoteDataAcknowledgement::new);
        check(BulkQuoteParticipantBqpProtectionSubscription::new);
        checkGrouped(BulkQuotePrice10Quantity2::new, RoundTrip::wire3, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice10Quantity4::new, RoundTrip::wire4, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice10Quantity6::new, RoundTrip::wire5, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice4Quantity2::new, RoundTrip::wire6, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice4Quantity4::new, RoundTrip::wire7, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice4Quantity6::new, RoundTrip::wire8, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice4Quantity8::new, RoundTrip::wire9, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice6Quantity2::new, RoundTrip::wire10, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice6Quantity4::new, RoundTrip::wire11, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice6Quantity6::new, RoundTrip::wire12, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice6Quantity8::new, RoundTrip::wire13, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice8Quantity2::new, RoundTrip::wire14, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice8Quantity4::new, RoundTrip::wire15, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice8Quantity6::new, RoundTrip::wire16, true, true, true, 1, 0);
        checkGrouped(BulkQuotePrice8Quantity8::new, RoundTrip::wire17, true, true, true, 1, 0);
        check(CancellationOfAllQuotesNotice::new);
        check(ConnectionAcknowledgement::new);
        check(CrossEntry::new);
        check(DisconnectionAcknowledgement::new);
        checkGrouped(DisconnectionInstruction::new, RoundTrip::wire18, true, true, true, 1, 0);
        check(DisconnectionInstructionAcknowledgement::new);
        check(EndOfTransmission::new);
        check(ErrorNotice::new);
        checkGrouped(ExcludedInstrumentNotice::new, RoundTrip::wire19, true, true, true, 1, 0);
        check(ExecutionCancellationNotice::new);
        check(ExecutionNotice::new);
        checkGrouped(FirmRiskConfig::new, RoundTrip::wire20, true, true, true, 1, 0);
        check(GlobalCancellation::new);
        check(GlobalCancellationConfirmation::new);
        check(GroupStateChange::new);
        check(HeartbeatQuestion::new);
        check(HeartbeatResponse::new);
        check(InstrumentStateChange::new);
        check(LegExecutionCancellationNotice::new);
        check(LegExecutionNotice::new);
        checkGrouped(NewStrategyInstrument::new, RoundTrip::wire21, true, true, true, 1, 0);
        checkGrouped(NewStrategyInstrumentAcknowledgement::new, RoundTrip::wire22, true, true, true, 1, 0);
        check(OrderAcknowledgement::new);
        check(OrderCancellation::new);
        check(OrderCancellationAcknowledgement::new);
        check(OrderCancellationNoticeByModOrSystem::new);
        check(OrderEntry::new);
        check(OrderModification::new);
        check(OrderModificationAcknowledgement::new);
        check(OrderReply::new);
        check(OrderRequest::new);
        check(OutOfSequence::new);
        check(OversteppedOrderOrQuoteNotice::new);
        check(RequestForQuote::new);
        check(RequestForQuoteWithSideAcknowledgement::new);
        checkGrouped(RiskLimitsUsage::new, RoundTrip::wire23, true, true, true, 1, 0);
        check(SailRequestForQuoteWithSide::new);
        check(SetGlobalRiskLimits::new);
        checkGrouped(SetGroupRiskLimits::new, RoundTrip::wire24, true, true, true, 1, 0);
        check(StandardAcknowledgement::new);
        check(TechnicalErrorNotice::new);
        checkGrouped(UserConnection::new, RoundTrip::wire25, true, true, true, 1, 0);
        check(UserDisconnection::new);
        check(UserGlobalCancellation::new);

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

    private static void digits(ByteArrayOutputStream wire, long count, int width, byte fill) {
        long largest = 1;
        for (int index = 0; index < width; index++) {
            largest *= 10;
        }
        byte[] spelled = Long.toString(Math.min(count, largest - 1)).getBytes(StandardCharsets.US_ASCII);
        for (int index = spelled.length; index < width; index++) {
            wire.write(fill);
        }
        wire.writeBytes(spelled);
    }

    private static byte[] wire0(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 6);
        random(wire, random, 2);
        digits(wire, count, 4, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 8);
            random(wire, random, 10);
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 6);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 3);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 2);
            random(wire, random, 10);
        }
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 4);
            random(wire, random, 10);
        }
        return wire.toByteArray();
    }

    private static byte[] wire5(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 6);
            random(wire, random, 10);
        }
        return wire.toByteArray();
    }

    private static byte[] wire6(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 2);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire7(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 4);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire8(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 6);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire9(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 8);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire10(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 2);
            random(wire, random, 6);
        }
        return wire.toByteArray();
    }

    private static byte[] wire11(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 4);
            random(wire, random, 6);
        }
        return wire.toByteArray();
    }

    private static byte[] wire12(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 6);
            random(wire, random, 6);
        }
        return wire.toByteArray();
    }

    private static byte[] wire13(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 8);
            random(wire, random, 6);
        }
        return wire.toByteArray();
    }

    private static byte[] wire14(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 2);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire15(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 4);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire16(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 6);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire17(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 8);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire18(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        digits(wire, count, 2, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 1);
            random(wire, random, 1);
        }
        return wire.toByteArray();
    }

    private static byte[] wire19(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 6);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 4);
        digits(wire, count, 4, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire20(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 1);
            digits(wire, count, 3, (byte) '0');
            for (int entry1 = 0; entry1 < entries; entry1++) {
                random(wire, random, 4);
            }
        }
        return wire.toByteArray();
    }

    private static byte[] wire21(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        digits(wire, count, 2, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire22(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 6);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 1);
        digits(wire, count, 2, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire23(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 6);
        random(wire, random, 2);
        digits(wire, count, 4, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 2);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 10);
            random(wire, random, 10);
        }
        return wire.toByteArray();
    }

    private static byte[] wire24(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 6);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 2);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 8);
            random(wire, random, 8);
            random(wire, random, 8);
            random(wire, random, 8);
            random(wire, random, 10);
            random(wire, random, 10);
            random(wire, random, 10);
            random(wire, random, 2);
        }
        return wire.toByteArray();
    }

    private static byte[] wire25(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 6);
        random(wire, random, 6);
        random(wire, random, 2);
        digits(wire, count, 2, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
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
