package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.dispatch;

import java.util.Optional;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentRequestReentryMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentSetLimitMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.AddComplexInstrumentRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexMsarRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexQuoteBlockDetailedMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexQuoteBlockMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MarketReentryRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MmParameterDefinitionRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.NotificationSubscriptionRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.RapidFireConfigRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleMsarRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleQuoteBlockLongFormDetailedMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleQuoteBlockLongFormMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleQuoteBlockShortFormDetailedMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleQuoteBlockShortFormMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.UnderlyingPurgeRequestMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;

/**
 * Selects the message a Unsequenced Message branch holds by its Unsequenced Message Type.
 */
public final class UnsequencedMessageDispatch {

    private UnsequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Unsequenced Message Type selects.
     *
     * @param unsequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String unsequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if ("AB".equals(unsequencedMessageType)) {
            message = new NotificationSubscriptionRequestMessage();
        } else if ("AC".equals(unsequencedMessageType)) {
            message = new AddComplexInstrumentRequestMessage();
        } else if ("AE".equals(unsequencedMessageType)) {
            message = new MmParameterDefinitionRequestMessage();
        } else if ("AG".equals(unsequencedMessageType)) {
            message = new ActiveQpSelfReplenishmentSetLimitMessage();
        } else if ("AF".equals(unsequencedMessageType)) {
            message = new RapidFireConfigRequestMessage();
        } else if ("QA".equals(unsequencedMessageType)) {
            message = new SimpleQuoteBlockShortFormMessage();
        } else if ("Qa".equals(unsequencedMessageType)) {
            message = new SimpleQuoteBlockShortFormDetailedMessage();
        } else if ("QM".equals(unsequencedMessageType)) {
            message = new SimpleQuoteBlockLongFormMessage();
        } else if ("Qm".equals(unsequencedMessageType)) {
            message = new SimpleQuoteBlockLongFormDetailedMessage();
        } else if ("QD".equals(unsequencedMessageType)) {
            message = new ComplexQuoteBlockMessage();
        } else if ("Qd".equals(unsequencedMessageType)) {
            message = new ComplexQuoteBlockDetailedMessage();
        } else if ("Pu".equals(unsequencedMessageType)) {
            message = new UnderlyingPurgeRequestMessage();
        } else if ("RU".equals(unsequencedMessageType)) {
            message = new MarketReentryRequestMessage();
        } else if ("RG".equals(unsequencedMessageType)) {
            message = new ActiveQpSelfReplenishmentRequestReentryMessage();
        } else if ("SB".equals(unsequencedMessageType)) {
            message = new SimpleMsarRequestMessage();
        } else if ("SX".equals(unsequencedMessageType)) {
            message = new ComplexMsarRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
