package omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.dispatch;

import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.BcastAssetMstrChgMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.BcastContMsgMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.BcastFailoverContMsgMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.BoxSignOffMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.BoxSignOnRequestOutMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.ColUserStatusChangeOutMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.CtrlMsgToTraderMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.ErrorResponseOutMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.GrResponseMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.OpenOrderReportMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.ResetUserPasswordOutMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.SecureBoxRegistrationReMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.SignOffRequestOutMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.SpreadOrderLogReportMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.SpreadTradeReportMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.TradeCancelOutMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.TradeErrorMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.UpdateLocaldbHeaderMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.UpdateLocaldbTrailerMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.UserAddrUnlockApproveOutMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.UserAddrUnlockConfirmOutMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.UserAddrUnlockRejectOMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.messages.application.UserTrdModCxlStatusChgOutMessage;
import omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerMessagePayloadDecoder {

    private final OpenOrderReportMessage openOrderReportMessage = new OpenOrderReportMessage();

    private final SpreadOrderLogReportMessage spreadOrderLogReportMessage = new SpreadOrderLogReportMessage();

    private final SpreadTradeReportMessage spreadTradeReportMessage = new SpreadTradeReportMessage();

    private final TradeErrorMessage tradeErrorMessage = new TradeErrorMessage();

    private final TradeCancelOutMessage tradeCancelOutMessage = new TradeCancelOutMessage();

    private final SignOffRequestOutMessage signOffRequestOutMessage = new SignOffRequestOutMessage();

    private final ErrorResponseOutMessage errorResponseOutMessage = new ErrorResponseOutMessage();

    private final GrResponseMessage grResponseMessage = new GrResponseMessage();

    private final UserAddrUnlockConfirmOutMessage userAddrUnlockConfirmOutMessage = new UserAddrUnlockConfirmOutMessage();

    private final UserAddrUnlockApproveOutMessage userAddrUnlockApproveOutMessage = new UserAddrUnlockApproveOutMessage();

    private final UserAddrUnlockRejectOMessage userAddrUnlockRejectOMessage = new UserAddrUnlockRejectOMessage();

    private final ResetUserPasswordOutMessage resetUserPasswordOutMessage = new ResetUserPasswordOutMessage();

    private final ColUserStatusChangeOutMessage colUserStatusChangeOutMessage = new ColUserStatusChangeOutMessage();

    private final BcastContMsgMessage bcastContMsgMessage = new BcastContMsgMessage();

    private final CtrlMsgToTraderMessage ctrlMsgToTraderMessage = new CtrlMsgToTraderMessage();

    private final UserTrdModCxlStatusChgOutMessage userTrdModCxlStatusChgOutMessage = new UserTrdModCxlStatusChgOutMessage();

    private final UpdateLocaldbHeaderMessage updateLocaldbHeaderMessage = new UpdateLocaldbHeaderMessage();

    private final UpdateLocaldbTrailerMessage updateLocaldbTrailerMessage = new UpdateLocaldbTrailerMessage();

    private final BcastAssetMstrChgMessage bcastAssetMstrChgMessage = new BcastAssetMstrChgMessage();

    private final BoxSignOnRequestOutMessage boxSignOnRequestOutMessage = new BoxSignOnRequestOutMessage();

    private final BoxSignOffMessage boxSignOffMessage = new BoxSignOffMessage();

    private final SecureBoxRegistrationReMessage secureBoxRegistrationReMessage = new SecureBoxRegistrationReMessage();

    private final BcastFailoverContMsgMessage bcastFailoverContMsgMessage = new BcastFailoverContMsgMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nse.nsecd.orderentry.nnf.v6_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 1821L) {
            openOrderReportMessage.wrap(buffer, offset, end);
            return openOrderReportMessage;
        }
        if (transactionCode == 1992L) {
            spreadOrderLogReportMessage.wrap(buffer, offset, end);
            return spreadOrderLogReportMessage;
        }
        if (transactionCode == 1993L) {
            spreadTradeReportMessage.wrap(buffer, offset, end);
            return spreadTradeReportMessage;
        }
        if (transactionCode == 2223L) {
            tradeErrorMessage.wrap(buffer, offset, end);
            return tradeErrorMessage;
        }
        if (transactionCode == 5441L) {
            tradeCancelOutMessage.wrap(buffer, offset, end);
            return tradeCancelOutMessage;
        }
        if (transactionCode == 2321L) {
            signOffRequestOutMessage.wrap(buffer, offset, end);
            return signOffRequestOutMessage;
        }
        if (transactionCode == 2302L) {
            errorResponseOutMessage.wrap(buffer, offset, end);
            return errorResponseOutMessage;
        }
        if (transactionCode == 2401L) {
            grResponseMessage.wrap(buffer, offset, end);
            return grResponseMessage;
        }
        if (transactionCode == 5428L) {
            userAddrUnlockConfirmOutMessage.wrap(buffer, offset, end);
            return userAddrUnlockConfirmOutMessage;
        }
        if (transactionCode == 5483L) {
            userAddrUnlockApproveOutMessage.wrap(buffer, offset, end);
            return userAddrUnlockApproveOutMessage;
        }
        if (transactionCode == 5484L) {
            userAddrUnlockRejectOMessage.wrap(buffer, offset, end);
            return userAddrUnlockRejectOMessage;
        }
        if (transactionCode == 5741L) {
            resetUserPasswordOutMessage.wrap(buffer, offset, end);
            return resetUserPasswordOutMessage;
        }
        if (transactionCode == 5745L) {
            colUserStatusChangeOutMessage.wrap(buffer, offset, end);
            return colUserStatusChangeOutMessage;
        }
        if (transactionCode == 5294L) {
            bcastContMsgMessage.wrap(buffer, offset, end);
            return bcastContMsgMessage;
        }
        if (transactionCode == 5295L) {
            ctrlMsgToTraderMessage.wrap(buffer, offset, end);
            return ctrlMsgToTraderMessage;
        }
        if (transactionCode == 5739L) {
            userTrdModCxlStatusChgOutMessage.wrap(buffer, offset, end);
            return userTrdModCxlStatusChgOutMessage;
        }
        if (transactionCode == 7307L) {
            updateLocaldbHeaderMessage.wrap(buffer, offset, end);
            return updateLocaldbHeaderMessage;
        }
        if (transactionCode == 7308L) {
            updateLocaldbTrailerMessage.wrap(buffer, offset, end);
            return updateLocaldbTrailerMessage;
        }
        if (transactionCode == 7325L) {
            bcastAssetMstrChgMessage.wrap(buffer, offset, end);
            return bcastAssetMstrChgMessage;
        }
        if (transactionCode == 23001L) {
            boxSignOnRequestOutMessage.wrap(buffer, offset, end);
            return boxSignOnRequestOutMessage;
        }
        if (transactionCode == 20322L) {
            boxSignOffMessage.wrap(buffer, offset, end);
            return boxSignOffMessage;
        }
        if (transactionCode == 23008L) {
            secureBoxRegistrationReMessage.wrap(buffer, offset, end);
            return secureBoxRegistrationReMessage;
        }
        if (transactionCode == 29024L) {
            bcastFailoverContMsgMessage.wrap(buffer, offset, end);
            return bcastFailoverContMsgMessage;
        }
        return null;
    }
}
