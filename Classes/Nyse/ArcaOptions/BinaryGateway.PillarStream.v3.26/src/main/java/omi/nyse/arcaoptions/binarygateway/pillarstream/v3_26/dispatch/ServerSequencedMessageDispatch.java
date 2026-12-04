package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.dispatch;

import java.util.Optional;
import java.util.OptionalLong;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.ApplicationLayerRejectMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.BulkQuoteAcknowledgmentMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.BulkQuoteAcknowledgmentWithDetailsMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.ComplexSeriesRequestAcknowledgementMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.ExecutionReportMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.MinimumPriceVariantClassReferenceDataMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.MinimumPriceVariantLevelReferenceDataMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.MpidConfigurationMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.OptionsMarketMakerSymbolAppointmentReferenceDataMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.OrderAndCancelReplaceAcknowledgementMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.OrderPriorityUpdateAcknowledgmentMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.RiskControlAcknowledgementMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.RiskControlAlertMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.SeriesReferenceDataMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.SessionConfigurationAcknowledgementMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.TradeBustCorrectMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.messages.application.UnderlyingSymbolReferenceDataMessage;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.types.Message;

/**
 * Selects the message a Server Sequenced Message branch holds by its Seq Msg Type.
 */
public final class ServerSequencedMessageDispatch {

    private ServerSequencedMessageDispatch() {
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
        if (seqMsgType == 563L) {
            message = new UnderlyingSymbolReferenceDataMessage();
        } else if (seqMsgType == 564L) {
            message = new SeriesReferenceDataMessage();
        } else if (seqMsgType == 560L) {
            message = new MinimumPriceVariantClassReferenceDataMessage();
        } else if (seqMsgType == 561L) {
            message = new MinimumPriceVariantLevelReferenceDataMessage();
        } else if (seqMsgType == 626L) {
            message = new MpidConfigurationMessage();
        } else if (seqMsgType == 2099L) {
            message = new OptionsMarketMakerSymbolAppointmentReferenceDataMessage();
        } else if (seqMsgType == 545L) {
            message = new SessionConfigurationAcknowledgementMessage();
        } else if (seqMsgType == 617L) {
            message = new OrderAndCancelReplaceAcknowledgementMessage();
        } else if (seqMsgType == 660L) {
            message = new BulkQuoteAcknowledgmentMessage();
        } else if (seqMsgType == 776L) {
            message = new BulkQuoteAcknowledgmentWithDetailsMessage();
        } else if (seqMsgType == 632L) {
            message = new OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage();
        } else if (seqMsgType == 616L) {
            message = new OrderPriorityUpdateAcknowledgmentMessage();
        } else if (seqMsgType == 661L) {
            message = new ExecutionReportMessage();
        } else if (seqMsgType == 659L) {
            message = new TradeBustCorrectMessage();
        } else if (seqMsgType == 615L) {
            message = new ApplicationLayerRejectMessage();
        } else if (seqMsgType == 818L) {
            message = new RiskControlAcknowledgementMessage();
        } else if (seqMsgType == 819L) {
            message = new RiskControlAlertMessage();
        } else if (seqMsgType == 856L) {
            message = new ComplexSeriesRequestAcknowledgementMessage();
        } else {
            return Optional.empty();
        }

        if (message instanceof OrderAndCancelReplaceAcknowledgementMessage selected && seqMsgLengthInput.isPresent()) {
            selected.seqMsgLengthInput(seqMsgLengthInput.getAsLong());
        }
        if (message instanceof ExecutionReportMessage selected && seqMsgLengthInput.isPresent()) {
            selected.seqMsgLengthInput(seqMsgLengthInput.getAsLong());
        }
        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
