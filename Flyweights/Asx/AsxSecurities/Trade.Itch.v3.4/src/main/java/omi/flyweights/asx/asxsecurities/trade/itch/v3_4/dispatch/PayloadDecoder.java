package omi.flyweights.asx.asxsecurities.trade.itch.v3_4.dispatch;

import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.AddOrderNoParticipantIdMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.AddOrderParticipantIdMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.CombinationOrderBookDirectoryMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.EndOfSnapshotMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.EquilibriumPriceUpdateMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.OrderBookDirectoryMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.OrderBookStateMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.OrderDeleteMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.OrderReplaceMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.SecondsMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.SystemEventMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application.TickSizeTableEntryMessage;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final OrderBookDirectoryMessage orderBookDirectoryMessage = new OrderBookDirectoryMessage();

    private final CombinationOrderBookDirectoryMessage combinationOrderBookDirectoryMessage = new CombinationOrderBookDirectoryMessage();

    private final TickSizeTableEntryMessage tickSizeTableEntryMessage = new TickSizeTableEntryMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final AddOrderNoParticipantIdMessage addOrderNoParticipantIdMessage = new AddOrderNoParticipantIdMessage();

    private final AddOrderParticipantIdMessage addOrderParticipantIdMessage = new AddOrderParticipantIdMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final EquilibriumPriceUpdateMessage equilibriumPriceUpdateMessage = new EquilibriumPriceUpdateMessage();

    private final EndOfSnapshotMessage endOfSnapshotMessage = new EndOfSnapshotMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.asx.asxsecurities.trade.itch.v3_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'R':
                orderBookDirectoryMessage.wrap(buffer, offset, end);
                return orderBookDirectoryMessage;
            case 'M':
                combinationOrderBookDirectoryMessage.wrap(buffer, offset, end);
                return combinationOrderBookDirectoryMessage;
            case 'L':
                tickSizeTableEntryMessage.wrap(buffer, offset, end);
                return tickSizeTableEntryMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'A':
                addOrderNoParticipantIdMessage.wrap(buffer, offset, end);
                return addOrderNoParticipantIdMessage;
            case 'F':
                addOrderParticipantIdMessage.wrap(buffer, offset, end);
                return addOrderParticipantIdMessage;
            case 'U':
                orderReplaceMessage.wrap(buffer, offset, end);
                return orderReplaceMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'Z':
                equilibriumPriceUpdateMessage.wrap(buffer, offset, end);
                return equilibriumPriceUpdateMessage;
            case 'G':
                endOfSnapshotMessage.wrap(buffer, offset, end);
                return endOfSnapshotMessage;
            default:
                return null;
        }
    }
}
