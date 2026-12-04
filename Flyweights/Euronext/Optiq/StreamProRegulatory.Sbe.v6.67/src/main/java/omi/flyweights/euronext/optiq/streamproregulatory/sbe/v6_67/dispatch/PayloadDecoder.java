package omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.dispatch;

import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.messages.application.ChannelsConfigurationMessage;
import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.messages.application.Rts1PostTradeTransparencyMessage;
import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.messages.application.Rts1PreTradeTransparencyMessage;
import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.messages.application.Rts2PostTradeTransparencyMessage;
import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final Rts1PreTradeTransparencyMessage rts1PreTradeTransparencyMessage = new Rts1PreTradeTransparencyMessage();

    private final Rts1PostTradeTransparencyMessage rts1PostTradeTransparencyMessage = new Rts1PostTradeTransparencyMessage();

    private final Rts2PostTradeTransparencyMessage rts2PostTradeTransparencyMessage = new Rts2PostTradeTransparencyMessage();

    private final ChannelsConfigurationMessage channelsConfigurationMessage = new ChannelsConfigurationMessage();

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
     * @throws omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 802L) {
            rts1PreTradeTransparencyMessage.wrap(buffer, offset, end);
            return rts1PreTradeTransparencyMessage;
        }
        if (templateId == 803L) {
            rts1PostTradeTransparencyMessage.wrap(buffer, offset, end);
            return rts1PostTradeTransparencyMessage;
        }
        if (templateId == 804L) {
            rts2PostTradeTransparencyMessage.wrap(buffer, offset, end);
            return rts2PostTradeTransparencyMessage;
        }
        if (templateId == 805L) {
            channelsConfigurationMessage.wrap(buffer, offset, end);
            return channelsConfigurationMessage;
        }
        return null;
    }
}
