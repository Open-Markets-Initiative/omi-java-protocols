package omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.BlockBasketTradeDataMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.BrokersAcitityInformationMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.ClosingPriceTradingQuoteMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.CurrentMovementMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.EquitiesBatchDataMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.EquitiesSnapshot10LevelMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.InvestorActivitiesPerAnIndustryMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.InvestorActivitiesPerAnIssueEodMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.IssueClosingMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.IssueEventMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.MarketOperationScheduleMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.MarketOperationTsMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.MemberFirmImposingLiftingSanctionsMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.MemberInformationMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.PollingDataMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.ProgramTradingActivityPerInvestorMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.ProgramTradingInformationOfTotalAggregatedInformationMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.ProgramTradingInformationPerIssueAggregatedInformationMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.SecuritiesOrderFilledMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.SecuritiesQuote10LevelMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.ShortSellingMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.TopFiveTradersActivitiesMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.TradingActivityBySessionPerAnIssueMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application.TriggeringRemovingViMessage;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BlockBasketTradeDataMessage::new);
        check(BrokersAcitityInformationMessage::new);
        check(ClosingPriceTradingQuoteMessage::new);
        check(CurrentMovementMessage::new);
        check(EquitiesBatchDataMessage::new);
        check(EquitiesSnapshot10LevelMessage::new);
        check(InvestorActivitiesPerAnIndustryMessage::new);
        check(InvestorActivitiesPerAnIssueEodMessage::new);
        check(IssueClosingMessage::new);
        check(IssueEventMessage::new);
        check(MarketOperationScheduleMessage::new);
        check(MarketOperationTsMessage::new);
        check(MemberFirmImposingLiftingSanctionsMessage::new);
        check(MemberInformationMessage::new);
        check(PollingDataMessage::new);
        check(ProgramTradingActivityPerInvestorMessage::new);
        check(ProgramTradingInformationOfTotalAggregatedInformationMessage::new);
        check(ProgramTradingInformationPerIssueAggregatedInformationMessage::new);
        check(SecuritiesOrderFilledMessage::new);
        check(SecuritiesQuote10LevelMessage::new);
        check(ShortSellingMessage::new);
        check(TopFiveTradersActivitiesMessage::new);
        check(TradingActivityBySessionPerAnIssueMessage::new);
        check(TriggeringRemovingViMessage::new);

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
