package omi.flyweights.eurex.t7.eti.fbe.v11_1.groups;

import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.RiskLimitResult;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.TextView;

/**
 * One entry of Rra Update Base Party Ack Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RraUpdateBasePartyAckGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #partyDetailExecutingUnit()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_EXECUTING_UNIT_OFFSET = 0;

    /**
     * Where {@link #riskLimitResult()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_RESULT_OFFSET = 6;

    private final TextView partyDetailExecutingUnitView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RraUpdateBasePartyAckGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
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
     * Risk Limit Result
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitResultRaw()}
     */
    public RiskLimitResult riskLimitResult() {
        return RiskLimitResult.get(riskLimitResultRaw());
    }

    /**
     * Risk Limit Result
     *
     * @return the value as it was sent
     */
    public int riskLimitResultRaw() {
        return Codec.getShortLE(buffer, offset + RISK_LIMIT_RESULT_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("partyDetailExecutingUnit=").append(partyDetailExecutingUnit());
        RiskLimitResult riskLimitResult = riskLimitResult();
        if (riskLimitResult == null) {
            builder.append(", riskLimitResult=").append(riskLimitResultRaw());
        }
        else {
            builder.append(", riskLimitResult=").append(riskLimitResult.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
