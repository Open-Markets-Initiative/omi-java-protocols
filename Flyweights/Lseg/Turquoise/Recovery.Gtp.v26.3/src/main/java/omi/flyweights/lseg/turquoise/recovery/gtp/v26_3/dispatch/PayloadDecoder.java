package omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.dispatch;

import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.AddOrderIncrementalMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.InstrumentDirectoryExtendedMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.InstrumentStatusMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.MifidIiOrderBookUpdateMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.MifidIiTradeCrossMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.MifidIiTradeMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.OrderBookClearMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.StatisticsSnapshotMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.SystemEventMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.TopOfBookMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.TradeCrossMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application.TradeMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.session.LoginRequestMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.session.LoginResponseMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.session.RecoveryRequestMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.session.RecoveryResponseMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.session.ReplayAndRecoveryCompleteMessage;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final RecoveryRequestMessage recoveryRequestMessage = new RecoveryRequestMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final RecoveryResponseMessage recoveryResponseMessage = new RecoveryResponseMessage();

    private final ReplayAndRecoveryCompleteMessage replayAndRecoveryCompleteMessage = new ReplayAndRecoveryCompleteMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final InstrumentDirectoryExtendedMessage instrumentDirectoryExtendedMessage = new InstrumentDirectoryExtendedMessage();

    private final InstrumentStatusMessage instrumentStatusMessage = new InstrumentStatusMessage();

    private final AddOrderIncrementalMessage addOrderIncrementalMessage = new AddOrderIncrementalMessage();

    private final TopOfBookMessage topOfBookMessage = new TopOfBookMessage();

    private final OrderBookClearMessage orderBookClearMessage = new OrderBookClearMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeCrossMessage tradeCrossMessage = new TradeCrossMessage();

    private final StatisticsSnapshotMessage statisticsSnapshotMessage = new StatisticsSnapshotMessage();

    private final MifidIiTradeMessage mifidIiTradeMessage = new MifidIiTradeMessage();

    private final MifidIiTradeCrossMessage mifidIiTradeCrossMessage = new MifidIiTradeCrossMessage();

    private final MifidIiOrderBookUpdateMessage mifidIiOrderBookUpdateMessage = new MifidIiOrderBookUpdateMessage();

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
     * @throws omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (messageType == 129L) {
            recoveryRequestMessage.wrap(buffer, offset, end);
            return recoveryRequestMessage;
        }
        if (messageType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 130L) {
            recoveryResponseMessage.wrap(buffer, offset, end);
            return recoveryResponseMessage;
        }
        if (messageType == 131L) {
            replayAndRecoveryCompleteMessage.wrap(buffer, offset, end);
            return replayAndRecoveryCompleteMessage;
        }
        if (messageType == 83L) {
            systemEventMessage.wrap(buffer, offset, end);
            return systemEventMessage;
        }
        if (messageType == 82L) {
            instrumentDirectoryExtendedMessage.wrap(buffer, offset, end);
            return instrumentDirectoryExtendedMessage;
        }
        if (messageType == 72L) {
            instrumentStatusMessage.wrap(buffer, offset, end);
            return instrumentStatusMessage;
        }
        if (messageType == 70L) {
            addOrderIncrementalMessage.wrap(buffer, offset, end);
            return addOrderIncrementalMessage;
        }
        if (messageType == 105L) {
            topOfBookMessage.wrap(buffer, offset, end);
            return topOfBookMessage;
        }
        if (messageType == 121L) {
            orderBookClearMessage.wrap(buffer, offset, end);
            return orderBookClearMessage;
        }
        if (messageType == 80L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 113L) {
            tradeCrossMessage.wrap(buffer, offset, end);
            return tradeCrossMessage;
        }
        if (messageType == 107L) {
            statisticsSnapshotMessage.wrap(buffer, offset, end);
            return statisticsSnapshotMessage;
        }
        if (messageType == 81L) {
            mifidIiTradeMessage.wrap(buffer, offset, end);
            return mifidIiTradeMessage;
        }
        if (messageType == 86L) {
            mifidIiTradeCrossMessage.wrap(buffer, offset, end);
            return mifidIiTradeCrossMessage;
        }
        if (messageType == 98L) {
            mifidIiOrderBookUpdateMessage.wrap(buffer, offset, end);
            return mifidIiOrderBookUpdateMessage;
        }
        return null;
    }
}
