package omi.iex.iexoptions.marketdata.sbe.v1_04;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.AddOrderCustomerMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.AddOrderNonCustomerMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.DeepTradeBreakMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.DeleteOrderMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.HeartbeatMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.InstrumentClearMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.LiquidityEventCancelMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.LiquidityEventExecutionMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.LiquidityEventNotificationMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.ModifyOrderMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.OptionsAuctionSummaryMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.OptionsAuctionWidthUpdateMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.OrderExecutionMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.QuoteUpdateCustomerInterestMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.QuoteUpdateNoCustomerInterestMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.RetransmissionRequestMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.RetransmissionResponseMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SequenceNumberResetMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SessionShutdownMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SnapshotHeaderMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SymbolMappingMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TopsTradeBreakMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TradeCorrectionMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TradeMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TradingStatusMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.UnderlyingRefDataMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.session.ClientHeartbeatMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.session.ServerHeartbeatMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AddOrderCustomerMessage::new);
        check(AddOrderNonCustomerMessage::new);
        check(DeepTradeBreakMessage::new);
        check(DeleteOrderMessage::new);
        check(HeartbeatMessage::new);
        check(InstrumentClearMessage::new);
        check(LiquidityEventCancelMessage::new);
        check(LiquidityEventExecutionMessage::new);
        check(LiquidityEventNotificationMessage::new);
        check(ModifyOrderMessage::new);
        check(OptionsAuctionSummaryMessage::new);
        check(OptionsAuctionWidthUpdateMessage::new);
        check(OrderExecutionMessage::new);
        check(QuoteUpdateCustomerInterestMessage::new);
        check(QuoteUpdateNoCustomerInterestMessage::new);
        check(RetransmissionRequestMessage::new);
        check(RetransmissionResponseMessage::new);
        check(SequenceNumberResetMessage::new);
        check(SessionShutdownMessage::new);
        check(SnapshotHeaderMessage::new);
        check(SymbolMappingMessage::new);
        check(TopsTradeBreakMessage::new);
        check(TradeCorrectionMessage::new);
        check(TradeMessage::new);
        check(TradingStatusMessage::new);
        check(UnderlyingRefDataMessage::new);
        check(ServerHeartbeatMessage::new);
        check(ClientHeartbeatMessage::new);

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
