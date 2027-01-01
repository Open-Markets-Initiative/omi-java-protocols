package omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.dispatch;

import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.ComplexDoubleSidedTopOfMarketCompactMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.ComplexDoubleSidedTopOfMarketWideMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.ComplexStrategyDefinitionMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.ComplexTopOfMarketBidCompactMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.ComplexTopOfMarketBidWideMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.ComplexTopOfMarketOfferCompactMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.ComplexTopOfMarketOfferWideMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.SimpleSeriesUpdateMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.StrategyLastSaleMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.SystemStateMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.SystemTimeMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class DataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SimpleSeriesUpdateMessage simpleSeriesUpdateMessage = new SimpleSeriesUpdateMessage();

    private final ComplexStrategyDefinitionMessage complexStrategyDefinitionMessage = new ComplexStrategyDefinitionMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final ComplexTopOfMarketBidCompactMessage complexTopOfMarketBidCompactMessage = new ComplexTopOfMarketBidCompactMessage();

    private final ComplexTopOfMarketOfferCompactMessage complexTopOfMarketOfferCompactMessage = new ComplexTopOfMarketOfferCompactMessage();

    private final ComplexTopOfMarketBidWideMessage complexTopOfMarketBidWideMessage = new ComplexTopOfMarketBidWideMessage();

    private final ComplexTopOfMarketOfferWideMessage complexTopOfMarketOfferWideMessage = new ComplexTopOfMarketOfferWideMessage();

    private final ComplexDoubleSidedTopOfMarketCompactMessage complexDoubleSidedTopOfMarketCompactMessage = new ComplexDoubleSidedTopOfMarketCompactMessage();

    private final ComplexDoubleSidedTopOfMarketWideMessage complexDoubleSidedTopOfMarketWideMessage = new ComplexDoubleSidedTopOfMarketWideMessage();

    private final StrategyLastSaleMessage strategyLastSaleMessage = new StrategyLastSaleMessage();

    private final UnderlyingTradingStatusNotificationMessage underlyingTradingStatusNotificationMessage = new UnderlyingTradingStatusNotificationMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public DataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case '1':
                systemTimeMessage.wrap(buffer, offset, end);
                return systemTimeMessage;
            case 'P':
                simpleSeriesUpdateMessage.wrap(buffer, offset, end);
                return simpleSeriesUpdateMessage;
            case 'C':
                complexStrategyDefinitionMessage.wrap(buffer, offset, end);
                return complexStrategyDefinitionMessage;
            case 'S':
                systemStateMessage.wrap(buffer, offset, end);
                return systemStateMessage;
            case 'b':
                complexTopOfMarketBidCompactMessage.wrap(buffer, offset, end);
                return complexTopOfMarketBidCompactMessage;
            case 'o':
                complexTopOfMarketOfferCompactMessage.wrap(buffer, offset, end);
                return complexTopOfMarketOfferCompactMessage;
            case 'e':
                complexTopOfMarketBidWideMessage.wrap(buffer, offset, end);
                return complexTopOfMarketBidWideMessage;
            case 'f':
                complexTopOfMarketOfferWideMessage.wrap(buffer, offset, end);
                return complexTopOfMarketOfferWideMessage;
            case 'm':
                complexDoubleSidedTopOfMarketCompactMessage.wrap(buffer, offset, end);
                return complexDoubleSidedTopOfMarketCompactMessage;
            case 'w':
                complexDoubleSidedTopOfMarketWideMessage.wrap(buffer, offset, end);
                return complexDoubleSidedTopOfMarketWideMessage;
            case 't':
                strategyLastSaleMessage.wrap(buffer, offset, end);
                return strategyLastSaleMessage;
            case 'H':
                underlyingTradingStatusNotificationMessage.wrap(buffer, offset, end);
                return underlyingTradingStatusNotificationMessage;
            default:
                return null;
        }
    }
}
