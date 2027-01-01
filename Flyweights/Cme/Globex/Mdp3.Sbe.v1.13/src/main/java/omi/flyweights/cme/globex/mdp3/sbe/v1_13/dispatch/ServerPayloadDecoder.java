package omi.flyweights.cme.globex.mdp3.sbe.v1_13.dispatch;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.AdminLogin;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.AdminLogout;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.ChannelReset;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.CollateralMarketValue;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshBook;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshBookLongQty;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshDailyStatistics;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshLimitsBanding;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshOrderBook;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshSessionStatistics;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshSessionStatisticsLongQty;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshTradeSummary;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshTradeSummaryLongQty;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshVolume;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdIncrementalRefreshVolumeLongQty;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdInstrumentDefinitionFixedIncome;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdInstrumentDefinitionFuture;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdInstrumentDefinitionFx;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdInstrumentDefinitionOption;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdInstrumentDefinitionRepo;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.MdInstrumentDefinitionSpread;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.NegotiationReject;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.NegotiationResponse;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.QuoteRequest;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.RequestAck;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.RequestReject;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.SecurityStatus;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.SecurityStatusWorkup;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.SnapshotFullRefresh;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.SnapshotFullRefreshLongQty;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.SnapshotFullRefreshOrderBook;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.SnapshotFullRefreshTcp;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.SnapshotFullRefreshTcpLongQty;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.SnapshotRefreshTopOrders;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application.Terminate;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Message;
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

    private final SecurityStatus securityStatus = new SecurityStatus();

    private final MdIncrementalRefreshVolume mdIncrementalRefreshVolume = new MdIncrementalRefreshVolume();

    private final QuoteRequest quoteRequest = new QuoteRequest();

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

    private final MdInstrumentDefinitionFixedIncome mdInstrumentDefinitionFixedIncome = new MdInstrumentDefinitionFixedIncome();

    private final MdInstrumentDefinitionRepo mdInstrumentDefinitionRepo = new MdInstrumentDefinitionRepo();

    private final SnapshotRefreshTopOrders snapshotRefreshTopOrders = new SnapshotRefreshTopOrders();

    private final SecurityStatusWorkup securityStatusWorkup = new SecurityStatusWorkup();

    private final SnapshotFullRefreshTcp snapshotFullRefreshTcp = new SnapshotFullRefreshTcp();

    private final CollateralMarketValue collateralMarketValue = new CollateralMarketValue();

    private final MdInstrumentDefinitionFx mdInstrumentDefinitionFx = new MdInstrumentDefinitionFx();

    private final MdIncrementalRefreshBookLongQty mdIncrementalRefreshBookLongQty = new MdIncrementalRefreshBookLongQty();

    private final MdIncrementalRefreshTradeSummaryLongQty mdIncrementalRefreshTradeSummaryLongQty = new MdIncrementalRefreshTradeSummaryLongQty();

    private final MdIncrementalRefreshVolumeLongQty mdIncrementalRefreshVolumeLongQty = new MdIncrementalRefreshVolumeLongQty();

    private final MdIncrementalRefreshSessionStatisticsLongQty mdIncrementalRefreshSessionStatisticsLongQty = new MdIncrementalRefreshSessionStatisticsLongQty();

    private final SnapshotFullRefreshTcpLongQty snapshotFullRefreshTcpLongQty = new SnapshotFullRefreshTcpLongQty();

    private final SnapshotFullRefreshLongQty snapshotFullRefreshLongQty = new SnapshotFullRefreshLongQty();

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
     * @throws omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.DecodeException when the bytes are too few for the message selected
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
        if (templateId == 30L) {
            securityStatus.wrap(buffer, offset, end);
            return securityStatus;
        }
        if (templateId == 37L) {
            mdIncrementalRefreshVolume.wrap(buffer, offset, end);
            return mdIncrementalRefreshVolume;
        }
        if (templateId == 39L) {
            quoteRequest.wrap(buffer, offset, end);
            return quoteRequest;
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
        if (templateId == 57L) {
            mdInstrumentDefinitionFixedIncome.wrap(buffer, offset, end);
            return mdInstrumentDefinitionFixedIncome;
        }
        if (templateId == 58L) {
            mdInstrumentDefinitionRepo.wrap(buffer, offset, end);
            return mdInstrumentDefinitionRepo;
        }
        if (templateId == 59L) {
            snapshotRefreshTopOrders.wrap(buffer, offset, end);
            return snapshotRefreshTopOrders;
        }
        if (templateId == 60L) {
            securityStatusWorkup.wrap(buffer, offset, end);
            return securityStatusWorkup;
        }
        if (templateId == 61L) {
            snapshotFullRefreshTcp.wrap(buffer, offset, end);
            return snapshotFullRefreshTcp;
        }
        if (templateId == 62L) {
            collateralMarketValue.wrap(buffer, offset, end);
            return collateralMarketValue;
        }
        if (templateId == 63L) {
            mdInstrumentDefinitionFx.wrap(buffer, offset, end);
            return mdInstrumentDefinitionFx;
        }
        if (templateId == 64L) {
            mdIncrementalRefreshBookLongQty.wrap(buffer, offset, end);
            return mdIncrementalRefreshBookLongQty;
        }
        if (templateId == 65L) {
            mdIncrementalRefreshTradeSummaryLongQty.wrap(buffer, offset, end);
            return mdIncrementalRefreshTradeSummaryLongQty;
        }
        if (templateId == 66L) {
            mdIncrementalRefreshVolumeLongQty.wrap(buffer, offset, end);
            return mdIncrementalRefreshVolumeLongQty;
        }
        if (templateId == 67L) {
            mdIncrementalRefreshSessionStatisticsLongQty.wrap(buffer, offset, end);
            return mdIncrementalRefreshSessionStatisticsLongQty;
        }
        if (templateId == 68L) {
            snapshotFullRefreshTcpLongQty.wrap(buffer, offset, end);
            return snapshotFullRefreshTcpLongQty;
        }
        if (templateId == 69L) {
            snapshotFullRefreshLongQty.wrap(buffer, offset, end);
            return snapshotFullRefreshLongQty;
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
