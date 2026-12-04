package omi.nse.nseslbm.broadcast.nnfbcast.v2_7;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.AuctionActivityMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.BroadcastBuyBackInformationMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.BroadcastIndustryIndexMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.BrokerReactivatedMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeInSecurityMasterMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeInSystemStatusParametersMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeOfAuctionStatusMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeOfSecurityStatusMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeOfSecurityStatusPreopenMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeParticipantStatusMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ContingencyBroadcastMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.GeneralMessageBroadcastMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketByOrderMarketByPriceUpdateMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketCloseMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketOpenMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketWatchUpdateMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MultipleIndexBroadcastMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.NormalMarketPreopenEndedMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.OnlyMarketByPriceUpdateMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.PreopenShutdownMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.SecurityOpenMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.TickerAndMarketIndexMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.application.TurnoverLimitExceededMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.messages.session.BroadcastCircuitCheckMessage;
import omi.nse.nseslbm.broadcast.nnfbcast.v2_7.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AuctionActivityMessage::new);
        check(BroadcastBuyBackInformationMessage::new);
        check(BroadcastIndustryIndexMessage::new);
        check(BrokerReactivatedMessage::new);
        check(ChangeInSecurityMasterMessage::new);
        check(ChangeInSystemStatusParametersMessage::new);
        check(ChangeOfAuctionStatusMessage::new);
        check(ChangeOfSecurityStatusMessage::new);
        check(ChangeOfSecurityStatusPreopenMessage::new);
        check(ChangeParticipantStatusMessage::new);
        check(ContingencyBroadcastMessage::new);
        check(GeneralMessageBroadcastMessage::new);
        check(MarketByOrderMarketByPriceUpdateMessage::new);
        check(MarketCloseMessage::new);
        check(MarketOpenMessage::new);
        check(MarketWatchUpdateMessage::new);
        check(MultipleIndexBroadcastMessage::new);
        check(NormalMarketPreopenEndedMessage::new);
        check(OnlyMarketByPriceUpdateMessage::new);
        check(PreopenShutdownMessage::new);
        check(SecurityOpenMessage::new);
        check(TickerAndMarketIndexMessage::new);
        check(TurnoverLimitExceededMessage::new);
        check(BroadcastCircuitCheckMessage::new);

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
