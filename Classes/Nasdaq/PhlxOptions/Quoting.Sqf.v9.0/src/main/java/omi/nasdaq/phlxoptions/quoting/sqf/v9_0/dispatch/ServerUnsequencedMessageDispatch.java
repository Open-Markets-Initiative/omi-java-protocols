package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.dispatch;

import java.util.Optional;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentRequestReentryReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentSetLimitReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.AddComplexInstrumentReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.AuctionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.DetailedQuoteBlockReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.InstrumentPurgeNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MarketReentryNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MarketReentryReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MmParameterDefinitionReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.NotificationSubscriptionReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.QuoteBlockReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.RapidFireConfigReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.UnderlyingPurgeNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.UnderlyingPurgeReplyMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;

/**
 * Selects the message a Server Unsequenced Message branch holds by its Server Unsequenced Message Type.
 */
public final class ServerUnsequencedMessageDispatch {

    private ServerUnsequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Server Unsequenced Message Type selects.
     *
     * @param serverUnsequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String serverUnsequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if ("Ab".equals(serverUnsequencedMessageType)) {
            message = new NotificationSubscriptionReplyMessage();
        } else if ("Ac".equals(serverUnsequencedMessageType)) {
            message = new AddComplexInstrumentReplyMessage();
        } else if ("Ae".equals(serverUnsequencedMessageType)) {
            message = new MmParameterDefinitionReplyMessage();
        } else if ("Ag".equals(serverUnsequencedMessageType)) {
            message = new ActiveQpSelfReplenishmentSetLimitReplyMessage();
        } else if ("AA".equals(serverUnsequencedMessageType)) {
            message = new RapidFireConfigReplyMessage();
        } else if ("QS".equals(serverUnsequencedMessageType)) {
            message = new QuoteBlockReplyMessage();
        } else if ("Qs".equals(serverUnsequencedMessageType)) {
            message = new DetailedQuoteBlockReplyMessage();
        } else if ("Pr".equals(serverUnsequencedMessageType)) {
            message = new UnderlyingPurgeReplyMessage();
        } else if ("RR".equals(serverUnsequencedMessageType)) {
            message = new MarketReentryReplyMessage();
        } else if ("Rg".equals(serverUnsequencedMessageType)) {
            message = new ActiveQpSelfReplenishmentRequestReentryReplyMessage();
        } else if ("NA".equals(serverUnsequencedMessageType)) {
            message = new AuctionNotificationMessage();
        } else if ("ND".equals(serverUnsequencedMessageType)) {
            message = new InstrumentPurgeNotificationMessage();
        } else if ("NU".equals(serverUnsequencedMessageType)) {
            message = new UnderlyingPurgeNotificationMessage();
        } else if ("NR".equals(serverUnsequencedMessageType)) {
            message = new MarketReentryNotificationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
