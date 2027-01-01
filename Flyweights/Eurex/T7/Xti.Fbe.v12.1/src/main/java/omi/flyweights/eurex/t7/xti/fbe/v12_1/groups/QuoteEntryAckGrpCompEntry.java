package omi.flyweights.eurex.t7.xti.fbe.v12_1.groups;

import omi.flyweights.eurex.t7.xti.fbe.v12_1.enums.QuoteEntryRejectReason;
import omi.flyweights.eurex.t7.xti.fbe.v12_1.enums.QuoteEntryStatus;
import omi.flyweights.eurex.t7.xti.fbe.v12_1.enums.Side;
import omi.flyweights.eurex.t7.xti.fbe.v12_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v12_1.types.Flyweight;
import org.agrona.DirectBuffer;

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
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #cxlSize()} starts, from the entry's start.
     */
    public static final int CXL_SIZE_OFFSET = 8;

    /**
     * The decimal places of {@link #cxlSize()}: its raw integer is the value times ten to this power.
     */
    public static final int CXL_SIZE_DECIMALS = 4;

    /**
     * Where {@link #quoteEntryRejectReason()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_REJECT_REASON_OFFSET = 16;

    /**
     * Where {@link #quoteEntryStatus()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_STATUS_OFFSET = 20;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 21;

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
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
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
     * Cxl Size
     *
     * @return the raw integer, the value times ten to the power of CXL_SIZE_DECIMALS
     */
    public long cxlSize() {
        return Codec.getLongLE(buffer, offset + CXL_SIZE_OFFSET);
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
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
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
        builder.append(", cxlSize=").append(cxlSize());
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
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
