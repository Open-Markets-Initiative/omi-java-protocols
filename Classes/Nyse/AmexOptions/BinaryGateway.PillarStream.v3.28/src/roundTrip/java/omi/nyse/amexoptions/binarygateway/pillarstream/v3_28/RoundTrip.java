package omi.nyse.amexoptions.binarygateway.pillarstream.v3_28;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.ApplicationLayerRejectMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.BulkCancelRequestType223Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.BulkCancelRequestType224Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.BulkQuoteAcknowledgmentMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.BulkQuoteAcknowledgmentType294Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.ComplexSeriesRequestAcknowledgementMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.ExecutionReportMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.MinimumPriceVariantClassReferenceDataMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.MinimumPriceVariantLevelReferenceDataMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.MpidConfigurationMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.NewBulkQuoteType243Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.NewBulkQuoteType259Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.NewComplexSeriesRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.NewOrderCrossMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.NewOrderMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.OptionsMarketMakerSymbolAppointmentReferenceDataMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.OrderAndCancelReplaceAcknowledgementMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.OrderCancelRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.OrderModifyRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.OrderPriorityUpdateAcknowledgmentMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.RiskActionRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.RiskControlAcknowledgementMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.RiskControlAlertMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.RiskLimitUpdateRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.SequencedFillerMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.SeriesReferenceDataMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.SessionConfigurationAcknowledgementMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.SessionConfigurationRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.TradeBustCorrectMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application.UnderlyingSymbolReferenceDataMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.session.ClientSeqMsg;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.session.Close;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.session.CloseResponse;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.session.Heartbeat;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.session.LoginMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.session.LoginResponse;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.session.Open;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.session.OpenResponse;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.session.ServerSeqMsg;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.session.StreamAvail;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(ApplicationLayerRejectMessage::new);
        check(BulkCancelRequestType223Message::new);
        check(BulkCancelRequestType224Message::new);
        checkGrouped(BulkQuoteAcknowledgmentMessage::new, RoundTrip::wire0, true, true, true, 1, 0);
        checkGrouped(BulkQuoteAcknowledgmentType294Message::new, RoundTrip::wire1, true, true, true, 1, 0);
        checkGrouped(ClientSeqMsg::new, RoundTrip::wire2, true, false, false, 8, 0);
        check(Close::new);
        check(CloseResponse::new);
        checkGrouped(ComplexSeriesRequestAcknowledgementMessage::new, RoundTrip::wire3, true, true, true, 1, 0);
        checkGrouped(ExecutionReportMessage::new, RoundTrip::wire4, true, true, false, 1, 0);
        check(Heartbeat::new);
        check(LoginMessage::new);
        check(LoginResponse::new);
        check(MinimumPriceVariantClassReferenceDataMessage::new);
        checkGrouped(MinimumPriceVariantLevelReferenceDataMessage::new, RoundTrip::wire5, true, false, false, 1, 0);
        check(MpidConfigurationMessage::new);
        checkGrouped(NewBulkQuoteType243Message::new, RoundTrip::wire6, true, false, false, 1, 0);
        checkGrouped(NewBulkQuoteType259Message::new, RoundTrip::wire7, true, false, false, 1, 0);
        checkGrouped(NewComplexSeriesRequestMessage::new, RoundTrip::wire8, true, false, false, 1, 0);
        check(NewOrderCrossMessage::new);
        checkGrouped(NewOrderMessage::new, RoundTrip::wire9, true, true, false, 1, 0);
        check(Open::new);
        check(OpenResponse::new);
        check(OptionsMarketMakerSymbolAppointmentReferenceDataMessage::new);
        checkGrouped(OrderAndCancelReplaceAcknowledgementMessage::new, RoundTrip::wire10, true, true, false, 1, 0);
        check(OrderCancelRequestMessage::new);
        check(OrderModifyRequestMessage::new);
        check(OrderPriorityUpdateAcknowledgmentMessage::new);
        check(OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage::new);
        check(RiskActionRequestMessage::new);
        check(RiskControlAcknowledgementMessage::new);
        check(RiskControlAlertMessage::new);
        check(RiskLimitUpdateRequestMessage::new);
        check(SeriesReferenceDataMessage::new);
        checkGrouped(ServerSeqMsg::new, RoundTrip::wire11, true, false, true, 8, 0);
        check(SessionConfigurationAcknowledgementMessage::new);
        check(SessionConfigurationRequestMessage::new);
        check(StreamAvail::new);
        check(TradeBustCorrectMessage::new);
        check(UnderlyingSymbolReferenceDataMessage::new);
        check(SequencedFillerMessage::new);
        checkGiven(ExecutionReportMessage::new, RoundTrip::wire4, (message, entries, length) -> { message.seqMsgLengthInput(length - -4L); }, false);
        checkGiven(NewOrderMessage::new, RoundTrip::wire9, (message, entries, length) -> { message.seqMsgLengthInput(length - -4L); }, false);
        checkGiven(OrderAndCancelReplaceAcknowledgementMessage::new, RoundTrip::wire10, (message, entries, length) -> { message.seqMsgLengthInput(length - -4L); }, false);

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
        random(wire, random, 4);
        random(wire, random, 10);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 8);
            random(wire, random, 4);
            random(wire, random, 2);
            random(wire, random, 1);
            random(wire, random, 8);
        }
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 10);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 1);
            random(wire, random, 8);
            random(wire, random, 4);
            random(wire, random, 2);
            random(wire, random, 1);
        }
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick0 = random.nextInt(14);
        ByteArrayOutputStream outer0 = wire;
        wire = new ByteArrayOutputStream();
        if (pick0 == 0) {
            random(wire, random, 70);
        } else if (pick0 == 1) {
            random(wire, random, 0);
        } else if (pick0 == 2) {
            wire.writeBytes(wire9(random, entries, entries));
        } else if (pick0 == 3) {
            random(wire, random, 24);
        } else if (pick0 == 4) {
            random(wire, random, 30);
        } else if (pick0 == 5) {
            wire.writeBytes(wire6(random, entries, entries));
        } else if (pick0 == 6) {
            wire.writeBytes(wire7(random, entries, entries));
        } else if (pick0 == 7) {
            random(wire, random, 277);
        } else if (pick0 == 8) {
            random(wire, random, 61);
        } else if (pick0 == 9) {
            random(wire, random, 62);
        } else if (pick0 == 10) {
            random(wire, random, 268);
        } else if (pick0 == 11) {
            random(wire, random, 246);
        } else if (pick0 == 12) {
            wire.writeBytes(wire8(random, entries, entries));
        } else {
            random(wire, random, 3);
        }
        byte[] measured0 = wire.toByteArray();
        wire = outer0;
        random(wire, random, 2);
        count(wire, 36L + measured0.length - 0L, 2, true);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, new long[] { 544L, 642L, 584L, 592L, 593L, 579L, 601L, 546L, 547L, 548L, 816L, 817L, 855L, 0L }[pick0], 2, true);
        count(wire, measured0.length - -4L, 2, true);
        wire.writeBytes(measured0);
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 1);
        count(wire, count, 1, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 2);
            random(wire, random, 1);
        }
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 10);
        random(wire, random, 1);
        random(wire, random, 10);
        random(wire, random, 10);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 5);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 1);
        if (entries > 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            random(wire, random, 8);
            random(wire, random, 4);
            random(wire, random, 5);
            random(wire, random, 5);
            random(wire, random, 16);
            random(wire, random, 5);
        }
        return wire.toByteArray();
    }

    private static byte[] wire5(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 24);
            random(wire, random, 8);
            random(wire, random, 8);
            random(wire, random, 8);
            random(wire, random, 2);
        }
        return wire.toByteArray();
    }

    private static byte[] wire6(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 10);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 8);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 8);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire7(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 10);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 8);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 1);
            random(wire, random, 8);
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire8(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 8);
        random(wire, random, 4);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
            random(wire, random, 2);
            random(wire, random, 1);
        }
        return wire.toByteArray();
    }

    private static byte[] wire9(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 10);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 16);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 10);
        random(wire, random, 8);
        random(wire, random, 8);
        if (entries > 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            random(wire, random, 8);
            random(wire, random, 4);
            random(wire, random, 5);
            random(wire, random, 5);
            random(wire, random, 16);
            random(wire, random, 5);
        }
        return wire.toByteArray();
    }

    private static byte[] wire10(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 10);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 16);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 10);
        random(wire, random, 8);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 8);
        random(wire, random, 8);
        if (entries > 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            random(wire, random, 8);
            random(wire, random, 4);
            random(wire, random, 5);
            random(wire, random, 5);
            random(wire, random, 16);
            random(wire, random, 5);
        }
        return wire.toByteArray();
    }

    private static byte[] wire11(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick1 = random.nextInt(19);
        ByteArrayOutputStream outer1 = wire;
        wire = new ByteArrayOutputStream();
        if (pick1 == 0) {
            random(wire, random, 54);
        } else if (pick1 == 1) {
            random(wire, random, 63);
        } else if (pick1 == 2) {
            random(wire, random, 46);
        } else if (pick1 == 3) {
            wire.writeBytes(wire5(random, entries, entries));
        } else if (pick1 == 4) {
            random(wire, random, 79);
        } else if (pick1 == 5) {
            random(wire, random, 102);
        } else if (pick1 == 6) {
            random(wire, random, 94);
        } else if (pick1 == 7) {
            wire.writeBytes(wire10(random, entries, entries));
        } else if (pick1 == 8) {
            wire.writeBytes(wire1(random, entries, entries));
        } else if (pick1 == 9) {
            wire.writeBytes(wire0(random, entries, entries));
        } else if (pick1 == 10) {
            random(wire, random, 108);
        } else if (pick1 == 11) {
            random(wire, random, 60);
        } else if (pick1 == 12) {
            wire.writeBytes(wire4(random, entries, entries));
        } else if (pick1 == 13) {
            random(wire, random, 81);
        } else if (pick1 == 14) {
            random(wire, random, 41);
        } else if (pick1 == 15) {
            random(wire, random, 310);
        } else if (pick1 == 16) {
            random(wire, random, 301);
        } else if (pick1 == 17) {
            wire.writeBytes(wire3(random, entries, entries));
        } else {
            random(wire, random, 3);
        }
        byte[] measured1 = wire.toByteArray();
        wire = outer1;
        random(wire, random, 2);
        count(wire, 36L + measured1.length - 0L, 2, true);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 8);
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, new long[] { 563L, 564L, 560L, 561L, 626L, 2099L, 545L, 617L, 660L, 776L, 632L, 616L, 661L, 659L, 615L, 818L, 819L, 856L, 0L }[pick1], 2, true);
        count(wire, measured1.length - -4L, 2, true);
        wire.writeBytes(measured1);
        return wire.toByteArray();
    }

    private interface Give<M> {
        void give(M message, long entries, long length);
    }

    private static <M extends Message> void checkGiven(Supplier<M> create, Wire wire, Give<M> give, boolean counted) {
        String name = create.get().getClass().getSimpleName();
        Random random = new Random(name.hashCode() + 1);
        for (int entries : new int[] { 0, 1, 3 }) {
            byte[] bytes = wire.build(random, entries, entries);
            M message = create.get();
            give.give(message, entries, bytes.length);
            String label = name + " given its inputs, with " + entries + " entries";
            expect(label + " decodes", message.parseFrom(bytes, 0, bytes.length) && message.isDecoded());
            expect(label + " has its length", message.byteLength() == bytes.length);
            expect(label + " encodes to its bytes", Arrays.equals(message.toBytes(), bytes));
        }
        if (counted) {
            byte[] bytes = wire.build(random, 1, 1);
            M message = create.get();
            give.give(message, 2, bytes.length);
            expect(name + " refuses a given count beyond its entries", !message.parseFrom(bytes, 0, bytes.length));
        }
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
