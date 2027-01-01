package omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.dispatch;

import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.messages.application.ComplexLiquiditySeekingEventNotificationMessage;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.messages.application.ComplexStrategyDefinitionUpdateMessage;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.messages.application.SimpleLiquiditySeekingEventNotificationMessage;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.messages.application.SimpleSeriesUpdateMessage;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.messages.application.SystemStateMessage;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.messages.application.SystemTimeMessage;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.messages.application.TheoreticalSettlementPriceNotificationMessage;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.messages.application.TheoreticalSettlementReferencePriceNotificationMessage;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ApplicationMessageDataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SimpleSeriesUpdateMessage simpleSeriesUpdateMessage = new SimpleSeriesUpdateMessage();

    private final ComplexStrategyDefinitionUpdateMessage complexStrategyDefinitionUpdateMessage = new ComplexStrategyDefinitionUpdateMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final SimpleLiquiditySeekingEventNotificationMessage simpleLiquiditySeekingEventNotificationMessage = new SimpleLiquiditySeekingEventNotificationMessage();

    private final ComplexLiquiditySeekingEventNotificationMessage complexLiquiditySeekingEventNotificationMessage = new ComplexLiquiditySeekingEventNotificationMessage();

    private final UnderlyingTradingStatusNotificationMessage underlyingTradingStatusNotificationMessage = new UnderlyingTradingStatusNotificationMessage();

    private final TheoreticalSettlementReferencePriceNotificationMessage theoreticalSettlementReferencePriceNotificationMessage = new TheoreticalSettlementReferencePriceNotificationMessage();

    private final TheoreticalSettlementPriceNotificationMessage theoreticalSettlementPriceNotificationMessage = new TheoreticalSettlementPriceNotificationMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ApplicationMessageDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case '1':
                systemTimeMessage.wrap(buffer, offset, end);
                return systemTimeMessage;
            case 'P':
                simpleSeriesUpdateMessage.wrap(buffer, offset, end);
                return simpleSeriesUpdateMessage;
            case 'C':
                complexStrategyDefinitionUpdateMessage.wrap(buffer, offset, end);
                return complexStrategyDefinitionUpdateMessage;
            case 'S':
                systemStateMessage.wrap(buffer, offset, end);
                return systemStateMessage;
            case 'L':
                simpleLiquiditySeekingEventNotificationMessage.wrap(buffer, offset, end);
                return simpleLiquiditySeekingEventNotificationMessage;
            case 'l':
                complexLiquiditySeekingEventNotificationMessage.wrap(buffer, offset, end);
                return complexLiquiditySeekingEventNotificationMessage;
            case 'H':
                underlyingTradingStatusNotificationMessage.wrap(buffer, offset, end);
                return underlyingTradingStatusNotificationMessage;
            case 'M':
                theoreticalSettlementReferencePriceNotificationMessage.wrap(buffer, offset, end);
                return theoreticalSettlementReferencePriceNotificationMessage;
            case 'N':
                theoreticalSettlementPriceNotificationMessage.wrap(buffer, offset, end);
                return theoreticalSettlementPriceNotificationMessage;
            default:
                return null;
        }
    }
}
