package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.BondIndexKrxMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.BondKtbIndexMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.BondKtbIndexTermStructureMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.BondPrimeIndexMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.BondsBatchDataMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.CorporateBondsReferenceMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.EquityDerivativesUnderlyingSnapshotKosdaqMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.EquityDerivativesUnderlyingSnapshotKospiMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.GlobalIndexMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.IssueEventMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.KrxEstimatedIndexMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.KrxIndexMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.PollingDataMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.RegularBondsInstallmentRepaymentDateMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.RepoBatchDataMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.RepoClassificationDataMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.RepoTradeAvailabilityPerTermMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.RetailBondsTypeCodeMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.SecuritiesClosingDateMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.SecuritiesDividendYieldPerIndustryMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.SecuritiesEquitiesBatchDataMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.SecuritiesEquityIndexIndicatorMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.SecuritiesMemberInformationMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.SecuritiesMmLpInformationMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.messages.application.SecuritiesTreasuryStocksBatchMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_020.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BondIndexKrxMessage::new);
        check(BondKtbIndexMessage::new);
        check(BondKtbIndexTermStructureMessage::new);
        check(BondPrimeIndexMessage::new);
        check(BondsBatchDataMessage::new);
        check(CorporateBondsReferenceMessage::new);
        check(EquityDerivativesUnderlyingSnapshotKosdaqMessage::new);
        check(EquityDerivativesUnderlyingSnapshotKospiMessage::new);
        check(EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage::new);
        check(GlobalIndexMessage::new);
        check(IssueEventMessage::new);
        check(KrxEstimatedIndexMessage::new);
        check(KrxIndexMessage::new);
        check(PollingDataMessage::new);
        check(RegularBondsInstallmentRepaymentDateMessage::new);
        check(RepoBatchDataMessage::new);
        check(RepoClassificationDataMessage::new);
        check(RepoTradeAvailabilityPerTermMessage::new);
        check(RetailBondsTypeCodeMessage::new);
        check(SecuritiesClosingDateMessage::new);
        check(SecuritiesDividendYieldPerIndustryMessage::new);
        check(SecuritiesEquitiesBatchDataMessage::new);
        check(SecuritiesEquityIndexIndicatorMessage::new);
        check(SecuritiesMemberInformationMessage::new);
        check(SecuritiesMmLpInformationMessage::new);
        check(SecuritiesTreasuryStocksBatchMessage::new);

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
