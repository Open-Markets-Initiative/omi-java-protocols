package omi.siac.cts.input.cta.v2_8_b;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.siac.cts.input.cta.v2_8_b.messages.application.ApproximateTradesAndTotalDollarValueMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.AuctionStatusMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.BidAndOfferIndexMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.CrossingSessionMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.FractionalLongTradeMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.FractionalPriorDayTradeCancelErrorMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.FractionalPriorDayTradeCorrectionMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.FractionalPriorDayTradeMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.FractionalShortTradeMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.FractionalTradeCorrectionMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.IndexMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.LongTradeMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.PriorDayTradeCancelErrorMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.PriorDayTradeCorrectionMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.PriorDayTradeMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.RejectionMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.SequenceInformationAndMessageCountResponseMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.ShortTradeMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.TestMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.TradeCancelErrorMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.TradeCorrectionMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.TradingStatusMessage;
import omi.siac.cts.input.cta.v2_8_b.messages.application.WarningMessage;
import omi.siac.cts.input.cta.v2_8_b.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(ApproximateTradesAndTotalDollarValueMessage::new);
        check(AuctionStatusMessage::new);
        check(BidAndOfferIndexMessage::new);
        check(CrossingSessionMessage::new);
        check(FractionalLongTradeMessage::new);
        check(FractionalPriorDayTradeCancelErrorMessage::new);
        check(FractionalPriorDayTradeCorrectionMessage::new);
        check(FractionalPriorDayTradeMessage::new);
        check(FractionalShortTradeMessage::new);
        check(FractionalTradeCorrectionMessage::new);
        check(IndexMessage::new);
        check(LongTradeMessage::new);
        check(PriorDayTradeCancelErrorMessage::new);
        check(PriorDayTradeCorrectionMessage::new);
        check(PriorDayTradeMessage::new);
        check(RejectionMessage::new);
        check(SequenceInformationAndMessageCountResponseMessage::new);
        check(ShortTradeMessage::new);
        check(TestMessage::new);
        check(TradeCancelErrorMessage::new);
        check(TradeCorrectionMessage::new);
        check(TradingStatusMessage::new);
        check(WarningMessage::new);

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
