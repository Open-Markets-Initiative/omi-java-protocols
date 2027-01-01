package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.dispatch;

import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOnRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.GatewayRouterRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.LogonRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.MessageDownloadRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderEntryRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.SecureBoxRegistrationRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseRequestMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientRegistrationPacketClientMessagePayloadDecoder {

    private final LogonRequestMessage logonRequestMessage = new LogonRequestMessage();

    private final UpdateLocalDatabaseRequestMessage updateLocalDatabaseRequestMessage = new UpdateLocalDatabaseRequestMessage();

    private final MessageDownloadRequestMessage messageDownloadRequestMessage = new MessageDownloadRequestMessage();

    private final OrderEntryRequestMessage orderEntryRequestMessage = new OrderEntryRequestMessage();

    private final OrderModificationRequestMessage orderModificationRequestMessage = new OrderModificationRequestMessage();

    private final OrderCancellationRequestMessage orderCancellationRequestMessage = new OrderCancellationRequestMessage();

    private final TradeCancellationRequestMessage tradeCancellationRequestMessage = new TradeCancellationRequestMessage();

    private final TradeModificationRequestMessage tradeModificationRequestMessage = new TradeModificationRequestMessage();

    private final GatewayRouterRequestMessage gatewayRouterRequestMessage = new GatewayRouterRequestMessage();

    private final SecureBoxRegistrationRequestMessage secureBoxRegistrationRequestMessage = new SecureBoxRegistrationRequestMessage();

    private final BoxSignOnRequestMessage boxSignOnRequestMessage = new BoxSignOnRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientRegistrationPacketClientMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 2300L) {
            logonRequestMessage.wrap(buffer, offset, end);
            return logonRequestMessage;
        }
        if (transactionCode == 7300L) {
            updateLocalDatabaseRequestMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseRequestMessage;
        }
        if (transactionCode == 7000L) {
            messageDownloadRequestMessage.wrap(buffer, offset, end);
            return messageDownloadRequestMessage;
        }
        if (transactionCode == 2000L) {
            orderEntryRequestMessage.wrap(buffer, offset, end);
            return orderEntryRequestMessage;
        }
        if (transactionCode == 2040L) {
            orderModificationRequestMessage.wrap(buffer, offset, end);
            return orderModificationRequestMessage;
        }
        if (transactionCode == 2070L) {
            orderCancellationRequestMessage.wrap(buffer, offset, end);
            return orderCancellationRequestMessage;
        }
        if (transactionCode == 5440L) {
            tradeCancellationRequestMessage.wrap(buffer, offset, end);
            return tradeCancellationRequestMessage;
        }
        if (transactionCode == 5445L) {
            tradeModificationRequestMessage.wrap(buffer, offset, end);
            return tradeModificationRequestMessage;
        }
        if (transactionCode == 2400L) {
            gatewayRouterRequestMessage.wrap(buffer, offset, end);
            return gatewayRouterRequestMessage;
        }
        if (transactionCode == 23008L) {
            secureBoxRegistrationRequestMessage.wrap(buffer, offset, end);
            return secureBoxRegistrationRequestMessage;
        }
        if (transactionCode == 23000L) {
            boxSignOnRequestMessage.wrap(buffer, offset, end);
            return boxSignOnRequestMessage;
        }
        return null;
    }
}
