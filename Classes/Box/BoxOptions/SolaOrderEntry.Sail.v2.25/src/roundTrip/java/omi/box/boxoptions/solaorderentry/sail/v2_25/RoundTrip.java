package omi.box.boxoptions.solaorderentry.sail.v2_25;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.AuctionEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.AuctionOrImprovementCancellationAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.BulkQuote;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.BulkQuoteAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.BulkQuoteData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.BulkQuoteDataAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.CancellationOfAllQuotesNotices;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ComplexOrderAuctionAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ComplexOrderAuctionEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ConnectionAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DirectedOrderAcceptation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DirectedOrderCancellationNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DirectedOrderNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DirectedRoutedOrderRejectionAndQuote;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DisconnectionAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DisconnectionInstruction;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DisconnectionInstructionAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.EndOfTransmission;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ErrorNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ExcludedInstrumentNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ExecutingParticipantConnection;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ExecutingParticipantDisconnection;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ExecutionCancellationNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ExecutionNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.GlobalCancellation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.GlobalCancellationConfirmation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.GroupStateChange;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.HeartbeatQuestion;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.HeartbeatResponse;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ImprovementOrderAcknowlegment;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ImprovementOrderCancellation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ImprovementOrderEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.LegExecutionCancellationNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.LegExecutionNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.MarketMakerProtectionSubscription;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.NewComplexOrderInstrument;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.NewComplexOrderInstrumentAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderCancellation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderCancellationAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderCancellationNoticeBySystem;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderModification;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderModificationAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OutOfSequence;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.QualityMarketMakerNotification;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.QuoteNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.RequestForQuote;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.StandardAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.TechnicalErrorNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.TraderStatus;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.UserConnection;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.UserDisconnection;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.UserGlobalCancellation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AuctionEntry::new);
        check(AuctionOrImprovementCancellationAcknowledgement::new);
        checkGrouped(BulkQuote::new, RoundTrip::wire0, true, true, true, 1, 0);
        checkGrouped(BulkQuoteAcknowledgement::new, RoundTrip::wire1, true, true, true, 1, 0);
        check(BulkQuoteData::new);
        check(BulkQuoteDataAcknowledgement::new);
        check(CancellationOfAllQuotesNotices::new);
        check(ComplexOrderAuctionAcknowledgement::new);
        checkGrouped(ComplexOrderAuctionEntry::new, RoundTrip::wire2, true, true, true, 1, 0);
        check(ConnectionAcknowledgement::new);
        check(DirectedOrderAcceptation::new);
        check(DirectedOrderCancellationNotice::new);
        check(DirectedOrderNotice::new);
        check(DirectedRoutedOrderRejectionAndQuote::new);
        check(DisconnectionAcknowledgement::new);
        checkGrouped(DisconnectionInstruction::new, RoundTrip::wire3, true, true, true, 1, 0);
        check(DisconnectionInstructionAcknowledgement::new);
        check(EndOfTransmission::new);
        check(ErrorNotice::new);
        check(ExcludedInstrumentNotice::new);
        check(ExecutionCancellationNotice::new);
        check(ExecutionNotice::new);
        check(GlobalCancellation::new);
        check(GlobalCancellationConfirmation::new);
        check(GroupStateChange::new);
        check(HeartbeatQuestion::new);
        check(HeartbeatResponse::new);
        check(ImprovementOrderAcknowlegment::new);
        check(ImprovementOrderCancellation::new);
        check(ImprovementOrderEntry::new);
        check(LegExecutionCancellationNotice::new);
        check(LegExecutionNotice::new);
        check(MarketMakerProtectionSubscription::new);
        checkGrouped(NewComplexOrderInstrument::new, RoundTrip::wire4, true, true, true, 1, 0);
        checkGrouped(NewComplexOrderInstrumentAcknowledgement::new, RoundTrip::wire5, true, true, true, 1, 0);
        check(OrderAcknowledgement::new);
        check(OrderCancellation::new);
        check(OrderCancellationAcknowledgement::new);
        check(OrderCancellationNoticeBySystem::new);
        check(OrderEntry::new);
        check(OrderModification::new);
        check(OrderModificationAcknowledgement::new);
        check(OutOfSequence::new);
        check(QualityMarketMakerNotification::new);
        check(QuoteNotice::new);
        check(RequestForQuote::new);
        check(StandardAcknowledgement::new);
        check(TechnicalErrorNotice::new);
        check(TraderStatus::new);
        checkGrouped(UserConnection::new, RoundTrip::wire6, true, true, true, 1, 0);
        check(UserDisconnection::new);
        check(UserGlobalCancellation::new);
        check(ExecutingParticipantConnection::new);
        check(ExecutingParticipantDisconnection::new);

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
        random(wire, random, 2);
        random(wire, random, 8);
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

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 8);
        digits(wire, count, 3, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 3);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 10);
        random(wire, random, 12);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 12);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 20);
        random(wire, random, 1);
        random(wire, random, 50);
        random(wire, random, 20);
        random(wire, random, 1);
        random(wire, random, 50);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 10);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 50);
        random(wire, random, 50);
        random(wire, random, 16);
        random(wire, random, 16);
        random(wire, random, 4);
        digits(wire, count, 2, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 4);
            random(wire, random, 10);
        }
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        digits(wire, count, 2, (byte) '0');
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 1);
            random(wire, random, 1);
        }
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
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

    private static byte[] wire5(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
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

    private static byte[] wire6(Random random, int entries, long count) {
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
