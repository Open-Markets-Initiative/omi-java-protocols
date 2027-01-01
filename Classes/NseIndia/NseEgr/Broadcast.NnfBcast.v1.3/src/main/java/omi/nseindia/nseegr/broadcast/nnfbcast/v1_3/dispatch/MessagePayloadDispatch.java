package omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.dispatch;

import java.util.Optional;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.AuctionInquiryMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.AuctionStatusChangeMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.BroadcastJournalVctMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.BrokerReactivatedMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.ClosingEndMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.ClosingStartMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.MarketByOrderAndMarketByPriceMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.MarketCloseMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.MarketOpenMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.MarketWatchRoundRobinMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.NormalMarketPreopenEndedMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.OnlyMarketByPriceMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.ParticipantMasterChangeMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.PreopenShutdownMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.SecurityOpenPriceMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.SecurityStatusChangePreopenMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.SymbolStatusChangeActionMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.TurnoverExceededMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.session.CircuitCheckMessage;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Message;

/**
 * Selects the message a Message Payload branch holds by its Transaction Code.
 */
public final class MessagePayloadDispatch {

    private MessagePayloadDispatch() {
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
        if (transactionCode == 6501L) {
            message = new BroadcastJournalVctMessage();
        } else if (transactionCode == 18720L) {
            message = new SecurityMasterChangeMessage();
        } else if (transactionCode == 7306L) {
            message = new ParticipantMasterChangeMessage();
        } else if (transactionCode == 18130L) {
            message = new SecurityStatusChangeMessage();
        } else if (transactionCode == 18707L) {
            message = new SecurityStatusChangePreopenMessage();
        } else if (transactionCode == 9010L) {
            message = new TurnoverExceededMessage();
        } else if (transactionCode == 9011L) {
            message = new BrokerReactivatedMessage();
        } else if (transactionCode == 18700L) {
            message = new AuctionInquiryMessage();
        } else if (transactionCode == 6581L) {
            message = new AuctionStatusChangeMessage();
        } else if (transactionCode == 6531L) {
            message = new PreopenShutdownMessage();
        } else if (transactionCode == 6571L) {
            message = new NormalMarketPreopenEndedMessage();
        } else if (transactionCode == 6511L) {
            message = new MarketOpenMessage();
        } else if (transactionCode == 6521L) {
            message = new MarketCloseMessage();
        } else if (transactionCode == 6583L) {
            message = new ClosingStartMessage();
        } else if (transactionCode == 6584L) {
            message = new ClosingEndMessage();
        } else if (transactionCode == 7764L) {
            message = new SymbolStatusChangeActionMessage();
        } else if (transactionCode == 7200L) {
            message = new MarketByOrderAndMarketByPriceMessage();
        } else if (transactionCode == 7208L) {
            message = new OnlyMarketByPriceMessage();
        } else if (transactionCode == 7201L) {
            message = new MarketWatchRoundRobinMessage();
        } else if (transactionCode == 6013L) {
            message = new SecurityOpenPriceMessage();
        } else if (transactionCode == 6541L) {
            message = new CircuitCheckMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
