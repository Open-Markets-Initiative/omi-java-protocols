package omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.dispatch;

import java.util.Optional;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.AddOrderNoMpidAttribution;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.AddOrderWithMpidAttribution;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.CombinationOrderBookDirectory;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.EquilibriumPriceUpdate;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.ExceptionalMarketMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.OrderBookDirectory;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.OrderBookStateMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.OrderDeleteMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.OrderExecutedMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.OrderExecutedWithPriceMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.OrderReplaceMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.QuoteRequestMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.SecondsMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.StressedMarketMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.SystemEventMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.TickSizeTableEntry;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.TradeMessage;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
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
        if (messageType == 'T') {
            message = new SecondsMessage();
        } else if (messageType == 'R') {
            message = new OrderBookDirectory();
        } else if (messageType == 'M') {
            message = new CombinationOrderBookDirectory();
        } else if (messageType == 'L') {
            message = new TickSizeTableEntry();
        } else if (messageType == 'S') {
            message = new SystemEventMessage();
        } else if (messageType == 'O') {
            message = new OrderBookStateMessage();
        } else if (messageType == 'K') {
            message = new StressedMarketMessage();
        } else if (messageType == 'X') {
            message = new ExceptionalMarketMessage();
        } else if (messageType == 'A') {
            message = new AddOrderNoMpidAttribution();
        } else if (messageType == 'F') {
            message = new AddOrderWithMpidAttribution();
        } else if (messageType == 'E') {
            message = new OrderExecutedMessage();
        } else if (messageType == 'C') {
            message = new OrderExecutedWithPriceMessage();
        } else if (messageType == 'U') {
            message = new OrderReplaceMessage();
        } else if (messageType == 'D') {
            message = new OrderDeleteMessage();
        } else if (messageType == 'P') {
            message = new TradeMessage();
        } else if (messageType == 'Z') {
            message = new EquilibriumPriceUpdate();
        } else if (messageType == 'q') {
            message = new QuoteRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
