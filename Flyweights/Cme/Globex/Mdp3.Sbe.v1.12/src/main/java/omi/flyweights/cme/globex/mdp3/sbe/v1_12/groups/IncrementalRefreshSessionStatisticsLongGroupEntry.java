package omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums.MdEntryTypeStatistics;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums.MdUpdateAction;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums.OpenCloseSettlFlag;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Session Statistics Long Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshSessionStatisticsLongGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #mdEntryPxEx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_EX_OFFSET = 0;

    /**
     * The decimal places of {@link #mdEntryPxEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_EX_DECIMALS = 9;

    /**
     * Where {@link #mdEntrySizeOptional()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OPTIONAL_OFFSET = 8;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 16;

    /**
     * Where {@link #rptSeq()} starts, from the entry's start.
     */
    public static final int RPT_SEQ_OFFSET = 20;

    /**
     * Where {@link #openCloseSettlFlag()} starts, from the entry's start.
     */
    public static final int OPEN_CLOSE_SETTL_FLAG_OFFSET = 24;

    /**
     * Where {@link #mdUpdateAction()} starts, from the entry's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 25;

    /**
     * Where {@link #mdEntryTypeStatistics()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_STATISTICS_OFFSET = 26;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshSessionStatisticsLongGroupEntry() {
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
     * Trade price
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_EX_DECIMALS
     */
    public long mdEntryPxEx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_EX_OFFSET);
    }

    /**
     * Aggregate booked qty at price level, notional
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdEntrySizeOptional() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OPTIONAL_OFFSET);
    }

    /**
     * Security ID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Sequence number of the last Market Data entry processed for the instrument
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Flag describing IOP and Open Price entries
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseSettlFlagRaw()}
     */
    public OpenCloseSettlFlag openCloseSettlFlag() {
        return OpenCloseSettlFlag.get(openCloseSettlFlagRaw());
    }

    /**
     * Flag describing IOP and Open Price entries
     *
     * @return the value as it was sent
     */
    public short openCloseSettlFlagRaw() {
        return (short) (buffer.getByte(offset + OPEN_CLOSE_SETTL_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Market Data update action
     *
     * @return the value, or null when the protocol declares none for {@link #mdUpdateActionRaw()}
     */
    public MdUpdateAction mdUpdateAction() {
        return MdUpdateAction.get(mdUpdateActionRaw());
    }

    /**
     * Market Data update action
     *
     * @return the value as it was sent
     */
    public short mdUpdateActionRaw() {
        return (short) (buffer.getByte(offset + MD_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Market Data entry type
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeStatisticsRaw()}
     */
    public MdEntryTypeStatistics mdEntryTypeStatistics() {
        return MdEntryTypeStatistics.get(mdEntryTypeStatisticsRaw());
    }

    /**
     * Market Data entry type
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeStatisticsRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_STATISTICS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("mdEntryPxEx=").append(mdEntryPxEx());
        builder.append(", mdEntrySizeOptional=").append(Long.toUnsignedString(mdEntrySizeOptional()));
        builder.append(", securityId=").append(securityId());
        builder.append(", rptSeq=").append(rptSeq());
        OpenCloseSettlFlag openCloseSettlFlag = openCloseSettlFlag();
        if (openCloseSettlFlag == null) {
            builder.append(", openCloseSettlFlag=").append(openCloseSettlFlagRaw());
        }
        else {
            builder.append(", openCloseSettlFlag=").append(openCloseSettlFlag.name());
        }
        MdUpdateAction mdUpdateAction = mdUpdateAction();
        if (mdUpdateAction == null) {
            builder.append(", mdUpdateAction=").append(mdUpdateActionRaw());
        }
        else {
            builder.append(", mdUpdateAction=").append(mdUpdateAction.name());
        }
        MdEntryTypeStatistics mdEntryTypeStatistics = mdEntryTypeStatistics();
        if (mdEntryTypeStatistics == null) {
            builder.append(", mdEntryTypeStatistics=").append(mdEntryTypeStatisticsRaw());
        }
        else {
            builder.append(", mdEntryTypeStatistics=").append(mdEntryTypeStatistics.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
