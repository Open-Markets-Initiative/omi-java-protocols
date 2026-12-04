package omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.dispatch;

import java.util.Optional;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AddOrderExtendedMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AddOrderLongMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AddOrderShortMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AuctionSummaryMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AuctionUpdateMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.ExtendedAuctionSummaryMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.ExtendedAuctionUpdateMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.OrderCancelMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.OrderExecutedMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.RetailPriceImprovementMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.SymbolClearMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TimeReferenceMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradeBreakMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradeExtendedMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradeLongMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradeShortMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradingStatusMessage;
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Message;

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
            message = new AddOrderShortMessage();
        } else if (sequencedMessageType == 'd') {
            message = new AddOrderLongMessage();
        } else if (sequencedMessageType == '1') {
            message = new AddOrderExtendedMessage();
        } else if (sequencedMessageType == 'E') {
            message = new OrderExecutedMessage();
        } else if (sequencedMessageType == 'X') {
            message = new OrderCancelMessage();
        } else if (sequencedMessageType == 'T') {
            message = new TimeReferenceMessage();
        } else if (sequencedMessageType == 'P') {
            message = new TradeShortMessage();
        } else if (sequencedMessageType == 'r') {
            message = new TradeLongMessage();
        } else if (sequencedMessageType == '2') {
            message = new TradeExtendedMessage();
        } else if (sequencedMessageType == 'B') {
            message = new TradeBreakMessage();
        } else if (sequencedMessageType == 'H') {
            message = new TradingStatusMessage();
        } else if (sequencedMessageType == 'I') {
            message = new AuctionUpdateMessage();
        } else if (sequencedMessageType == '3') {
            message = new ExtendedAuctionUpdateMessage();
        } else if (sequencedMessageType == 'J') {
            message = new AuctionSummaryMessage();
        } else if (sequencedMessageType == '4') {
            message = new ExtendedAuctionSummaryMessage();
        } else if (sequencedMessageType == 'R') {
            message = new RetailPriceImprovementMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
