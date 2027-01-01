package omi.flyweights.siac.cqs.output.cta.v1_91.dispatch;

import omi.flyweights.siac.cqs.output.cta.v1_91.messages.application.DisasterRecoveryDataCenterActivationMessage;
import omi.flyweights.siac.cqs.output.cta.v1_91.messages.application.EndOfDayMessage;
import omi.flyweights.siac.cqs.output.cta.v1_91.messages.application.EndOfTestCycleMessage;
import omi.flyweights.siac.cqs.output.cta.v1_91.messages.application.FinraCloseMessage;
import omi.flyweights.siac.cqs.output.cta.v1_91.messages.application.FinraOpenMessage;
import omi.flyweights.siac.cqs.output.cta.v1_91.messages.application.LineIntegrityMessage;
import omi.flyweights.siac.cqs.output.cta.v1_91.messages.application.ResetBlockSequenceNumberMessage;
import omi.flyweights.siac.cqs.output.cta.v1_91.messages.application.StartOfDayMessage;
import omi.flyweights.siac.cqs.output.cta.v1_91.messages.application.StartOfTestCycleMessage;
import omi.flyweights.siac.cqs.output.cta.v1_91.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Control Message Payload selects by Control Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ControlMessagePayloadDecoder {

    private final StartOfDayMessage startOfDayMessage = new StartOfDayMessage();

    private final FinraCloseMessage finraCloseMessage = new FinraCloseMessage();

    private final ResetBlockSequenceNumberMessage resetBlockSequenceNumberMessage = new ResetBlockSequenceNumberMessage();

    private final StartOfTestCycleMessage startOfTestCycleMessage = new StartOfTestCycleMessage();

    private final EndOfTestCycleMessage endOfTestCycleMessage = new EndOfTestCycleMessage();

    private final FinraOpenMessage finraOpenMessage = new FinraOpenMessage();

    private final DisasterRecoveryDataCenterActivationMessage disasterRecoveryDataCenterActivationMessage = new DisasterRecoveryDataCenterActivationMessage();

    private final LineIntegrityMessage lineIntegrityMessage = new LineIntegrityMessage();

    private final EndOfDayMessage endOfDayMessage = new EndOfDayMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ControlMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param controlMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.cqs.output.cta.v1_91.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char controlMessageType, DirectBuffer buffer, int offset, int end) {
        switch (controlMessageType) {
            case 'A':
                startOfDayMessage.wrap(buffer, offset, end);
                return startOfDayMessage;
            case 'C':
                finraCloseMessage.wrap(buffer, offset, end);
                return finraCloseMessage;
            case 'L':
                resetBlockSequenceNumberMessage.wrap(buffer, offset, end);
                return resetBlockSequenceNumberMessage;
            case 'M':
                startOfTestCycleMessage.wrap(buffer, offset, end);
                return startOfTestCycleMessage;
            case 'N':
                endOfTestCycleMessage.wrap(buffer, offset, end);
                return endOfTestCycleMessage;
            case 'O':
                finraOpenMessage.wrap(buffer, offset, end);
                return finraOpenMessage;
            case 'P':
                disasterRecoveryDataCenterActivationMessage.wrap(buffer, offset, end);
                return disasterRecoveryDataCenterActivationMessage;
            case 'T':
                lineIntegrityMessage.wrap(buffer, offset, end);
                return lineIntegrityMessage;
            case 'Z':
                endOfDayMessage.wrap(buffer, offset, end);
                return endOfDayMessage;
            default:
                return null;
        }
    }
}
