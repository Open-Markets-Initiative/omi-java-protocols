package omi.miax.miaxoptions.ais.mach.v2_6_a.dispatch;

import java.util.Optional;
import omi.miax.miaxoptions.ais.mach.v2_6_a.messages.application.ComplexLiquiditySeekingEventNotificationMessage;
import omi.miax.miaxoptions.ais.mach.v2_6_a.messages.application.ComplexStrategyDefinitionUpdateMessage;
import omi.miax.miaxoptions.ais.mach.v2_6_a.messages.application.SimpleLiquiditySeekingEventNotificationMessage;
import omi.miax.miaxoptions.ais.mach.v2_6_a.messages.application.SimpleSeriesUpdateMessage;
import omi.miax.miaxoptions.ais.mach.v2_6_a.messages.application.SystemStateMessage;
import omi.miax.miaxoptions.ais.mach.v2_6_a.messages.application.SystemTimeMessage;
import omi.miax.miaxoptions.ais.mach.v2_6_a.messages.application.TheoreticalSettlementPriceNotificationMessage;
import omi.miax.miaxoptions.ais.mach.v2_6_a.messages.application.TheoreticalSettlementReferencePriceNotificationMessage;
import omi.miax.miaxoptions.ais.mach.v2_6_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.miax.miaxoptions.ais.mach.v2_6_a.types.Message;

/**
 * Selects the message a Data branch holds by its Message Type.
 */
public final class ApplicationMessageDataDispatch {

    private ApplicationMessageDataDispatch() {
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
        if (messageType == '1') {
            message = new SystemTimeMessage();
        } else if (messageType == 'P') {
            message = new SimpleSeriesUpdateMessage();
        } else if (messageType == 'C') {
            message = new ComplexStrategyDefinitionUpdateMessage();
        } else if (messageType == 'S') {
            message = new SystemStateMessage();
        } else if (messageType == 'L') {
            message = new SimpleLiquiditySeekingEventNotificationMessage();
        } else if (messageType == 'l') {
            message = new ComplexLiquiditySeekingEventNotificationMessage();
        } else if (messageType == 'H') {
            message = new UnderlyingTradingStatusNotificationMessage();
        } else if (messageType == 'M') {
            message = new TheoreticalSettlementReferencePriceNotificationMessage();
        } else if (messageType == 'N') {
            message = new TheoreticalSettlementPriceNotificationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
