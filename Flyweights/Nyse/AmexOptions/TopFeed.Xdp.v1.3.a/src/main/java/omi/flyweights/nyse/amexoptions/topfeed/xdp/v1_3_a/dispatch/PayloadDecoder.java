package omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.dispatch;

import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.OutrightBoldRfqMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.OutrightCrossingRfqMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.OutrightImbalanceMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.OutrightQuoteMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.OutrightSeriesStatusMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.OutrightSummaryMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.OutrightTradeCancelMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.OutrightTradeCorrectionMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.OutrightTradeMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.RefreshOutrightImbalanceMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.RefreshOutrightQuoteMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.RefreshOutrightTradeMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.SeriesIndexMappingMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.StreamIdMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.UnderlyingIndexMappingMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application.UnderlyingStatusMessage;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final OutrightQuoteMessage outrightQuoteMessage = new OutrightQuoteMessage();

    private final OutrightTradeMessage outrightTradeMessage = new OutrightTradeMessage();

    private final OutrightTradeCancelMessage outrightTradeCancelMessage = new OutrightTradeCancelMessage();

    private final OutrightTradeCorrectionMessage outrightTradeCorrectionMessage = new OutrightTradeCorrectionMessage();

    private final OutrightImbalanceMessage outrightImbalanceMessage = new OutrightImbalanceMessage();

    private final OutrightCrossingRfqMessage outrightCrossingRfqMessage = new OutrightCrossingRfqMessage();

    private final OutrightBoldRfqMessage outrightBoldRfqMessage = new OutrightBoldRfqMessage();

    private final OutrightSummaryMessage outrightSummaryMessage = new OutrightSummaryMessage();

    private final UnderlyingStatusMessage underlyingStatusMessage = new UnderlyingStatusMessage();

    private final OutrightSeriesStatusMessage outrightSeriesStatusMessage = new OutrightSeriesStatusMessage();

    private final RefreshOutrightQuoteMessage refreshOutrightQuoteMessage = new RefreshOutrightQuoteMessage();

    private final RefreshOutrightTradeMessage refreshOutrightTradeMessage = new RefreshOutrightTradeMessage();

    private final RefreshOutrightImbalanceMessage refreshOutrightImbalanceMessage = new RefreshOutrightImbalanceMessage();

    private final UnderlyingIndexMappingMessage underlyingIndexMappingMessage = new UnderlyingIndexMappingMessage();

    private final SeriesIndexMappingMessage seriesIndexMappingMessage = new SeriesIndexMappingMessage();

    private final StreamIdMessage streamIdMessage = new StreamIdMessage();

    private final SequenceNumberResetMessage sequenceNumberResetMessage = new SequenceNumberResetMessage();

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
     * @throws omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 401L) {
            outrightQuoteMessage.wrap(buffer, offset, end);
            return outrightQuoteMessage;
        }
        if (messageType == 407L) {
            outrightTradeMessage.wrap(buffer, offset, end);
            return outrightTradeMessage;
        }
        if (messageType == 409L) {
            outrightTradeCancelMessage.wrap(buffer, offset, end);
            return outrightTradeCancelMessage;
        }
        if (messageType == 411L) {
            outrightTradeCorrectionMessage.wrap(buffer, offset, end);
            return outrightTradeCorrectionMessage;
        }
        if (messageType == 413L) {
            outrightImbalanceMessage.wrap(buffer, offset, end);
            return outrightImbalanceMessage;
        }
        if (messageType == 415L) {
            outrightCrossingRfqMessage.wrap(buffer, offset, end);
            return outrightCrossingRfqMessage;
        }
        if (messageType == 471L) {
            outrightBoldRfqMessage.wrap(buffer, offset, end);
            return outrightBoldRfqMessage;
        }
        if (messageType == 417L) {
            outrightSummaryMessage.wrap(buffer, offset, end);
            return outrightSummaryMessage;
        }
        if (messageType == 419L) {
            underlyingStatusMessage.wrap(buffer, offset, end);
            return underlyingStatusMessage;
        }
        if (messageType == 421L) {
            outrightSeriesStatusMessage.wrap(buffer, offset, end);
            return outrightSeriesStatusMessage;
        }
        if (messageType == 501L) {
            refreshOutrightQuoteMessage.wrap(buffer, offset, end);
            return refreshOutrightQuoteMessage;
        }
        if (messageType == 507L) {
            refreshOutrightTradeMessage.wrap(buffer, offset, end);
            return refreshOutrightTradeMessage;
        }
        if (messageType == 509L) {
            refreshOutrightImbalanceMessage.wrap(buffer, offset, end);
            return refreshOutrightImbalanceMessage;
        }
        if (messageType == 435L) {
            underlyingIndexMappingMessage.wrap(buffer, offset, end);
            return underlyingIndexMappingMessage;
        }
        if (messageType == 437L) {
            seriesIndexMappingMessage.wrap(buffer, offset, end);
            return seriesIndexMappingMessage;
        }
        if (messageType == 455L) {
            streamIdMessage.wrap(buffer, offset, end);
            return streamIdMessage;
        }
        if (messageType == 1L) {
            sequenceNumberResetMessage.wrap(buffer, offset, end);
            return sequenceNumberResetMessage;
        }
        return null;
    }
}
