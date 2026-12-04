package omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.dispatch;

import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.BcastAssetMstrChgMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.BoxSignOffMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.BoxSignOnRequestOutMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.ColUserStatusChangeOutMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.ErrorResponseOutMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.GrResponseMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.OpenOrderReportMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.ResetUserPasswordOutMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.SpreadOrderLogReportMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.SpreadTradeReportMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.TradeCancelOutMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.TradeErrorMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.UpdateLocaldbHeaderMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.UpdateLocaldbTrailerMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.UserAddrUnlockApproveOutMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.UserAddrUnlockConfirmOutMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.messages.application.UserAddrUnlockRejectOutMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.types.Message;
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

    private final ErrorResponseOutMessage errorResponseOutMessage = new ErrorResponseOutMessage();

    private final GrResponseMessage grResponseMessage = new GrResponseMessage();

    private final UserAddrUnlockConfirmOutMessage userAddrUnlockConfirmOutMessage = new UserAddrUnlockConfirmOutMessage();

    private final UserAddrUnlockApproveOutMessage userAddrUnlockApproveOutMessage = new UserAddrUnlockApproveOutMessage();

    private final UserAddrUnlockRejectOutMessage userAddrUnlockRejectOutMessage = new UserAddrUnlockRejectOutMessage();

    private final ResetUserPasswordOutMessage resetUserPasswordOutMessage = new ResetUserPasswordOutMessage();

    private final ColUserStatusChangeOutMessage colUserStatusChangeOutMessage = new ColUserStatusChangeOutMessage();

    private final UpdateLocaldbHeaderMessage updateLocaldbHeaderMessage = new UpdateLocaldbHeaderMessage();

    private final UpdateLocaldbTrailerMessage updateLocaldbTrailerMessage = new UpdateLocaldbTrailerMessage();

    private final BcastAssetMstrChgMessage bcastAssetMstrChgMessage = new BcastAssetMstrChgMessage();

    private final BoxSignOnRequestOutMessage boxSignOnRequestOutMessage = new BoxSignOnRequestOutMessage();

    private final BoxSignOffMessage boxSignOffMessage = new BoxSignOffMessage();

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
     * @throws omi.flyweights.nse.nsecom.orderentry.nnf.v3_5.types.DecodeException when the bytes are too few for the message selected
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
            userAddrUnlockRejectOutMessage.wrap(buffer, offset, end);
            return userAddrUnlockRejectOutMessage;
        }
        if (transactionCode == 5741L) {
            resetUserPasswordOutMessage.wrap(buffer, offset, end);
            return resetUserPasswordOutMessage;
        }
        if (transactionCode == 5745L) {
            colUserStatusChangeOutMessage.wrap(buffer, offset, end);
            return colUserStatusChangeOutMessage;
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
        return null;
    }
}
