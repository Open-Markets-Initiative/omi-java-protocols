package omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums.AggressorSide;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums.MdUpdateAction;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Trade Summary Long Group.
 *
 * <p>
 * Number of Trade Summary entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshTradeSummaryLongGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #mdEntryPxEx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_EX_OFFSET = 0;

    /**
     * The decimal places of {@link #mdEntryPxEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_EX_DECIMALS = 9;

    /**
     * Where {@link #mdEntrySize()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 8;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 16;

    /**
     * Where {@link #rptSeq()} starts, from the entry's start.
     */
    public static final int RPT_SEQ_OFFSET = 20;

    /**
     * Where {@link #numberOfOrders()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ORDERS_OFFSET = 24;

    /**
     * Where {@link #mdTradeEntry()} starts, from the entry's start.
     */
    public static final int MD_TRADE_ENTRY_OFFSET = 28;

    /**
     * Where {@link #aggressorSide()} starts, from the entry's start.
     */
    public static final int AGGRESSOR_SIDE_OFFSET = 32;

    /**
     * Where {@link #mdUpdateAction()} starts, from the entry's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 33;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshTradeSummaryLongGroupEntry() {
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
     * Consolidated trade quantity, notional
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdEntrySize() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OFFSET);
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
     * The total number of real orders per instrument that participated in a match step within a match event
     *
     * @return the value
     */
    public int numberOfOrders() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ORDERS_OFFSET);
    }

    /**
     * Market Data Trade Entry ID
     *
     * @return the value
     */
    public long mdTradeEntry() {
        return Codec.getIntLE(buffer, offset + MD_TRADE_ENTRY_OFFSET) & 0xFFFFFFFFL;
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("mdEntryPxEx=").append(mdEntryPxEx());
        builder.append(", mdEntrySize=").append(Long.toUnsignedString(mdEntrySize()));
        builder.append(", securityId=").append(securityId());
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", numberOfOrders=").append(numberOfOrders());
        builder.append(", mdTradeEntry=").append(mdTradeEntry());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
