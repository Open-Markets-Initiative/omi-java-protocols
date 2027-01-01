package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.BoardLotInTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.BoxSignOffMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.BoxSignOnRequestInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.BoxSignOnRequestOutMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.BranchOrderValueLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.BranchOrderValueLimitUpdateResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.BroadcastJournalVctMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.CollateralUserStatusChangeRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.CollateralUserStatusChangeResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.ContingencyBroadcastMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.ControlMessageToTraderMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.DealerLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.DownloadRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.EnhancedMarketStatisticsReportMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.ErrorResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.ExchangePortfolioRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.ExchangePortfolioResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.GatewayRouterRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.GiveupConfirmationMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.GlobalContractsMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.GlobalIndicesMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.IndustryIndexReportMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.InstrumentMasterChangeMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.KillSwitchRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.MarketIndexReportMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.MarketStatisticsReportMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.NormalOrderLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.OrderCancellationRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.OrderConfirmationMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.OrderConfirmationTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.OrderEntryRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.OrderModificationConfirmationMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.OrderModificationRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.OrderModifyCancelTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.OrderResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.ParticipantMasterChangeMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.PriceModificationMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.QuickAcknowledgementMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.ResetUserPasswordMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.ResetUserPasswordResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SectorIndexReportMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SignOffRequestOutMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SignOnRequestInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SignOnRequestOutMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SpreadBhavcopyMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SpreadOrderEntryMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SpreadOrderLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SpreadOrderResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SystemInformationInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.SystemInformationOutMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.TradeConfirmationMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.TradeConfirmationTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.TradeInquiryMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.UpdateLocalDatabaseInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.UserAddressUnlockApproveMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.UserAddressUnlockConfirmMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.UserAddressUnlockRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.UserOrderLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.UserOrderValueLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.UserTradeModifyCancelStatusChangeRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.UserTradeModifyCancelStatusChangeResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.session.HeaderRecordMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.session.HeartbeatMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.session.SecureBoxRegistrationResponseOutMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.session.SignOffRequestInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.session.TrailerRecordMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BoardLotInTrimmedMessage::new);
        check(BoxSignOffMessage::new);
        check(BoxSignOnRequestInMessage::new);
        check(BoxSignOnRequestOutMessage::new);
        check(BranchOrderValueLimitUpdateMessage::new);
        check(BranchOrderValueLimitUpdateResponseMessage::new);
        check(BroadcastJournalVctMessage::new);
        check(CollateralUserStatusChangeRequestMessage::new);
        check(CollateralUserStatusChangeResponseMessage::new);
        check(ContingencyBroadcastMessage::new);
        check(ControlMessageToTraderMessage::new);
        check(DealerLimitUpdateMessage::new);
        check(DownloadRequestMessage::new);
        check(EnhancedMarketStatisticsReportMessage::new);
        check(ErrorResponseMessage::new);
        check(ExchangePortfolioRequestMessage::new);
        check(ExchangePortfolioResponseMessage::new);
        check(GatewayRouterRequestMessage::new);
        check(GiveupConfirmationMessage::new);
        check(GlobalContractsMessage::new);
        check(GlobalIndicesMessage::new);
        check(IndustryIndexReportMessage::new);
        check(InstrumentMasterChangeMessage::new);
        check(KillSwitchRequestMessage::new);
        check(MarketIndexReportMessage::new);
        checkGrouped(MarketStatisticsReportMessage::new, RoundTrip::wire0, true, true, false, 8, 0);
        check(NormalOrderLimitUpdateMessage::new);
        check(OrderCancellationRequestMessage::new);
        check(OrderConfirmationMessage::new);
        check(OrderConfirmationTrimmedMessage::new);
        check(OrderEntryRequestMessage::new);
        check(OrderModificationConfirmationMessage::new);
        check(OrderModificationRequestMessage::new);
        check(OrderModifyCancelTrimmedMessage::new);
        check(OrderResponseMessage::new);
        check(ParticipantMasterChangeMessage::new);
        check(PriceModificationMessage::new);
        check(QuickAcknowledgementMessage::new);
        check(ResetUserPasswordMessage::new);
        check(ResetUserPasswordResponseMessage::new);
        check(SectorIndexReportMessage::new);
        check(SecureBoxRegistrationRequestInMessage::new);
        check(SecurityMasterChangeMessage::new);
        check(SecurityStatusChangeMessage::new);
        check(SignOffRequestOutMessage::new);
        check(SignOnRequestInMessage::new);
        check(SignOnRequestOutMessage::new);
        checkGrouped(SpreadBhavcopyMessage::new, RoundTrip::wire1, true, true, false, 8, 0);
        check(SpreadOrderEntryMessage::new);
        check(SpreadOrderLimitUpdateMessage::new);
        check(SpreadOrderResponseMessage::new);
        check(SystemInformationInMessage::new);
        check(SystemInformationOutMessage::new);
        check(TradeConfirmationMessage::new);
        check(TradeConfirmationTrimmedMessage::new);
        check(TradeInquiryMessage::new);
        check(UpdateLocalDatabaseHeaderMessage::new);
        check(UpdateLocalDatabaseInMessage::new);
        check(UpdateLocalDatabaseTrailerMessage::new);
        check(UserAddressUnlockApproveMessage::new);
        check(UserAddressUnlockConfirmMessage::new);
        check(UserAddressUnlockRequestMessage::new);
        check(UserOrderLimitUpdateMessage::new);
        check(UserOrderValueLimitUpdateMessage::new);
        check(UserTradeModifyCancelStatusChangeRequestMessage::new);
        check(UserTradeModifyCancelStatusChangeResponseMessage::new);
        check(SignOffRequestInMessage::new);
        check(HeartbeatMessage::new);
        check(HeaderRecordMessage::new);
        check(TrailerRecordMessage::new);
        check(SecureBoxRegistrationResponseOutMessage::new);
        checkCase(BoardLotInTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 62 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(BoardLotInTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 62 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(KillSwitchRequestMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(KillSwitchRequestMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderCancellationRequestMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderCancellationRequestMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderConfirmationMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderConfirmationMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderConfirmationTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 100 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderConfirmationTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 100 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderEntryRequestMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderEntryRequestMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderModificationConfirmationMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderModificationConfirmationMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderModificationRequestMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderModificationRequestMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderModifyCancelTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 82 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderModifyCancelTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 82 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderResponseMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderResponseMessage::new, message -> message.orderEntryBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpreadOrderEntryMessage::new, message -> message.spreadOrderBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpreadOrderEntryMessage::new, message -> message.spreadOrderBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpreadOrderResponseMessage::new, message -> message.spreadOrderBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpreadOrderResponseMessage::new, message -> message.spreadOrderBody().goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TradeConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TradeConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TradeConfirmationTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 80 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TradeConfirmationTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 80 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);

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
        int pick0 = random.nextInt(3);
        count(wire, new long[] { 72L, 82L, 84L }[pick0], 1, false);
        if (pick0 == 0) {
            random(wire, random, 67);
        } else if (pick0 == 1) {
            random(wire, random, 1);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 4; entry1++) {
                random(wire, random, 6);
                random(wire, random, 10);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 2);
                random(wire, random, 2);
                random(wire, random, 2);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 8);
                random(wire, random, 8);
                random(wire, random, 4);
                random(wire, random, 8);
                random(wire, random, 8);
                random(wire, random, 4);
            }
        } else if (pick0 == 2) {
            random(wire, random, 5);
        }
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick1 = random.nextInt(3);
        count(wire, new long[] { 72L, 82L, 84L }[pick1], 1, false);
        if (pick1 == 0) {
            random(wire, random, 67);
        } else if (pick1 == 1) {
            random(wire, random, 1);
            random(wire, random, 2);
            for (int entry1 = 0; entry1 < 3; entry1++) {
                random(wire, random, 2);
                random(wire, random, 6);
                random(wire, random, 10);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 2);
                random(wire, random, 2);
                random(wire, random, 6);
                random(wire, random, 10);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 2);
                random(wire, random, 2);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
                random(wire, random, 4);
            }
        } else if (pick1 == 2) {
            random(wire, random, 5);
        }
        return wire.toByteArray();
    }

    private static <M extends Message> void checkCase(Supplier<M> create, Function<M, Object> selected, Consumer<M> select, int[] at, String[] spelled, Object expected) {
        M message = create.get();
        String label = message.getClass().getSimpleName() + " selects " + expected + " by " + Arrays.toString(spelled);
        byte[] bytes = new byte[message.byteLength()];
        new Random(label.hashCode()).nextBytes(bytes);
        for (int index = 0; index < at.length; index++) {
            for (int character = 0; character < spelled[index].length(); character++) {
                bytes[at[index] + character] = (byte) spelled[index].charAt(character);
            }
        }
        expect(label + " decodes", message.parseFrom(bytes, 0));
        expect(label, selected.apply(message) == expected);
        expect(label + " encodes to its bytes", Arrays.equals(message.toBytes(), bytes));
        if (select != null) {
            M chosen = create.get();
            select.accept(chosen);
            M again = create.get();
            again.parseFrom(chosen.toBytes(), 0);
            expect(label + " when chosen", selected.apply(again) == expected);
        }
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
