package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.dispatch;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application.BulkCancelRequestType223Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application.BulkCancelRequestType224Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application.OrderCancelRequestMessage;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application.OrderModifyRequestMessage;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application.RiskActionRequestMessage;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application.RiskLimitUpdateRequestMessage;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application.SessionConfigurationRequestMessage;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Sequenced Message selects by Seq Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientSequencedMessageDecoder {

    private final SessionConfigurationRequestMessage sessionConfigurationRequestMessage = new SessionConfigurationRequestMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final OrderModifyRequestMessage orderModifyRequestMessage = new OrderModifyRequestMessage();

    private final BulkCancelRequestType223Message bulkCancelRequestType223Message = new BulkCancelRequestType223Message();

    private final BulkCancelRequestType224Message bulkCancelRequestType224Message = new BulkCancelRequestType224Message();

    private final RiskLimitUpdateRequestMessage riskLimitUpdateRequestMessage = new RiskLimitUpdateRequestMessage();

    private final RiskActionRequestMessage riskActionRequestMessage = new RiskActionRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientSequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param seqMsgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long seqMsgType, DirectBuffer buffer, int offset, int end) {
        if (seqMsgType == 544L) {
            sessionConfigurationRequestMessage.wrap(buffer, offset, end);
            return sessionConfigurationRequestMessage;
        }
        if (seqMsgType == 592L) {
            orderCancelRequestMessage.wrap(buffer, offset, end);
            return orderCancelRequestMessage;
        }
        if (seqMsgType == 593L) {
            orderModifyRequestMessage.wrap(buffer, offset, end);
            return orderModifyRequestMessage;
        }
        if (seqMsgType == 547L) {
            bulkCancelRequestType223Message.wrap(buffer, offset, end);
            return bulkCancelRequestType223Message;
        }
        if (seqMsgType == 548L) {
            bulkCancelRequestType224Message.wrap(buffer, offset, end);
            return bulkCancelRequestType224Message;
        }
        if (seqMsgType == 816L) {
            riskLimitUpdateRequestMessage.wrap(buffer, offset, end);
            return riskLimitUpdateRequestMessage;
        }
        if (seqMsgType == 817L) {
            riskActionRequestMessage.wrap(buffer, offset, end);
            return riskActionRequestMessage;
        }
        return null;
    }
}
