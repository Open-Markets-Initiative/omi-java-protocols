package omi.nseindia.nsecom.orderentry.nnf.v3_6.dispatch;

import java.util.Optional;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.BoardLotInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.BoxSignOnRequestInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.BranchOrdValLimitUpdateInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.ColUserStatusChangeInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.CustMbaQtyInqInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.CustMbaValueInqInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.CustMbaWapInqInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.DownloadRequestMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.GrRequestMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.KillSwitchInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.NormalOrdLimitUpdateInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.OrderCancelInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.OrderModInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.PriceModInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.ResetUserPasswordInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SignOffTraderInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SignOnRequestInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SpBoardLotInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SpOrderCancelInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SpOrderModInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SpreadOrdLimitUpdateInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.SystemInformationInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.ThrlBoardLotInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.TradeCancelInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.TradeModInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.TwolBoardLotInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.UpdateLocaldbInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.UserAddrUnlockInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.UserOrdValLimitUpdateInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.application.UserTrdModCxlStatusChgInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.session.HeartbeatMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.messages.session.SignOffRequestInMessage;
import omi.nseindia.nsecom.orderentry.nnf.v3_6.types.Message;

/**
 * Selects the message a Client Message Payload branch holds by its Transaction Code.
 */
public final class ClientMessagePayloadDispatch {

    private ClientMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Transaction Code selects.
     *
     * @param transactionCode the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long transactionCode, byte[] data, int offset, int end) {
        Message message;
        if (transactionCode == 1600L) {
            message = new SystemInformationInMessage();
        } else if (transactionCode == 2000L) {
            message = new BoardLotInMessage();
        } else if (transactionCode == 2040L) {
            message = new OrderModInMessage();
        } else if (transactionCode == 2070L) {
            message = new OrderCancelInMessage();
        } else if (transactionCode == 2062L) {
            message = new KillSwitchInMessage();
        } else if (transactionCode == 2013L) {
            message = new PriceModInMessage();
        } else if (transactionCode == 2100L) {
            message = new SpBoardLotInMessage();
        } else if (transactionCode == 2102L) {
            message = new TwolBoardLotInMessage();
        } else if (transactionCode == 2104L) {
            message = new ThrlBoardLotInMessage();
        } else if (transactionCode == 2106L) {
            message = new SpOrderCancelInMessage();
        } else if (transactionCode == 2118L) {
            message = new SpOrderModInMessage();
        } else if (transactionCode == 5440L) {
            message = new TradeCancelInMessage();
        } else if (transactionCode == 5445L) {
            message = new TradeModInMessage();
        } else if (transactionCode == 1684L) {
            message = new CustMbaQtyInqInMessage();
        } else if (transactionCode == 1686L) {
            message = new CustMbaValueInqInMessage();
        } else if (transactionCode == 1688L) {
            message = new CustMbaWapInqInMessage();
        } else if (transactionCode == 2300L) {
            message = new SignOnRequestInMessage();
        } else if (transactionCode == 5584L) {
            message = new SignOffTraderInMessage();
        } else if (transactionCode == 2320L) {
            message = new SignOffRequestInMessage();
        } else if (transactionCode == 2400L) {
            message = new GrRequestMessage();
        } else if (transactionCode == 5427L) {
            message = new UserAddrUnlockInMessage();
        } else if (transactionCode == 5716L) {
            message = new BranchOrdValLimitUpdateInMessage();
        } else if (transactionCode == 5730L) {
            message = new UserOrdValLimitUpdateInMessage();
        } else if (transactionCode == 5732L) {
            message = new NormalOrdLimitUpdateInMessage();
        } else if (transactionCode == 5771L) {
            message = new SpreadOrdLimitUpdateInMessage();
        } else if (transactionCode == 5740L) {
            message = new ResetUserPasswordInMessage();
        } else if (transactionCode == 5744L) {
            message = new ColUserStatusChangeInMessage();
        } else if (transactionCode == 5738L) {
            message = new UserTrdModCxlStatusChgInMessage();
        } else if (transactionCode == 7000L) {
            message = new DownloadRequestMessage();
        } else if (transactionCode == 7300L) {
            message = new UpdateLocaldbInMessage();
        } else if (transactionCode == 23000L) {
            message = new BoxSignOnRequestInMessage();
        } else if (transactionCode == 23008L) {
            message = new SecureBoxRegistrationRequestInMessage();
        } else if (transactionCode == 23506L) {
            message = new HeartbeatMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
