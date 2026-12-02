package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.dispatch;

import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.messages.application.CancelTradeMessage;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.messages.application.ComplexOrderStrategyMessage;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.messages.application.ComplexTradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.messages.application.OptionsDirectoryMessage;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.messages.application.SecurityTradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.messages.application.TradeMessage;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OptionsDirectoryMessage optionsDirectoryMessage = new OptionsDirectoryMessage();

    private final ComplexOrderStrategyMessage complexOrderStrategyMessage = new ComplexOrderStrategyMessage();

    private final SecurityTradingActionMessage securityTradingActionMessage = new SecurityTradingActionMessage();

    private final ComplexTradingActionMessage complexTradingActionMessage = new ComplexTradingActionMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final CancelTradeMessage cancelTradeMessage = new CancelTradeMessage();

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
     * @throws omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'D':
                optionsDirectoryMessage.wrap(buffer, offset, end);
                return optionsDirectoryMessage;
            case 'R':
                complexOrderStrategyMessage.wrap(buffer, offset, end);
                return complexOrderStrategyMessage;
            case 'H':
                securityTradingActionMessage.wrap(buffer, offset, end);
                return securityTradingActionMessage;
            case 'I':
                complexTradingActionMessage.wrap(buffer, offset, end);
                return complexTradingActionMessage;
            case 'T':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'V':
                cancelTradeMessage.wrap(buffer, offset, end);
                return cancelTradeMessage;
            default:
                return null;
        }
    }
}
