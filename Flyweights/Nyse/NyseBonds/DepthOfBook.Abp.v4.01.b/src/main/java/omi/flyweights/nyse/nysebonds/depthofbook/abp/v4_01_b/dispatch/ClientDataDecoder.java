package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.dispatch;

import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.session.HeartbeatResponseMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.session.LoginMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.session.LogoffMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.session.TestRequestMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Data selects by Client Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientDataDecoder {

    private final LoginMessage loginMessage = new LoginMessage();

    private final LogoffMessage logoffMessage = new LogoffMessage();

    private final HeartbeatResponseMessage heartbeatResponseMessage = new HeartbeatResponseMessage();

    private final TestRequestMessage testRequestMessage = new TestRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param clientMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char clientMessageType, DirectBuffer buffer, int offset, int end) {
        switch (clientMessageType) {
            case 'L':
                loginMessage.wrap(buffer, offset, end);
                return loginMessage;
            case 'O':
                logoffMessage.wrap(buffer, offset, end);
                return logoffMessage;
            case 'H':
                heartbeatResponseMessage.wrap(buffer, offset, end);
                return heartbeatResponseMessage;
            case 'T':
                testRequestMessage.wrap(buffer, offset, end);
                return testRequestMessage;
            default:
                return null;
        }
    }
}
