package omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.dispatch;

import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application.TotalConsolidatedAndMarketCenterVolumeMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Total Consolidated Volume Message Payload selects by Total Consolidated Volume Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class TotalConsolidatedVolumeMessagePayloadDecoder {

    private final TotalConsolidatedAndMarketCenterVolumeMessage totalConsolidatedAndMarketCenterVolumeMessage = new TotalConsolidatedAndMarketCenterVolumeMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public TotalConsolidatedVolumeMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param totalConsolidatedVolumeMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char totalConsolidatedVolumeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (totalConsolidatedVolumeMessageType) {
            case 'V':
                totalConsolidatedAndMarketCenterVolumeMessage.wrap(buffer, offset, end);
                return totalConsolidatedAndMarketCenterVolumeMessage;
            default:
                return null;
        }
    }
}
