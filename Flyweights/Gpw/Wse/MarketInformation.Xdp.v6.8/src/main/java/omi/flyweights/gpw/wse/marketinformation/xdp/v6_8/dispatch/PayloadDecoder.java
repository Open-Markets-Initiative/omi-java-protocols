package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.dispatch;

import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application.ClassStateChangeMessage;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application.CollarsMessage;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application.EndReferentialMessage;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application.IndicativeMatchingPriceMessage;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application.InstrumentStateChangeMessage;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application.MailMessage;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application.OpenPositionMessage;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application.SessionSummaryMessage;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application.ShortSaleChangeMessage;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application.StartReferentialMessage;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final ClassStateChangeMessage classStateChangeMessage = new ClassStateChangeMessage();

    private final MailMessage mailMessage = new MailMessage();

    private final CollarsMessage collarsMessage = new CollarsMessage();

    private final StartReferentialMessage startReferentialMessage = new StartReferentialMessage();

    private final EndReferentialMessage endReferentialMessage = new EndReferentialMessage();

    private final SessionSummaryMessage sessionSummaryMessage = new SessionSummaryMessage();

    private final InstrumentStateChangeMessage instrumentStateChangeMessage = new InstrumentStateChangeMessage();

    private final IndicativeMatchingPriceMessage indicativeMatchingPriceMessage = new IndicativeMatchingPriceMessage();

    private final ShortSaleChangeMessage shortSaleChangeMessage = new ShortSaleChangeMessage();

    private final OpenPositionMessage openPositionMessage = new OpenPositionMessage();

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
     * @throws omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 516L) {
            classStateChangeMessage.wrap(buffer, offset, end);
            return classStateChangeMessage;
        }
        if (messageType == 523L) {
            mailMessage.wrap(buffer, offset, end);
            return mailMessage;
        }
        if (messageType == 537L) {
            collarsMessage.wrap(buffer, offset, end);
            return collarsMessage;
        }
        if (messageType == 550L) {
            startReferentialMessage.wrap(buffer, offset, end);
            return startReferentialMessage;
        }
        if (messageType == 551L) {
            endReferentialMessage.wrap(buffer, offset, end);
            return endReferentialMessage;
        }
        if (messageType == 561L) {
            sessionSummaryMessage.wrap(buffer, offset, end);
            return sessionSummaryMessage;
        }
        if (messageType == 505L) {
            instrumentStateChangeMessage.wrap(buffer, offset, end);
            return instrumentStateChangeMessage;
        }
        if (messageType == 530L) {
            indicativeMatchingPriceMessage.wrap(buffer, offset, end);
            return indicativeMatchingPriceMessage;
        }
        if (messageType == 560L) {
            shortSaleChangeMessage.wrap(buffer, offset, end);
            return shortSaleChangeMessage;
        }
        if (messageType == 595L) {
            openPositionMessage.wrap(buffer, offset, end);
            return openPositionMessage;
        }
        return null;
    }
}
