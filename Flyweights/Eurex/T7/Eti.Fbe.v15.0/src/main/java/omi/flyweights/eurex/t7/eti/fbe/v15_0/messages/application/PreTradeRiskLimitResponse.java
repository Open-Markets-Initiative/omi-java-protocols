package omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.PartyDetailStatus;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.RiskLimitPlatform;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.groups.RiskLimitsRptGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.groups.RiskLimitsRptGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.TextView;

/**
 * Represents the PreTradeRiskLimitResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PreTradeRiskLimitResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Pre Trade Risk Limit Response";

    /**
     * The least length of the message in bytes, with no Risk Limits Rpt Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 74;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #trdRegTsTimeIn()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_IN_OFFSET = 10;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 18;

    /**
     * Where {@link #responseIn()} starts, from the message's start.
     */
    public static final int RESPONSE_IN_OFFSET = 26;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 34;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 42;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 46;

    /**
     * Where {@link #riskLimitReportId()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_REPORT_ID_OFFSET = 50;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 58;

    /**
     * Where {@link #noRiskLimits()} starts, from the message's start.
     */
    public static final int NO_RISK_LIMITS_OFFSET = 62;

    /**
     * Where {@link #partyDetailStatus()} starts, from the message's start.
     */
    public static final int PARTY_DETAIL_STATUS_OFFSET = 63;

    /**
     * Where {@link #riskLimitPlatform()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_PLATFORM_OFFSET = 64;

    /**
     * Where {@link #partyDetailExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_DETAIL_EXECUTING_UNIT_OFFSET = 65;

    /**
     * Where {@link #riskLimitsRptGrpComp()} starts, from the message's start.
     */
    public static final int RISK_LIMITS_RPT_GRP_COMP_OFFSET = 74;

    private final TextView partyDetailExecutingUnitView = new TextView(5, (byte) ' ', false, true);

    private final RiskLimitsRptGrpCompList riskLimitsRptGrpCompList = new RiskLimitsRptGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PreTradeRiskLimitResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Risk Limits Rpt Grp Comp entries as {@link #noRiskLimits()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = RISK_LIMITS_RPT_GRP_COMP_OFFSET + (long) noRiskLimits() * RiskLimitsRptGrpCompEntry.BYTE_LENGTH;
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
     * Trd Reg Ts Time In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeIn() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_IN_OFFSET);
    }

    /**
     * Trd Reg Ts Time Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeOut() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_OUT_OFFSET);
    }

    /**
     * Response In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long responseIn() {
        return Codec.getLongLE(buffer, offset + RESPONSE_IN_OFFSET);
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
     * Risk Limit Report Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long riskLimitReportId() {
        return Codec.getLongLE(buffer, offset + RISK_LIMIT_REPORT_ID_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * No Risk Limits
     *
     * @return the value
     */
    public short noRiskLimits() {
        return (short) (buffer.getByte(offset + NO_RISK_LIMITS_OFFSET) & 0xFF);
    }

    /**
     * Party Detail Status
     *
     * @return the value, or null when the protocol declares none for {@link #partyDetailStatusRaw()}
     */
    public PartyDetailStatus partyDetailStatus() {
        return PartyDetailStatus.get(partyDetailStatusRaw());
    }

    /**
     * Party Detail Status
     *
     * @return the value as it was sent
     */
    public short partyDetailStatusRaw() {
        return (short) (buffer.getByte(offset + PARTY_DETAIL_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Risk Limit Platform
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitPlatformRaw()}
     */
    public RiskLimitPlatform riskLimitPlatform() {
        return RiskLimitPlatform.get(riskLimitPlatformRaw());
    }

    /**
     * Risk Limit Platform
     *
     * @return the value as it was sent
     */
    public short riskLimitPlatformRaw() {
        return (short) (buffer.getByte(offset + RISK_LIMIT_PLATFORM_OFFSET) & 0xFF);
    }

    /**
     * Party Detail Executing Unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyDetailExecutingUnit() {
        return partyDetailExecutingUnitView.wrap(buffer, offset + PARTY_DETAIL_EXECUTING_UNIT_OFFSET);
    }

    /**
     * Party Detail Executing Unit
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyDetailExecutingUnitRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_DETAIL_EXECUTING_UNIT_OFFSET);
    }

    /**
     * Risk Limits Rpt Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noRiskLimits()} counts
     */
    public RiskLimitsRptGrpCompList riskLimitsRptGrpComp() {
        return riskLimitsRptGrpCompList.wrap(buffer, offset + RISK_LIMITS_RPT_GRP_COMP_OFFSET, (int) noRiskLimits());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", trdRegTsTimeIn=").append(trdRegTsTimeIn());
        builder.append(", trdRegTsTimeOut=").append(trdRegTsTimeOut());
        builder.append(", responseIn=").append(responseIn());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", riskLimitReportId=").append(Long.toUnsignedString(riskLimitReportId()));
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", noRiskLimits=").append(noRiskLimits());
        PartyDetailStatus partyDetailStatus = partyDetailStatus();
        if (partyDetailStatus == null) {
            builder.append(", partyDetailStatus=").append(partyDetailStatusRaw());
        }
        else {
            builder.append(", partyDetailStatus=").append(partyDetailStatus.name());
        }
        RiskLimitPlatform riskLimitPlatform = riskLimitPlatform();
        if (riskLimitPlatform == null) {
            builder.append(", riskLimitPlatform=").append(riskLimitPlatformRaw());
        }
        else {
            builder.append(", riskLimitPlatform=").append(riskLimitPlatform.name());
        }
        builder.append(", partyDetailExecutingUnit=").append(partyDetailExecutingUnit());
        builder.append(", riskLimitsRptGrpComp=[");
        RiskLimitsRptGrpCompList entries = riskLimitsRptGrpComp();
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
