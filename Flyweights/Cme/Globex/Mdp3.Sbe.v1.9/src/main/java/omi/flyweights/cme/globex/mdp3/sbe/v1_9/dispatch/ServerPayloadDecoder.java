package omi.flyweights.cme.globex.mdp3.sbe.v1_9.dispatch;

import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.AdminLogin;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.AdminLogout;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.ChannelReset;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshBook;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshBookLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshDailyStatistics;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshDailyStatisticsLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshLimitsBanding;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshLimitsBandingLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshOrderBook;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshOrderBookLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshSessionStatistics;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshSessionStatisticsLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshTradeSummary;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshTradeSummaryLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdIncrementalRefreshVolume;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdInstrumentDefinitionFuture;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdInstrumentDefinitionFutureLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdInstrumentDefinitionOption;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdInstrumentDefinitionOptionLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdInstrumentDefinitionSpread;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.MdInstrumentDefinitionSpreadLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.NegotiationReject;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.NegotiationResponse;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.QuoteRequest;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.RequestAck;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.RequestReject;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.SecurityStatus;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.SnapshotFullRefresh;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.SnapshotFullRefreshLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.SnapshotFullRefreshOrderBook;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.SnapshotFullRefreshOrderBookLegacy;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application.Terminate;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final ChannelReset channelReset = new ChannelReset();

    private final AdminLogin adminLogin = new AdminLogin();

    private final AdminLogout adminLogout = new AdminLogout();

    private final MdInstrumentDefinitionFutureLegacy mdInstrumentDefinitionFutureLegacy = new MdInstrumentDefinitionFutureLegacy();

    private final MdInstrumentDefinitionSpreadLegacy mdInstrumentDefinitionSpreadLegacy = new MdInstrumentDefinitionSpreadLegacy();

    private final SecurityStatus securityStatus = new SecurityStatus();

    private final MdIncrementalRefreshBookLegacy mdIncrementalRefreshBookLegacy = new MdIncrementalRefreshBookLegacy();

    private final MdIncrementalRefreshDailyStatisticsLegacy mdIncrementalRefreshDailyStatisticsLegacy = new MdIncrementalRefreshDailyStatisticsLegacy();

    private final MdIncrementalRefreshLimitsBandingLegacy mdIncrementalRefreshLimitsBandingLegacy = new MdIncrementalRefreshLimitsBandingLegacy();

    private final MdIncrementalRefreshSessionStatisticsLegacy mdIncrementalRefreshSessionStatisticsLegacy = new MdIncrementalRefreshSessionStatisticsLegacy();

    private final MdIncrementalRefreshVolume mdIncrementalRefreshVolume = new MdIncrementalRefreshVolume();

    private final SnapshotFullRefreshLegacy snapshotFullRefreshLegacy = new SnapshotFullRefreshLegacy();

    private final QuoteRequest quoteRequest = new QuoteRequest();

    private final MdInstrumentDefinitionOptionLegacy mdInstrumentDefinitionOptionLegacy = new MdInstrumentDefinitionOptionLegacy();

    private final MdIncrementalRefreshTradeSummaryLegacy mdIncrementalRefreshTradeSummaryLegacy = new MdIncrementalRefreshTradeSummaryLegacy();

    private final MdIncrementalRefreshOrderBookLegacy mdIncrementalRefreshOrderBookLegacy = new MdIncrementalRefreshOrderBookLegacy();

    private final SnapshotFullRefreshOrderBookLegacy snapshotFullRefreshOrderBookLegacy = new SnapshotFullRefreshOrderBookLegacy();

    private final MdIncrementalRefreshBook mdIncrementalRefreshBook = new MdIncrementalRefreshBook();

    private final MdIncrementalRefreshOrderBook mdIncrementalRefreshOrderBook = new MdIncrementalRefreshOrderBook();

    private final MdIncrementalRefreshTradeSummary mdIncrementalRefreshTradeSummary = new MdIncrementalRefreshTradeSummary();

    private final MdIncrementalRefreshDailyStatistics mdIncrementalRefreshDailyStatistics = new MdIncrementalRefreshDailyStatistics();

    private final MdIncrementalRefreshLimitsBanding mdIncrementalRefreshLimitsBanding = new MdIncrementalRefreshLimitsBanding();

    private final MdIncrementalRefreshSessionStatistics mdIncrementalRefreshSessionStatistics = new MdIncrementalRefreshSessionStatistics();

    private final SnapshotFullRefresh snapshotFullRefresh = new SnapshotFullRefresh();

    private final SnapshotFullRefreshOrderBook snapshotFullRefreshOrderBook = new SnapshotFullRefreshOrderBook();

    private final MdInstrumentDefinitionFuture mdInstrumentDefinitionFuture = new MdInstrumentDefinitionFuture();

    private final MdInstrumentDefinitionOption mdInstrumentDefinitionOption = new MdInstrumentDefinitionOption();

    private final MdInstrumentDefinitionSpread mdInstrumentDefinitionSpread = new MdInstrumentDefinitionSpread();

    private final NegotiationReject negotiationReject = new NegotiationReject();

    private final NegotiationResponse negotiationResponse = new NegotiationResponse();

    private final Terminate terminate = new Terminate();

    private final RequestAck requestAck = new RequestAck();

    private final RequestReject requestReject = new RequestReject();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 4L) {
            channelReset.wrap(buffer, offset, end);
            return channelReset;
        }
        if (templateId == 15L) {
            adminLogin.wrap(buffer, offset, end);
            return adminLogin;
        }
        if (templateId == 16L) {
            adminLogout.wrap(buffer, offset, end);
            return adminLogout;
        }
        if (templateId == 27L) {
            mdInstrumentDefinitionFutureLegacy.wrap(buffer, offset, end);
            return mdInstrumentDefinitionFutureLegacy;
        }
        if (templateId == 29L) {
            mdInstrumentDefinitionSpreadLegacy.wrap(buffer, offset, end);
            return mdInstrumentDefinitionSpreadLegacy;
        }
        if (templateId == 30L) {
            securityStatus.wrap(buffer, offset, end);
            return securityStatus;
        }
        if (templateId == 32L) {
            mdIncrementalRefreshBookLegacy.wrap(buffer, offset, end);
            return mdIncrementalRefreshBookLegacy;
        }
        if (templateId == 33L) {
            mdIncrementalRefreshDailyStatisticsLegacy.wrap(buffer, offset, end);
            return mdIncrementalRefreshDailyStatisticsLegacy;
        }
        if (templateId == 34L) {
            mdIncrementalRefreshLimitsBandingLegacy.wrap(buffer, offset, end);
            return mdIncrementalRefreshLimitsBandingLegacy;
        }
        if (templateId == 35L) {
            mdIncrementalRefreshSessionStatisticsLegacy.wrap(buffer, offset, end);
            return mdIncrementalRefreshSessionStatisticsLegacy;
        }
        if (templateId == 37L) {
            mdIncrementalRefreshVolume.wrap(buffer, offset, end);
            return mdIncrementalRefreshVolume;
        }
        if (templateId == 38L) {
            snapshotFullRefreshLegacy.wrap(buffer, offset, end);
            return snapshotFullRefreshLegacy;
        }
        if (templateId == 39L) {
            quoteRequest.wrap(buffer, offset, end);
            return quoteRequest;
        }
        if (templateId == 41L) {
            mdInstrumentDefinitionOptionLegacy.wrap(buffer, offset, end);
            return mdInstrumentDefinitionOptionLegacy;
        }
        if (templateId == 42L) {
            mdIncrementalRefreshTradeSummaryLegacy.wrap(buffer, offset, end);
            return mdIncrementalRefreshTradeSummaryLegacy;
        }
        if (templateId == 43L) {
            mdIncrementalRefreshOrderBookLegacy.wrap(buffer, offset, end);
            return mdIncrementalRefreshOrderBookLegacy;
        }
        if (templateId == 44L) {
            snapshotFullRefreshOrderBookLegacy.wrap(buffer, offset, end);
            return snapshotFullRefreshOrderBookLegacy;
        }
        if (templateId == 46L) {
            mdIncrementalRefreshBook.wrap(buffer, offset, end);
            return mdIncrementalRefreshBook;
        }
        if (templateId == 47L) {
            mdIncrementalRefreshOrderBook.wrap(buffer, offset, end);
            return mdIncrementalRefreshOrderBook;
        }
        if (templateId == 48L) {
            mdIncrementalRefreshTradeSummary.wrap(buffer, offset, end);
            return mdIncrementalRefreshTradeSummary;
        }
        if (templateId == 49L) {
            mdIncrementalRefreshDailyStatistics.wrap(buffer, offset, end);
            return mdIncrementalRefreshDailyStatistics;
        }
        if (templateId == 50L) {
            mdIncrementalRefreshLimitsBanding.wrap(buffer, offset, end);
            return mdIncrementalRefreshLimitsBanding;
        }
        if (templateId == 51L) {
            mdIncrementalRefreshSessionStatistics.wrap(buffer, offset, end);
            return mdIncrementalRefreshSessionStatistics;
        }
        if (templateId == 52L) {
            snapshotFullRefresh.wrap(buffer, offset, end);
            return snapshotFullRefresh;
        }
        if (templateId == 53L) {
            snapshotFullRefreshOrderBook.wrap(buffer, offset, end);
            return snapshotFullRefreshOrderBook;
        }
        if (templateId == 54L) {
            mdInstrumentDefinitionFuture.wrap(buffer, offset, end);
            return mdInstrumentDefinitionFuture;
        }
        if (templateId == 55L) {
            mdInstrumentDefinitionOption.wrap(buffer, offset, end);
            return mdInstrumentDefinitionOption;
        }
        if (templateId == 56L) {
            mdInstrumentDefinitionSpread.wrap(buffer, offset, end);
            return mdInstrumentDefinitionSpread;
        }
        if (templateId == 201L) {
            negotiationReject.wrap(buffer, offset, end);
            return negotiationReject;
        }
        if (templateId == 202L) {
            negotiationResponse.wrap(buffer, offset, end);
            return negotiationResponse;
        }
        if (templateId == 203L) {
            terminate.wrap(buffer, offset, end);
            return terminate;
        }
        if (templateId == 206L) {
            requestAck.wrap(buffer, offset, end);
            return requestAck;
        }
        if (templateId == 207L) {
            requestReject.wrap(buffer, offset, end);
            return requestReject;
        }
        return null;
    }
}
