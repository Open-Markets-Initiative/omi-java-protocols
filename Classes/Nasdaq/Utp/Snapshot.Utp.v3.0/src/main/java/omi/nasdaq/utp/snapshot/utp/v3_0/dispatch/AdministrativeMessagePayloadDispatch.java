package omi.nasdaq.utp.snapshot.utp.v3_0.dispatch;

import java.util.Optional;
import omi.nasdaq.utp.snapshot.utp.v3_0.messages.application.AuctionCollarMessage;
import omi.nasdaq.utp.snapshot.utp.v3_0.messages.application.CrossSroTradingActionMessage;
import omi.nasdaq.utp.snapshot.utp.v3_0.messages.application.EnhancedIssueSymbolDirectoryMessage;
import omi.nasdaq.utp.snapshot.utp.v3_0.messages.application.IssueSymbolDirectoryMessage;
import omi.nasdaq.utp.snapshot.utp.v3_0.messages.application.LimitUpLimitDownPriceBandMessage;
import omi.nasdaq.utp.snapshot.utp.v3_0.messages.application.MarketCenterTradingActionMessage;
import omi.nasdaq.utp.snapshot.utp.v3_0.messages.application.MarketWideCircuitBreakerDeclineLevelMessage;
import omi.nasdaq.utp.snapshot.utp.v3_0.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.nasdaq.utp.snapshot.utp.v3_0.messages.application.SnapshotSequenceMessage;
import omi.nasdaq.utp.snapshot.utp.v3_0.types.Message;

/**
 * Selects the message a Administrative Message Payload branch holds by its Administrative Message Type.
 */
public final class AdministrativeMessagePayloadDispatch {

    private AdministrativeMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Administrative Message Type selects.
     *
     * @param administrativeMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char administrativeMessageType, byte[] data, int offset, int end) {
        Message message;
        if (administrativeMessageType == 'B') {
            message = new IssueSymbolDirectoryMessage();
        } else if (administrativeMessageType == 'F') {
            message = new EnhancedIssueSymbolDirectoryMessage();
        } else if (administrativeMessageType == 'V') {
            message = new RegShoShortSalePriceTestRestrictedIndicatorMessage();
        } else if (administrativeMessageType == 'H') {
            message = new CrossSroTradingActionMessage();
        } else if (administrativeMessageType == 'K') {
            message = new MarketCenterTradingActionMessage();
        } else if (administrativeMessageType == 'C') {
            message = new MarketWideCircuitBreakerDeclineLevelMessage();
        } else if (administrativeMessageType == 'P') {
            message = new LimitUpLimitDownPriceBandMessage();
        } else if (administrativeMessageType == 'E') {
            message = new AuctionCollarMessage();
        } else if (administrativeMessageType == 'S') {
            message = new SnapshotSequenceMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
