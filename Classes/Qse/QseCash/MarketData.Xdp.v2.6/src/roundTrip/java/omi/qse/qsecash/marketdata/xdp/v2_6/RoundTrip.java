package omi.qse.qsecash.marketdata.xdp.v2_6;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.AuctionSummaryMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.ClassStateChangeMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.CollarsMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.EndReferentialMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.EndRefreshMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.GlobalMarketActivitySummaryMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.IndexCompositionMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.IndexSummaryMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.IndicativeMatchingPriceMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.MailMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.OrderUpdateMarketSheetMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.OrderbookRetransmissionDelimiterMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.PriceUpdateMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.QuotesMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.RealTimeIndexMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.ReferentialMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.SessionTimetableMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.StartReferentialMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.StartRefreshMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.StockStateChangeMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.TradeCancellationMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.TradeCreationMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.TradeFullInformationMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.VwapClosingPriceMessage;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AuctionSummaryMessage::new);
        check(ClassStateChangeMessage::new);
        check(CollarsMessage::new);
        check(EndReferentialMessage::new);
        check(EndRefreshMessage::new);
        check(GlobalMarketActivitySummaryMessage::new);
        check(IndexCompositionMessage::new);
        check(IndexSummaryMessage::new);
        check(IndicativeMatchingPriceMessage::new);
        check(MailMessage::new);
        check(OrderUpdateMarketSheetMessage::new);
        check(OrderbookRetransmissionDelimiterMessage::new);
        check(PriceUpdateMessage::new);
        check(QuotesMessage::new);
        check(RealTimeIndexMessage::new);
        check(ReferentialMessage::new);
        check(SessionTimetableMessage::new);
        check(StartReferentialMessage::new);
        check(StartRefreshMessage::new);
        check(StockStateChangeMessage::new);
        check(TradeCancellationMessage::new);
        check(TradeCreationMessage::new);
        check(TradeFullInformationMessage::new);
        check(VwapClosingPriceMessage::new);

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
