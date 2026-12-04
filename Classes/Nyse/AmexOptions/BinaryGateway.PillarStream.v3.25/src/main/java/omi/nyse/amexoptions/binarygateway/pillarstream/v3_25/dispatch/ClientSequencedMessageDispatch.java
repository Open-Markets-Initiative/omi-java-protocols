package omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.dispatch;

import java.util.Optional;
import java.util.OptionalLong;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.BulkCancelRequestType223Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.BulkCancelRequestType224Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.NewBulkQuoteType243Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.NewBulkQuoteType259Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.NewComplexSeriesRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.NewOrderCrossMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.NewOrderMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.OrderCancelRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.OrderModifyRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.RiskActionRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.RiskLimitUpdateRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.SequencedFillerMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application.SessionConfigurationRequestMessage;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Message;

/**
 * Selects the message a Client Sequenced Message branch holds by its Seq Msg Type.
 */
public final class ClientSequencedMessageDispatch {

    private ClientSequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Seq Msg Type selects, given none of the values outside it that its rules read.
     *
     * @param seqMsgType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long seqMsgType, byte[] data, int offset, int end) {
        return decode(seqMsgType, OptionalLong.empty(), data, offset, end);
    }

    /**
     * Decodes the message a Seq Msg Type selects.
     *
     * @param seqMsgType the value read ahead of the message
     * @param seqMsgLengthInput the SeqMsgLength outside the message, where its reader has it
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long seqMsgType, OptionalLong seqMsgLengthInput, byte[] data, int offset, int end) {
        Message message;
        if (seqMsgType == 544L) {
            message = new SessionConfigurationRequestMessage();
        } else if (seqMsgType == 642L) {
            message = new SequencedFillerMessage();
        } else if (seqMsgType == 584L) {
            message = new NewOrderMessage();
        } else if (seqMsgType == 592L) {
            message = new OrderCancelRequestMessage();
        } else if (seqMsgType == 593L) {
            message = new OrderModifyRequestMessage();
        } else if (seqMsgType == 579L) {
            message = new NewBulkQuoteType243Message();
        } else if (seqMsgType == 601L) {
            message = new NewBulkQuoteType259Message();
        } else if (seqMsgType == 546L) {
            message = new NewOrderCrossMessage();
        } else if (seqMsgType == 547L) {
            message = new BulkCancelRequestType223Message();
        } else if (seqMsgType == 548L) {
            message = new BulkCancelRequestType224Message();
        } else if (seqMsgType == 816L) {
            message = new RiskLimitUpdateRequestMessage();
        } else if (seqMsgType == 817L) {
            message = new RiskActionRequestMessage();
        } else if (seqMsgType == 855L) {
            message = new NewComplexSeriesRequestMessage();
        } else {
            return Optional.empty();
        }

        if (message instanceof NewOrderMessage selected && seqMsgLengthInput.isPresent()) {
            selected.seqMsgLengthInput(seqMsgLengthInput.getAsLong());
        }
        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
