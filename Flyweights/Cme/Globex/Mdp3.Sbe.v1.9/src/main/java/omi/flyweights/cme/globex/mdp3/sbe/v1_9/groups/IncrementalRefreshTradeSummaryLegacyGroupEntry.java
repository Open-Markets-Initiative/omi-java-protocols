package omi.flyweights.cme.globex.mdp3.sbe.v1_9.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_9.enums.AggressorSide;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.enums.MdUpdateAction;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Trade Summary Legacy Group.
 *
 * <p>
 * Number of Trade Summary entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshTradeSummaryLegacyGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #mdEntryPx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OFFSET = 0;

    /**
     * The decimal places of {@link #mdEntryPx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_DECIMALS = 7;

    /**
     * Where {@link #mdEntrySizeShort()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_SHORT_OFFSET = 8;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 12;

    /**
     * Where {@link #rptSeq()} starts, from the entry's start.
     */
    public static final int RPT_SEQ_OFFSET = 16;

    /**
     * Where {@link #numberOfOrdersOptional()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ORDERS_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #aggressorSide()} starts, from the entry's start.
     */
    public static final int AGGRESSOR_SIDE_OFFSET = 24;

    /**
     * Where {@link #mdUpdateAction()} starts, from the entry's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 25;

    /**
     * Where {@link #mdTradeEntryId()} starts, from the entry's start.
     */
    public static final int MD_TRADE_ENTRY_ID_OFFSET = 26;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshTradeSummaryLegacyGroupEntry() {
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
     * Market Data entry price
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_DECIMALS
     */
    public long mdEntryPx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OFFSET);
    }

    /**
     * Cumulative traded volume
     *
     * @return the value
     */
    public int mdEntrySizeShort() {
        return Codec.getIntLE(buffer, offset + MD_ENTRY_SIZE_SHORT_OFFSET);
    }

    /**
     * Unique instrument ID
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
     * In Book entry - aggregate number of orders at given price level
     *
     * @return the value
     */
    public int numberOfOrdersOptional() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ORDERS_OPTIONAL_OFFSET);
    }

    /**
     * Indicates which side is the aggressor or if there is no aggressor
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorSideRaw()}
     */
    public AggressorSide aggressorSide() {
        return AggressorSide.get(aggressorSideRaw());
    }

    /**
     * Indicates which side is the aggressor or if there is no aggressor
     *
     * @return the value as it was sent
     */
    public short aggressorSideRaw() {
        return (short) (buffer.getByte(offset + AGGRESSOR_SIDE_OFFSET) & 0xFF);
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
     * Market Data Trade entry ID
     *
     * @return the value
     */
    public long mdTradeEntryId() {
        return Codec.getIntLE(buffer, offset + MD_TRADE_ENTRY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("mdEntryPx=").append(mdEntryPx());
        builder.append(", mdEntrySizeShort=").append(mdEntrySizeShort());
        builder.append(", securityId=").append(securityId());
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", numberOfOrdersOptional=").append(numberOfOrdersOptional());
        AggressorSide aggressorSide = aggressorSide();
        if (aggressorSide == null) {
            builder.append(", aggressorSide=").append(aggressorSideRaw());
        }
        else {
            builder.append(", aggressorSide=").append(aggressorSide.name());
        }
        MdUpdateAction mdUpdateAction = mdUpdateAction();
        if (mdUpdateAction == null) {
            builder.append(", mdUpdateAction=").append(mdUpdateActionRaw());
        }
        else {
            builder.append(", mdUpdateAction=").append(mdUpdateAction.name());
        }
        builder.append(", mdTradeEntryId=").append(mdTradeEntryId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
