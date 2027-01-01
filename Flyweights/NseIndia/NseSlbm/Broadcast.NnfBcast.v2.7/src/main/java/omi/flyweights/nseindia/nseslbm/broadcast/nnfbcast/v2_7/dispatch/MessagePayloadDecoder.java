package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.dispatch;

import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.AuctionActivityMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.BrokerReactivatedMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeInSystemStatusParametersMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeOfAuctionStatusMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeParticipantStatusMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ContingencyBroadcastMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.GeneralMessageBroadcastMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketCloseMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketOpenMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.NormalMarketPreopenEndedMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.PreopenShutdownMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.SecurityOpenMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.TurnoverLimitExceededMessage;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessagePayloadDecoder {

    private final GeneralMessageBroadcastMessage generalMessageBroadcastMessage = new GeneralMessageBroadcastMessage();

    private final ChangeInSystemStatusParametersMessage changeInSystemStatusParametersMessage = new ChangeInSystemStatusParametersMessage();

    private final ChangeParticipantStatusMessage changeParticipantStatusMessage = new ChangeParticipantStatusMessage();

    private final TurnoverLimitExceededMessage turnoverLimitExceededMessage = new TurnoverLimitExceededMessage();

    private final BrokerReactivatedMessage brokerReactivatedMessage = new BrokerReactivatedMessage();

    private final AuctionActivityMessage auctionActivityMessage = new AuctionActivityMessage();

    private final ChangeOfAuctionStatusMessage changeOfAuctionStatusMessage = new ChangeOfAuctionStatusMessage();

    private final MarketOpenMessage marketOpenMessage = new MarketOpenMessage();

    private final MarketCloseMessage marketCloseMessage = new MarketCloseMessage();

    private final PreopenShutdownMessage preopenShutdownMessage = new PreopenShutdownMessage();

    private final NormalMarketPreopenEndedMessage normalMarketPreopenEndedMessage = new NormalMarketPreopenEndedMessage();

    private final SecurityOpenMessage securityOpenMessage = new SecurityOpenMessage();

    private final ContingencyBroadcastMessage contingencyBroadcastMessage = new ContingencyBroadcastMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 6501L) {
            generalMessageBroadcastMessage.wrap(buffer, offset, end);
            return generalMessageBroadcastMessage;
        }
        if (transactionCode == 7206L) {
            changeInSystemStatusParametersMessage.wrap(buffer, offset, end);
            return changeInSystemStatusParametersMessage;
        }
        if (transactionCode == 7306L) {
            changeParticipantStatusMessage.wrap(buffer, offset, end);
            return changeParticipantStatusMessage;
        }
        if (transactionCode == 9010L) {
            turnoverLimitExceededMessage.wrap(buffer, offset, end);
            return turnoverLimitExceededMessage;
        }
        if (transactionCode == 9011L) {
            brokerReactivatedMessage.wrap(buffer, offset, end);
            return brokerReactivatedMessage;
        }
        if (transactionCode == 6582L) {
            auctionActivityMessage.wrap(buffer, offset, end);
            return auctionActivityMessage;
        }
        if (transactionCode == 6581L) {
            changeOfAuctionStatusMessage.wrap(buffer, offset, end);
            return changeOfAuctionStatusMessage;
        }
        if (transactionCode == 6511L) {
            marketOpenMessage.wrap(buffer, offset, end);
            return marketOpenMessage;
        }
        if (transactionCode == 6521L) {
            marketCloseMessage.wrap(buffer, offset, end);
            return marketCloseMessage;
        }
        if (transactionCode == 6531L) {
            preopenShutdownMessage.wrap(buffer, offset, end);
            return preopenShutdownMessage;
        }
        if (transactionCode == 6571L) {
            normalMarketPreopenEndedMessage.wrap(buffer, offset, end);
            return normalMarketPreopenEndedMessage;
        }
        if (transactionCode == 6013L) {
            securityOpenMessage.wrap(buffer, offset, end);
            return securityOpenMessage;
        }
        if (transactionCode == 5294L) {
            contingencyBroadcastMessage.wrap(buffer, offset, end);
            return contingencyBroadcastMessage;
        }
        return null;
    }
}
