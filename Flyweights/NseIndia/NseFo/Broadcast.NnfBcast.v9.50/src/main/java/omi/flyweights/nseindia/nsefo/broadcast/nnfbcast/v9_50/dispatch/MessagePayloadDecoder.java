package omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.dispatch;

import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.messages.application.BroadcastJournalVctMessage;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.messages.application.InstrumentMasterChangeMessage;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.messages.application.MarketStatusMessage;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.messages.application.ParticipantMasterChangeMessage;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.messages.application.SecurityOpenPriceMessage;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.messages.application.SpreadCombinationMasterChangeMessage;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.messages.application.SystemInformationBroadcastMessage;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.messages.application.TurnoverExceededMessage;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessagePayloadDecoder {

    private final BroadcastJournalVctMessage broadcastJournalVctMessage = new BroadcastJournalVctMessage();

    private final SecurityOpenPriceMessage securityOpenPriceMessage = new SecurityOpenPriceMessage();

    private final InstrumentMasterChangeMessage instrumentMasterChangeMessage = new InstrumentMasterChangeMessage();

    private final ParticipantMasterChangeMessage participantMasterChangeMessage = new ParticipantMasterChangeMessage();

    private final TurnoverExceededMessage turnoverExceededMessage = new TurnoverExceededMessage();

    private final MarketStatusMessage marketStatusMessage = new MarketStatusMessage();

    private final SpreadCombinationMasterChangeMessage spreadCombinationMasterChangeMessage = new SpreadCombinationMasterChangeMessage();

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
     * @throws omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 6501L) {
            broadcastJournalVctMessage.wrap(buffer, offset, end);
            return broadcastJournalVctMessage;
        }
        if (transactionCode == 6532L) {
            broadcastJournalVctMessage.wrap(buffer, offset, end);
            return broadcastJournalVctMessage;
        }
        if (transactionCode == 6013L) {
            securityOpenPriceMessage.wrap(buffer, offset, end);
            return securityOpenPriceMessage;
        }
        if (transactionCode == 7324L) {
            instrumentMasterChangeMessage.wrap(buffer, offset, end);
            return instrumentMasterChangeMessage;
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
            turnoverExceededMessage.wrap(buffer, offset, end);
            return turnoverExceededMessage;
        }
        if (transactionCode == 6511L) {
            marketStatusMessage.wrap(buffer, offset, end);
            return marketStatusMessage;
        }
        if (transactionCode == 6521L) {
            marketStatusMessage.wrap(buffer, offset, end);
            return marketStatusMessage;
        }
        if (transactionCode == 6522L) {
            marketStatusMessage.wrap(buffer, offset, end);
            return marketStatusMessage;
        }
        if (transactionCode == 6531L) {
            marketStatusMessage.wrap(buffer, offset, end);
            return marketStatusMessage;
        }
        if (transactionCode == 6571L) {
            marketStatusMessage.wrap(buffer, offset, end);
            return marketStatusMessage;
        }
        if (transactionCode == 7309L) {
            spreadCombinationMasterChangeMessage.wrap(buffer, offset, end);
            return spreadCombinationMasterChangeMessage;
        }
        if (transactionCode == 7341L) {
            spreadCombinationMasterChangeMessage.wrap(buffer, offset, end);
            return spreadCombinationMasterChangeMessage;
        }
        if (transactionCode == 7206L) {
            systemInformationBroadcastMessage.wrap(buffer, offset, end);
            return systemInformationBroadcastMessage;
        }
        return null;
    }
}
