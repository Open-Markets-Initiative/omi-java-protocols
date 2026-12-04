package omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.dispatch;

import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.messages.application.BoxSignOnRequestInMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.messages.application.ColUserStatusChangeInMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.messages.application.GrRequestMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.messages.application.ResetUserPasswordInMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.messages.application.SystemInformationInMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.messages.application.TradeCancelInMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.messages.application.TradeModInMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.messages.application.UserAddrUnlockInMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.messages.application.UserTrdModCxlStatusChgInMessage;
import omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientMessagePayloadDecoder {

    private final SystemInformationInMessage systemInformationInMessage = new SystemInformationInMessage();

    private final TradeCancelInMessage tradeCancelInMessage = new TradeCancelInMessage();

    private final TradeModInMessage tradeModInMessage = new TradeModInMessage();

    private final GrRequestMessage grRequestMessage = new GrRequestMessage();

    private final UserAddrUnlockInMessage userAddrUnlockInMessage = new UserAddrUnlockInMessage();

    private final ResetUserPasswordInMessage resetUserPasswordInMessage = new ResetUserPasswordInMessage();

    private final ColUserStatusChangeInMessage colUserStatusChangeInMessage = new ColUserStatusChangeInMessage();

    private final UserTrdModCxlStatusChgInMessage userTrdModCxlStatusChgInMessage = new UserTrdModCxlStatusChgInMessage();

    private final BoxSignOnRequestInMessage boxSignOnRequestInMessage = new BoxSignOnRequestInMessage();

    private final SecureBoxRegistrationRequestInMessage secureBoxRegistrationRequestInMessage = new SecureBoxRegistrationRequestInMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nse.nsecom.orderentry.nnf.v3_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 1600L) {
            systemInformationInMessage.wrap(buffer, offset, end);
            return systemInformationInMessage;
        }
        if (transactionCode == 5440L) {
            tradeCancelInMessage.wrap(buffer, offset, end);
            return tradeCancelInMessage;
        }
        if (transactionCode == 5445L) {
            tradeModInMessage.wrap(buffer, offset, end);
            return tradeModInMessage;
        }
        if (transactionCode == 2400L) {
            grRequestMessage.wrap(buffer, offset, end);
            return grRequestMessage;
        }
        if (transactionCode == 5427L) {
            userAddrUnlockInMessage.wrap(buffer, offset, end);
            return userAddrUnlockInMessage;
        }
        if (transactionCode == 5740L) {
            resetUserPasswordInMessage.wrap(buffer, offset, end);
            return resetUserPasswordInMessage;
        }
        if (transactionCode == 5744L) {
            colUserStatusChangeInMessage.wrap(buffer, offset, end);
            return colUserStatusChangeInMessage;
        }
        if (transactionCode == 5738L) {
            userTrdModCxlStatusChgInMessage.wrap(buffer, offset, end);
            return userTrdModCxlStatusChgInMessage;
        }
        if (transactionCode == 23000L) {
            boxSignOnRequestInMessage.wrap(buffer, offset, end);
            return boxSignOnRequestInMessage;
        }
        if (transactionCode == 23008L) {
            secureBoxRegistrationRequestInMessage.wrap(buffer, offset, end);
            return secureBoxRegistrationRequestInMessage;
        }
        return null;
    }
}
