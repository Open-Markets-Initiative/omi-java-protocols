package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ActivateApplicationSystemConfirmedMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ActivateApplicationSystemMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.BulletinReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.BulletinRequestMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.CondensedVersionOrderStatusReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ConfirmConnectionMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ConnectionConfirmedMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ErrorReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ExecutionReportIncludingHeadOfficeAndBranchOfficesMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FinalSequentialNumberNotificationForGroupMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FlexBulletinReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FlexBulletinRequestMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FlexErrorReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FlexProductDefinitionMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.FlexProductDefinitionRequestMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.LogonNoticeMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.LogoutConfirmedMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.LogoutMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.OrderInputLongFormatMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.OrderInputMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.OrderStatusReportLongFormatMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.OrderStatusReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.PriceInquiryInputLongFormatMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.PriceInquiryInputMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.PriceInquiryReplyLongFormatMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.PriceInquiryReplyMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.QuoteInputLongFormatMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.QuoteInputMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.RequestForSupplementaryFlexGroupReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.RequestLogonMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ResendReportConfirmedMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ResendReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.SendFlexGroupReportResendMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.SystemNotificationMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.SystemSettingMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.TemporarySuspensionOfSupplementaryFlexGroupReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.TradeSessionStatusReportMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.TradeSessionStatusRequestMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.WakeUpCallConfirmedMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.WakeUpCallMessage;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(ActivateApplicationSystemConfirmedMessage::new);
        check(ActivateApplicationSystemMessage::new);
        checkGrouped(BulletinReportMessage::new, RoundTrip::wire0, true, false, false, 1, 0);
        checkGrouped(BulletinRequestMessage::new, RoundTrip::wire1, true, false, false, 1, 0);
        check(CondensedVersionOrderStatusReportMessage::new);
        check(ConfirmConnectionMessage::new);
        check(ConnectionConfirmedMessage::new);
        check(ErrorReportMessage::new);
        checkGrouped(ExecutionReportIncludingHeadOfficeAndBranchOfficesMessage::new, RoundTrip::wire2, true, true, false, 8, 0);
        check(FinalSequentialNumberNotificationForGroupMessage::new);
        checkGrouped(FlexBulletinReportMessage::new, RoundTrip::wire3, true, false, false, 1, 0);
        checkGrouped(FlexBulletinRequestMessage::new, RoundTrip::wire4, true, false, false, 1, 0);
        check(FlexErrorReportMessage::new);
        check(FlexProductDefinitionMessage::new);
        check(FlexProductDefinitionRequestMessage::new);
        check(LogonNoticeMessage::new);
        check(LogoutConfirmedMessage::new);
        checkGrouped(OrderInputLongFormatMessage::new, RoundTrip::wire5, true, true, false, 8, 0);
        checkGrouped(OrderInputMessage::new, RoundTrip::wire6, true, true, false, 8, 0);
        checkGrouped(OrderStatusReportLongFormatMessage::new, RoundTrip::wire7, true, true, false, 8, 0);
        checkGrouped(OrderStatusReportMessage::new, RoundTrip::wire8, true, true, false, 8, 0);
        checkGrouped(PriceInquiryInputLongFormatMessage::new, RoundTrip::wire9, true, true, false, 8, 0);
        checkGrouped(PriceInquiryInputMessage::new, RoundTrip::wire10, true, true, false, 8, 0);
        checkGrouped(PriceInquiryReplyLongFormatMessage::new, RoundTrip::wire11, true, true, false, 8, 0);
        checkGrouped(PriceInquiryReplyMessage::new, RoundTrip::wire12, true, true, false, 8, 0);
        checkGrouped(QuoteInputLongFormatMessage::new, RoundTrip::wire13, true, true, false, 8, 0);
        checkGrouped(QuoteInputMessage::new, RoundTrip::wire14, true, true, false, 8, 0);
        check(RequestForSupplementaryFlexGroupReportMessage::new);
        check(RequestLogonMessage::new);
        check(ResendReportConfirmedMessage::new);
        checkGrouped(ResendReportMessage::new, RoundTrip::wire15, true, false, false, 1, 0);
        checkGrouped(SendFlexGroupReportResendMessage::new, RoundTrip::wire16, true, false, false, 1, 0);
        checkGrouped(SystemNotificationMessage::new, RoundTrip::wire17, true, false, false, 1, 0);
        checkGrouped(SystemSettingMessage::new, RoundTrip::wire18, true, false, false, 1, 0);
        check(TemporarySuspensionOfSupplementaryFlexGroupReportMessage::new);
        check(TradeSessionStatusReportMessage::new);
        check(TradeSessionStatusRequestMessage::new);
        check(WakeUpCallConfirmedMessage::new);
        check(WakeUpCallMessage::new);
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
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick0 = random.nextInt(2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, new long[] { 1L, 2L }[pick0], 1, false);
        if (pick0 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 13);
        } else if (pick0 == 1) {
            random(wire, random, 20);
        }
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 2);
        for (int entry0 = 0; entry0 < 2; entry0++) {
            random(wire, random, 1);
        }
        for (int entry0 = 0; entry0 < 2; entry0++) {
            random(wire, random, 4);
        }
        for (int entry0 = 0; entry0 < 2; entry0++) {
            random(wire, random, 2);
        }
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 2);
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire4(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire5(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick1 = random.nextInt(2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, new long[] { 3L, 4L }[pick1], 1, false);
        if (pick1 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 33);
        } else if (pick1 == 1) {
            random(wire, random, 40);
        }
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 3);
        return wire.toByteArray();
    }

    private static byte[] wire6(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick2 = random.nextInt(2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, new long[] { 1L, 2L }[pick2], 1, false);
        if (pick2 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 13);
        } else if (pick2 == 1) {
            random(wire, random, 20);
        }
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 3);
        return wire.toByteArray();
    }

    private static byte[] wire7(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick3 = random.nextInt(2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, new long[] { 3L, 4L }[pick3], 1, false);
        if (pick3 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 33);
        } else if (pick3 == 1) {
            random(wire, random, 40);
        }
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 2);
        for (int entry0 = 0; entry0 < 2; entry0++) {
            random(wire, random, 1);
        }
        for (int entry0 = 0; entry0 < 2; entry0++) {
            random(wire, random, 4);
        }
        for (int entry0 = 0; entry0 < 2; entry0++) {
            random(wire, random, 2);
        }
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        return wire.toByteArray();
    }

    private static byte[] wire8(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick4 = random.nextInt(2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, new long[] { 1L, 2L }[pick4], 1, false);
        if (pick4 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 13);
        } else if (pick4 == 1) {
            random(wire, random, 20);
        }
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 8);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 2);
        for (int entry0 = 0; entry0 < 2; entry0++) {
            random(wire, random, 1);
        }
        for (int entry0 = 0; entry0 < 2; entry0++) {
            random(wire, random, 4);
        }
        for (int entry0 = 0; entry0 < 2; entry0++) {
            random(wire, random, 2);
        }
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 1);
        return wire.toByteArray();
    }

    private static byte[] wire9(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick5 = random.nextInt(2);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 2);
        count(wire, new long[] { 3L, 4L }[pick5], 1, false);
        if (pick5 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 33);
        } else if (pick5 == 1) {
            random(wire, random, 40);
        }
        random(wire, random, 1);
        random(wire, random, 3);
        return wire.toByteArray();
    }

    private static byte[] wire10(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick6 = random.nextInt(2);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 2);
        count(wire, new long[] { 1L, 2L }[pick6], 1, false);
        if (pick6 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 13);
        } else if (pick6 == 1) {
            random(wire, random, 20);
        }
        random(wire, random, 1);
        random(wire, random, 3);
        return wire.toByteArray();
    }

    private static byte[] wire11(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick7 = random.nextInt(2);
        random(wire, random, 1);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 2);
        count(wire, new long[] { 3L, 4L }[pick7], 1, false);
        if (pick7 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 33);
        } else if (pick7 == 1) {
            random(wire, random, 40);
        }
        return wire.toByteArray();
    }

    private static byte[] wire12(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick8 = random.nextInt(2);
        random(wire, random, 1);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 2);
        count(wire, new long[] { 1L, 2L }[pick8], 1, false);
        if (pick8 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 13);
        } else if (pick8 == 1) {
            random(wire, random, 20);
        }
        return wire.toByteArray();
    }

    private static byte[] wire13(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick9 = random.nextInt(2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, new long[] { 3L, 4L }[pick9], 1, false);
        if (pick9 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 33);
        } else if (pick9 == 1) {
            random(wire, random, 40);
        }
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 3);
        return wire.toByteArray();
    }

    private static byte[] wire14(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick10 = random.nextInt(2);
        random(wire, random, 1);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 5);
        random(wire, random, 4);
        random(wire, random, 8);
        count(wire, new long[] { 1L, 2L }[pick10], 1, false);
        if (pick10 == 0) {
            random(wire, random, 2);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 2; entry1++) {
                random(wire, random, 1);
            }
            random(wire, random, 1);
            random(wire, random, 13);
        } else if (pick10 == 1) {
            random(wire, random, 20);
        }
        random(wire, random, 4);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 2);
        random(wire, random, 4);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 3);
        return wire.toByteArray();
    }

    private static byte[] wire15(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire16(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, 2);
        random(wire, random, 1);
        random(wire, random, 1);
        random(wire, random, 4);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire17(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire18(Random random, int entries, long count) {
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
