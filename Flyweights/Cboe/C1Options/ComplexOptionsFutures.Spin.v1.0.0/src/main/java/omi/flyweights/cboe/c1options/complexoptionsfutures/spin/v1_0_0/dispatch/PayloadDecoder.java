package omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.dispatch;

import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.AddOrderLongMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.AddOrderShortMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.ComplexOptionsFuturesInstrumentDefinitionMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.InstrumentDefinitionRequestMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.InstrumentDefinitionResponseMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.LoginMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.LoginResponseMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.OptionsAuctionUpdateMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.SpinFinishedMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.SpinImageAvailableMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.SpinRequestMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.SpinResponseMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.SymbolMappingMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.TimeMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.types.Message;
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

    private final TimeMessage timeMessage = new TimeMessage();

    private final SymbolMappingMessage symbolMappingMessage = new SymbolMappingMessage();

    private final ComplexOptionsFuturesInstrumentDefinitionMessage complexOptionsFuturesInstrumentDefinitionMessage = new ComplexOptionsFuturesInstrumentDefinitionMessage();

    private final AddOrderLongMessage addOrderLongMessage = new AddOrderLongMessage();

    private final AddOrderShortMessage addOrderShortMessage = new AddOrderShortMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final OptionsAuctionUpdateMessage optionsAuctionUpdateMessage = new OptionsAuctionUpdateMessage();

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
     * @throws omi.flyweights.cboe.c1options.complexoptionsfutures.spin.v1_0_0.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 32L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 46L) {
            symbolMappingMessage.wrap(buffer, offset, end);
            return symbolMappingMessage;
        }
        if (messageType == 252L) {
            complexOptionsFuturesInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return complexOptionsFuturesInstrumentDefinitionMessage;
        }
        if (messageType == 33L) {
            addOrderLongMessage.wrap(buffer, offset, end);
            return addOrderLongMessage;
        }
        if (messageType == 34L) {
            addOrderShortMessage.wrap(buffer, offset, end);
            return addOrderShortMessage;
        }
        if (messageType == 49L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 209L) {
            optionsAuctionUpdateMessage.wrap(buffer, offset, end);
            return optionsAuctionUpdateMessage;
        }
        return null;
    }
}
