package omi.nseindia.nsecd.orderentry.nnf.v6_3;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.BatchOrderCancelMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.BcastAssetMstrChgMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.BoardLotInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.BoardLotOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.BoxSignOffMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.BoxSignOnRequestInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.BoxSignOnRequestOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.BranchOrdValLimitUpdaMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.BranchOrdValLimitUpdateInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.CancelNegOrderMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.ColUserStatusChangeInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.ColUserStatusChangeOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.DealerLimitUpdateOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.DownloadRequestMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.ErrorResponseOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.FreezeToControlMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.GiveupAppConfirmTmMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.GiveupRejConfirmTmMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.GrRequestMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.GrResponseMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.NegOrderToBlMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.NormalOrdLimitUpdateInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OnStopNotificationMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OpenOrderReportMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OrderCancelConfirmationMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OrderCancelInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OrderCancelOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OrderCancelRejectMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OrderConfirmationMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OrderErrorMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OrderModConfirmationMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OrderModInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OrderModOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.OrderModRejectMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.PartialSystemInformationMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.PriceModInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.ResetUserPasswordInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.ResetUserPasswordOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SecureBoxRegistrationReMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SignOffTraderInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SignOffTraderOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SignOnRequestInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SignOnRequestOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpBoardLotInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpBoardLotOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpOrderCancelInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpOrderCancelOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpOrderConfirmationMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpOrderCxlConfirmationMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpOrderCxlRejOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpOrderModConOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpOrderModInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpOrderModOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpOrderModRejOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpdOrdLimitUpdateOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpreadOrdLimitUpdateInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpreadOrderLogReportMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SpreadTradeReportMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SystemInformationInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.SystemInformationOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.ThrlBoardLotInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.ThrlBoardLotOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.ThrlOrderConfirmationMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.ThrlOrderCxlConfirmatiMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.ThrlOrderErrorMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TradeCancelConfirmMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TradeCancelInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TradeCancelOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TradeCancelRejectMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TradeConfirmationMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TradeErrorMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TradeModInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TradeModifyConfirmMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TradeModifyRejectMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TwolBoardLotInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TwolBoardLotOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TwolOrderConfirmationMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TwolOrderCxlConfirmatiMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.TwolOrderErrorMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.UpdateLocaldbHeaderMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.UpdateLocaldbInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.UpdateLocaldbTrailerMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.UserAddrUnlockApproveOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.UserAddrUnlockConfirmOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.UserAddrUnlockInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.UserAddrUnlockRejectOMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.UserOrdValLimitUpdateInMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.application.UserOrderLimitUpdateOutMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.session.HeaderRecordMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.session.MessageRecordMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.messages.session.TrailerRecordMessage;
import omi.nseindia.nsecd.orderentry.nnf.v6_3.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BatchOrderCancelMessage::new);
        check(BcastAssetMstrChgMessage::new);
        check(BoardLotInMessage::new);
        check(BoardLotOutMessage::new);
        check(BoxSignOffMessage::new);
        check(BoxSignOnRequestInMessage::new);
        check(BoxSignOnRequestOutMessage::new);
        check(BranchOrdValLimitUpdaMessage::new);
        check(BranchOrdValLimitUpdateInMessage::new);
        check(CancelNegOrderMessage::new);
        check(ColUserStatusChangeInMessage::new);
        check(ColUserStatusChangeOutMessage::new);
        check(DealerLimitUpdateOutMessage::new);
        check(DownloadRequestMessage::new);
        check(ErrorResponseOutMessage::new);
        check(FreezeToControlMessage::new);
        check(GiveupAppConfirmTmMessage::new);
        check(GiveupRejConfirmTmMessage::new);
        check(GrRequestMessage::new);
        check(GrResponseMessage::new);
        check(NegOrderToBlMessage::new);
        check(NormalOrdLimitUpdateInMessage::new);
        check(OnStopNotificationMessage::new);
        check(OpenOrderReportMessage::new);
        check(OrderCancelConfirmationMessage::new);
        check(OrderCancelInMessage::new);
        check(OrderCancelOutMessage::new);
        check(OrderCancelRejectMessage::new);
        check(OrderConfirmationMessage::new);
        check(OrderErrorMessage::new);
        check(OrderModConfirmationMessage::new);
        check(OrderModInMessage::new);
        check(OrderModOutMessage::new);
        check(OrderModRejectMessage::new);
        check(PartialSystemInformationMessage::new);
        check(PriceModInMessage::new);
        check(ResetUserPasswordInMessage::new);
        check(ResetUserPasswordOutMessage::new);
        check(SecureBoxRegistrationReMessage::new);
        check(SignOffTraderInMessage::new);
        check(SignOffTraderOutMessage::new);
        check(SignOnRequestInMessage::new);
        check(SignOnRequestOutMessage::new);
        check(SpBoardLotInMessage::new);
        check(SpBoardLotOutMessage::new);
        check(SpOrderCancelInMessage::new);
        check(SpOrderCancelOutMessage::new);
        check(SpOrderConfirmationMessage::new);
        check(SpOrderCxlConfirmationMessage::new);
        check(SpOrderCxlRejOutMessage::new);
        check(SpOrderModConOutMessage::new);
        check(SpOrderModInMessage::new);
        check(SpOrderModOutMessage::new);
        check(SpOrderModRejOutMessage::new);
        check(SpdOrdLimitUpdateOutMessage::new);
        check(SpreadOrdLimitUpdateInMessage::new);
        check(SpreadOrderLogReportMessage::new);
        check(SpreadTradeReportMessage::new);
        check(SystemInformationInMessage::new);
        check(SystemInformationOutMessage::new);
        check(ThrlBoardLotInMessage::new);
        check(ThrlBoardLotOutMessage::new);
        check(ThrlOrderConfirmationMessage::new);
        check(ThrlOrderCxlConfirmatiMessage::new);
        check(ThrlOrderErrorMessage::new);
        check(TradeCancelConfirmMessage::new);
        check(TradeCancelInMessage::new);
        check(TradeCancelOutMessage::new);
        check(TradeCancelRejectMessage::new);
        check(TradeConfirmationMessage::new);
        check(TradeErrorMessage::new);
        check(TradeModInMessage::new);
        check(TradeModifyConfirmMessage::new);
        check(TradeModifyRejectMessage::new);
        check(TwolBoardLotInMessage::new);
        check(TwolBoardLotOutMessage::new);
        check(TwolOrderConfirmationMessage::new);
        check(TwolOrderCxlConfirmatiMessage::new);
        check(TwolOrderErrorMessage::new);
        check(UpdateLocaldbHeaderMessage::new);
        check(UpdateLocaldbInMessage::new);
        check(UpdateLocaldbTrailerMessage::new);
        check(UserAddrUnlockApproveOutMessage::new);
        check(UserAddrUnlockConfirmOutMessage::new);
        check(UserAddrUnlockInMessage::new);
        check(UserAddrUnlockRejectOMessage::new);
        check(UserOrdValLimitUpdateInMessage::new);
        check(UserOrderLimitUpdateOutMessage::new);
        check(HeaderRecordMessage::new);
        check(MessageRecordMessage::new);
        check(TrailerRecordMessage::new);
        checkCase(BatchOrderCancelMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(BatchOrderCancelMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(BoardLotInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(BoardLotInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(BoardLotOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(BoardLotOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(CancelNegOrderMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(CancelNegOrderMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(FreezeToControlMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(FreezeToControlMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(NegOrderToBlMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(NegOrderToBlMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OnStopNotificationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OnStopNotificationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderCancelConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderCancelConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderCancelInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderCancelInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderCancelOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderCancelOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderCancelRejectMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderCancelRejectMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderErrorMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderErrorMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderModConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderModConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderModInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderModInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderModOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderModOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderModRejectMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderModRejectMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpBoardLotInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpBoardLotInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpBoardLotOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpBoardLotOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpOrderCancelInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpOrderCancelInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpOrderCancelOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpOrderCancelOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpOrderConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpOrderConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpOrderCxlConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpOrderCxlConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpOrderCxlRejOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpOrderCxlRejOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpOrderModConOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpOrderModConOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpOrderModInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpOrderModInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpOrderModOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpOrderModOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(SpOrderModRejOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(SpOrderModRejOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(ThrlBoardLotInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(ThrlBoardLotInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(ThrlBoardLotOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(ThrlBoardLotOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(ThrlOrderConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(ThrlOrderConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(ThrlOrderCxlConfirmatiMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(ThrlOrderCxlConfirmatiMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(ThrlOrderErrorMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(ThrlOrderErrorMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TradeCancelConfirmMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TradeCancelConfirmMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TradeCancelRejectMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TradeCancelRejectMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TradeConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TradeConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TradeModifyConfirmMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TradeModifyConfirmMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TradeModifyRejectMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TradeModifyRejectMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 52 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TwolBoardLotInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TwolBoardLotInMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TwolBoardLotOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TwolBoardLotOutMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TwolOrderConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TwolOrderConfirmationMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TwolOrderCxlConfirmatiMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TwolOrderCxlConfirmatiMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TwolOrderErrorMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TwolOrderErrorMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 108 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsecd.orderentry.nnf.v6_3.branches.GoodTillDate.Case.GOOD_TILL_DAYS);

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
