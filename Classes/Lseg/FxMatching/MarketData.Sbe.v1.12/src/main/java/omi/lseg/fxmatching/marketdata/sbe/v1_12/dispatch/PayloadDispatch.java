package omi.lseg.fxmatching.marketdata.sbe.v1_12.dispatch;

import java.util.Optional;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.AdminHeartbeat;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.EndMarker;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.MdFullRefresh;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.MdIncrementalRefresh;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.MdIncrementalRefreshTrades;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.MdStatistic;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.messages.application.SecurityDefinition;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.types.Message;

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
        if (templateId == 10L) {
            message = new AdminHeartbeat();
        } else if (templateId == 110L) {
            message = new EndMarker();
        } else if (templateId == 20L) {
            message = new MdFullRefresh();
        } else if (templateId == 21L) {
            message = new MdIncrementalRefresh();
        } else if (templateId == 111L) {
            message = new MdIncrementalRefreshTrades();
        } else if (templateId == 18L) {
            message = new SecurityDefinition();
        } else if (templateId == 30L) {
            message = new MdStatistic();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
