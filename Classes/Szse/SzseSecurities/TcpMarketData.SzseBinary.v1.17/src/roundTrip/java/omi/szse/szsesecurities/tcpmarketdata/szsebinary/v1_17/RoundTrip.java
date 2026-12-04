package omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.AnnouncementsMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.BusinessRejectMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.ChannelHeartbeatMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.ClientUserInformationReportingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.HeartbeatMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.IndexSnapshotMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.LogonMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.LogoutMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataInCallAuctionMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfBidQuotationMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfNegotiableTradeMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfSecurityLendingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfSpotBondTradingMatchingDealMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfSpotBondTradingQuotationMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.RealTimeMarketStatusMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.RealTimeReferenceNetValueOfFundsSnapshotMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.RealTimeStatusOfSecurityMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.RetransmittingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.SnapshotDataOfAfterHourTradingBlockTradeMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.SnapshotDataOfAfterHourTradingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.SnapshotDataOfCashAuctionMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.SnapshotDataOfEligibleHkStocksMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.SnapshotDataOfSpotBondTradingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.StatisticIndicatorSnapshotMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.StatisticsOfSnapshotDataChannelMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataInCallAuctionMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfBidQuotationMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfBondGeneralPledgedRepoMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfNegotiableTradeMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfSecurityLendingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfSpotBondTradingQuotationMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        checkGrouped(AnnouncementsMessage::new, RoundTrip::wire0, true, true, true, 1, 0);
        check(BusinessRejectMessage::new);
        check(ChannelHeartbeatMessage::new);
        check(ClientUserInformationReportingMessage::new);
        checkGrouped(IndexSnapshotMessage::new, RoundTrip::wire1, true, true, true, 1, 0);
        check(LogonMessage::new);
        check(LogoutMessage::new);
        check(OrderTickDataInCallAuctionMessage::new);
        check(OrderTickDataOfBidQuotationMessage::new);
        check(OrderTickDataOfNegotiableTradeMessage::new);
        check(OrderTickDataOfSecurityLendingMessage::new);
        check(OrderTickDataOfSpotBondTradingMatchingDealMessage::new);
        check(OrderTickDataOfSpotBondTradingQuotationMessage::new);
        check(RealTimeMarketStatusMessage::new);
        checkGrouped(RealTimeReferenceNetValueOfFundsSnapshotMessage::new, RoundTrip::wire2, true, true, true, 1, 0);
        checkGrouped(RealTimeStatusOfSecurityMessage::new, RoundTrip::wire3, true, true, true, 1, 0);
        check(RetransmittingMessage::new);
        checkGrouped(SnapshotDataOfAfterHourTradingBlockTradeMessage::new, RoundTrip::wire4, true, true, true, 1, 0);
        checkGrouped(SnapshotDataOfAfterHourTradingMessage::new, RoundTrip::wire5, true, true, true, 1, 0);
        checkGrouped(SnapshotDataOfCashAuctionMessage::new, RoundTrip::wire6, true, true, true, 1, 0);
        checkGrouped(SnapshotDataOfEligibleHkStocksMessage::new, RoundTrip::wire7, true, true, true, 1, 0);
        checkGrouped(SnapshotDataOfSpotBondTradingMessage::new, RoundTrip::wire8, true, true, true, 1, 0);
        check(StatisticIndicatorSnapshotMessage::new);
        checkGrouped(StatisticsOfSnapshotDataChannelMessage::new, RoundTrip::wire9, true, true, true, 1, 0);
        check(TransactionTickDataInCallAuctionMessage::new);
        check(TransactionTickDataOfBidQuotationMessage::new);
        check(TransactionTickDataOfBondGeneralPledgedRepoMessage::new);
        check(TransactionTickDataOfNegotiableTradeMessage::new);
        check(TransactionTickDataOfSecurityLendingMessage::new);
        check(TransactionTickDataOfSpotBondTradingQuotationMessage::new);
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
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 128);
        random(wire, random, 8);
        count(wire, count, 4, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 3);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 3);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 2);
        }
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 3);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 8);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire5(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 3);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 8);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire6(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 3);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 8);
            random(wire, random, 8);
            random(wire, random, 2);
            random(wire, random, 8);
            count(wire, count, 4, false);
            for (int entry1 = 0; entry1 < entries; entry1++) {
                random(wire, random, 8);
            }
        }
        return wire.toByteArray();
    }

    private static byte[] wire7(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 3);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 8);
            random(wire, random, 8);
            random(wire, random, 2);
        }
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire8(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 3);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 8);
            random(wire, random, 8);
            random(wire, random, 2);
            random(wire, random, 8);
            count(wire, count, 4, false);
            for (int entry1 = 0; entry1 < entries; entry1++) {
                random(wire, random, 8);
            }
        }
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 1);
        }
        random(wire, random, 8);
        random(wire, random, 8);
        return wire.toByteArray();
    }

    private static byte[] wire9(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 2);
        count(wire, count, 4, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 3);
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
