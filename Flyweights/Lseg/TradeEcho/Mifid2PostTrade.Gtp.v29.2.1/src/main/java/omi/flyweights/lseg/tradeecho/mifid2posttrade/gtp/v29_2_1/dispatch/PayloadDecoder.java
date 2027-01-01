package omi.flyweights.lseg.tradeecho.mifid2posttrade.gtp.v29_2_1.dispatch;

import omi.flyweights.lseg.tradeecho.mifid2posttrade.gtp.v29_2_1.messages.application.InstrumentDirectoryMessage;
import omi.flyweights.lseg.tradeecho.mifid2posttrade.gtp.v29_2_1.messages.application.InstrumentStatusMessage;
import omi.flyweights.lseg.tradeecho.mifid2posttrade.gtp.v29_2_1.messages.application.MifidIiTradeReportMessage;
import omi.flyweights.lseg.tradeecho.mifid2posttrade.gtp.v29_2_1.messages.application.StatisticsMessage;
import omi.flyweights.lseg.tradeecho.mifid2posttrade.gtp.v29_2_1.messages.application.SystemEventMessage;
import omi.flyweights.lseg.tradeecho.mifid2posttrade.gtp.v29_2_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final InstrumentDirectoryMessage instrumentDirectoryMessage = new InstrumentDirectoryMessage();

    private final InstrumentStatusMessage instrumentStatusMessage = new InstrumentStatusMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

    private final MifidIiTradeReportMessage mifidIiTradeReportMessage = new MifidIiTradeReportMessage();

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
     * @throws omi.flyweights.lseg.tradeecho.mifid2posttrade.gtp.v29_2_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 83L) {
            systemEventMessage.wrap(buffer, offset, end);
            return systemEventMessage;
        }
        if (messageType == 112L) {
            instrumentDirectoryMessage.wrap(buffer, offset, end);
            return instrumentDirectoryMessage;
        }
        if (messageType == 72L) {
            instrumentStatusMessage.wrap(buffer, offset, end);
            return instrumentStatusMessage;
        }
        if (messageType == 119L) {
            statisticsMessage.wrap(buffer, offset, end);
            return statisticsMessage;
        }
        if (messageType == 84L) {
            mifidIiTradeReportMessage.wrap(buffer, offset, end);
            return mifidIiTradeReportMessage;
        }
        return null;
    }
}
