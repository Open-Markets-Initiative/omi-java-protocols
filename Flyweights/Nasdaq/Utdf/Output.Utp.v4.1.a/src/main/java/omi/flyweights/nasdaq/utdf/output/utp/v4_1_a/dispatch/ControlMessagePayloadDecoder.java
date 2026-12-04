package omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.dispatch;

import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.EndOfConsolidatedLastSaleEligibilityMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.EndOfDayMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.EndOfTradeReportingMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.EndOfTransmissionsMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.MarketSessionCloseMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.MarketSessionOpenMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application.StartOfDayMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Control Message Payload selects by Control Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ControlMessagePayloadDecoder {

    private final StartOfDayMessage startOfDayMessage = new StartOfDayMessage();

    private final EndOfDayMessage endOfDayMessage = new EndOfDayMessage();

    private final MarketSessionOpenMessage marketSessionOpenMessage = new MarketSessionOpenMessage();

    private final MarketSessionCloseMessage marketSessionCloseMessage = new MarketSessionCloseMessage();

    private final EndOfTransmissionsMessage endOfTransmissionsMessage = new EndOfTransmissionsMessage();

    private final EndOfTradeReportingMessage endOfTradeReportingMessage = new EndOfTradeReportingMessage();

    private final EndOfConsolidatedLastSaleEligibilityMessage endOfConsolidatedLastSaleEligibilityMessage = new EndOfConsolidatedLastSaleEligibilityMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ControlMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param controlMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char controlMessageType, DirectBuffer buffer, int offset, int end) {
        switch (controlMessageType) {
            case 'I':
                startOfDayMessage.wrap(buffer, offset, end);
                return startOfDayMessage;
            case 'J':
                endOfDayMessage.wrap(buffer, offset, end);
                return endOfDayMessage;
            case 'O':
                marketSessionOpenMessage.wrap(buffer, offset, end);
                return marketSessionOpenMessage;
            case 'C':
                marketSessionCloseMessage.wrap(buffer, offset, end);
                return marketSessionCloseMessage;
            case 'Z':
                endOfTransmissionsMessage.wrap(buffer, offset, end);
                return endOfTransmissionsMessage;
            case 'X':
                endOfTradeReportingMessage.wrap(buffer, offset, end);
                return endOfTradeReportingMessage;
            case 'S':
                endOfConsolidatedLastSaleEligibilityMessage.wrap(buffer, offset, end);
                return endOfConsolidatedLastSaleEligibilityMessage;
            default:
                return null;
        }
    }
}
