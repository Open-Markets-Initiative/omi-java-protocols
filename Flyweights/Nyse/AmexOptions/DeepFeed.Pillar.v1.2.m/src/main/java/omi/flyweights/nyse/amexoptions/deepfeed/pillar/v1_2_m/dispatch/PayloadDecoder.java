package omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.dispatch;

import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.ComplexSeriesIndexMappingMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.HeartbeatResponseMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.MessageUnavailableMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsAddOrderMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsAddOrderRefreshMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsCrossTradeMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsDeleteOrderMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsImbalanceMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsModifyOrderMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsNonDisplayedTradeMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsOrderExecutionMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsOutrightSeriesSummaryMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsReplaceOrderMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsSeriesRfqMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsStatusMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OptionsTradeCancelMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.OutrightSeriesIndexMappingMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.RefreshRequestMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.RequestResponseMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.RetransmissionRequestMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.SecurityStatusMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.SourceTimeReferenceMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.SymbolClearMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.SymbolIndexMappingMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application.SymbolIndexMappingRequestMessage;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceNumberResetMessage sequenceNumberResetMessage = new SequenceNumberResetMessage();

    private final SourceTimeReferenceMessage sourceTimeReferenceMessage = new SourceTimeReferenceMessage();

    private final SymbolIndexMappingMessage symbolIndexMappingMessage = new SymbolIndexMappingMessage();

    private final SymbolClearMessage symbolClearMessage = new SymbolClearMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final OutrightSeriesIndexMappingMessage outrightSeriesIndexMappingMessage = new OutrightSeriesIndexMappingMessage();

    private final OptionsStatusMessage optionsStatusMessage = new OptionsStatusMessage();

    private final ComplexSeriesIndexMappingMessage complexSeriesIndexMappingMessage = new ComplexSeriesIndexMappingMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RefreshRequestMessage refreshRequestMessage = new RefreshRequestMessage();

    private final SymbolIndexMappingRequestMessage symbolIndexMappingRequestMessage = new SymbolIndexMappingRequestMessage();

    private final MessageUnavailableMessage messageUnavailableMessage = new MessageUnavailableMessage();

    private final RequestResponseMessage requestResponseMessage = new RequestResponseMessage();

    private final HeartbeatResponseMessage heartbeatResponseMessage = new HeartbeatResponseMessage();

    private final OptionsAddOrderMessage optionsAddOrderMessage = new OptionsAddOrderMessage();

    private final OptionsModifyOrderMessage optionsModifyOrderMessage = new OptionsModifyOrderMessage();

    private final OptionsDeleteOrderMessage optionsDeleteOrderMessage = new OptionsDeleteOrderMessage();

    private final OptionsOrderExecutionMessage optionsOrderExecutionMessage = new OptionsOrderExecutionMessage();

    private final OptionsReplaceOrderMessage optionsReplaceOrderMessage = new OptionsReplaceOrderMessage();

    private final OptionsImbalanceMessage optionsImbalanceMessage = new OptionsImbalanceMessage();

    private final OptionsAddOrderRefreshMessage optionsAddOrderRefreshMessage = new OptionsAddOrderRefreshMessage();

    private final OptionsSeriesRfqMessage optionsSeriesRfqMessage = new OptionsSeriesRfqMessage();

    private final OptionsNonDisplayedTradeMessage optionsNonDisplayedTradeMessage = new OptionsNonDisplayedTradeMessage();

    private final OptionsCrossTradeMessage optionsCrossTradeMessage = new OptionsCrossTradeMessage();

    private final OptionsTradeCancelMessage optionsTradeCancelMessage = new OptionsTradeCancelMessage();

    private final OptionsOutrightSeriesSummaryMessage optionsOutrightSeriesSummaryMessage = new OptionsOutrightSeriesSummaryMessage();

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
     * @throws omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            sequenceNumberResetMessage.wrap(buffer, offset, end);
            return sequenceNumberResetMessage;
        }
        if (messageType == 2L) {
            sourceTimeReferenceMessage.wrap(buffer, offset, end);
            return sourceTimeReferenceMessage;
        }
        if (messageType == 3L) {
            symbolIndexMappingMessage.wrap(buffer, offset, end);
            return symbolIndexMappingMessage;
        }
        if (messageType == 32L) {
            symbolClearMessage.wrap(buffer, offset, end);
            return symbolClearMessage;
        }
        if (messageType == 34L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (messageType == 50L) {
            outrightSeriesIndexMappingMessage.wrap(buffer, offset, end);
            return outrightSeriesIndexMappingMessage;
        }
        if (messageType == 51L) {
            optionsStatusMessage.wrap(buffer, offset, end);
            return optionsStatusMessage;
        }
        if (messageType == 60L) {
            complexSeriesIndexMappingMessage.wrap(buffer, offset, end);
            return complexSeriesIndexMappingMessage;
        }
        if (messageType == 10L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (messageType == 15L) {
            refreshRequestMessage.wrap(buffer, offset, end);
            return refreshRequestMessage;
        }
        if (messageType == 13L) {
            symbolIndexMappingRequestMessage.wrap(buffer, offset, end);
            return symbolIndexMappingRequestMessage;
        }
        if (messageType == 31L) {
            messageUnavailableMessage.wrap(buffer, offset, end);
            return messageUnavailableMessage;
        }
        if (messageType == 11L) {
            requestResponseMessage.wrap(buffer, offset, end);
            return requestResponseMessage;
        }
        if (messageType == 12L) {
            heartbeatResponseMessage.wrap(buffer, offset, end);
            return heartbeatResponseMessage;
        }
        if (messageType == 300L) {
            optionsAddOrderMessage.wrap(buffer, offset, end);
            return optionsAddOrderMessage;
        }
        if (messageType == 301L) {
            optionsModifyOrderMessage.wrap(buffer, offset, end);
            return optionsModifyOrderMessage;
        }
        if (messageType == 302L) {
            optionsDeleteOrderMessage.wrap(buffer, offset, end);
            return optionsDeleteOrderMessage;
        }
        if (messageType == 303L) {
            optionsOrderExecutionMessage.wrap(buffer, offset, end);
            return optionsOrderExecutionMessage;
        }
        if (messageType == 304L) {
            optionsReplaceOrderMessage.wrap(buffer, offset, end);
            return optionsReplaceOrderMessage;
        }
        if (messageType == 305L) {
            optionsImbalanceMessage.wrap(buffer, offset, end);
            return optionsImbalanceMessage;
        }
        if (messageType == 306L) {
            optionsAddOrderRefreshMessage.wrap(buffer, offset, end);
            return optionsAddOrderRefreshMessage;
        }
        if (messageType == 307L) {
            optionsSeriesRfqMessage.wrap(buffer, offset, end);
            return optionsSeriesRfqMessage;
        }
        if (messageType == 310L) {
            optionsNonDisplayedTradeMessage.wrap(buffer, offset, end);
            return optionsNonDisplayedTradeMessage;
        }
        if (messageType == 311L) {
            optionsCrossTradeMessage.wrap(buffer, offset, end);
            return optionsCrossTradeMessage;
        }
        if (messageType == 312L) {
            optionsTradeCancelMessage.wrap(buffer, offset, end);
            return optionsTradeCancelMessage;
        }
        if (messageType == 323L) {
            optionsOutrightSeriesSummaryMessage.wrap(buffer, offset, end);
            return optionsOutrightSeriesSummaryMessage;
        }
        return null;
    }
}
