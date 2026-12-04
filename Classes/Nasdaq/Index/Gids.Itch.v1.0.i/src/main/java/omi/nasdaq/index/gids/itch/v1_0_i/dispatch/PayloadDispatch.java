package omi.nasdaq.index.gids.itch.v1_0_i.dispatch;

import java.util.Optional;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.CommoditySummaryMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.EquitiesSummaryMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.EtpDirectoryAndDailyValuationMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.EtpIntraDayValuationMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.EtpSummaryMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.FixedIncomeSummaryMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.IndexDirectoryMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.IntradayIndexValueMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.IssueSymbolParticipationMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.SettlementValueMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.SystemEventMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.messages.application.TimestampSecondsMessage;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Message;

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
    public static Optional<Message> decode(char messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 'T') {
            message = new TimestampSecondsMessage();
        } else if (messageType == 'S') {
            message = new SystemEventMessage();
        } else if (messageType == 'R') {
            message = new IndexDirectoryMessage();
        } else if (messageType == 'P') {
            message = new IssueSymbolParticipationMessage();
        } else if (messageType == 'I') {
            message = new IntradayIndexValueMessage();
        } else if (messageType == 'A') {
            message = new SettlementValueMessage();
        } else if (messageType == 'F') {
            message = new EquitiesSummaryMessage();
        } else if (messageType == 'B') {
            message = new FixedIncomeSummaryMessage();
        } else if (messageType == 'C') {
            message = new CommoditySummaryMessage();
        } else if (messageType == 'D') {
            message = new EtpDirectoryAndDailyValuationMessage();
        } else if (messageType == 'E') {
            message = new EtpIntraDayValuationMessage();
        } else if (messageType == 'V') {
            message = new EtpSummaryMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
