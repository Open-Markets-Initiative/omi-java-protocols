package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.dispatch;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.BoxSignOnRequestInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.BranchOrdValLimitUpdateInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.ColUserStatusChangeInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.CustMbaQtyInqInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.CustMbaValueInqInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.CustMbaWapInqInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.DownloadRequestMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.GrRequestMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.NormalOrdLimitUpdateInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.PriceModInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.ResetUserPasswordInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SignOffTraderInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SignOnRequestInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SpreadOrdLimitUpdateInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SystemInformationInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.TradeCancelInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.TradeModInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.UpdateLocaldbInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.UserAddrUnlockInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.UserOrdValLimitUpdateInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.UserTrdModCxlStatusChgInMessage;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientMessagePayloadDecoder {

    private final SystemInformationInMessage systemInformationInMessage = new SystemInformationInMessage();

    private final PriceModInMessage priceModInMessage = new PriceModInMessage();

    private final TradeCancelInMessage tradeCancelInMessage = new TradeCancelInMessage();

    private final TradeModInMessage tradeModInMessage = new TradeModInMessage();

    private final CustMbaQtyInqInMessage custMbaQtyInqInMessage = new CustMbaQtyInqInMessage();

    private final CustMbaValueInqInMessage custMbaValueInqInMessage = new CustMbaValueInqInMessage();

    private final CustMbaWapInqInMessage custMbaWapInqInMessage = new CustMbaWapInqInMessage();

    private final SignOnRequestInMessage signOnRequestInMessage = new SignOnRequestInMessage();

    private final SignOffTraderInMessage signOffTraderInMessage = new SignOffTraderInMessage();

    private final GrRequestMessage grRequestMessage = new GrRequestMessage();

    private final UserAddrUnlockInMessage userAddrUnlockInMessage = new UserAddrUnlockInMessage();

    private final BranchOrdValLimitUpdateInMessage branchOrdValLimitUpdateInMessage = new BranchOrdValLimitUpdateInMessage();

    private final UserOrdValLimitUpdateInMessage userOrdValLimitUpdateInMessage = new UserOrdValLimitUpdateInMessage();

    private final NormalOrdLimitUpdateInMessage normalOrdLimitUpdateInMessage = new NormalOrdLimitUpdateInMessage();

    private final SpreadOrdLimitUpdateInMessage spreadOrdLimitUpdateInMessage = new SpreadOrdLimitUpdateInMessage();

    private final ResetUserPasswordInMessage resetUserPasswordInMessage = new ResetUserPasswordInMessage();

    private final ColUserStatusChangeInMessage colUserStatusChangeInMessage = new ColUserStatusChangeInMessage();

    private final UserTrdModCxlStatusChgInMessage userTrdModCxlStatusChgInMessage = new UserTrdModCxlStatusChgInMessage();

    private final DownloadRequestMessage downloadRequestMessage = new DownloadRequestMessage();

    private final UpdateLocaldbInMessage updateLocaldbInMessage = new UpdateLocaldbInMessage();

    private final BoxSignOnRequestInMessage boxSignOnRequestInMessage = new BoxSignOnRequestInMessage();

    private final SecureBoxRegistrationRequestInMessage secureBoxRegistrationRequestInMessage = new SecureBoxRegistrationRequestInMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 1600L) {
            systemInformationInMessage.wrap(buffer, offset, end);
            return systemInformationInMessage;
        }
        if (transactionCode == 2013L) {
            priceModInMessage.wrap(buffer, offset, end);
            return priceModInMessage;
        }
        if (transactionCode == 5440L) {
            tradeCancelInMessage.wrap(buffer, offset, end);
            return tradeCancelInMessage;
        }
        if (transactionCode == 5445L) {
            tradeModInMessage.wrap(buffer, offset, end);
            return tradeModInMessage;
        }
        if (transactionCode == 1684L) {
            custMbaQtyInqInMessage.wrap(buffer, offset, end);
            return custMbaQtyInqInMessage;
        }
        if (transactionCode == 1686L) {
            custMbaValueInqInMessage.wrap(buffer, offset, end);
            return custMbaValueInqInMessage;
        }
        if (transactionCode == 1688L) {
            custMbaWapInqInMessage.wrap(buffer, offset, end);
            return custMbaWapInqInMessage;
        }
        if (transactionCode == 2300L) {
            signOnRequestInMessage.wrap(buffer, offset, end);
            return signOnRequestInMessage;
        }
        if (transactionCode == 5584L) {
            signOffTraderInMessage.wrap(buffer, offset, end);
            return signOffTraderInMessage;
        }
        if (transactionCode == 2400L) {
            grRequestMessage.wrap(buffer, offset, end);
            return grRequestMessage;
        }
        if (transactionCode == 5427L) {
            userAddrUnlockInMessage.wrap(buffer, offset, end);
            return userAddrUnlockInMessage;
        }
        if (transactionCode == 5716L) {
            branchOrdValLimitUpdateInMessage.wrap(buffer, offset, end);
            return branchOrdValLimitUpdateInMessage;
        }
        if (transactionCode == 5730L) {
            userOrdValLimitUpdateInMessage.wrap(buffer, offset, end);
            return userOrdValLimitUpdateInMessage;
        }
        if (transactionCode == 5732L) {
            normalOrdLimitUpdateInMessage.wrap(buffer, offset, end);
            return normalOrdLimitUpdateInMessage;
        }
        if (transactionCode == 5771L) {
            spreadOrdLimitUpdateInMessage.wrap(buffer, offset, end);
            return spreadOrdLimitUpdateInMessage;
        }
        if (transactionCode == 5740L) {
            resetUserPasswordInMessage.wrap(buffer, offset, end);
            return resetUserPasswordInMessage;
        }
        if (transactionCode == 5744L) {
            colUserStatusChangeInMessage.wrap(buffer, offset, end);
            return colUserStatusChangeInMessage;
        }
        if (transactionCode == 5738L) {
            userTrdModCxlStatusChgInMessage.wrap(buffer, offset, end);
            return userTrdModCxlStatusChgInMessage;
        }
        if (transactionCode == 7000L) {
            downloadRequestMessage.wrap(buffer, offset, end);
            return downloadRequestMessage;
        }
        if (transactionCode == 7300L) {
            updateLocaldbInMessage.wrap(buffer, offset, end);
            return updateLocaldbInMessage;
        }
        if (transactionCode == 23000L) {
            boxSignOnRequestInMessage.wrap(buffer, offset, end);
            return boxSignOnRequestInMessage;
        }
        if (transactionCode == 23008L) {
            secureBoxRegistrationRequestInMessage.wrap(buffer, offset, end);
            return secureBoxRegistrationRequestInMessage;
        }
        return null;
    }
}
