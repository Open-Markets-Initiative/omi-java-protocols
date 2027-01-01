package omi.nseindia.nseegr.broadcast.nnfbcast.v1_3;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.AuctionInquiryMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.AuctionStatusChangeMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.BroadcastJournalVctMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.BrokerReactivatedMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.ClosingEndMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.ClosingStartMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.MarketByOrderAndMarketByPriceMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.MarketCloseMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.MarketOpenMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.MarketWatchRoundRobinMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.NormalMarketPreopenEndedMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.OnlyMarketByPriceMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.ParticipantMasterChangeMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.PreopenShutdownMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.SecurityOpenPriceMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.SecurityStatusChangePreopenMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.SymbolStatusChangeActionMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.TurnoverExceededMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.session.CircuitCheckMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AuctionInquiryMessage::new);
        check(AuctionStatusChangeMessage::new);
        check(BroadcastJournalVctMessage::new);
        check(BrokerReactivatedMessage::new);
        check(ClosingEndMessage::new);
        check(ClosingStartMessage::new);
        check(MarketByOrderAndMarketByPriceMessage::new);
        check(MarketCloseMessage::new);
        check(MarketOpenMessage::new);
        check(MarketWatchRoundRobinMessage::new);
        check(NormalMarketPreopenEndedMessage::new);
        check(OnlyMarketByPriceMessage::new);
        check(ParticipantMasterChangeMessage::new);
        check(PreopenShutdownMessage::new);
        check(SecurityMasterChangeMessage::new);
        check(SecurityOpenPriceMessage::new);
        check(SecurityStatusChangeMessage::new);
        check(SecurityStatusChangePreopenMessage::new);
        check(SymbolStatusChangeActionMessage::new);
        check(TurnoverExceededMessage::new);
        check(CircuitCheckMessage::new);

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
