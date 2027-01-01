package omi.flyweights.eurex.t7.eti.fbe.v15_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.MmRiskLimitActionType;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Mm Parameter Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MmParameterGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #exposureDuration()} starts, from the entry's start.
     */
    public static final int EXPOSURE_DURATION_OFFSET = 0;

    /**
     * Where {@link #cumQty()} starts, from the entry's start.
     */
    public static final int CUM_QTY_OFFSET = 8;

    /**
     * The decimal places of {@link #cumQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CUM_QTY_DECIMALS = 4;

    /**
     * Where {@link #delta()} starts, from the entry's start.
     */
    public static final int DELTA_OFFSET = 16;

    /**
     * The decimal places of {@link #delta()}: its raw integer is the value times ten to this power.
     */
    public static final int DELTA_DECIMALS = 4;

    /**
     * Where {@link #vega()} starts, from the entry's start.
     */
    public static final int VEGA_OFFSET = 24;

    /**
     * The decimal places of {@link #vega()}: its raw integer is the value times ten to this power.
     */
    public static final int VEGA_DECIMALS = 4;

    /**
     * Where {@link #pctCount()} starts, from the entry's start.
     */
    public static final int PCT_COUNT_OFFSET = 32;

    /**
     * Where {@link #targetPartyIdSessionId()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_ID_SESSION_ID_OFFSET = 36;

    /**
     * Where {@link #mmRiskLimitActionType()} starts, from the entry's start.
     */
    public static final int MM_RISK_LIMIT_ACTION_TYPE_OFFSET = 40;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MmParameterGrpCompEntry() {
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
     * Exposure Duration
     *
     * @return the value
     */
    public long exposureDuration() {
        return Codec.getLongLE(buffer, offset + EXPOSURE_DURATION_OFFSET);
    }

    /**
     * Cum Qty
     *
     * @return the raw integer, the value times ten to the power of CUM_QTY_DECIMALS
     */
    public long cumQty() {
        return Codec.getLongLE(buffer, offset + CUM_QTY_OFFSET);
    }

    /**
     * Delta
     *
     * @return the raw integer, the value times ten to the power of DELTA_DECIMALS
     */
    public long delta() {
        return Codec.getLongLE(buffer, offset + DELTA_OFFSET);
    }

    /**
     * Vega
     *
     * @return the raw integer, the value times ten to the power of VEGA_DECIMALS
     */
    public long vega() {
        return Codec.getLongLE(buffer, offset + VEGA_OFFSET);
    }

    /**
     * Pct Count
     *
     * @return the value
     */
    public int pctCount() {
        return Codec.getIntLE(buffer, offset + PCT_COUNT_OFFSET);
    }

    /**
     * Target Party Id Session Id
     *
     * @return the value
     */
    public long targetPartyIdSessionId() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Mm Risk Limit Action Type
     *
     * @return the value, or null when the protocol declares none for {@link #mmRiskLimitActionTypeRaw()}
     */
    public MmRiskLimitActionType mmRiskLimitActionType() {
        return MmRiskLimitActionType.get(mmRiskLimitActionTypeRaw());
    }

    /**
     * Mm Risk Limit Action Type
     *
     * @return the value as it was sent
     */
    public short mmRiskLimitActionTypeRaw() {
        return (short) (buffer.getByte(offset + MM_RISK_LIMIT_ACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("exposureDuration=").append(exposureDuration());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", delta=").append(delta());
        builder.append(", vega=").append(vega());
        builder.append(", pctCount=").append(pctCount());
        builder.append(", targetPartyIdSessionId=").append(targetPartyIdSessionId());
        MmRiskLimitActionType mmRiskLimitActionType = mmRiskLimitActionType();
        if (mmRiskLimitActionType == null) {
            builder.append(", mmRiskLimitActionType=").append(mmRiskLimitActionTypeRaw());
        }
        else {
            builder.append(", mmRiskLimitActionType=").append(mmRiskLimitActionType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
