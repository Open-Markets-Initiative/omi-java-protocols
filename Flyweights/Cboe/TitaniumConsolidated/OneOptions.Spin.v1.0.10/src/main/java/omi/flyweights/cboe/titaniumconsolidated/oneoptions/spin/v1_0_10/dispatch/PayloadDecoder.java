package omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.dispatch;

import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.InstrumentDefinitionRequestMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.InstrumentDefinitionResponseMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.LoginMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.LoginResponseMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.SpinFinishedMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.SpinImageAvailableMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.SpinRequestMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.SpinResponseMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.SymbolMappingMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.TradeReplayRequestMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application.TradeReplayResponseMessage;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginMessage loginMessage = new LoginMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final SpinImageAvailableMessage spinImageAvailableMessage = new SpinImageAvailableMessage();

    private final SpinRequestMessage spinRequestMessage = new SpinRequestMessage();

    private final SpinResponseMessage spinResponseMessage = new SpinResponseMessage();

    private final SpinFinishedMessage spinFinishedMessage = new SpinFinishedMessage();

    private final InstrumentDefinitionRequestMessage instrumentDefinitionRequestMessage = new InstrumentDefinitionRequestMessage();

    private final InstrumentDefinitionResponseMessage instrumentDefinitionResponseMessage = new InstrumentDefinitionResponseMessage();

    private final SymbolMappingMessage symbolMappingMessage = new SymbolMappingMessage();

    private final TradeReplayRequestMessage tradeReplayRequestMessage = new TradeReplayRequestMessage();

    private final TradeReplayResponseMessage tradeReplayResponseMessage = new TradeReplayResponseMessage();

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
     * @throws omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            loginMessage.wrap(buffer, offset, end);
            return loginMessage;
        }
        if (messageType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 128L) {
            spinImageAvailableMessage.wrap(buffer, offset, end);
            return spinImageAvailableMessage;
        }
        if (messageType == 129L) {
            spinRequestMessage.wrap(buffer, offset, end);
            return spinRequestMessage;
        }
        if (messageType == 130L) {
            spinResponseMessage.wrap(buffer, offset, end);
            return spinResponseMessage;
        }
        if (messageType == 131L) {
            spinFinishedMessage.wrap(buffer, offset, end);
            return spinFinishedMessage;
        }
        if (messageType == 132L) {
            instrumentDefinitionRequestMessage.wrap(buffer, offset, end);
            return instrumentDefinitionRequestMessage;
        }
        if (messageType == 133L) {
            instrumentDefinitionResponseMessage.wrap(buffer, offset, end);
            return instrumentDefinitionResponseMessage;
        }
        if (messageType == 46L) {
            symbolMappingMessage.wrap(buffer, offset, end);
            return symbolMappingMessage;
        }
        if (messageType == 135L) {
            tradeReplayRequestMessage.wrap(buffer, offset, end);
            return tradeReplayRequestMessage;
        }
        if (messageType == 136L) {
            tradeReplayResponseMessage.wrap(buffer, offset, end);
            return tradeReplayResponseMessage;
        }
        return null;
    }
}
