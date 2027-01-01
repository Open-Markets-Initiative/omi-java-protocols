package omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.dispatch;

import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.messages.application.InstrumentDirectoryMessage;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.messages.application.InstrumentStatusMessage;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.messages.application.MifidIiTradeCrossMessage;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.messages.application.MifidIiTradeMessage;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.messages.application.SystemEventMessage;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.types.Message;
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

    private final MifidIiTradeMessage mifidIiTradeMessage = new MifidIiTradeMessage();

    private final MifidIiTradeCrossMessage mifidIiTradeCrossMessage = new MifidIiTradeCrossMessage();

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
     * @throws omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 81L) {
            mifidIiTradeMessage.wrap(buffer, offset, end);
            return mifidIiTradeMessage;
        }
        if (messageType == 86L) {
            mifidIiTradeCrossMessage.wrap(buffer, offset, end);
            return mifidIiTradeCrossMessage;
        }
        return null;
    }
}
