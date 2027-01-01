package omi.nasdaq.utp.input.utp.v4_0_a;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.AsOfTradeReportMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.AuctionCollarMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.EndOfDayMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.EndOfParticipantReportingMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.ExchangeCombinedQuoteMessageLongFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.ExchangeCombinedQuoteMessageShortFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.ExchangeOddLotQuoteMessageLongFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.ExchangeOddLotQuoteMessageShortFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.FinraAdfCombinedQuoteMessageWithBbo;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.FinraAdfOddLotQuotationMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.FinraProtectedQuoteMessageWithBboInfoMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.FinraProtectedQuoteMessageWithoutBboInfoMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.FractionalAsOfTradeReportMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.FractionalRegularTradeReportMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.FractionalTradeCancelErrorMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.FractionalTradeCorrectionMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.GeneralAdministrativeMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.MarketCenterMassTradingActionMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.MarketCenterTradingActionMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.MarketClosedMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.MarketOpenMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.OpeningReferenceMidpointPriceMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.ProtectedExchangeQuoteMessageLongFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.ProtectedExchangeQuoteMessageShortFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.RegularTradeReportMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.RejectMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.ReturnGeneralAdministrativeMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.ReturnMarketCenterTradingActionAcknowledgementMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.ReturnMarketClosedMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.ReturnMarketOpenMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.SequenceAcknowledgementMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.SequenceInquiryMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.SequenceInquiryResponseMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.StartOfDayMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.SymbolStateInquiryMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.SymbolStateInquiryResponseMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.T1AdjustedClosingPriceMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.TradeCancelErrorMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.TradeCorrectionMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.TradingActionMessage;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.session.ClientHeartbeatPacket;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.session.DebugPacket;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.session.EndOfSessionPacket;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.session.LoginAcceptedPacket;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.session.LoginRejectedPacket;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.session.LoginRequestPacket;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.session.LogoutRequestPacket;
import omi.nasdaq.utp.input.utp.v4_0_a.messages.session.ServerHeartbeatPacket;
import omi.nasdaq.utp.input.utp.v4_0_a.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AsOfTradeReportMessage::new);
        check(AuctionCollarMessage::new);
        checkGrouped(DebugPacket::new, RoundTrip::wire0, true, false, false, 1, 0);
        check(EndOfDayMessage::new);
        check(EndOfParticipantReportingMessage::new);
        checkGrouped(ExchangeCombinedQuoteMessageLongFormMessage::new, RoundTrip::wire1, true, true, true, 1, 0);
        checkGrouped(ExchangeCombinedQuoteMessageShortFormMessage::new, RoundTrip::wire2, true, true, true, 1, 0);
        checkGrouped(ExchangeOddLotQuoteMessageLongFormMessage::new, RoundTrip::wire3, true, true, true, 1, 0);
        checkGrouped(ExchangeOddLotQuoteMessageShortFormMessage::new, RoundTrip::wire4, true, true, true, 1, 0);
        checkGrouped(FinraAdfCombinedQuoteMessageWithBbo::new, RoundTrip::wire5, true, true, true, 1, 0);
        checkGrouped(FinraAdfOddLotQuotationMessage::new, RoundTrip::wire6, true, true, true, 1, 0);
        check(FinraProtectedQuoteMessageWithBboInfoMessage::new);
        check(FinraProtectedQuoteMessageWithoutBboInfoMessage::new);
        check(FractionalAsOfTradeReportMessage::new);
        check(FractionalRegularTradeReportMessage::new);
        check(FractionalTradeCancelErrorMessage::new);
        check(FractionalTradeCorrectionMessage::new);
        checkGrouped(GeneralAdministrativeMessage::new, RoundTrip::wire7, true, true, true, 1, 0);
        check(LoginAcceptedPacket::new);
        check(LoginRejectedPacket::new);
        check(LoginRequestPacket::new);
        check(MarketCenterMassTradingActionMessage::new);
        check(MarketCenterTradingActionMessage::new);
        check(MarketClosedMessage::new);
        check(MarketOpenMessage::new);
        check(OpeningReferenceMidpointPriceMessage::new);
        check(ProtectedExchangeQuoteMessageLongFormMessage::new);
        check(ProtectedExchangeQuoteMessageShortFormMessage::new);
        check(RegShoShortSalePriceTestRestrictedIndicatorMessage::new);
        check(RegularTradeReportMessage::new);
        check(RejectMessage::new);
        checkGrouped(ReturnGeneralAdministrativeMessage::new, RoundTrip::wire8, true, true, true, 1, 0);
        check(ReturnMarketCenterTradingActionAcknowledgementMessage::new);
        check(ReturnMarketClosedMessage::new);
        check(ReturnMarketOpenMessage::new);
        check(SequenceAcknowledgementMessage::new);
        check(SequenceInquiryMessage::new);
        check(SequenceInquiryResponseMessage::new);
        check(StartOfDayMessage::new);
        check(SymbolStateInquiryMessage::new);
        check(SymbolStateInquiryResponseMessage::new);
        check(T1AdjustedClosingPriceMessage::new);
        check(TradeCancelErrorMessage::new);
        check(TradeCorrectionMessage::new);
        check(TradingActionMessage::new);
        check(ClientHeartbeatPacket::new);
        check(LogoutRequestPacket::new);
        check(ServerHeartbeatPacket::new);
        check(EndOfSessionPacket::new);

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
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 11);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        count(wire, count, 2, false);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 2);
        }
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 2);
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 5);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        count(wire, count, 2, false);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 2);
        }
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 2);
        }
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 11);
        count(wire, count, 2, false);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 2);
        }
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 2);
        }
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 5);
        count(wire, count, 2, false);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 2);
        }
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 2);
            random(wire, random, 2);
        }
        return wire.toByteArray();
    }

    private static byte[] wire5(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 11);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        count(wire, count, 2, false);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 2);
            random(wire, random, 4);
        }
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 2);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire6(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 11);
        count(wire, count, 2, false);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 2);
            random(wire, random, 4);
        }
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 2);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire7(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 2, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire8(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 2);
        random(wire, random, 8);
        count(wire, count, 2, false);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
