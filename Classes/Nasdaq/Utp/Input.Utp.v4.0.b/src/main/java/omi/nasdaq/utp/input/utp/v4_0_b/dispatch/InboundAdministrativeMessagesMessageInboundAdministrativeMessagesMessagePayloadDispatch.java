package omi.nasdaq.utp.input.utp.v4_0_b.dispatch;

import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.AuctionCollarMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.GeneralAdministrativeMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.MarketCenterMassTradingActionMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.MarketCenterTradingActionMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.MarketClosedMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.MarketOpenMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.OpeningReferenceMidpointPriceMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.T1AdjustedClosingPriceMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.TradingActionMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Message;

/**
 * Selects the message a Inbound Administrative Messages Message Payload branch holds by its Inbound Administrative Messages Message Type.
 */
public final class InboundAdministrativeMessagesMessageInboundAdministrativeMessagesMessagePayloadDispatch {

    private InboundAdministrativeMessagesMessageInboundAdministrativeMessagesMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Inbound Administrative Messages Message Type selects.
     *
     * @param inboundAdministrativeMessagesMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char inboundAdministrativeMessagesMessageType, byte[] data, int offset, int end) {
        Message message;
        if (inboundAdministrativeMessagesMessageType == 'A') {
            message = new GeneralAdministrativeMessage();
        } else if (inboundAdministrativeMessagesMessageType == 'O') {
            message = new TradingActionMessage();
        } else if (inboundAdministrativeMessagesMessageType == 'J') {
            message = new MarketCenterTradingActionMessage();
        } else if (inboundAdministrativeMessagesMessageType == 'U') {
            message = new MarketCenterMassTradingActionMessage();
        } else if (inboundAdministrativeMessagesMessageType == 'V') {
            message = new RegShoShortSalePriceTestRestrictedIndicatorMessage();
        } else if (inboundAdministrativeMessagesMessageType == 'M') {
            message = new OpeningReferenceMidpointPriceMessage();
        } else if (inboundAdministrativeMessagesMessageType == 'N') {
            message = new T1AdjustedClosingPriceMessage();
        } else if (inboundAdministrativeMessagesMessageType == 'X') {
            message = new MarketOpenMessage();
        } else if (inboundAdministrativeMessagesMessageType == 'Y') {
            message = new MarketClosedMessage();
        } else if (inboundAdministrativeMessagesMessageType == 'E') {
            message = new AuctionCollarMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
