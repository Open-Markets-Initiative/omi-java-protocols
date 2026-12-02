package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_3.dispatch;

import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_3.messages.application.EndOfSnapshotMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_3.messages.application.OrderSnapshotMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_3.messages.application.RetransmitRejectMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_3.messages.application.RetransmitRequestMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_3.messages.application.StartOfOptionInstrumentSnapshotMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_3.messages.application.StartOfOutrightInstrumentSnapshotMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_3.messages.application.StartOfSpreadInstrumentSnapshotMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final StartOfOutrightInstrumentSnapshotMessage startOfOutrightInstrumentSnapshotMessage = new StartOfOutrightInstrumentSnapshotMessage();

    private final StartOfSpreadInstrumentSnapshotMessage startOfSpreadInstrumentSnapshotMessage = new StartOfSpreadInstrumentSnapshotMessage();

    private final StartOfOptionInstrumentSnapshotMessage startOfOptionInstrumentSnapshotMessage = new StartOfOptionInstrumentSnapshotMessage();

    private final OrderSnapshotMessage orderSnapshotMessage = new OrderSnapshotMessage();

    private final EndOfSnapshotMessage endOfSnapshotMessage = new EndOfSnapshotMessage();

    private final RetransmitRequestMessage retransmitRequestMessage = new RetransmitRequestMessage();

    private final RetransmitRejectMessage retransmitRejectMessage = new RetransmitRejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 110L) {
            startOfOutrightInstrumentSnapshotMessage.wrap(buffer, offset, end);
            return startOfOutrightInstrumentSnapshotMessage;
        }
        if (templateId == 111L) {
            startOfSpreadInstrumentSnapshotMessage.wrap(buffer, offset, end);
            return startOfSpreadInstrumentSnapshotMessage;
        }
        if (templateId == 112L) {
            startOfOptionInstrumentSnapshotMessage.wrap(buffer, offset, end);
            return startOfOptionInstrumentSnapshotMessage;
        }
        if (templateId == 120L) {
            orderSnapshotMessage.wrap(buffer, offset, end);
            return orderSnapshotMessage;
        }
        if (templateId == 122L) {
            endOfSnapshotMessage.wrap(buffer, offset, end);
            return endOfSnapshotMessage;
        }
        if (templateId == 200L) {
            retransmitRequestMessage.wrap(buffer, offset, end);
            return retransmitRequestMessage;
        }
        if (templateId == 202L) {
            retransmitRejectMessage.wrap(buffer, offset, end);
            return retransmitRejectMessage;
        }
        return null;
    }
}
