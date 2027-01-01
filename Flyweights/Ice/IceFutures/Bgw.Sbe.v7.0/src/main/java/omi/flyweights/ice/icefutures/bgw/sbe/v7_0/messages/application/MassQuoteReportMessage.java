package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.QuoteAckStatus;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.QuoteRejectReason;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.RiskProtectionReset;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.ReportQuoteSetsGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.ReportQuoteSetsGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the MassQuoteReportMessage message from the Bgw protocol.
 *
 * <p>
 * MassQuoteReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Report Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 156;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 0;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 8;

    /**
     * Where {@link #riskProtectionReset()} starts, from the message's start.
     */
    public static final int RISK_PROTECTION_RESET_OFFSET = 28;

    /**
     * Where {@link #quoteAckStatus()} starts, from the message's start.
     */
    public static final int QUOTE_ACK_STATUS_OFFSET = 29;

    /**
     * Where {@link #quoteRejectReason()} starts, from the message's start.
     */
    public static final int QUOTE_REJECT_REASON_OFFSET = 31;

    /**
     * Where {@link #transactTimeOptional()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OPTIONAL_OFFSET = 32;

    /**
     * Where {@link #meAcceptanceTimeOptional()} starts, from the message's start.
     */
    public static final int ME_ACCEPTANCE_TIME_OPTIONAL_OFFSET = 40;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 48;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 52;

    /**
     * Where {@link #reportQuoteSetsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int REPORT_QUOTE_SETS_GROUPS_BLOCK_LENGTH_OFFSET = 152;

    /**
     * Where {@link #reportQuoteSetsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int REPORT_QUOTE_SETS_GROUPS_NUM_IN_GROUP_OFFSET = 154;

    /**
     * Where {@link #reportQuoteSetsGroup()} starts, from the message's start.
     */
    public static final int REPORT_QUOTE_SETS_GROUP_OFFSET = 156;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(100, (byte) '\u0000', false, true);

    private final ReportQuoteSetsGroupList reportQuoteSetsGroupList = new ReportQuoteSetsGroupList();

    private int reportQuoteSetsGroupStart;

    private int reportQuoteSetsGroupCount;

    private int reportQuoteSetsGroupStride;

    private int reportQuoteSetsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteReportMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = REPORT_QUOTE_SETS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = reportQuoteSetsGroupsNumInGroup();
        stride = reportQuoteSetsGroupsBlockLength();
        if (stride < ReportQuoteSetsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Report Message states its Report Quote Sets Group entries are " + stride + " bytes, fewer than the " + ReportQuoteSetsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        reportQuoteSetsGroupStart = (int) at;
        reportQuoteSetsGroupCount = (int) count;
        reportQuoteSetsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        reportQuoteSetsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * quoteID
     *
     * @return the value
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * riskProtectionReset
     *
     * @return the value, or null when the protocol declares none for {@link #riskProtectionResetRaw()}
     */
    public RiskProtectionReset riskProtectionReset() {
        return RiskProtectionReset.get(riskProtectionResetRaw());
    }

    /**
     * riskProtectionReset
     *
     * @return the value as it was sent
     */
    public short riskProtectionResetRaw() {
        return (short) (buffer.getByte(offset + RISK_PROTECTION_RESET_OFFSET) & 0xFF);
    }

    /**
     * quoteAckStatus
     *
     * @return the value, or null when the protocol declares none for {@link #quoteAckStatusRaw()}
     */
    public QuoteAckStatus quoteAckStatus() {
        return QuoteAckStatus.get(quoteAckStatusRaw());
    }

    /**
     * quoteAckStatus
     *
     * @return the value as it was sent
     */
    public int quoteAckStatusRaw() {
        return Codec.getShortLE(buffer, offset + QUOTE_ACK_STATUS_OFFSET) & 0xFFFF;
    }

    /**
     * quoteRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #quoteRejectReasonRaw()}
     */
    public QuoteRejectReason quoteRejectReason() {
        return QuoteRejectReason.get(quoteRejectReasonRaw());
    }

    /**
     * quoteRejectReason
     *
     * @return the value as it was sent
     */
    public short quoteRejectReasonRaw() {
        return (short) (buffer.getByte(offset + QUOTE_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeOptional() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OPTIONAL_OFFSET);
    }

    /**
     * meAcceptanceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long meAcceptanceTimeOptional() {
        return Codec.getLongLE(buffer, offset + ME_ACCEPTANCE_TIME_OPTIONAL_OFFSET);
    }

    /**
     * exchangeCode
     *
     * @return the value
     */
    public int exchangeCode() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_CODE_OFFSET);
    }

    /**
     * text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int reportQuoteSetsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + REPORT_QUOTE_SETS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int reportQuoteSetsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + REPORT_QUOTE_SETS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * noQuoteSets
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #reportQuoteSetsGroupsNumInGroup()} counts
     */
    public ReportQuoteSetsGroupList reportQuoteSetsGroup() {
        return reportQuoteSetsGroupList.wrap(buffer, offset + reportQuoteSetsGroupStart, reportQuoteSetsGroupCount, reportQuoteSetsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quoteId=").append(quoteId());
        builder.append(", originatorUserId=").append(originatorUserId());
        RiskProtectionReset riskProtectionReset = riskProtectionReset();
        if (riskProtectionReset == null) {
            builder.append(", riskProtectionReset=").append(riskProtectionResetRaw());
        }
        else {
            builder.append(", riskProtectionReset=").append(riskProtectionReset.name());
        }
        QuoteAckStatus quoteAckStatus = quoteAckStatus();
        if (quoteAckStatus == null) {
            builder.append(", quoteAckStatus=").append(quoteAckStatusRaw());
        }
        else {
            builder.append(", quoteAckStatus=").append(quoteAckStatus.name());
        }
        QuoteRejectReason quoteRejectReason = quoteRejectReason();
        if (quoteRejectReason == null) {
            builder.append(", quoteRejectReason=").append(quoteRejectReasonRaw());
        }
        else {
            builder.append(", quoteRejectReason=").append(quoteRejectReason.name());
        }
        builder.append(", transactTimeOptional=").append(transactTimeOptional());
        builder.append(", meAcceptanceTimeOptional=").append(meAcceptanceTimeOptional());
        builder.append(", exchangeCode=").append(exchangeCode());
        builder.append(", text=").append(text());
        builder.append(", reportQuoteSetsGroupsBlockLength=").append(reportQuoteSetsGroupsBlockLength());
        builder.append(", reportQuoteSetsGroupsNumInGroup=").append(reportQuoteSetsGroupsNumInGroup());
        builder.append(", reportQuoteSetsGroup=[");
        ReportQuoteSetsGroupList entries = reportQuoteSetsGroup();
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
