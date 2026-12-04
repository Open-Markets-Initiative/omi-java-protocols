package omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.RiskLimitTypesGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.RiskLimitTypesGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Message;

/**
 * Represents the OverallRiskLimitsReport message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OverallRiskLimitsReport extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Overall Risk Limits Report";

    /**
     * The least length of the message in bytes, with no Risk Limit Types Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 66;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #riskLimitReportId()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_REPORT_ID_OFFSET = 26;

    /**
     * Where {@link #throttleTimeInterval()} starts, from the message's start.
     */
    public static final int THROTTLE_TIME_INTERVAL_OFFSET = 34;

    /**
     * Where {@link #aggregatedGrossAmount()} starts, from the message's start.
     */
    public static final int AGGREGATED_GROSS_AMOUNT_OFFSET = 42;

    /**
     * The decimal places of {@link #aggregatedGrossAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int AGGREGATED_GROSS_AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #aggregatedNetAmount()} starts, from the message's start.
     */
    public static final int AGGREGATED_NET_AMOUNT_OFFSET = 50;

    /**
     * The decimal places of {@link #aggregatedNetAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int AGGREGATED_NET_AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #partyIdSponsoredAccessUnit()} starts, from the message's start.
     */
    public static final int PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET = 58;

    /**
     * Where {@link #noRiskLimitTypes()} starts, from the message's start.
     */
    public static final int NO_RISK_LIMIT_TYPES_OFFSET = 62;

    /**
     * Where {@link #riskLimitTypesGrpComp()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_TYPES_GRP_COMP_OFFSET = 66;

    private final RiskLimitTypesGrpCompList riskLimitTypesGrpCompList = new RiskLimitTypesGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OverallRiskLimitsReport() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Risk Limit Types Grp Comp entries as {@link #noRiskLimitTypes()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = RISK_LIMIT_TYPES_GRP_COMP_OFFSET + (long) noRiskLimitTypes() * RiskLimitTypesGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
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
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Risk Limit Report Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long riskLimitReportId() {
        return Codec.getLongLE(buffer, offset + RISK_LIMIT_REPORT_ID_OFFSET);
    }

    /**
     * Throttle Time Interval
     *
     * @return the value
     */
    public long throttleTimeInterval() {
        return Codec.getLongLE(buffer, offset + THROTTLE_TIME_INTERVAL_OFFSET);
    }

    /**
     * Aggregated Gross Amount
     *
     * @return the raw integer, the value times ten to the power of AGGREGATED_GROSS_AMOUNT_DECIMALS
     */
    public long aggregatedGrossAmount() {
        return Codec.getLongLE(buffer, offset + AGGREGATED_GROSS_AMOUNT_OFFSET);
    }

    /**
     * Aggregated Net Amount
     *
     * @return the raw integer, the value times ten to the power of AGGREGATED_NET_AMOUNT_DECIMALS
     */
    public long aggregatedNetAmount() {
        return Codec.getLongLE(buffer, offset + AGGREGATED_NET_AMOUNT_OFFSET);
    }

    /**
     * Party Id Sponsored Access Unit
     *
     * @return the value
     */
    public long partyIdSponsoredAccessUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * No Risk Limit Types
     *
     * @return the value
     */
    public short noRiskLimitTypes() {
        return (short) (buffer.getByte(offset + NO_RISK_LIMIT_TYPES_OFFSET) & 0xFF);
    }

    /**
     * Risk Limit Types Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noRiskLimitTypes()} counts
     */
    public RiskLimitTypesGrpCompList riskLimitTypesGrpComp() {
        return riskLimitTypesGrpCompList.wrap(buffer, offset + RISK_LIMIT_TYPES_GRP_COMP_OFFSET, (int) noRiskLimitTypes());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", riskLimitReportId=").append(Long.toUnsignedString(riskLimitReportId()));
        builder.append(", throttleTimeInterval=").append(throttleTimeInterval());
        builder.append(", aggregatedGrossAmount=").append(aggregatedGrossAmount());
        builder.append(", aggregatedNetAmount=").append(aggregatedNetAmount());
        builder.append(", partyIdSponsoredAccessUnit=").append(partyIdSponsoredAccessUnit());
        builder.append(", noRiskLimitTypes=").append(noRiskLimitTypes());
        builder.append(", riskLimitTypesGrpComp=[");
        RiskLimitTypesGrpCompList entries = riskLimitTypesGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
