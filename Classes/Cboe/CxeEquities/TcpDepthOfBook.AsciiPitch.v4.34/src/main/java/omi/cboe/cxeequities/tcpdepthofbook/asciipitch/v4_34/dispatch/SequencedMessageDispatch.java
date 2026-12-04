package omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.dispatch;

import java.util.Optional;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.AddOrderMessage;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.AddOrderMessageLongForm;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.AuctionSummaryMessage;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.AuctionUpdateMessage;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.OrderCancelMessage;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.OrderCancelMessageLongForm;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.OrderExecutedMessage;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.OrderExecutedMessageLongForm;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.StatisticsMessage;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.SymbolClearMessage;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.TradeMessage;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.TradeMessageExtendedForm;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.TradeMessageLongForm;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.TradeMessageUnknownSymbol;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.TradingStatusMessage;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.types.Message;

/**
 * Selects the message a Sequenced Message branch holds by its Sequenced Message Type.
 */
public final class SequencedMessageDispatch {

    private SequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Sequenced Message Type selects.
     *
     * @param sequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char sequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if (sequencedMessageType == 'h') {
            message = new SymbolClearMessage();
        } else if (sequencedMessageType == 'K') {
            message = new AddOrderMessage();
        } else if (sequencedMessageType == 'M') {
            message = new AddOrderMessageLongForm();
        } else if (sequencedMessageType == 'N') {
            message = new OrderExecutedMessage();
        } else if (sequencedMessageType == 'g') {
            message = new OrderExecutedMessageLongForm();
        } else if (sequencedMessageType == 'F') {
            message = new OrderCancelMessage();
        } else if (sequencedMessageType == 'G') {
            message = new OrderCancelMessageLongForm();
        } else if (sequencedMessageType == 'V') {
            message = new TradeMessage();
        } else if (sequencedMessageType == 'W') {
            message = new TradeMessageLongForm();
        } else if (sequencedMessageType == 'v') {
            message = new TradeMessageExtendedForm();
        } else if (sequencedMessageType == 'w') {
            message = new TradeMessageUnknownSymbol();
        } else if (sequencedMessageType == 'a') {
            message = new TradingStatusMessage();
        } else if (sequencedMessageType == 'Y') {
            message = new StatisticsMessage();
        } else if (sequencedMessageType == 'b') {
            message = new AuctionUpdateMessage();
        } else if (sequencedMessageType == 'f') {
            message = new AuctionSummaryMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
