package omi.miax.sapphireoptions.topofmarket.mach.v2_0_a;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.EndOfRefreshNotificationMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.LastSaleMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.RefreshRequestMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SeriesUpdateMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatBidMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatBidMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatOfferMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SystemStateMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SystemTimeMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.TradeCancelMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(EndOfRefreshNotificationMessage::new);
        check(LastSaleMessage::new);
        check(RefreshRequestMessage::new);
        check(SeriesUpdateMessage::new);
        check(SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage::new);
        check(SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage::new);
        check(SimpleTopOfMarketBestBidOrOfferCompactFormatBidMessage::new);
        check(SimpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage::new);
        check(SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage::new);
        check(SimpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage::new);
        check(SimpleTopOfMarketBestBidOrOfferWideFormatBidMessage::new);
        check(SimpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage::new);
        check(SimpleTopOfMarketBestBidOrOfferWideFormatOfferMessage::new);
        check(SimpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage::new);
        check(SystemStateMessage::new);
        check(SystemTimeMessage::new);
        check(TradeCancelMessage::new);
        check(UnderlyingTradingStatusNotificationMessage::new);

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
