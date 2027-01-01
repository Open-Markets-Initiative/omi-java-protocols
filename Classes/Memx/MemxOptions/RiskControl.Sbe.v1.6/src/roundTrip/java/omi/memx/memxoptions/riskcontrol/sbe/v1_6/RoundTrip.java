package omi.memx.memxoptions.riskcontrol.sbe.v1_6;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskAcknowledgeRejMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskAcknowledgedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskAcknowledgementReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskQuantityUpdateNotificationMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskThresholdChangeRejMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.BreachClearRejMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.BreachClearedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpBreachCountThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpBreachCountThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpClearBreachReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpDuplicateOrderThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpDuplicateOrderThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpExecutedNotionalThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpExecutedNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpGrossNotionalThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpGrossNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpMarketOrderGrossNotionalThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpMarketOrderGrossNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpMarketOrderNetNotionalThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpMarketOrderNetNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpNetNotionalThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpNetNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpOrderRateThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpOrderRateThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpPercentOutstandingContractsThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpPercentOutstandingContractsThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpTotalExecutionsThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpTotalExecutionsThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpVolumeThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpVolumeThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ManualCpBreachTriggerDoneMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ManualCpBreachTriggerPendingMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ManualCpBreachTriggerRejMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ManualCpBreachTriggerReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.PassiveRiskThresholdNotificationMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.RiskSettingsQueryDoneMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.RiskSettingsQueryMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.RiskSettingsQueryRejMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.RiskThresholdUpdateRejMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderAllowIsoOrdersChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderAllowIsoOrdersStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderAllowOrdersInCrossedMarketChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderAllowOrdersInCrossedMarketStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderMaxContractsChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderMaxContractsThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderMaxNotionalChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderMaxNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.EndOfSessionMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.HeartbeatMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.LoginAcceptedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.LoginRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.LoginRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.ReplayAllRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.ReplayBeginMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.ReplayCompleteMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.ReplayRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.ReplayRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.StartOfSessionMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.StreamBeginMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.StreamCompleteMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.StreamRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session.StreamRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(ActiveRiskAcknowledgeRejMessage::new);
        check(ActiveRiskAcknowledgedMessage::new);
        check(ActiveRiskAcknowledgementReqMessage::new);
        check(ActiveRiskQuantityUpdateNotificationMessage::new);
        check(ActiveRiskThresholdChangeRejMessage::new);
        check(ActiveRiskThresholdChangeReqMessage::new);
        check(ActiveRiskThresholdStateMessage::new);
        check(BreachClearRejMessage::new);
        check(BreachClearedMessage::new);
        check(CpBreachCountThresholdChangeReqMessage::new);
        check(CpBreachCountThresholdStateMessage::new);
        check(CpClearBreachReqMessage::new);
        check(CpDuplicateOrderThresholdChangeReqMessage::new);
        check(CpDuplicateOrderThresholdStateMessage::new);
        check(CpExecutedNotionalThresholdChangeReqMessage::new);
        check(CpExecutedNotionalThresholdStateMessage::new);
        check(CpGrossNotionalThresholdChangeReqMessage::new);
        check(CpGrossNotionalThresholdStateMessage::new);
        check(CpMarketOrderGrossNotionalThresholdChangeReqMessage::new);
        check(CpMarketOrderGrossNotionalThresholdStateMessage::new);
        check(CpMarketOrderNetNotionalThresholdChangeReqMessage::new);
        check(CpMarketOrderNetNotionalThresholdStateMessage::new);
        check(CpNetNotionalThresholdChangeReqMessage::new);
        check(CpNetNotionalThresholdStateMessage::new);
        check(CpOrderRateThresholdChangeReqMessage::new);
        check(CpOrderRateThresholdStateMessage::new);
        check(CpPercentOutstandingContractsThresholdChangeReqMessage::new);
        check(CpPercentOutstandingContractsThresholdStateMessage::new);
        check(CpTotalExecutionsThresholdChangeReqMessage::new);
        check(CpTotalExecutionsThresholdStateMessage::new);
        check(CpVolumeThresholdChangeReqMessage::new);
        check(CpVolumeThresholdStateMessage::new);
        check(LoginAcceptedMessage::new);
        check(LoginRejectedMessage::new);
        checkGrouped(LoginRequestMessage::new, RoundTrip::wire0, true, false, false, 1, 0);
        check(ManualCpBreachTriggerDoneMessage::new);
        check(ManualCpBreachTriggerPendingMessage::new);
        check(ManualCpBreachTriggerRejMessage::new);
        check(ManualCpBreachTriggerReqMessage::new);
        check(PassiveRiskThresholdNotificationMessage::new);
        check(ReplayAllRequestMessage::new);
        check(ReplayBeginMessage::new);
        check(ReplayCompleteMessage::new);
        check(ReplayRejectedMessage::new);
        check(ReplayRequestMessage::new);
        check(RiskSettingsQueryDoneMessage::new);
        check(RiskSettingsQueryMessage::new);
        check(RiskSettingsQueryRejMessage::new);
        check(RiskThresholdUpdateRejMessage::new);
        check(SingleOrderAllowIsoOrdersChangeReqMessage::new);
        check(SingleOrderAllowIsoOrdersStateMessage::new);
        check(SingleOrderAllowOrdersInCrossedMarketChangeReqMessage::new);
        check(SingleOrderAllowOrdersInCrossedMarketStateMessage::new);
        check(SingleOrderMaxContractsChangeReqMessage::new);
        check(SingleOrderMaxContractsThresholdStateMessage::new);
        check(SingleOrderMaxNotionalChangeReqMessage::new);
        check(SingleOrderMaxNotionalThresholdStateMessage::new);
        check(StartOfSessionMessage::new);
        check(StreamBeginMessage::new);
        check(StreamCompleteMessage::new);
        check(StreamRejectedMessage::new);
        check(StreamRequestMessage::new);
        check(HeartbeatMessage::new);
        check(EndOfSessionMessage::new);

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
        random(wire, random, 1);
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
