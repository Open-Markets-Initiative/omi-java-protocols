package omi.flyweights.eurex.t7.eti.fbe.v11_1.groups;

import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Rra Update Base Party Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RraUpdateBasePartyGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #remainingRiskAllowanceBaseLong()} starts, from the entry's start.
     */
    public static final int REMAINING_RISK_ALLOWANCE_BASE_LONG_OFFSET = 0;

    /**
     * The decimal places of {@link #remainingRiskAllowanceBaseLong()}: its raw integer is the value times ten to this power.
     */
    public static final int REMAINING_RISK_ALLOWANCE_BASE_LONG_DECIMALS = 8;

    /**
     * Where {@link #remainingRiskAllowanceBaseShort()} starts, from the entry's start.
     */
    public static final int REMAINING_RISK_ALLOWANCE_BASE_SHORT_OFFSET = 8;

    /**
     * The decimal places of {@link #remainingRiskAllowanceBaseShort()}: its raw integer is the value times ten to this power.
     */
    public static final int REMAINING_RISK_ALLOWANCE_BASE_SHORT_DECIMALS = 8;

    /**
     * Where {@link #riskLimitId()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_ID_OFFSET = 16;

    /**
     * Where {@link #partyDetailExecutingUnit()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_EXECUTING_UNIT_OFFSET = 20;

    private final TextView partyDetailExecutingUnitView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RraUpdateBasePartyGrpCompEntry() {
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
     * Remaining Risk Allowance Base Long
     *
     * @return the raw integer, the value times ten to the power of REMAINING_RISK_ALLOWANCE_BASE_LONG_DECIMALS
     */
    public long remainingRiskAllowanceBaseLong() {
        return Codec.getLongLE(buffer, offset + REMAINING_RISK_ALLOWANCE_BASE_LONG_OFFSET);
    }

    /**
     * Remaining Risk Allowance Base Short
     *
     * @return the raw integer, the value times ten to the power of REMAINING_RISK_ALLOWANCE_BASE_SHORT_DECIMALS
     */
    public long remainingRiskAllowanceBaseShort() {
        return Codec.getLongLE(buffer, offset + REMAINING_RISK_ALLOWANCE_BASE_SHORT_OFFSET);
    }

    /**
     * Risk Limit Id
     *
     * @return the value
     */
    public long riskLimitId() {
        return Codec.getIntLE(buffer, offset + RISK_LIMIT_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("remainingRiskAllowanceBaseLong=").append(remainingRiskAllowanceBaseLong());
        builder.append(", remainingRiskAllowanceBaseShort=").append(remainingRiskAllowanceBaseShort());
        builder.append(", riskLimitId=").append(riskLimitId());
        builder.append(", partyDetailExecutingUnit=").append(partyDetailExecutingUnit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
