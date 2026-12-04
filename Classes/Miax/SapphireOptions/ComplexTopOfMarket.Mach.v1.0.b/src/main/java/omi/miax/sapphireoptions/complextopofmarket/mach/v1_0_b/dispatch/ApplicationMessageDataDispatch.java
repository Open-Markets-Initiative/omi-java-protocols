package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.dispatch;

import java.util.Optional;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexStrategyDefinitionMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexTopOfMarketBestBidOrOfferCompactFormatBidMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexTopOfMarketBestBidOrOfferWideFormatBidMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.ComplexTopOfMarketBestBidOrOfferWideFormatOfferMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.SimpleSeriesUpdateMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.StrategyLastSaleMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.SystemStateMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.SystemTimeMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Message;

/**
 * Selects the message a Data branch holds by its Message Type.
 */
public final class ApplicationMessageDataDispatch {

    private ApplicationMessageDataDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == '1') {
            message = new SystemTimeMessage();
        } else if (messageType == 'P') {
            message = new SimpleSeriesUpdateMessage();
        } else if (messageType == 'C') {
            message = new ComplexStrategyDefinitionMessage();
        } else if (messageType == 'S') {
            message = new SystemStateMessage();
        } else if (messageType == 'b') {
            message = new ComplexTopOfMarketBestBidOrOfferCompactFormatBidMessage();
        } else if (messageType == 'o') {
            message = new ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage();
        } else if (messageType == 'e') {
            message = new ComplexTopOfMarketBestBidOrOfferWideFormatBidMessage();
        } else if (messageType == 'f') {
            message = new ComplexTopOfMarketBestBidOrOfferWideFormatOfferMessage();
        } else if (messageType == 'm') {
            message = new ComplexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage();
        } else if (messageType == 'w') {
            message = new ComplexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage();
        } else if (messageType == 't') {
            message = new StrategyLastSaleMessage();
        } else if (messageType == 'H') {
            message = new UnderlyingTradingStatusNotificationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
