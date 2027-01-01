package omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.dispatch;

import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.ComplexInstrumentDefinitionExpandedMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.ExchangeDesignatedComplexInstrumentDefinitionMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.InstrumentDefinitionRequestMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.InstrumentDefinitionResponseMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.LoginMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.LoginResponseMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.SingleSideUpdateExpandedLongMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.SingleSideUpdateExpandedShortMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.SpinFinishedMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.SpinImageAvailableMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.SpinRequestMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.SpinResponseMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.SymbolMappingMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.TimeMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.TimeReferenceMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.TopTradeMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.TwoSideUpdateExpandedLongMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.messages.application.TwoSideUpdateExpandedShortMessage;
import omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.types.Message;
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

    private final TimeReferenceMessage timeReferenceMessage = new TimeReferenceMessage();

    private final TimeMessage timeMessage = new TimeMessage();

    private final SymbolMappingMessage symbolMappingMessage = new SymbolMappingMessage();

    private final ComplexInstrumentDefinitionExpandedMessage complexInstrumentDefinitionExpandedMessage = new ComplexInstrumentDefinitionExpandedMessage();

    private final ExchangeDesignatedComplexInstrumentDefinitionMessage exchangeDesignatedComplexInstrumentDefinitionMessage = new ExchangeDesignatedComplexInstrumentDefinitionMessage();

    private final SingleSideUpdateExpandedShortMessage singleSideUpdateExpandedShortMessage = new SingleSideUpdateExpandedShortMessage();

    private final SingleSideUpdateExpandedLongMessage singleSideUpdateExpandedLongMessage = new SingleSideUpdateExpandedLongMessage();

    private final TwoSideUpdateExpandedShortMessage twoSideUpdateExpandedShortMessage = new TwoSideUpdateExpandedShortMessage();

    private final TwoSideUpdateExpandedLongMessage twoSideUpdateExpandedLongMessage = new TwoSideUpdateExpandedLongMessage();

    private final TopTradeMessage topTradeMessage = new TopTradeMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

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
     * @throws omi.flyweights.cboe.c1options.complextop.spin.v1_1_66.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 177L) {
            timeReferenceMessage.wrap(buffer, offset, end);
            return timeReferenceMessage;
        }
        if (messageType == 32L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 47L) {
            symbolMappingMessage.wrap(buffer, offset, end);
            return symbolMappingMessage;
        }
        if (messageType == 154L) {
            complexInstrumentDefinitionExpandedMessage.wrap(buffer, offset, end);
            return complexInstrumentDefinitionExpandedMessage;
        }
        if (messageType == 159L) {
            exchangeDesignatedComplexInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return exchangeDesignatedComplexInstrumentDefinitionMessage;
        }
        if (messageType == 212L) {
            singleSideUpdateExpandedShortMessage.wrap(buffer, offset, end);
            return singleSideUpdateExpandedShortMessage;
        }
        if (messageType == 213L) {
            singleSideUpdateExpandedLongMessage.wrap(buffer, offset, end);
            return singleSideUpdateExpandedLongMessage;
        }
        if (messageType == 214L) {
            twoSideUpdateExpandedShortMessage.wrap(buffer, offset, end);
            return twoSideUpdateExpandedShortMessage;
        }
        if (messageType == 215L) {
            twoSideUpdateExpandedLongMessage.wrap(buffer, offset, end);
            return twoSideUpdateExpandedLongMessage;
        }
        if (messageType == 184L) {
            topTradeMessage.wrap(buffer, offset, end);
            return topTradeMessage;
        }
        if (messageType == 49L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        return null;
    }
}
