package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.dispatch;

import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application.InstrumentDirectoryMessage;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application.RegShoRestrictionMessage;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application.SecurityTradingStatusMessage;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application.TradeCancelMessage;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application.TradeCorrectMessage;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application.TradeReportMessage;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application.TradingSessionStatusMessage;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final InstrumentDirectoryMessage instrumentDirectoryMessage = new InstrumentDirectoryMessage();

    private final RegShoRestrictionMessage regShoRestrictionMessage = new RegShoRestrictionMessage();

    private final SecurityTradingStatusMessage securityTradingStatusMessage = new SecurityTradingStatusMessage();

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    private final TradeCorrectMessage tradeCorrectMessage = new TradeCorrectMessage();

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
     * @throws omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            instrumentDirectoryMessage.wrap(buffer, offset, end);
            return instrumentDirectoryMessage;
        }
        if (templateId == 2L) {
            regShoRestrictionMessage.wrap(buffer, offset, end);
            return regShoRestrictionMessage;
        }
        if (templateId == 3L) {
            securityTradingStatusMessage.wrap(buffer, offset, end);
            return securityTradingStatusMessage;
        }
        if (templateId == 5L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (templateId == 10L) {
            tradeReportMessage.wrap(buffer, offset, end);
            return tradeReportMessage;
        }
        if (templateId == 11L) {
            tradeCancelMessage.wrap(buffer, offset, end);
            return tradeCancelMessage;
        }
        if (templateId == 12L) {
            tradeCorrectMessage.wrap(buffer, offset, end);
            return tradeCorrectMessage;
        }
        return null;
    }
}
