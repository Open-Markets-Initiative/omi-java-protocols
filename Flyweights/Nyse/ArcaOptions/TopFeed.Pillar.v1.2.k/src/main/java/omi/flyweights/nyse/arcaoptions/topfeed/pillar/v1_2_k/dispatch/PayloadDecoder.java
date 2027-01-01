package omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.dispatch;

import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.ComplexSeriesIndexMappingMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.HeartbeatResponseMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.MessageUnavailableMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.OptionsImbalanceMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.OptionsQuoteMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.OptionsStatusMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.OptionsTradeCancelMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.OptionsTradeCorrectionMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.OptionsTradeMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.OutrightSeriesIndexMappingMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.OutrightSeriesSummaryMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.RefreshRequestMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.RequestResponseMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.RetransmissionRequestMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.SecurityStatusMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.SeriesRfqMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.SourceTimeReferenceMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.SymbolClearMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.SymbolIndexMappingMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.messages.application.SymbolIndexMappingRequestMessage;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.types.Message;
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

    private final OptionsQuoteMessage optionsQuoteMessage = new OptionsQuoteMessage();

    private final OptionsTradeMessage optionsTradeMessage = new OptionsTradeMessage();

    private final OptionsTradeCancelMessage optionsTradeCancelMessage = new OptionsTradeCancelMessage();

    private final OptionsTradeCorrectionMessage optionsTradeCorrectionMessage = new OptionsTradeCorrectionMessage();

    private final OptionsImbalanceMessage optionsImbalanceMessage = new OptionsImbalanceMessage();

    private final SeriesRfqMessage seriesRfqMessage = new SeriesRfqMessage();

    private final OutrightSeriesSummaryMessage outrightSeriesSummaryMessage = new OutrightSeriesSummaryMessage();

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
     * @throws omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 340L) {
            optionsQuoteMessage.wrap(buffer, offset, end);
            return optionsQuoteMessage;
        }
        if (messageType == 320L) {
            optionsTradeMessage.wrap(buffer, offset, end);
            return optionsTradeMessage;
        }
        if (messageType == 321L) {
            optionsTradeCancelMessage.wrap(buffer, offset, end);
            return optionsTradeCancelMessage;
        }
        if (messageType == 322L) {
            optionsTradeCorrectionMessage.wrap(buffer, offset, end);
            return optionsTradeCorrectionMessage;
        }
        if (messageType == 305L) {
            optionsImbalanceMessage.wrap(buffer, offset, end);
            return optionsImbalanceMessage;
        }
        if (messageType == 307L) {
            seriesRfqMessage.wrap(buffer, offset, end);
            return seriesRfqMessage;
        }
        if (messageType == 323L) {
            outrightSeriesSummaryMessage.wrap(buffer, offset, end);
            return outrightSeriesSummaryMessage;
        }
        return null;
    }
}
