package omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.dispatch;

import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.AuctionInquiryMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.AuctionStatusChangeMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.BroadcastJournalVctMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.BrokerReactivatedMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.CasEndMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.CasStartMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.ClosingEndMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.ClosingStartMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.CtsCloseForCasMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.MarketCloseMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.MarketOpenMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.MarketOrderRestrictedMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.NormalMarketPreopenEndedMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.ParticipantMasterChangeMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.PreopenMarketOrderRestrictedMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.PreopenShutdownMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.RevisedPriceBandCompletedMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.SecurityOpenPriceMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.SymbolStatusChangeActionMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.SystemInformationBroadcastMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.TurnoverExceededMessage;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessagePayloadDecoder {

    private final BroadcastJournalVctMessage broadcastJournalVctMessage = new BroadcastJournalVctMessage();

    private final ParticipantMasterChangeMessage participantMasterChangeMessage = new ParticipantMasterChangeMessage();

    private final TurnoverExceededMessage turnoverExceededMessage = new TurnoverExceededMessage();

    private final BrokerReactivatedMessage brokerReactivatedMessage = new BrokerReactivatedMessage();

    private final AuctionInquiryMessage auctionInquiryMessage = new AuctionInquiryMessage();

    private final AuctionStatusChangeMessage auctionStatusChangeMessage = new AuctionStatusChangeMessage();

    private final PreopenShutdownMessage preopenShutdownMessage = new PreopenShutdownMessage();

    private final PreopenMarketOrderRestrictedMessage preopenMarketOrderRestrictedMessage = new PreopenMarketOrderRestrictedMessage();

    private final NormalMarketPreopenEndedMessage normalMarketPreopenEndedMessage = new NormalMarketPreopenEndedMessage();

    private final MarketOpenMessage marketOpenMessage = new MarketOpenMessage();

    private final CtsCloseForCasMessage ctsCloseForCasMessage = new CtsCloseForCasMessage();

    private final RevisedPriceBandCompletedMessage revisedPriceBandCompletedMessage = new RevisedPriceBandCompletedMessage();

    private final CasStartMessage casStartMessage = new CasStartMessage();

    private final MarketOrderRestrictedMessage marketOrderRestrictedMessage = new MarketOrderRestrictedMessage();

    private final CasEndMessage casEndMessage = new CasEndMessage();

    private final MarketCloseMessage marketCloseMessage = new MarketCloseMessage();

    private final ClosingStartMessage closingStartMessage = new ClosingStartMessage();

    private final ClosingEndMessage closingEndMessage = new ClosingEndMessage();

    private final SymbolStatusChangeActionMessage symbolStatusChangeActionMessage = new SymbolStatusChangeActionMessage();

    private final SecurityOpenPriceMessage securityOpenPriceMessage = new SecurityOpenPriceMessage();

    private final SystemInformationBroadcastMessage systemInformationBroadcastMessage = new SystemInformationBroadcastMessage();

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
     * @throws omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 6501L) {
            broadcastJournalVctMessage.wrap(buffer, offset, end);
            return broadcastJournalVctMessage;
        }
        if (transactionCode == 7306L) {
            participantMasterChangeMessage.wrap(buffer, offset, end);
            return participantMasterChangeMessage;
        }
        if (transactionCode == 9010L) {
            turnoverExceededMessage.wrap(buffer, offset, end);
            return turnoverExceededMessage;
        }
        if (transactionCode == 9011L) {
            brokerReactivatedMessage.wrap(buffer, offset, end);
            return brokerReactivatedMessage;
        }
        if (transactionCode == 18700L) {
            auctionInquiryMessage.wrap(buffer, offset, end);
            return auctionInquiryMessage;
        }
        if (transactionCode == 6581L) {
            auctionStatusChangeMessage.wrap(buffer, offset, end);
            return auctionStatusChangeMessage;
        }
        if (transactionCode == 6531L) {
            preopenShutdownMessage.wrap(buffer, offset, end);
            return preopenShutdownMessage;
        }
        if (transactionCode == 6664L) {
            preopenMarketOrderRestrictedMessage.wrap(buffer, offset, end);
            return preopenMarketOrderRestrictedMessage;
        }
        if (transactionCode == 6571L) {
            normalMarketPreopenEndedMessage.wrap(buffer, offset, end);
            return normalMarketPreopenEndedMessage;
        }
        if (transactionCode == 6511L) {
            marketOpenMessage.wrap(buffer, offset, end);
            return marketOpenMessage;
        }
        if (transactionCode == 6651L) {
            ctsCloseForCasMessage.wrap(buffer, offset, end);
            return ctsCloseForCasMessage;
        }
        if (transactionCode == 6652L) {
            revisedPriceBandCompletedMessage.wrap(buffer, offset, end);
            return revisedPriceBandCompletedMessage;
        }
        if (transactionCode == 6653L) {
            casStartMessage.wrap(buffer, offset, end);
            return casStartMessage;
        }
        if (transactionCode == 6654L) {
            marketOrderRestrictedMessage.wrap(buffer, offset, end);
            return marketOrderRestrictedMessage;
        }
        if (transactionCode == 6655L) {
            casEndMessage.wrap(buffer, offset, end);
            return casEndMessage;
        }
        if (transactionCode == 6521L) {
            marketCloseMessage.wrap(buffer, offset, end);
            return marketCloseMessage;
        }
        if (transactionCode == 6583L) {
            closingStartMessage.wrap(buffer, offset, end);
            return closingStartMessage;
        }
        if (transactionCode == 6584L) {
            closingEndMessage.wrap(buffer, offset, end);
            return closingEndMessage;
        }
        if (transactionCode == 7764L) {
            symbolStatusChangeActionMessage.wrap(buffer, offset, end);
            return symbolStatusChangeActionMessage;
        }
        if (transactionCode == 6013L) {
            securityOpenPriceMessage.wrap(buffer, offset, end);
            return securityOpenPriceMessage;
        }
        if (transactionCode == 7206L) {
            systemInformationBroadcastMessage.wrap(buffer, offset, end);
            return systemInformationBroadcastMessage;
        }
        return null;
    }
}
