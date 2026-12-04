package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.BondIndexKrxMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.BondKtbIndexMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.BondKtbIndexTermStructureMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.BondPrimeIndexMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.GlobalIndexMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.KrxEstimatedIndexMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.KrxIndexMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.PollingDataMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesBuyInVolumeMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesInvestorActivitiesPerCommoditiesMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesInvestorActivitiesPerIndustryMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesInvestorActivitiesPerIssueEodMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesShortSellingMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesTreasuryStocksTradedMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Message;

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
        check(GlobalIndexMessage::new);
        check(KrxEstimatedIndexMessage::new);
        check(KrxIndexMessage::new);
        check(PollingDataMessage::new);
        check(SecuritiesBuyInVolumeMessage::new);
        check(SecuritiesInvestorActivitiesPerCommoditiesMessage::new);
        check(SecuritiesInvestorActivitiesPerIndustryMessage::new);
        check(SecuritiesInvestorActivitiesPerIssueEodMessage::new);
        check(SecuritiesShortSellingMessage::new);
        check(SecuritiesTreasuryStocksTradedMessage::new);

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
