package omi.flyweights.moex.spectra.orderslogreplay.simba.v9_12_0.dispatch;

import omi.flyweights.moex.spectra.orderslogreplay.simba.v9_12_0.messages.application.LogoutMessage;
import omi.flyweights.moex.spectra.orderslogreplay.simba.v9_12_0.messages.application.MarketDataRequestMessage;
import omi.flyweights.moex.spectra.orderslogreplay.simba.v9_12_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final MarketDataRequestMessage marketDataRequestMessage = new MarketDataRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.moex.spectra.orderslogreplay.simba.v9_12_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1001L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (templateId == 1002L) {
            marketDataRequestMessage.wrap(buffer, offset, end);
            return marketDataRequestMessage;
        }
        return null;
    }
}
