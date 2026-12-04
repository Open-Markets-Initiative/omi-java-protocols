package omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.AfterHoursBlockTradeTradeCaptureReportAckMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.AfterHoursBlockTradeTradeCaptureReportConfirmationMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.AfterHoursBlockTradeTradeCaptureReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotMatchingExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotMatchingNewOrderMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotMatchingTradeExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeCaptureReportAckMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeCaptureReportConfirmationMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeCaptureReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.BusinessRejectMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.CancelRejectMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.CentralizedAuctionExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.CentralizedAuctionNewOrderMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.CentralizedAuctionTradeExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.ConversionExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.ConversionNewOrderMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.HeartbeatMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.InquiryExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.InquiryNewOrderMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.LogonMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.LogoutMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.MarketMakingMutualTradeConfirmationTradeCaptureReportAckMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.MarketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.MarketMakingMutualTradeConfirmationTradeCaptureReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.MutualTradeConfirmationTradeCaptureReportAckMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.MutualTradeConfirmationTradeCaptureReportConfirmationMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.MutualTradeConfirmationTradeCaptureReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.OrderCancelRequestMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.PlatformInfoMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.PlatformStateInfoMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.PutBackExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.PutBackNewOrderMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingAgreedTradeCaptureReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingNonAgreedExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingNonAgreedNewOrderMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.RefinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.ReportFinishedMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.ReportSynchronizationMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.SubscriptionExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.SubscriptionNewOrderMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.TenderOfferAcceptanceExecutionReportMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.TenderOfferAcceptanceNewOrderMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application.TradingSessionStatusMessage;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AfterHoursBlockTradeTradeCaptureReportAckMessage::new);
        check(AfterHoursBlockTradeTradeCaptureReportConfirmationMessage::new);
        check(AfterHoursBlockTradeTradeCaptureReportMessage::new);
        check(BondSpotMatchingExecutionReportMessage::new);
        check(BondSpotMatchingNewOrderMessage::new);
        check(BondSpotMatchingTradeExecutionReportMessage::new);
        check(BondSpotNegotiatedTradeCaptureReportAckMessage::new);
        check(BondSpotNegotiatedTradeCaptureReportConfirmationMessage::new);
        check(BondSpotNegotiatedTradeCaptureReportMessage::new);
        check(BusinessRejectMessage::new);
        check(CancelRejectMessage::new);
        check(CentralizedAuctionExecutionReportMessage::new);
        check(CentralizedAuctionNewOrderMessage::new);
        check(CentralizedAuctionTradeExecutionReportMessage::new);
        check(ConversionExecutionReportMessage::new);
        check(ConversionNewOrderMessage::new);
        check(InquiryExecutionReportMessage::new);
        check(InquiryNewOrderMessage::new);
        check(LogonMessage::new);
        check(LogoutMessage::new);
        check(MarketMakingMutualTradeConfirmationTradeCaptureReportAckMessage::new);
        check(MarketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage::new);
        check(MarketMakingMutualTradeConfirmationTradeCaptureReportMessage::new);
        check(MutualTradeConfirmationTradeCaptureReportAckMessage::new);
        check(MutualTradeConfirmationTradeCaptureReportConfirmationMessage::new);
        check(MutualTradeConfirmationTradeCaptureReportMessage::new);
        check(OrderCancelRequestMessage::new);
        checkGrouped(PlatformInfoMessage::new, RoundTrip::wire0, true, true, true, 1, 0);
        check(PlatformStateInfoMessage::new);
        check(PutBackExecutionReportMessage::new);
        check(PutBackNewOrderMessage::new);
        check(RefinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage::new);
        check(RefinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage::new);
        check(RefinancingSecuritiesLendingAgreedTradeCaptureReportMessage::new);
        check(RefinancingSecuritiesLendingNonAgreedExecutionReportMessage::new);
        check(RefinancingSecuritiesLendingNonAgreedNewOrderMessage::new);
        check(RefinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage::new);
        check(ReportFinishedMessage::new);
        checkGrouped(ReportSynchronizationMessage::new, RoundTrip::wire1, true, true, true, 1, 0);
        check(SubscriptionExecutionReportMessage::new);
        check(SubscriptionNewOrderMessage::new);
        check(TenderOfferAcceptanceExecutionReportMessage::new);
        check(TenderOfferAcceptanceNewOrderMessage::new);
        check(TradingSessionStatusMessage::new);
        check(HeartbeatMessage::new);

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
        random(wire, random, 2);
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 8);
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
