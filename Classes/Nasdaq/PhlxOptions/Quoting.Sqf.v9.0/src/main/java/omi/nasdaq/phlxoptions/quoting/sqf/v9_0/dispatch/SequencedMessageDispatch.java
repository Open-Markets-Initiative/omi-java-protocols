package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.dispatch;

import java.util.Optional;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentParameterDefinitionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexInstrumentDirectoryMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexInstrumentTradingActionMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexMsarAcceptMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexMsarLegNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexMsarNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexMsarRejectMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexQuoteExecutionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.ComplexQuoteLegExecutionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MmParameterDefinitionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MsarAcceptMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.MsarRejectMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.OpeningRotationQuoteSpreadMultiplierNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.RapidFireConfigNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleInstrumentDirectoryMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleInstrumentTradingActionMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleMsarNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SimpleQuoteExecutionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.SystemEventMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application.UnderlyingPermissionNotificationMessage;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;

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
    public static Optional<Message> decode(String sequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if ("SA".equals(sequencedMessageType)) {
            message = new MsarAcceptMessage();
        } else if ("SR".equals(sequencedMessageType)) {
            message = new MsarRejectMessage();
        } else if ("SY".equals(sequencedMessageType)) {
            message = new ComplexMsarAcceptMessage();
        } else if ("SN".equals(sequencedMessageType)) {
            message = new ComplexMsarRejectMessage();
        } else if ("AP".equals(sequencedMessageType)) {
            message = new UnderlyingPermissionNotificationMessage();
        } else if ("AJ".equals(sequencedMessageType)) {
            message = new MmParameterDefinitionNotificationMessage();
        } else if ("Af".equals(sequencedMessageType)) {
            message = new RapidFireConfigNotificationMessage();
        } else if ("AK".equals(sequencedMessageType)) {
            message = new ActiveQpSelfReplenishmentParameterDefinitionNotificationMessage();
        } else if ("AS".equals(sequencedMessageType)) {
            message = new SystemEventMessage();
        } else if ("AD".equals(sequencedMessageType)) {
            message = new SimpleInstrumentDirectoryMessage();
        } else if ("AR".equals(sequencedMessageType)) {
            message = new ComplexInstrumentDirectoryMessage();
        } else if ("AH".equals(sequencedMessageType)) {
            message = new SimpleInstrumentTradingActionMessage();
        } else if ("AI".equals(sequencedMessageType)) {
            message = new ComplexInstrumentTradingActionMessage();
        } else if ("NE".equals(sequencedMessageType)) {
            message = new SimpleQuoteExecutionNotificationMessage();
        } else if ("NV".equals(sequencedMessageType)) {
            message = new ComplexQuoteExecutionNotificationMessage();
        } else if ("NW".equals(sequencedMessageType)) {
            message = new ComplexQuoteLegExecutionNotificationMessage();
        } else if ("NS".equals(sequencedMessageType)) {
            message = new SimpleMsarNotificationMessage();
        } else if ("NL".equals(sequencedMessageType)) {
            message = new ComplexMsarLegNotificationMessage();
        } else if ("NX".equals(sequencedMessageType)) {
            message = new ComplexMsarNotificationMessage();
        } else if ("AM".equals(sequencedMessageType)) {
            message = new OpeningRotationQuoteSpreadMultiplierNotificationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
