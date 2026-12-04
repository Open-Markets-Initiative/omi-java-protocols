package omi.asx.asxsecurities.mdf.itch.v1_0.dispatch;

import java.util.Optional;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.BusinessDateMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.CombinationOrderBookLegDirectoryMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.CorporateActionEntryMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.EndOfRecoveryMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.EndOfSnapshotMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.EquilibriumPriceMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.ExchangeDirectoryMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.IndexMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.InstrumentStatusMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.MarketAnnouncementMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.MarketByPriceMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.MarketDirectoryMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.OpenInterestMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.OrderBookDirectoryExtensionMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.OrderBookDirectoryMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.OrderBookStateMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.PriceLimitsMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.ReferencePriceMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.SecondsMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.SystemEventMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.TickSizeTableEntryMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.TradeStatisticsMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.messages.application.TradeTickerMessage;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Message;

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
            message = new OrderBookDirectoryMessage();
        } else if (messageType == 'e') {
            message = new ExchangeDirectoryMessage();
        } else if (messageType == 'm') {
            message = new MarketDirectoryMessage();
        } else if (messageType == 'M') {
            message = new CombinationOrderBookLegDirectoryMessage();
        } else if (messageType == 'L') {
            message = new TickSizeTableEntryMessage();
        } else if (messageType == 'C') {
            message = new CorporateActionEntryMessage();
        } else if (messageType == 'f') {
            message = new OrderBookDirectoryExtensionMessage();
        } else if (messageType == 'S') {
            message = new SystemEventMessage();
        } else if (messageType == 'O') {
            message = new OrderBookStateMessage();
        } else if (messageType == 'B') {
            message = new BusinessDateMessage();
        } else if (messageType == 'g') {
            message = new EndOfRecoveryMessage();
        } else if (messageType == 't') {
            message = new InstrumentStatusMessage();
        } else if (messageType == 'Z') {
            message = new EquilibriumPriceMessage();
        } else if (messageType == 'b') {
            message = new MarketByPriceMessage();
        } else if (messageType == 'I') {
            message = new TradeStatisticsMessage();
        } else if (messageType == 'Q') {
            message = new ReferencePriceMessage();
        } else if (messageType == 'J') {
            message = new IndexMessage();
        } else if (messageType == 'h') {
            message = new OpenInterestMessage();
        } else if (messageType == 'i') {
            message = new TradeTickerMessage();
        } else if (messageType == 'k') {
            message = new PriceLimitsMessage();
        } else if (messageType == 'N') {
            message = new MarketAnnouncementMessage();
        } else if (messageType == 'G') {
            message = new EndOfSnapshotMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
