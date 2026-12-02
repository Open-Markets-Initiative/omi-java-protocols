package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.dispatch;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcClearBookMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcDeclarationNewMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcMarketStatusChangeMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcPriceUpdateMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcShortDeclarationCancelMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcShortDeclarationFillMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcShortDeclarationRejectMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcShortTradeCancellationMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcShortTradeDeclarationCancellationMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcTradeBustDeclarationMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application.DcafqrfeMessage;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final DcMarketStatusChangeMessage dcMarketStatusChangeMessage = new DcMarketStatusChangeMessage();

    private final DcPriceUpdateMessage dcPriceUpdateMessage = new DcPriceUpdateMessage();

    private final DcShortTradeCancellationMessage dcShortTradeCancellationMessage = new DcShortTradeCancellationMessage();

    private final DcafqrfeMessage dcafqrfeMessage = new DcafqrfeMessage();

    private final DcDeclarationNewMessage dcDeclarationNewMessage = new DcDeclarationNewMessage();

    private final DcShortDeclarationRejectMessage dcShortDeclarationRejectMessage = new DcShortDeclarationRejectMessage();

    private final DcShortDeclarationCancelMessage dcShortDeclarationCancelMessage = new DcShortDeclarationCancelMessage();

    private final DcShortTradeDeclarationCancellationMessage dcShortTradeDeclarationCancellationMessage = new DcShortTradeDeclarationCancellationMessage();

    private final DcTradeBustDeclarationMessage dcTradeBustDeclarationMessage = new DcTradeBustDeclarationMessage();

    private final DcShortDeclarationFillMessage dcShortDeclarationFillMessage = new DcShortDeclarationFillMessage();

    private final DcClearBookMessage dcClearBookMessage = new DcClearBookMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 16001L) {
            dcMarketStatusChangeMessage.wrap(buffer, offset, end);
            return dcMarketStatusChangeMessage;
        }
        if (templateId == 16003L) {
            dcPriceUpdateMessage.wrap(buffer, offset, end);
            return dcPriceUpdateMessage;
        }
        if (templateId == 16016L) {
            dcShortTradeCancellationMessage.wrap(buffer, offset, end);
            return dcShortTradeCancellationMessage;
        }
        if (templateId == 16051L) {
            dcafqrfeMessage.wrap(buffer, offset, end);
            return dcafqrfeMessage;
        }
        if (templateId == 16052L) {
            dcDeclarationNewMessage.wrap(buffer, offset, end);
            return dcDeclarationNewMessage;
        }
        if (templateId == 16053L) {
            dcShortDeclarationRejectMessage.wrap(buffer, offset, end);
            return dcShortDeclarationRejectMessage;
        }
        if (templateId == 16054L) {
            dcShortDeclarationCancelMessage.wrap(buffer, offset, end);
            return dcShortDeclarationCancelMessage;
        }
        if (templateId == 16056L) {
            dcShortTradeDeclarationCancellationMessage.wrap(buffer, offset, end);
            return dcShortTradeDeclarationCancellationMessage;
        }
        if (templateId == 16057L) {
            dcTradeBustDeclarationMessage.wrap(buffer, offset, end);
            return dcTradeBustDeclarationMessage;
        }
        if (templateId == 16059L) {
            dcShortDeclarationFillMessage.wrap(buffer, offset, end);
            return dcShortDeclarationFillMessage;
        }
        if (templateId == 16061L) {
            dcClearBookMessage.wrap(buffer, offset, end);
            return dcClearBookMessage;
        }
        return null;
    }
}
