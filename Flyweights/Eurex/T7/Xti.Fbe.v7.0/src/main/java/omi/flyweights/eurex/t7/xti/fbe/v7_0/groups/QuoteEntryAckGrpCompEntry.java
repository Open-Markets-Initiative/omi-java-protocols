package omi.flyweights.eurex.t7.xti.fbe.v7_0.groups;

import omi.flyweights.eurex.t7.xti.fbe.v7_0.enums.QuoteEntryRejectReason;
import omi.flyweights.eurex.t7.xti.fbe.v7_0.enums.QuoteEntryStatus;
import omi.flyweights.eurex.t7.xti.fbe.v7_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v7_0.types.Flyweight;

/**
 * One entry of Quote Entry Ack Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteEntryAckGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #bidCxlSize()} starts, from the entry's start.
     */
    public static final int BID_CXL_SIZE_OFFSET = 8;

    /**
     * The decimal places of {@link #bidCxlSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_CXL_SIZE_DECIMALS = 4;

    /**
     * Where {@link #offerCxlSize()} starts, from the entry's start.
     */
    public static final int OFFER_CXL_SIZE_OFFSET = 16;

    /**
     * The decimal places of {@link #offerCxlSize()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_CXL_SIZE_DECIMALS = 4;

    /**
     * Where {@link #quoteEntryRejectReason()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_REJECT_REASON_OFFSET = 24;

    /**
     * Where {@link #quoteEntryStatus()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_STATUS_OFFSET = 28;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteEntryAckGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Bid Cxl Size
     *
     * @return the raw integer, the value times ten to the power of BID_CXL_SIZE_DECIMALS
     */
    public long bidCxlSize() {
        return Codec.getLongLE(buffer, offset + BID_CXL_SIZE_OFFSET);
    }

    /**
     * Offer Cxl Size
     *
     * @return the raw integer, the value times ten to the power of OFFER_CXL_SIZE_DECIMALS
     */
    public long offerCxlSize() {
        return Codec.getLongLE(buffer, offset + OFFER_CXL_SIZE_OFFSET);
    }

    /**
     * Quote Entry Reject Reason
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEntryRejectReasonRaw()}
     */
    public QuoteEntryRejectReason quoteEntryRejectReason() {
        return QuoteEntryRejectReason.get(quoteEntryRejectReasonRaw());
    }

    /**
     * Quote Entry Reject Reason
     *
     * @return the value as it was sent
     */
    public long quoteEntryRejectReasonRaw() {
        return Codec.getIntLE(buffer, offset + QUOTE_ENTRY_REJECT_REASON_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote Entry Status
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEntryStatusRaw()}
     */
    public QuoteEntryStatus quoteEntryStatus() {
        return QuoteEntryStatus.get(quoteEntryStatusRaw());
    }

    /**
     * Quote Entry Status
     *
     * @return the value as it was sent
     */
    public short quoteEntryStatusRaw() {
        return (short) (buffer.getByte(offset + QUOTE_ENTRY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", bidCxlSize=").append(bidCxlSize());
        builder.append(", offerCxlSize=").append(offerCxlSize());
        QuoteEntryRejectReason quoteEntryRejectReason = quoteEntryRejectReason();
        if (quoteEntryRejectReason == null) {
            builder.append(", quoteEntryRejectReason=").append(quoteEntryRejectReasonRaw());
        }
        else {
            builder.append(", quoteEntryRejectReason=").append(quoteEntryRejectReason.name());
        }
        QuoteEntryStatus quoteEntryStatus = quoteEntryStatus();
        if (quoteEntryStatus == null) {
            builder.append(", quoteEntryStatus=").append(quoteEntryStatusRaw());
        }
        else {
            builder.append(", quoteEntryStatus=").append(quoteEntryStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
