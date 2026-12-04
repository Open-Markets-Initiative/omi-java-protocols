package omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.dispatch;

import java.util.Optional;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AddOrderExpanded;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AddOrderMessage;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AddOrderMessageLongForm;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AuctionSummaryMessage;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AuctionUpdateMessage;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.OrderCancelMessage;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.OrderCancelMessageLongForm;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.OrderExecutedMessage;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.OrderExecutedMessageLongForm;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.StatisticsMessage;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.SymbolClearMessage;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.TradeMessage;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.TradeMessageExtendedForm;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.TradeMessageLongForm;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.TradeMessageUnknownSymbol;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.TradingStatusMessage;
import omi.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Message;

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
        if (sequencedMessageType == 's') {
            message = new SymbolClearMessage();
        } else if (sequencedMessageType == 'A') {
            message = new AddOrderMessage();
        } else if (sequencedMessageType == 'c') {
            message = new AddOrderMessageLongForm();
        } else if (sequencedMessageType == 't') {
            message = new AddOrderExpanded();
        } else if (sequencedMessageType == 'E') {
            message = new OrderExecutedMessage();
        } else if (sequencedMessageType == 'e') {
            message = new OrderExecutedMessageLongForm();
        } else if (sequencedMessageType == 'X') {
            message = new OrderCancelMessage();
        } else if (sequencedMessageType == 'x') {
            message = new OrderCancelMessageLongForm();
        } else if (sequencedMessageType == 'P') {
            message = new TradeMessage();
        } else if (sequencedMessageType == 'q') {
            message = new TradeMessageLongForm();
        } else if (sequencedMessageType == 'O') {
            message = new TradeMessageExtendedForm();
        } else if (sequencedMessageType == 'k') {
            message = new TradeMessageUnknownSymbol();
        } else if (sequencedMessageType == 'H') {
            message = new TradingStatusMessage();
        } else if (sequencedMessageType == 'Z') {
            message = new StatisticsMessage();
        } else if (sequencedMessageType == 'l') {
            message = new AuctionUpdateMessage();
        } else if (sequencedMessageType == 'j') {
            message = new AuctionSummaryMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
