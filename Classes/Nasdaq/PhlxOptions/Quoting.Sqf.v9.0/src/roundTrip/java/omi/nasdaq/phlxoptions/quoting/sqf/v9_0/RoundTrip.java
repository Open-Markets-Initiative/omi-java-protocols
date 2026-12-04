package omi.nasdaq.phlxoptions.quoting.sqf.v9_0;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentParameterDefinitionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentRequestReentryMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentRequestReentryReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentSetLimitMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentSetLimitReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.AddComplexInstrumentReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.AddComplexInstrumentRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.AuctionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexInstrumentDirectoryMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexInstrumentTradingActionMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexMsarAcceptMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexMsarLegNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexMsarNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexMsarRejectMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexMsarRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexQuoteBlockDetailedMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexQuoteBlockMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexQuoteExecutionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexQuoteLegExecutionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.DetailedQuoteBlockReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.InstrumentPurgeNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MarketReentryNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MarketReentryReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MarketReentryRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MmParameterDefinitionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MmParameterDefinitionReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MmParameterDefinitionRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MsarAcceptMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MsarRejectMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.NotificationSubscriptionReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.NotificationSubscriptionRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.OpeningRotationQuoteSpreadMultiplierNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.QuoteBlockReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.RapidFireConfigNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.RapidFireConfigReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.RapidFireConfigRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleInstrumentDirectoryMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleInstrumentTradingActionMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleMsarNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleMsarRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleQuoteBlockLongFormDetailedMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleQuoteBlockLongFormMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleQuoteBlockShortFormDetailedMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleQuoteBlockShortFormMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleQuoteExecutionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SystemEventMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.UnderlyingPermissionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.UnderlyingPurgeNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.UnderlyingPurgeReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.UnderlyingPurgeRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.session.ClientHeartbeatPacket;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.session.DebugPacket;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.session.EndOfSessionPacket;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.session.LoginAcceptedPacket;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.session.LoginRejectedPacket;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.session.LoginRequestPacket;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.session.LogoutRequestPacket;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.session.ServerHeartbeatPacket;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(ActiveQpSelfReplenishmentParameterDefinitionNotificationMessage::new);
        check(ActiveQpSelfReplenishmentRequestReentryMessage::new);
        check(ActiveQpSelfReplenishmentRequestReentryReplyMessage::new);
        check(ActiveQpSelfReplenishmentSetLimitMessage::new);
        check(ActiveQpSelfReplenishmentSetLimitReplyMessage::new);
        check(AddComplexInstrumentReplyMessage::new);
        checkGrouped(AddComplexInstrumentRequestMessage::new, RoundTrip::wire0, true, true, true, 1, 0);
        checkGrouped(AuctionNotificationMessage::new, RoundTrip::wire1, true, true, true, 1, 0);
        checkGrouped(ComplexInstrumentDirectoryMessage::new, RoundTrip::wire2, true, true, true, 1, 0);
        check(ComplexInstrumentTradingActionMessage::new);
        check(ComplexMsarAcceptMessage::new);
        check(ComplexMsarLegNotificationMessage::new);
        check(ComplexMsarNotificationMessage::new);
        check(ComplexMsarRejectMessage::new);
        check(ComplexMsarRequestMessage::new);
        checkGrouped(ComplexQuoteBlockDetailedMessage::new, RoundTrip::wire3, true, true, true, 1, 0);
        checkGrouped(ComplexQuoteBlockMessage::new, RoundTrip::wire4, true, true, true, 1, 0);
        check(ComplexQuoteExecutionNotificationMessage::new);
        check(ComplexQuoteLegExecutionNotificationMessage::new);
        checkGrouped(DebugPacket::new, RoundTrip::wire5, true, false, false, 1, 0);
        checkGrouped(DetailedQuoteBlockReplyMessage::new, RoundTrip::wire6, true, true, true, 1, 0);
        check(InstrumentPurgeNotificationMessage::new);
        check(LoginAcceptedPacket::new);
        check(LoginRejectedPacket::new);
        check(LoginRequestPacket::new);
        check(MarketReentryNotificationMessage::new);
        check(MarketReentryReplyMessage::new);
        check(MarketReentryRequestMessage::new);
        check(MmParameterDefinitionNotificationMessage::new);
        check(MmParameterDefinitionReplyMessage::new);
        check(MmParameterDefinitionRequestMessage::new);
        check(MsarAcceptMessage::new);
        check(MsarRejectMessage::new);
        check(NotificationSubscriptionReplyMessage::new);
        check(NotificationSubscriptionRequestMessage::new);
        check(OpeningRotationQuoteSpreadMultiplierNotificationMessage::new);
        checkGrouped(QuoteBlockReplyMessage::new, RoundTrip::wire7, true, true, true, 1, 0);
        check(RapidFireConfigNotificationMessage::new);
        check(RapidFireConfigReplyMessage::new);
        check(RapidFireConfigRequestMessage::new);
        check(SimpleInstrumentDirectoryMessage::new);
        check(SimpleInstrumentTradingActionMessage::new);
        check(SimpleMsarNotificationMessage::new);
        check(SimpleMsarRequestMessage::new);
        checkGrouped(SimpleQuoteBlockLongFormDetailedMessage::new, RoundTrip::wire8, true, true, true, 1, 0);
        checkGrouped(SimpleQuoteBlockLongFormMessage::new, RoundTrip::wire9, true, true, true, 1, 0);
        checkGrouped(SimpleQuoteBlockShortFormDetailedMessage::new, RoundTrip::wire10, true, true, true, 1, 0);
        checkGrouped(SimpleQuoteBlockShortFormMessage::new, RoundTrip::wire11, true, true, true, 1, 0);
        check(SimpleQuoteExecutionNotificationMessage::new);
        check(SystemEventMessage::new);
        check(UnderlyingPermissionNotificationMessage::new);
        check(UnderlyingPurgeNotificationMessage::new);
        check(UnderlyingPurgeReplyMessage::new);
        check(UnderlyingPurgeRequestMessage::new);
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
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 13);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 9);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 13);
        random(wire, random, 1);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire5(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire6(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        count(wire, count, 2, false);
        random(wire, random, 2);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 1);
            random(wire, random, 8);
            random(wire, random, 8);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire7(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 1);
        count(wire, count, 2, false);
        random(wire, random, 2);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 1);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire8(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 1);
        }
        return wire.toByteArray();
    }

    private static byte[] wire9(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 8);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 1);
        }
        return wire.toByteArray();
    }

    private static byte[] wire10(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 1);
        }
        return wire.toByteArray();
    }

    private static byte[] wire11(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 4);
            random(wire, random, 1);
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
