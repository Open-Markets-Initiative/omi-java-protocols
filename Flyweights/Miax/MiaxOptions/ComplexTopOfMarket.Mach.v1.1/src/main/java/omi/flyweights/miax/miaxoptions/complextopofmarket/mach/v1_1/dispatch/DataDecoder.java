package omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.dispatch;

import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.CompactComplexDoubleSidedTopOfMarketMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.CompactComplexTopOfMarketBidMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.CompactComplexTopOfMarketOfferMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.ComplexStrategyDefinitionMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.SeriesUpdate;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.StrategyTradeMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.SystemStateMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.SystemTimeMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.UnderlyingTradingStatusMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.WideComplexDoubleSidedTopOfMarketMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.WideComplexTopOfMarketBidMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application.WideComplexTopOfMarketOfferMessage;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class DataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SeriesUpdate seriesUpdate = new SeriesUpdate();

    private final ComplexStrategyDefinitionMessage complexStrategyDefinitionMessage = new ComplexStrategyDefinitionMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final CompactComplexTopOfMarketBidMessage compactComplexTopOfMarketBidMessage = new CompactComplexTopOfMarketBidMessage();

    private final CompactComplexTopOfMarketOfferMessage compactComplexTopOfMarketOfferMessage = new CompactComplexTopOfMarketOfferMessage();

    private final WideComplexTopOfMarketBidMessage wideComplexTopOfMarketBidMessage = new WideComplexTopOfMarketBidMessage();

    private final WideComplexTopOfMarketOfferMessage wideComplexTopOfMarketOfferMessage = new WideComplexTopOfMarketOfferMessage();

    private final CompactComplexDoubleSidedTopOfMarketMessage compactComplexDoubleSidedTopOfMarketMessage = new CompactComplexDoubleSidedTopOfMarketMessage();

    private final WideComplexDoubleSidedTopOfMarketMessage wideComplexDoubleSidedTopOfMarketMessage = new WideComplexDoubleSidedTopOfMarketMessage();

    private final StrategyTradeMessage strategyTradeMessage = new StrategyTradeMessage();

    private final UnderlyingTradingStatusMessage underlyingTradingStatusMessage = new UnderlyingTradingStatusMessage();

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
     * @throws omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case '1':
                systemTimeMessage.wrap(buffer, offset, end);
                return systemTimeMessage;
            case 'P':
                seriesUpdate.wrap(buffer, offset, end);
                return seriesUpdate;
            case 'C':
                complexStrategyDefinitionMessage.wrap(buffer, offset, end);
                return complexStrategyDefinitionMessage;
            case 'S':
                systemStateMessage.wrap(buffer, offset, end);
                return systemStateMessage;
            case 'b':
                compactComplexTopOfMarketBidMessage.wrap(buffer, offset, end);
                return compactComplexTopOfMarketBidMessage;
            case 'o':
                compactComplexTopOfMarketOfferMessage.wrap(buffer, offset, end);
                return compactComplexTopOfMarketOfferMessage;
            case 'e':
                wideComplexTopOfMarketBidMessage.wrap(buffer, offset, end);
                return wideComplexTopOfMarketBidMessage;
            case 'f':
                wideComplexTopOfMarketOfferMessage.wrap(buffer, offset, end);
                return wideComplexTopOfMarketOfferMessage;
            case 'm':
                compactComplexDoubleSidedTopOfMarketMessage.wrap(buffer, offset, end);
                return compactComplexDoubleSidedTopOfMarketMessage;
            case 'w':
                wideComplexDoubleSidedTopOfMarketMessage.wrap(buffer, offset, end);
                return wideComplexDoubleSidedTopOfMarketMessage;
            case 't':
                strategyTradeMessage.wrap(buffer, offset, end);
                return strategyTradeMessage;
            case 'H':
                underlyingTradingStatusMessage.wrap(buffer, offset, end);
                return underlyingTradingStatusMessage;
            default:
                return null;
        }
    }
}
