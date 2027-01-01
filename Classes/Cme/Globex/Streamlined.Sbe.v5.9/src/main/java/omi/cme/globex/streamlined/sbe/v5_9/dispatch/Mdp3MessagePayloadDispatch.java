package omi.cme.globex.streamlined.sbe.v5_9.dispatch;

import java.util.Optional;
import omi.cme.globex.streamlined.sbe.v5_9.messages.application.AdminLogin;
import omi.cme.globex.streamlined.sbe.v5_9.messages.application.AdminLogout;
import omi.cme.globex.streamlined.sbe.v5_9.messages.application.MdIncrementalRefreshIndices;
import omi.cme.globex.streamlined.sbe.v5_9.messages.application.MdInstrumentDefinitionIndices;
import omi.cme.globex.streamlined.sbe.v5_9.messages.application.MdNewsIndices;
import omi.cme.globex.streamlined.sbe.v5_9.messages.session.AdminHeartbeat;
import omi.cme.globex.streamlined.sbe.v5_9.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
 *
 * <p>Messages it may select that this library does not decode: MdIncrementalRefreshErisReferenceDataAndDailyStatistics, MdIncrementalRefreshTradeBlocksOriginal, QuoteRequest, MdIncrementalRefreshTradeBlocksLegacy, MdIncrementalRefreshErisOriginal, MdIncrementalRefreshEris, MdIncrementalRefreshOtcOriginal, MdInstrumentDefinitionEris, MdIncrementalRefreshTradeBlocks, MdIncrementalRefreshOtc.</p>
 */
public final class Mdp3MessagePayloadDispatch {

    private Mdp3MessagePayloadDispatch() {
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
        if (templateId == 312L) {
            message = new AdminHeartbeat();
        } else if (templateId == 315L) {
            message = new AdminLogin();
        } else if (templateId == 316L) {
            message = new AdminLogout();
        } else if (templateId == 339L) {
            message = new MdNewsIndices();
        } else if (templateId == 347L) {
            message = new MdInstrumentDefinitionIndices();
        } else if (templateId == 348L) {
            message = new MdIncrementalRefreshIndices();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
