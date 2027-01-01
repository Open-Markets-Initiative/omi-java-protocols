package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.dispatch;

import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.CommoditySummaryMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.EquitiesSummaryMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.EtpDirectoryAndDailyValuationMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.EtpIntraDayValuationMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.EtpSummaryMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.FixedIncomeSummaryMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.IndexDirectoryMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.IntradayIndexValueMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.IssueSymbolParticipationMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.SettlementValueMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application.TimestampSecondsMessage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimestampSecondsMessage timestampSecondsMessage = new TimestampSecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final IndexDirectoryMessage indexDirectoryMessage = new IndexDirectoryMessage();

    private final IssueSymbolParticipationMessage issueSymbolParticipationMessage = new IssueSymbolParticipationMessage();

    private final IntradayIndexValueMessage intradayIndexValueMessage = new IntradayIndexValueMessage();

    private final SettlementValueMessage settlementValueMessage = new SettlementValueMessage();

    private final EquitiesSummaryMessage equitiesSummaryMessage = new EquitiesSummaryMessage();

    private final FixedIncomeSummaryMessage fixedIncomeSummaryMessage = new FixedIncomeSummaryMessage();

    private final CommoditySummaryMessage commoditySummaryMessage = new CommoditySummaryMessage();

    private final EtpDirectoryAndDailyValuationMessage etpDirectoryAndDailyValuationMessage = new EtpDirectoryAndDailyValuationMessage();

    private final EtpIntraDayValuationMessage etpIntraDayValuationMessage = new EtpIntraDayValuationMessage();

    private final EtpSummaryMessage etpSummaryMessage = new EtpSummaryMessage();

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
     * @throws omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                timestampSecondsMessage.wrap(buffer, offset, end);
                return timestampSecondsMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                indexDirectoryMessage.wrap(buffer, offset, end);
                return indexDirectoryMessage;
            case 'P':
                issueSymbolParticipationMessage.wrap(buffer, offset, end);
                return issueSymbolParticipationMessage;
            case 'I':
                intradayIndexValueMessage.wrap(buffer, offset, end);
                return intradayIndexValueMessage;
            case 'A':
                settlementValueMessage.wrap(buffer, offset, end);
                return settlementValueMessage;
            case 'F':
                equitiesSummaryMessage.wrap(buffer, offset, end);
                return equitiesSummaryMessage;
            case 'B':
                fixedIncomeSummaryMessage.wrap(buffer, offset, end);
                return fixedIncomeSummaryMessage;
            case 'C':
                commoditySummaryMessage.wrap(buffer, offset, end);
                return commoditySummaryMessage;
            case 'D':
                etpDirectoryAndDailyValuationMessage.wrap(buffer, offset, end);
                return etpDirectoryAndDailyValuationMessage;
            case 'E':
                etpIntraDayValuationMessage.wrap(buffer, offset, end);
                return etpIntraDayValuationMessage;
            case 'V':
                etpSummaryMessage.wrap(buffer, offset, end);
                return etpSummaryMessage;
            default:
                return null;
        }
    }
}
