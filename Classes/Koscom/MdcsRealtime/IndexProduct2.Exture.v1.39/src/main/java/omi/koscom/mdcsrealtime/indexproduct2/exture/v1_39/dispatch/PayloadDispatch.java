package omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.dispatch;

import java.util.Optional;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.BondIndexKrxMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.BondKtbIndexMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.BondKtbIndexTermStructureMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.BondPrimeIndexMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.ForeignPartnershipIndex1HolidayMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.ForeignPartnershipIndex1Message;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.ForeignPartnershipIndex2Message;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.GlobalIndexMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.KrxEstimatedIndexMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.KrxIndexMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.KrxUsTreasuryBond10YIndexConstituentMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application.KrxUsTreasuryBond10YIndexMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.session.PollingDataMessage;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Message;

/**
 * Selects the message a Payload branch holds by its Tr Code.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Tr Code selects.
     *
     * @param trCode the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String trCode, byte[] data, int offset, int end) {
        Message message;
        if ("I2000".equals(trCode)) {
            message = new PollingDataMessage();
        } else if ("IA000".equals(trCode)) {
            message = new KrxIndexMessage();
        } else if ("IB000".equals(trCode)) {
            message = new KrxEstimatedIndexMessage();
        } else if ("J2000".equals(trCode)) {
            message = new GlobalIndexMessage();
        } else if ("J4000".equals(trCode)) {
            message = new BondPrimeIndexMessage();
        } else if ("K1000".equals(trCode)) {
            message = new BondKtbIndexMessage();
        } else if ("K8000".equals(trCode)) {
            message = new BondKtbIndexTermStructureMessage();
        } else if ("IG000".equals(trCode)) {
            message = new BondIndexKrxMessage();
        } else if ("Z5000".equals(trCode)) {
            message = new ForeignPartnershipIndex1Message();
        } else if ("Z6000".equals(trCode)) {
            message = new ForeignPartnershipIndex2Message();
        } else if ("Z4000".equals(trCode)) {
            message = new ForeignPartnershipIndex1HolidayMessage();
        } else if ("IH000".equals(trCode)) {
            message = new KrxUsTreasuryBond10YIndexMessage();
        } else if ("II000".equals(trCode)) {
            message = new KrxUsTreasuryBond10YIndexConstituentMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
