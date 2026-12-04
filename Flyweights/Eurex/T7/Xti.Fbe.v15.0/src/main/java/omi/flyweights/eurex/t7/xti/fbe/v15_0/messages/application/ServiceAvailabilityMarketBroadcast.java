package omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.MarketwideAnalyticsAndRiskServiceStatus;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.NewsRtmServiceStatus;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.RiskControlRtmServiceStatus;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.SelectiveRequestForQuoteRtmServiceStatus;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.SelectiveRequestForQuoteServiceStatus;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Message;

/**
 * Represents the ServiceAvailabilityMarketBroadcast message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ServiceAvailabilityMarketBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Service Availability Market Broadcast";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 10;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 14;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 15;

    /**
     * Where {@link #selectiveRequestForQuoteServiceTradeDate()} starts, from the message's start.
     */
    public static final int SELECTIVE_REQUEST_FOR_QUOTE_SERVICE_TRADE_DATE_OFFSET = 18;

    /**
     * Where {@link #selectiveRequestForQuoteServiceStatus()} starts, from the message's start.
     */
    public static final int SELECTIVE_REQUEST_FOR_QUOTE_SERVICE_STATUS_OFFSET = 22;

    /**
     * Where {@link #selectiveRequestForQuoteRtmServiceStatus()} starts, from the message's start.
     */
    public static final int SELECTIVE_REQUEST_FOR_QUOTE_RTM_SERVICE_STATUS_OFFSET = 23;

    /**
     * Where {@link #newsRtmServiceStatus()} starts, from the message's start.
     */
    public static final int NEWS_RTM_SERVICE_STATUS_OFFSET = 24;

    /**
     * Where {@link #riskControlRtmServiceStatus()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_RTM_SERVICE_STATUS_OFFSET = 25;

    /**
     * Where {@link #marketwideAnalyticsAndRiskServiceStatus()} starts, from the message's start.
     */
    public static final int MARKETWIDE_ANALYTICS_AND_RISK_SERVICE_STATUS_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ServiceAvailabilityMarketBroadcast() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Appl Sub Id
     *
     * @return the value
     */
    public long applSubId() {
        return Codec.getIntLE(buffer, offset + APPL_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #applIdRaw()}
     */
    public ApplId applId() {
        return ApplId.get(applIdRaw());
    }

    /**
     * Appl Id
     *
     * @return the value as it was sent
     */
    public short applIdRaw() {
        return (short) (buffer.getByte(offset + APPL_ID_OFFSET) & 0xFF);
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Selective Request For Quote Service Trade Date
     *
     * @return the value
     */
    public long selectiveRequestForQuoteServiceTradeDate() {
        return Codec.getIntLE(buffer, offset + SELECTIVE_REQUEST_FOR_QUOTE_SERVICE_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Selective Request For Quote Service Status
     *
     * @return the value, or null when the protocol declares none for {@link #selectiveRequestForQuoteServiceStatusRaw()}
     */
    public SelectiveRequestForQuoteServiceStatus selectiveRequestForQuoteServiceStatus() {
        return SelectiveRequestForQuoteServiceStatus.get(selectiveRequestForQuoteServiceStatusRaw());
    }

    /**
     * Selective Request For Quote Service Status
     *
     * @return the value as it was sent
     */
    public short selectiveRequestForQuoteServiceStatusRaw() {
        return (short) (buffer.getByte(offset + SELECTIVE_REQUEST_FOR_QUOTE_SERVICE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Selective Request For Quote Rtm Service Status
     *
     * @return the value, or null when the protocol declares none for {@link #selectiveRequestForQuoteRtmServiceStatusRaw()}
     */
    public SelectiveRequestForQuoteRtmServiceStatus selectiveRequestForQuoteRtmServiceStatus() {
        return SelectiveRequestForQuoteRtmServiceStatus.get(selectiveRequestForQuoteRtmServiceStatusRaw());
    }

    /**
     * Selective Request For Quote Rtm Service Status
     *
     * @return the value as it was sent
     */
    public short selectiveRequestForQuoteRtmServiceStatusRaw() {
        return (short) (buffer.getByte(offset + SELECTIVE_REQUEST_FOR_QUOTE_RTM_SERVICE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * News Rtm Service Status
     *
     * @return the value, or null when the protocol declares none for {@link #newsRtmServiceStatusRaw()}
     */
    public NewsRtmServiceStatus newsRtmServiceStatus() {
        return NewsRtmServiceStatus.get(newsRtmServiceStatusRaw());
    }

    /**
     * News Rtm Service Status
     *
     * @return the value as it was sent
     */
    public short newsRtmServiceStatusRaw() {
        return (short) (buffer.getByte(offset + NEWS_RTM_SERVICE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Risk Control Rtm Service Status
     *
     * @return the value, or null when the protocol declares none for {@link #riskControlRtmServiceStatusRaw()}
     */
    public RiskControlRtmServiceStatus riskControlRtmServiceStatus() {
        return RiskControlRtmServiceStatus.get(riskControlRtmServiceStatusRaw());
    }

    /**
     * Risk Control Rtm Service Status
     *
     * @return the value as it was sent
     */
    public short riskControlRtmServiceStatusRaw() {
        return (short) (buffer.getByte(offset + RISK_CONTROL_RTM_SERVICE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Marketwide Analytics And Risk Service Status
     *
     * @return the value, or null when the protocol declares none for {@link #marketwideAnalyticsAndRiskServiceStatusRaw()}
     */
    public MarketwideAnalyticsAndRiskServiceStatus marketwideAnalyticsAndRiskServiceStatus() {
        return MarketwideAnalyticsAndRiskServiceStatus.get(marketwideAnalyticsAndRiskServiceStatusRaw());
    }

    /**
     * Marketwide Analytics And Risk Service Status
     *
     * @return the value as it was sent
     */
    public short marketwideAnalyticsAndRiskServiceStatusRaw() {
        return (short) (buffer.getByte(offset + MARKETWIDE_ANALYTICS_AND_RISK_SERVICE_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", applSubId=").append(applSubId());
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", selectiveRequestForQuoteServiceTradeDate=").append(selectiveRequestForQuoteServiceTradeDate());
        SelectiveRequestForQuoteServiceStatus selectiveRequestForQuoteServiceStatus = selectiveRequestForQuoteServiceStatus();
        if (selectiveRequestForQuoteServiceStatus == null) {
            builder.append(", selectiveRequestForQuoteServiceStatus=").append(selectiveRequestForQuoteServiceStatusRaw());
        }
        else {
            builder.append(", selectiveRequestForQuoteServiceStatus=").append(selectiveRequestForQuoteServiceStatus.name());
        }
        SelectiveRequestForQuoteRtmServiceStatus selectiveRequestForQuoteRtmServiceStatus = selectiveRequestForQuoteRtmServiceStatus();
        if (selectiveRequestForQuoteRtmServiceStatus == null) {
            builder.append(", selectiveRequestForQuoteRtmServiceStatus=").append(selectiveRequestForQuoteRtmServiceStatusRaw());
        }
        else {
            builder.append(", selectiveRequestForQuoteRtmServiceStatus=").append(selectiveRequestForQuoteRtmServiceStatus.name());
        }
        NewsRtmServiceStatus newsRtmServiceStatus = newsRtmServiceStatus();
        if (newsRtmServiceStatus == null) {
            builder.append(", newsRtmServiceStatus=").append(newsRtmServiceStatusRaw());
        }
        else {
            builder.append(", newsRtmServiceStatus=").append(newsRtmServiceStatus.name());
        }
        RiskControlRtmServiceStatus riskControlRtmServiceStatus = riskControlRtmServiceStatus();
        if (riskControlRtmServiceStatus == null) {
            builder.append(", riskControlRtmServiceStatus=").append(riskControlRtmServiceStatusRaw());
        }
        else {
            builder.append(", riskControlRtmServiceStatus=").append(riskControlRtmServiceStatus.name());
        }
        MarketwideAnalyticsAndRiskServiceStatus marketwideAnalyticsAndRiskServiceStatus = marketwideAnalyticsAndRiskServiceStatus();
        if (marketwideAnalyticsAndRiskServiceStatus == null) {
            builder.append(", marketwideAnalyticsAndRiskServiceStatus=").append(marketwideAnalyticsAndRiskServiceStatusRaw());
        }
        else {
            builder.append(", marketwideAnalyticsAndRiskServiceStatus=").append(marketwideAnalyticsAndRiskServiceStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
