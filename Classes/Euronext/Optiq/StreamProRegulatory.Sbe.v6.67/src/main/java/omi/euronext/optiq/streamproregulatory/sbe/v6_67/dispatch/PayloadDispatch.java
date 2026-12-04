package omi.euronext.optiq.streamproregulatory.sbe.v6_67.dispatch;

import java.util.Optional;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.messages.application.ChannelsConfigurationMessage;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.messages.application.Rts1PostTradeTransparencyMessage;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.messages.application.Rts1PreTradeTransparencyMessage;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.messages.application.Rts2PostTradeTransparencyMessage;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Template Id selects.
     *
     * @param templateId the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long templateId, byte[] data, int offset, int end) {
        Message message;
        if (templateId == 802L) {
            message = new Rts1PreTradeTransparencyMessage();
        } else if (templateId == 803L) {
            message = new Rts1PostTradeTransparencyMessage();
        } else if (templateId == 804L) {
            message = new Rts2PostTradeTransparencyMessage();
        } else if (templateId == 805L) {
            message = new ChannelsConfigurationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
