package omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.dispatch;

import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.messages.application.IndexValueMessage;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.messages.application.SymbolDefinitionMessage;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.messages.application.SyntheticFutureValueMessage;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.messages.application.SystemTimeMessage;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ApplicationMessageDataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SymbolDefinitionMessage symbolDefinitionMessage = new SymbolDefinitionMessage();

    private final IndexValueMessage indexValueMessage = new IndexValueMessage();

    private final SyntheticFutureValueMessage syntheticFutureValueMessage = new SyntheticFutureValueMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ApplicationMessageDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case '1':
                systemTimeMessage.wrap(buffer, offset, end);
                return systemTimeMessage;
            case 's':
                symbolDefinitionMessage.wrap(buffer, offset, end);
                return symbolDefinitionMessage;
            case 'I':
                indexValueMessage.wrap(buffer, offset, end);
                return indexValueMessage;
            case 'Z':
                syntheticFutureValueMessage.wrap(buffer, offset, end);
                return syntheticFutureValueMessage;
            default:
                return null;
        }
    }
}
