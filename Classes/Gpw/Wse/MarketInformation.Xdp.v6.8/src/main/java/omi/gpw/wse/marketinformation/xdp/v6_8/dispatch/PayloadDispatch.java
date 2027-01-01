package omi.gpw.wse.marketinformation.xdp.v6_8.dispatch;

import java.util.Optional;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.ClassStateChangeMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.CollarsMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.EndReferentialMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.GenericWseMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.IndicativeMatchingPriceMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.InstrumentStateChangeMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.MailMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.OpenPositionMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.ReferentialMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.SessionSummaryMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.SessionTimetableMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.ShortSaleChangeMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.messages.application.StartReferentialMessage;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 516L) {
            message = new ClassStateChangeMessage();
        } else if (messageType == 523L) {
            message = new MailMessage();
        } else if (messageType == 537L) {
            message = new CollarsMessage();
        } else if (messageType == 539L) {
            message = new SessionTimetableMessage();
        } else if (messageType == 550L) {
            message = new StartReferentialMessage();
        } else if (messageType == 551L) {
            message = new EndReferentialMessage();
        } else if (messageType == 556L) {
            message = new ReferentialMessage();
        } else if (messageType == 561L) {
            message = new SessionSummaryMessage();
        } else if (messageType == 505L) {
            message = new InstrumentStateChangeMessage();
        } else if (messageType == 530L) {
            message = new IndicativeMatchingPriceMessage();
        } else if (messageType == 560L) {
            message = new ShortSaleChangeMessage();
        } else if (messageType == 592L) {
            message = new GenericWseMessage();
        } else if (messageType == 595L) {
            message = new OpenPositionMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
