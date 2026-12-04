package omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.dispatch;

import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOffMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOnResponseMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.ControlMessageToTraderMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.ErrorResponseMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.GatewayRouterResponseMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.PartialSystemInformationResponseMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.SystemInformationResponseMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationErrorMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationRequestedResponseMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationRequestedResponseMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerRegistrationPacketServerMessagePayloadDecoder {

    private final SystemInformationResponseMessage systemInformationResponseMessage = new SystemInformationResponseMessage();

    private final PartialSystemInformationResponseMessage partialSystemInformationResponseMessage = new PartialSystemInformationResponseMessage();

    private final UpdateLocalDatabaseHeaderMessage updateLocalDatabaseHeaderMessage = new UpdateLocalDatabaseHeaderMessage();

    private final UpdateLocalDatabaseTrailerMessage updateLocalDatabaseTrailerMessage = new UpdateLocalDatabaseTrailerMessage();

    private final TradeCancellationRequestedResponseMessage tradeCancellationRequestedResponseMessage = new TradeCancellationRequestedResponseMessage();

    private final TradeCancellationErrorMessage tradeCancellationErrorMessage = new TradeCancellationErrorMessage();

    private final TradeModificationRequestedResponseMessage tradeModificationRequestedResponseMessage = new TradeModificationRequestedResponseMessage();

    private final ControlMessageToTraderMessage controlMessageToTraderMessage = new ControlMessageToTraderMessage();

    private final ErrorResponseMessage errorResponseMessage = new ErrorResponseMessage();

    private final GatewayRouterResponseMessage gatewayRouterResponseMessage = new GatewayRouterResponseMessage();

    private final BoxSignOnResponseMessage boxSignOnResponseMessage = new BoxSignOnResponseMessage();

    private final BoxSignOffMessage boxSignOffMessage = new BoxSignOffMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerRegistrationPacketServerMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 1601L) {
            systemInformationResponseMessage.wrap(buffer, offset, end);
            return systemInformationResponseMessage;
        }
        if (transactionCode == 7321L) {
            partialSystemInformationResponseMessage.wrap(buffer, offset, end);
            return partialSystemInformationResponseMessage;
        }
        if (transactionCode == 7307L) {
            updateLocalDatabaseHeaderMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseHeaderMessage;
        }
        if (transactionCode == 7308L) {
            updateLocalDatabaseTrailerMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseTrailerMessage;
        }
        if (transactionCode == 5441L) {
            tradeCancellationRequestedResponseMessage.wrap(buffer, offset, end);
            return tradeCancellationRequestedResponseMessage;
        }
        if (transactionCode == 2223L) {
            tradeCancellationErrorMessage.wrap(buffer, offset, end);
            return tradeCancellationErrorMessage;
        }
        if (transactionCode == 5446L) {
            tradeModificationRequestedResponseMessage.wrap(buffer, offset, end);
            return tradeModificationRequestedResponseMessage;
        }
        if (transactionCode == 5295L) {
            controlMessageToTraderMessage.wrap(buffer, offset, end);
            return controlMessageToTraderMessage;
        }
        if (transactionCode == 2302L) {
            errorResponseMessage.wrap(buffer, offset, end);
            return errorResponseMessage;
        }
        if (transactionCode == 2401L) {
            gatewayRouterResponseMessage.wrap(buffer, offset, end);
            return gatewayRouterResponseMessage;
        }
        if (transactionCode == 23001L) {
            boxSignOnResponseMessage.wrap(buffer, offset, end);
            return boxSignOnResponseMessage;
        }
        if (transactionCode == 20322L) {
            boxSignOffMessage.wrap(buffer, offset, end);
            return boxSignOffMessage;
        }
        return null;
    }
}
