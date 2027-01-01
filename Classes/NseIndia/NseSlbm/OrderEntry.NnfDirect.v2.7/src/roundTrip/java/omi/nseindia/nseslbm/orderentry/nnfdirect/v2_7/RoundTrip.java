package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoardLotOutMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOffMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOnRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOnResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.CancelNegotiatedOrderMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.CancellationOfOrdersInBatchMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.ControlMessageToTraderMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.ErrorResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.GatewayRouterRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.GatewayRouterResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.LogonRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.MarketPriceConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.MessageDownloadDataMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.MessageDownloadRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.NegotiatedOrderEnteredByCounterPartyMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.NegotiatedOrderToRegularLotMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationErrorResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderEntryRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderErrorResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderFreezeResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationErrorResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.PartialSystemInformationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.SecureBoxRegistrationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.StopLossOrderTriggeringMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.SystemInformationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationErrorMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationRejectionMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationRequestedResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeConfirmationMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationConfirmationMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationRejectionMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationRequestedResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseDataMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.HeartbeatMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.LogoffConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.LogoffRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.MessageDownloadHeaderMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.MessageDownloadTrailerMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.SecureBoxRegistrationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.SystemInformationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BoardLotOutMessage::new);
        check(BoxSignOffMessage::new);
        check(BoxSignOnRequestMessage::new);
        check(BoxSignOnResponseMessage::new);
        check(CancelNegotiatedOrderMessage::new);
        check(CancellationOfOrdersInBatchMessage::new);
        check(ControlMessageToTraderMessage::new);
        check(ErrorResponseMessage::new);
        check(GatewayRouterRequestMessage::new);
        check(GatewayRouterResponseMessage::new);
        check(LogonRequestMessage::new);
        check(MarketPriceConfirmationResponseMessage::new);
        checkGrouped(MessageDownloadDataMessage::new, RoundTrip::wire0, true, false, false, 1, 0);
        check(MessageDownloadRequestMessage::new);
        check(NegotiatedOrderEnteredByCounterPartyMessage::new);
        check(NegotiatedOrderToRegularLotMessage::new);
        check(OrderCancellationConfirmationResponseMessage::new);
        check(OrderCancellationErrorResponseMessage::new);
        check(OrderCancellationRequestMessage::new);
        check(OrderCancellationResponseMessage::new);
        check(OrderConfirmationResponseMessage::new);
        check(OrderEntryRequestMessage::new);
        check(OrderErrorResponseMessage::new);
        check(OrderFreezeResponseMessage::new);
        check(OrderModificationConfirmationResponseMessage::new);
        check(OrderModificationErrorResponseMessage::new);
        check(OrderModificationRequestMessage::new);
        check(OrderModificationResponseMessage::new);
        check(PartialSystemInformationResponseMessage::new);
        check(SecureBoxRegistrationRequestMessage::new);
        check(StopLossOrderTriggeringMessage::new);
        check(SystemInformationResponseMessage::new);
        check(TradeCancellationConfirmationResponseMessage::new);
        check(TradeCancellationErrorMessage::new);
        check(TradeCancellationRejectionMessage::new);
        check(TradeCancellationRequestMessage::new);
        check(TradeCancellationRequestedResponseMessage::new);
        check(TradeConfirmationMessage::new);
        check(TradeModificationConfirmationMessage::new);
        check(TradeModificationRejectionMessage::new);
        check(TradeModificationRequestMessage::new);
        check(TradeModificationRequestedResponseMessage::new);
        checkGrouped(UpdateLocalDatabaseDataMessage::new, RoundTrip::wire1, true, false, false, 1, 0);
        check(UpdateLocalDatabaseHeaderMessage::new);
        check(UpdateLocalDatabaseRequestMessage::new);
        check(UpdateLocalDatabaseTrailerMessage::new);
        check(SystemInformationRequestMessage::new);
        check(LogoffRequestMessage::new);
        check(HeartbeatMessage::new);
        check(MessageDownloadHeaderMessage::new);
        check(MessageDownloadTrailerMessage::new);
        check(LogoffConfirmationResponseMessage::new);
        check(SecureBoxRegistrationResponseMessage::new);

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
