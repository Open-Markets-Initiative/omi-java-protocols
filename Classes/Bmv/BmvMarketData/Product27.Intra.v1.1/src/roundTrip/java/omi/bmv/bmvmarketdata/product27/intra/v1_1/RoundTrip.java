package omi.bmv.bmvmarketdata.product27.intra.v1_1;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CancellationsOfOrdersMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToCapitalTracsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToMutualFundsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogueOfDebtAndMetalsInstrumentsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ChangesInStatusMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ConsolidatedExecutionOfOrdersMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ConsolidatedInavMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ConsolidatedTradeCancellationMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.EquitiesMarketTradesMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ExistenceOfBidsAtMidPriceMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.MutualFundsTradesMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.OpeningOfContinuousAuctionsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.PricevolumeIndicatorMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ProbablePriceOfAllocationMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ReferencePriceMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.RegistrationOfOrderMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.RelationBetweenBmvbivaInstrumentsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.SystemEventsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.WeightedAveragePriceMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(CancellationsOfOrdersMessage::new);
        check(CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage::new);
        check(CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage::new);
        check(CatalogSentForInstrumentsBelongingToCapitalTracsMessage::new);
        check(CatalogSentForInstrumentsBelongingToMutualFundsMessage::new);
        check(CatalogueOfDebtAndMetalsInstrumentsMessage::new);
        check(ChangesInStatusMessage::new);
        check(ConsolidatedExecutionOfOrdersMessage::new);
        check(ConsolidatedInavMessage::new);
        check(ConsolidatedTradeCancellationMessage::new);
        check(EquitiesMarketTradesMessage::new);
        check(ExistenceOfBidsAtMidPriceMessage::new);
        check(MutualFundsTradesMessage::new);
        check(OpeningOfContinuousAuctionsMessage::new);
        check(PricevolumeIndicatorMessage::new);
        check(ProbablePriceOfAllocationMessage::new);
        check(ReferencePriceMessage::new);
        check(RegistrationOfOrderMessage::new);
        check(RelationBetweenBmvbivaInstrumentsMessage::new);
        check(SystemEventsMessage::new);
        check(WeightedAveragePriceMessage::new);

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

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
