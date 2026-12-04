package omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.MarketwideAnalyticsAndRiskServiceStatus;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.RiskControlRtmServiceStatus;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Message;

/**
 * Represents the ServiceAvailabilityMarketBroadcast message from the Edci protocol.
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
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #riskControlRtmServiceStatus()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_RTM_SERVICE_STATUS_OFFSET = 10;

    /**
     * Where {@link #marketwideAnalyticsAndRiskServiceStatus()} starts, from the message's start.
     */
    public static final int MARKETWIDE_ANALYTICS_AND_RISK_SERVICE_STATUS_OFFSET = 11;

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
