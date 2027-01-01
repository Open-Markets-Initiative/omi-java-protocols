package omi.flyweights.nasdaq.utdf.output.utp.v1_5.dispatch;

import omi.flyweights.nasdaq.utdf.output.utp.v1_5.messages.application.TotalConsolidatedAndMarketCenterVolumeMessage;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Volume Message Payload selects by Volume Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class VolumeMessagePayloadDecoder {

    private final TotalConsolidatedAndMarketCenterVolumeMessage totalConsolidatedAndMarketCenterVolumeMessage = new TotalConsolidatedAndMarketCenterVolumeMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public VolumeMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param volumeMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char volumeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (volumeMessageType) {
            case 'M':
                totalConsolidatedAndMarketCenterVolumeMessage.wrap(buffer, offset, end);
                return totalConsolidatedAndMarketCenterVolumeMessage;
            default:
                return null;
        }
    }
}
