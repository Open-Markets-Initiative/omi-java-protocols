package omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.dispatch;

import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.EndOfDaySummaryMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.FuturesInstrumentDefinitionMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.FuturesVarianceSymbolMappingMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.LoginMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.LoginResponseMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.MarketSnapshotLongMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.MarketSnapshotShortMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.PriceLimitsMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.SettlementMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.SpinFinishedMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.SpinImageAvailableMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.SpinRequestMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.SpinResponseMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.TimeMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.messages.application.TimeReferenceMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginMessage loginMessage = new LoginMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final SpinImageAvailableMessage spinImageAvailableMessage = new SpinImageAvailableMessage();

    private final SpinRequestMessage spinRequestMessage = new SpinRequestMessage();

    private final SpinResponseMessage spinResponseMessage = new SpinResponseMessage();

    private final SpinFinishedMessage spinFinishedMessage = new SpinFinishedMessage();

    private final TimeReferenceMessage timeReferenceMessage = new TimeReferenceMessage();

    private final TimeMessage timeMessage = new TimeMessage();

    private final FuturesInstrumentDefinitionMessage futuresInstrumentDefinitionMessage = new FuturesInstrumentDefinitionMessage();

    private final FuturesVarianceSymbolMappingMessage futuresVarianceSymbolMappingMessage = new FuturesVarianceSymbolMappingMessage();

    private final PriceLimitsMessage priceLimitsMessage = new PriceLimitsMessage();

    private final MarketSnapshotShortMessage marketSnapshotShortMessage = new MarketSnapshotShortMessage();

    private final MarketSnapshotLongMessage marketSnapshotLongMessage = new MarketSnapshotLongMessage();

    private final SettlementMessage settlementMessage = new SettlementMessage();

    private final EndOfDaySummaryMessage endOfDaySummaryMessage = new EndOfDaySummaryMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.cfefutures.multicasttop.spin.v1_2_22.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            loginMessage.wrap(buffer, offset, end);
            return loginMessage;
        }
        if (messageType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 128L) {
            spinImageAvailableMessage.wrap(buffer, offset, end);
            return spinImageAvailableMessage;
        }
        if (messageType == 129L) {
            spinRequestMessage.wrap(buffer, offset, end);
            return spinRequestMessage;
        }
        if (messageType == 130L) {
            spinResponseMessage.wrap(buffer, offset, end);
            return spinResponseMessage;
        }
        if (messageType == 131L) {
            spinFinishedMessage.wrap(buffer, offset, end);
            return spinFinishedMessage;
        }
        if (messageType == 177L) {
            timeReferenceMessage.wrap(buffer, offset, end);
            return timeReferenceMessage;
        }
        if (messageType == 32L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 187L) {
            futuresInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return futuresInstrumentDefinitionMessage;
        }
        if (messageType == 250L) {
            futuresVarianceSymbolMappingMessage.wrap(buffer, offset, end);
            return futuresVarianceSymbolMappingMessage;
        }
        if (messageType == 190L) {
            priceLimitsMessage.wrap(buffer, offset, end);
            return priceLimitsMessage;
        }
        if (messageType == 178L) {
            marketSnapshotShortMessage.wrap(buffer, offset, end);
            return marketSnapshotShortMessage;
        }
        if (messageType == 179L) {
            marketSnapshotLongMessage.wrap(buffer, offset, end);
            return marketSnapshotLongMessage;
        }
        if (messageType == 185L) {
            settlementMessage.wrap(buffer, offset, end);
            return settlementMessage;
        }
        if (messageType == 186L) {
            endOfDaySummaryMessage.wrap(buffer, offset, end);
            return endOfDaySummaryMessage;
        }
        return null;
    }
}
