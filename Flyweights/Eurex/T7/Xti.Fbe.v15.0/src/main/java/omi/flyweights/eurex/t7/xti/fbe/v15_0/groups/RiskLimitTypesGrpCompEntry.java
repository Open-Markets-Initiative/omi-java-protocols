package omi.flyweights.eurex.t7.xti.fbe.v15_0.groups;

import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.RiskLimitLevel;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.RiskLimitType;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Risk Limit Types Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RiskLimitTypesGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #riskLimitAmount()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_AMOUNT_OFFSET = 0;

    /**
     * The decimal places of {@link #riskLimitAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int RISK_LIMIT_AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #riskLimitType()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_TYPE_OFFSET = 8;

    /**
     * Where {@link #riskLimitLevel()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_LEVEL_OFFSET = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RiskLimitTypesGrpCompEntry() {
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
     * Risk Limit Amount
     *
     * @return the raw integer, the value times ten to the power of RISK_LIMIT_AMOUNT_DECIMALS
     */
    public long riskLimitAmount() {
        return Codec.getLongLE(buffer, offset + RISK_LIMIT_AMOUNT_OFFSET);
    }

    /**
     * Risk Limit Type
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitTypeRaw()}
     */
    public RiskLimitType riskLimitType() {
        return RiskLimitType.get(riskLimitTypeRaw());
    }

    /**
     * Risk Limit Type
     *
     * @return the value as it was sent
     */
    public short riskLimitTypeRaw() {
        return (short) (buffer.getByte(offset + RISK_LIMIT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Risk Limit Level
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitLevelRaw()}
     */
    public RiskLimitLevel riskLimitLevel() {
        return RiskLimitLevel.get(riskLimitLevelRaw());
    }

    /**
     * Risk Limit Level
     *
     * @return the value as it was sent
     */
    public short riskLimitLevelRaw() {
        return (short) (buffer.getByte(offset + RISK_LIMIT_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("riskLimitAmount=").append(riskLimitAmount());
        RiskLimitType riskLimitType = riskLimitType();
        if (riskLimitType == null) {
            builder.append(", riskLimitType=").append(riskLimitTypeRaw());
        }
        else {
            builder.append(", riskLimitType=").append(riskLimitType.name());
        }
        RiskLimitLevel riskLimitLevel = riskLimitLevel();
        if (riskLimitLevel == null) {
            builder.append(", riskLimitLevel=").append(riskLimitLevelRaw());
        }
        else {
            builder.append(", riskLimitLevel=").append(riskLimitLevel.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
