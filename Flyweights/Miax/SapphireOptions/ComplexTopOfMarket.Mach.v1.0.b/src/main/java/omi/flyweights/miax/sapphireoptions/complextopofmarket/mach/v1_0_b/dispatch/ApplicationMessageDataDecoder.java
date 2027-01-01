package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.dispatch;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexStrategyDefinitionMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexTopOfMarketBestBidOrOfferCompactFormatBidMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexTopOfMarketBestBidOrOfferWideFormatBidMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexTopOfMarketBestBidOrOfferWideFormatOfferMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.SimpleSeriesUpdateMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.StrategyLastSaleMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.SystemStateMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.SystemTimeMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ApplicationMessageDataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SimpleSeriesUpdateMessage simpleSeriesUpdateMessage = new SimpleSeriesUpdateMessage();

    private final ComplexStrategyDefinitionMessage complexStrategyDefinitionMessage = new ComplexStrategyDefinitionMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final ComplexTopOfMarketBestBidOrOfferCompactFormatBidMessage complexTopOfMarketBestBidOrOfferCompactFormatBidMessage = new ComplexTopOfMarketBestBidOrOfferCompactFormatBidMessage();

    private final ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage complexTopOfMarketBestBidOrOfferCompactFormatOfferMessage = new ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage();

    private final ComplexTopOfMarketBestBidOrOfferWideFormatBidMessage complexTopOfMarketBestBidOrOfferWideFormatBidMessage = new ComplexTopOfMarketBestBidOrOfferWideFormatBidMessage();

    private final ComplexTopOfMarketBestBidOrOfferWideFormatOfferMessage complexTopOfMarketBestBidOrOfferWideFormatOfferMessage = new ComplexTopOfMarketBestBidOrOfferWideFormatOfferMessage();

    private final ComplexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage complexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage = new ComplexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage();

    private final ComplexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage complexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage = new ComplexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage();

    private final StrategyLastSaleMessage strategyLastSaleMessage = new StrategyLastSaleMessage();

    private final UnderlyingTradingStatusNotificationMessage underlyingTradingStatusNotificationMessage = new UnderlyingTradingStatusNotificationMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ApplicationMessageDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.DecodeException when the bytes are too few for the message selected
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
                complexTopOfMarketBestBidOrOfferCompactFormatBidMessage.wrap(buffer, offset, end);
                return complexTopOfMarketBestBidOrOfferCompactFormatBidMessage;
            case 'o':
                complexTopOfMarketBestBidOrOfferCompactFormatOfferMessage.wrap(buffer, offset, end);
                return complexTopOfMarketBestBidOrOfferCompactFormatOfferMessage;
            case 'e':
                complexTopOfMarketBestBidOrOfferWideFormatBidMessage.wrap(buffer, offset, end);
                return complexTopOfMarketBestBidOrOfferWideFormatBidMessage;
            case 'f':
                complexTopOfMarketBestBidOrOfferWideFormatOfferMessage.wrap(buffer, offset, end);
                return complexTopOfMarketBestBidOrOfferWideFormatOfferMessage;
            case 'm':
                complexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage.wrap(buffer, offset, end);
                return complexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage;
            case 'w':
                complexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage.wrap(buffer, offset, end);
                return complexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage;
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
