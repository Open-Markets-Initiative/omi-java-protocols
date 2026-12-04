package omi.miax.pearloptions.topofmarket.mach.v1_2_a;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.DoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.DoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.EndOfRefreshNotificationMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.LastSaleMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.RefreshRequestMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.SeriesUpdateMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.SystemStateMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.SystemTimeMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatBidMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatOfferMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatBidMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatOfferMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TradeCancelMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(DoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage::new);
        check(DoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage::new);
        check(EndOfRefreshNotificationMessage::new);
        check(LastSaleMessage::new);
        check(RefreshRequestMessage::new);
        check(SeriesUpdateMessage::new);
        check(SystemStateMessage::new);
        check(SystemTimeMessage::new);
        check(TopOfMarketBestBidOrOfferCompactFormatBidMessage::new);
        check(TopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage::new);
        check(TopOfMarketBestBidOrOfferCompactFormatOfferMessage::new);
        check(TopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage::new);
        check(TopOfMarketBestBidOrOfferWideFormatBidMessage::new);
        check(TopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage::new);
        check(TopOfMarketBestBidOrOfferWideFormatOfferMessage::new);
        check(TopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage::new);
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
