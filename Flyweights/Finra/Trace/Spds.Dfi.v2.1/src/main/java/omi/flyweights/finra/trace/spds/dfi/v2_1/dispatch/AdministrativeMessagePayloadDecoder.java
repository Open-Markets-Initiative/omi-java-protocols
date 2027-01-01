package omi.flyweights.finra.trace.spds.dfi.v2_1.dispatch;

import omi.flyweights.finra.trace.spds.dfi.v2_1.messages.application.DailyTradeSummaryMessage;
import omi.flyweights.finra.trace.spds.dfi.v2_1.messages.application.GeneralAdministrativeMessage;
import omi.flyweights.finra.trace.spds.dfi.v2_1.messages.application.MbsDailyTradeSummaryMessage;
import omi.flyweights.finra.trace.spds.dfi.v2_1.messages.application.TradingHaltMessage;
import omi.flyweights.finra.trace.spds.dfi.v2_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Administrative Message Payload selects by Administrative Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class AdministrativeMessagePayloadDecoder {

    private final DailyTradeSummaryMessage dailyTradeSummaryMessage = new DailyTradeSummaryMessage();

    private final MbsDailyTradeSummaryMessage mbsDailyTradeSummaryMessage = new MbsDailyTradeSummaryMessage();

    private final TradingHaltMessage tradingHaltMessage = new TradingHaltMessage();

    private final GeneralAdministrativeMessage generalAdministrativeMessage = new GeneralAdministrativeMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public AdministrativeMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param administrativeMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.finra.trace.spds.dfi.v2_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char administrativeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (administrativeMessageType) {
            case 'E':
                dailyTradeSummaryMessage.wrap(buffer, offset, end);
                return dailyTradeSummaryMessage;
            case 'F':
                mbsDailyTradeSummaryMessage.wrap(buffer, offset, end);
                return mbsDailyTradeSummaryMessage;
            case 'H':
                tradingHaltMessage.wrap(buffer, offset, end);
                return tradingHaltMessage;
            case 'A':
                generalAdministrativeMessage.wrap(buffer, offset, end);
                return generalAdministrativeMessage;
            default:
                return null;
        }
    }
}
