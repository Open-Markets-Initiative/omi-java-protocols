package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.dispatch;

import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.MdFullRefresh;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.MdIncrementalRefresh;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.MdIncrementalRefreshTrades;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.MdStatistic;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.SecurityDefinition;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final MdFullRefresh mdFullRefresh = new MdFullRefresh();

    private final MdIncrementalRefresh mdIncrementalRefresh = new MdIncrementalRefresh();

    private final MdIncrementalRefreshTrades mdIncrementalRefreshTrades = new MdIncrementalRefreshTrades();

    private final SecurityDefinition securityDefinition = new SecurityDefinition();

    private final MdStatistic mdStatistic = new MdStatistic();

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
     * @throws omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 20L) {
            mdFullRefresh.wrap(buffer, offset, end);
            return mdFullRefresh;
        }
        if (templateId == 21L) {
            mdIncrementalRefresh.wrap(buffer, offset, end);
            return mdIncrementalRefresh;
        }
        if (templateId == 111L) {
            mdIncrementalRefreshTrades.wrap(buffer, offset, end);
            return mdIncrementalRefreshTrades;
        }
        if (templateId == 18L) {
            securityDefinition.wrap(buffer, offset, end);
            return securityDefinition;
        }
        if (templateId == 30L) {
            mdStatistic.wrap(buffer, offset, end);
            return mdStatistic;
        }
        return null;
    }
}
