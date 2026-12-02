package omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.dispatch;

import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.DeletedOrderMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.EpMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.ExecutionNoticeMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.ExecutionNoticeWithTradeInformationMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.NewOrderMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.SecondsMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.SeriesInformationBasicCombinationMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.SeriesInformationBasicMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.SnapshotCompletionMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.SystemEventDataMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.TickSizeDataMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application.TradingStatusDataMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final SeriesInformationBasicMessage seriesInformationBasicMessage = new SeriesInformationBasicMessage();

    private final SeriesInformationBasicCombinationMessage seriesInformationBasicCombinationMessage = new SeriesInformationBasicCombinationMessage();

    private final TickSizeDataMessage tickSizeDataMessage = new TickSizeDataMessage();

    private final SystemEventDataMessage systemEventDataMessage = new SystemEventDataMessage();

    private final TradingStatusDataMessage tradingStatusDataMessage = new TradingStatusDataMessage();

    private final NewOrderMessage newOrderMessage = new NewOrderMessage();

    private final ExecutionNoticeMessage executionNoticeMessage = new ExecutionNoticeMessage();

    private final ExecutionNoticeWithTradeInformationMessage executionNoticeWithTradeInformationMessage = new ExecutionNoticeWithTradeInformationMessage();

    private final DeletedOrderMessage deletedOrderMessage = new DeletedOrderMessage();

    private final EpMessage epMessage = new EpMessage();

    private final SnapshotCompletionMessage snapshotCompletionMessage = new SnapshotCompletionMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'R':
                seriesInformationBasicMessage.wrap(buffer, offset, end);
                return seriesInformationBasicMessage;
            case 'M':
                seriesInformationBasicCombinationMessage.wrap(buffer, offset, end);
                return seriesInformationBasicCombinationMessage;
            case 'L':
                tickSizeDataMessage.wrap(buffer, offset, end);
                return tickSizeDataMessage;
            case 'S':
                systemEventDataMessage.wrap(buffer, offset, end);
                return systemEventDataMessage;
            case 'O':
                tradingStatusDataMessage.wrap(buffer, offset, end);
                return tradingStatusDataMessage;
            case 'A':
                newOrderMessage.wrap(buffer, offset, end);
                return newOrderMessage;
            case 'E':
                executionNoticeMessage.wrap(buffer, offset, end);
                return executionNoticeMessage;
            case 'C':
                executionNoticeWithTradeInformationMessage.wrap(buffer, offset, end);
                return executionNoticeWithTradeInformationMessage;
            case 'D':
                deletedOrderMessage.wrap(buffer, offset, end);
                return deletedOrderMessage;
            case 'Z':
                epMessage.wrap(buffer, offset, end);
                return epMessage;
            case 'G':
                snapshotCompletionMessage.wrap(buffer, offset, end);
                return snapshotCompletionMessage;
            default:
                return null;
        }
    }
}
