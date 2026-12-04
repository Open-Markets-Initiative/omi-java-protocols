package omi.bmv.bmvmarketdata.snapshot.intra.v1_1;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.BenchmarkMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.BestOfferMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CancellationsOfOrdersMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CapitalMarketMultiplesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CapitalTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CapitalizationRulesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToCapitalTracsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToMutualFundsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogueOfDebtAndMetalsInstrumentsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ChangesInStatusMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ClosingPriceOriginMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ConsolidatedExecutionOfOrdersMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ConsolidatedInavMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ConsolidatedTradeCancellationMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ContinuousAuctionsBeginningMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.DepthMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.DerivativesMarketTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.DollarBuySellMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.EquitiesMarketTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.EventsSystemMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ExecutionOfOrdersMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ExistenceOfBidsAtMidPriceMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.GeneralIndicesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.InavMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.IndicesComponentsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.LastQuoteMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.LoginMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.LoginResponseMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.MiddlePriceExistingQuotesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.MutualFundTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.MutualFundsTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OpenInterestMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OpeningOfContinuousAuctionsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OrderAdditionMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OrderCancellationMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OrderChangeMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.PricevolumeIndicatorMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ProbableAllocationPriceMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ProbablePriceOfAllocationMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.PublicOfferingsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ReferencePriceMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.RegistrationOfOrderMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.RegistryOperationsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.RelationBetweenBmvbivaInstrumentsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ReplayRequestMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ReplayResponseMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ShortSalesBalancesPerInstrumentMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotCompleteMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotConsolidatedFeedRequestMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotIndicesRequestMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotRequestMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotResponseMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.StatisticsOfInstrumentsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.StatusChangesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SystemEventsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.TradabilityMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.TradeCancellationMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.VirtualTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.WeightedAveragePriceMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.WeightedAveragePriceSettlementPricesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BenchmarkMessage::new);
        check(BestOfferMessage::new);
        check(CancellationsOfOrdersMessage::new);
        check(CapitalMarketMultiplesMessage::new);
        check(CapitalTradesMessage::new);
        check(CapitalizationRulesMessage::new);
        check(CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage::new);
        check(CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage::new);
        check(CatalogSentForInstrumentsBelongingToCapitalTracsMessage::new);
        check(CatalogSentForInstrumentsBelongingToMutualFundsMessage::new);
        check(CatalogueOfDebtAndMetalsInstrumentsMessage::new);
        check(ChangesInStatusMessage::new);
        check(ClosingPriceOriginMessage::new);
        check(ConsolidatedExecutionOfOrdersMessage::new);
        check(ConsolidatedInavMessage::new);
        check(ConsolidatedTradeCancellationMessage::new);
        check(ContinuousAuctionsBeginningMessage::new);
        checkGrouped(DepthMessage::new, RoundTrip::wire0, true, true, true, 1, 0);
        check(DerivativesMarketTradesMessage::new);
        check(DollarBuySellMessage::new);
        check(EquitiesMarketTradesMessage::new);
        check(EventsSystemMessage::new);
        check(ExecutionOfOrdersMessage::new);
        check(ExistenceOfBidsAtMidPriceMessage::new);
        check(GeneralIndicesMessage::new);
        check(InavMessage::new);
        check(IndicesComponentsMessage::new);
        check(LastQuoteMessage::new);
        check(LoginMessage::new);
        check(LoginResponseMessage::new);
        check(MiddlePriceExistingQuotesMessage::new);
        check(MutualFundTradesMessage::new);
        check(MutualFundsTradesMessage::new);
        check(OpenInterestMessage::new);
        check(OpeningOfContinuousAuctionsMessage::new);
        check(OrderAdditionMessage::new);
        check(OrderCancellationMessage::new);
        check(OrderChangeMessage::new);
        check(PricevolumeIndicatorMessage::new);
        check(ProbableAllocationPriceMessage::new);
        check(ProbablePriceOfAllocationMessage::new);
        check(PublicOfferingsMessage::new);
        check(ReferencePriceMessage::new);
        check(RegistrationOfOrderMessage::new);
        check(RegistryOperationsMessage::new);
        check(RelationBetweenBmvbivaInstrumentsMessage::new);
        check(ReplayRequestMessage::new);
        check(ReplayResponseMessage::new);
        check(ShortSalesBalancesPerInstrumentMessage::new);
        check(SnapshotCompleteMessage::new);
        check(SnapshotConsolidatedFeedRequestMessage::new);
        check(SnapshotIndicesRequestMessage::new);
        check(SnapshotRequestMessage::new);
        check(SnapshotResponseMessage::new);
        check(StatisticsOfInstrumentsMessage::new);
        check(StatusChangesMessage::new);
        check(SystemEventsMessage::new);
        check(TradabilityMessage::new);
        check(TradeCancellationMessage::new);
        check(VirtualTradesMessage::new);
        check(WeightedAveragePriceMessage::new);
        check(WeightedAveragePriceSettlementPricesMessage::new);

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
        random(wire, random, 4);
        random(wire, random, 1);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 2);
            random(wire, random, 4);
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
