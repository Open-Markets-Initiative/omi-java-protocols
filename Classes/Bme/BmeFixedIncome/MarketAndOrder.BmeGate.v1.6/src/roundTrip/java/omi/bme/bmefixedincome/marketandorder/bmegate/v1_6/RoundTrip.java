package omi.bme.bmefixedincome.marketandorder.bmegate.v1_6;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.BusinessMessageRejectMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.ExecutionPrivateInformation1LegBuyMarketOrderMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.ExecutionPrivateInformation1LegSellMarketOrderMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.ExecutionPrivateInformation2LegsMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.HeartbeatMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.IndicationOfInterestMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.LogonMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.LogonResponseMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.LogoutMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.LogoutResponseMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.MassOrderquoteCancellationCompletionMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.MassOrderquoteCancellationMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.MassOrderquoteCancellationRejectMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.NetworkStatusMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.NewQuoteMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.NewsMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.OrderAndQuoteClientDataMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.OrderAndQuoteClientDataParametersAckNackMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.OrderBookClearMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.OrderCancelRejectMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.OrderCancellationMarketMemberMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.OrderCancellationRequestMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.OrderMarketPreTransparencyInformationMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.QuoteCancellationMarketMemberMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.QuoteCancellationRequestMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.QuoteMarketPreTransparencyInformationMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.QuoteModificationRequestMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.QuoteStatusMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.RejectMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.RfqMarketPreTransparencyInformationMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.SecurityListCancellationReportMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.SecurityListMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.SecurityListUpdateReportMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.SecurityStatusMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.SimpleNewOrderMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.SimpleNewOrderWithClientDataMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.SimpleOrderModificationMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.SimpleOrderModificationWithClientDataMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.SimpleOrderStatusMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.StatisticsMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.TopOfBookMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.TradeMarketPostTransparencyInformationFullDepthMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.TradeMarketPostTransparencyInformationTopOfBookMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.TradeTradeAmendmentOrCancellationMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.TradingSessionStatusMessage;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BusinessMessageRejectMessage::new);
        check(ExecutionPrivateInformation1LegBuyMarketOrderMessage::new);
        check(ExecutionPrivateInformation1LegSellMarketOrderMessage::new);
        check(ExecutionPrivateInformation2LegsMessage::new);
        check(HeartbeatMessage::new);
        check(IndicationOfInterestMessage::new);
        check(LogonMessage::new);
        check(LogonResponseMessage::new);
        check(LogoutResponseMessage::new);
        check(MassOrderquoteCancellationCompletionMessage::new);
        check(MassOrderquoteCancellationMessage::new);
        check(MassOrderquoteCancellationRejectMessage::new);
        check(NetworkStatusMessage::new);
        check(NewQuoteMessage::new);
        check(NewsMessage::new);
        check(OrderAndQuoteClientDataMessage::new);
        check(OrderAndQuoteClientDataParametersAckNackMessage::new);
        check(OrderBookClearMessage::new);
        check(OrderCancelRejectMessage::new);
        check(OrderCancellationMarketMemberMessage::new);
        check(OrderCancellationRequestMessage::new);
        check(OrderMarketPreTransparencyInformationMessage::new);
        check(QuoteCancellationMarketMemberMessage::new);
        check(QuoteCancellationRequestMessage::new);
        check(QuoteMarketPreTransparencyInformationMessage::new);
        check(QuoteModificationRequestMessage::new);
        check(QuoteStatusMessage::new);
        check(RejectMessage::new);
        check(RfqMarketPreTransparencyInformationMessage::new);
        check(SecurityListCancellationReportMessage::new);
        check(SecurityListMessage::new);
        check(SecurityListUpdateReportMessage::new);
        check(SecurityStatusMessage::new);
        check(SimpleNewOrderMessage::new);
        check(SimpleNewOrderWithClientDataMessage::new);
        check(SimpleOrderModificationMessage::new);
        check(SimpleOrderModificationWithClientDataMessage::new);
        check(SimpleOrderStatusMessage::new);
        checkGrouped(StatisticsMessage::new, RoundTrip::wire0, true, true, true, 1, 0);
        check(TopOfBookMessage::new);
        check(TradeMarketPostTransparencyInformationFullDepthMessage::new);
        check(TradeMarketPostTransparencyInformationTopOfBookMessage::new);
        check(TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage::new);
        check(TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage::new);
        check(TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage::new);
        check(TradeTradeAmendmentOrCancellationMessage::new);
        check(TradingSessionStatusMessage::new);
        check(LogoutMessage::new);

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
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 1);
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
