package omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.BestQuoteUpdateMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.CboeMarketStatusMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.CboeOneLoginMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ClearQuoteMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedBestQuoteUpdateMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedClearQuoteMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalEndOfDaySummaryMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalSymbolSummaryMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalTradeBreakMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedFractionalTradeMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedOpeningClosingPriceMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ExpandedTradingStatusMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalEndOfDaySummaryMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalSymbolSummaryMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalTradeBreakMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.FractionalTradeMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.LoginResponseMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.OpeningClosingPriceMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.ReplayCompleteMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.RpiMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.TradingStatusMessage;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BestQuoteUpdateMessage::new);
        check(CboeMarketStatusMessage::new);
        check(CboeOneLoginMessage::new);
        check(ClearQuoteMessage::new);
        check(ExpandedBestQuoteUpdateMessage::new);
        check(ExpandedClearQuoteMessage::new);
        check(ExpandedFractionalEndOfDaySummaryMessage::new);
        check(ExpandedFractionalSymbolSummaryMessage::new);
        check(ExpandedFractionalTradeBreakMessage::new);
        check(ExpandedFractionalTradeMessage::new);
        check(ExpandedOpeningClosingPriceMessage::new);
        check(ExpandedTradingStatusMessage::new);
        check(FractionalEndOfDaySummaryMessage::new);
        check(FractionalSymbolSummaryMessage::new);
        check(FractionalTradeBreakMessage::new);
        check(FractionalTradeMessage::new);
        check(LoginResponseMessage::new);
        check(OpeningClosingPriceMessage::new);
        check(ReplayCompleteMessage::new);
        check(RpiMessage::new);
        check(TradingStatusMessage::new);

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
