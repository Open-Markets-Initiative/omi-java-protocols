package omi.flyweights.eurex.t7.xti.fbe.v15_0.groups;

import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.RiskLimitGroupStatus;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.RiskLimitRequestingPartyRole;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.RiskLimitType;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.RiskLimitViolationIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Risk Limits Rpt Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RiskLimitsRptGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #riskLimitAmount()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_AMOUNT_OFFSET = 0;

    /**
     * The decimal places of {@link #riskLimitAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int RISK_LIMIT_AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #riskLimitOpenAmount()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_OPEN_AMOUNT_OFFSET = 8;

    /**
     * The decimal places of {@link #riskLimitOpenAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int RISK_LIMIT_OPEN_AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #riskLimitNetPositionAmount()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_NET_POSITION_AMOUNT_OFFSET = 16;

    /**
     * The decimal places of {@link #riskLimitNetPositionAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int RISK_LIMIT_NET_POSITION_AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #activationDate()} starts, from the entry's start.
     */
    public static final int ACTIVATION_DATE_OFFSET = 24;

    /**
     * Where {@link #riskLimitType()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_TYPE_OFFSET = 28;

    /**
     * Where {@link #riskLimitRequestingPartyRole()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_REQUESTING_PARTY_ROLE_OFFSET = 29;

    /**
     * Where {@link #riskLimitViolationIndicator()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_VIOLATION_INDICATOR_OFFSET = 30;

    /**
     * Where {@link #riskLimitGroupStatus()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_GROUP_STATUS_OFFSET = 31;

    /**
     * Where {@link #riskLimitGroup()} starts, from the entry's start.
     */
    public static final int RISK_LIMIT_GROUP_OFFSET = 32;

    private final TextView riskLimitGroupView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RiskLimitsRptGrpCompEntry() {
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
     * Risk Limit Open Amount
     *
     * @return the raw integer, the value times ten to the power of RISK_LIMIT_OPEN_AMOUNT_DECIMALS
     */
    public long riskLimitOpenAmount() {
        return Codec.getLongLE(buffer, offset + RISK_LIMIT_OPEN_AMOUNT_OFFSET);
    }

    /**
     * Risk Limit Net Position Amount
     *
     * @return the raw integer, the value times ten to the power of RISK_LIMIT_NET_POSITION_AMOUNT_DECIMALS
     */
    public long riskLimitNetPositionAmount() {
        return Codec.getLongLE(buffer, offset + RISK_LIMIT_NET_POSITION_AMOUNT_OFFSET);
    }

    /**
     * Activation Date
     *
     * @return the value
     */
    public long activationDate() {
        return Codec.getIntLE(buffer, offset + ACTIVATION_DATE_OFFSET) & 0xFFFFFFFFL;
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
     * Risk Limit Requesting Party Role
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitRequestingPartyRoleRaw()}
     */
    public RiskLimitRequestingPartyRole riskLimitRequestingPartyRole() {
        return RiskLimitRequestingPartyRole.get(riskLimitRequestingPartyRoleRaw());
    }

    /**
     * Risk Limit Requesting Party Role
     *
     * @return the value as it was sent
     */
    public short riskLimitRequestingPartyRoleRaw() {
        return (short) (buffer.getByte(offset + RISK_LIMIT_REQUESTING_PARTY_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Risk Limit Violation Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitViolationIndicatorRaw()}
     */
    public RiskLimitViolationIndicator riskLimitViolationIndicator() {
        return RiskLimitViolationIndicator.get(riskLimitViolationIndicatorRaw());
    }

    /**
     * Risk Limit Violation Indicator
     *
     * @return the value as it was sent
     */
    public short riskLimitViolationIndicatorRaw() {
        return (short) (buffer.getByte(offset + RISK_LIMIT_VIOLATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Risk Limit Group Status
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitGroupStatusRaw()}
     */
    public RiskLimitGroupStatus riskLimitGroupStatus() {
        return RiskLimitGroupStatus.get(riskLimitGroupStatusRaw());
    }

    /**
     * Risk Limit Group Status
     *
     * @return the value as it was sent
     */
    public short riskLimitGroupStatusRaw() {
        return (short) (buffer.getByte(offset + RISK_LIMIT_GROUP_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Risk Limit Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskLimitGroup() {
        return riskLimitGroupView.wrap(buffer, offset + RISK_LIMIT_GROUP_OFFSET);
    }

    /**
     * Risk Limit Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long riskLimitGroupRaw() {
        return Codec.getUnsigned3BE(buffer, offset + RISK_LIMIT_GROUP_OFFSET);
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
        builder.append(", riskLimitOpenAmount=").append(riskLimitOpenAmount());
        builder.append(", riskLimitNetPositionAmount=").append(riskLimitNetPositionAmount());
        builder.append(", activationDate=").append(activationDate());
        RiskLimitType riskLimitType = riskLimitType();
        if (riskLimitType == null) {
            builder.append(", riskLimitType=").append(riskLimitTypeRaw());
        }
        else {
            builder.append(", riskLimitType=").append(riskLimitType.name());
        }
        RiskLimitRequestingPartyRole riskLimitRequestingPartyRole = riskLimitRequestingPartyRole();
        if (riskLimitRequestingPartyRole == null) {
            builder.append(", riskLimitRequestingPartyRole=").append(riskLimitRequestingPartyRoleRaw());
        }
        else {
            builder.append(", riskLimitRequestingPartyRole=").append(riskLimitRequestingPartyRole.name());
        }
        RiskLimitViolationIndicator riskLimitViolationIndicator = riskLimitViolationIndicator();
        if (riskLimitViolationIndicator == null) {
            builder.append(", riskLimitViolationIndicator=").append(riskLimitViolationIndicatorRaw());
        }
        else {
            builder.append(", riskLimitViolationIndicator=").append(riskLimitViolationIndicator.name());
        }
        RiskLimitGroupStatus riskLimitGroupStatus = riskLimitGroupStatus();
        if (riskLimitGroupStatus == null) {
            builder.append(", riskLimitGroupStatus=").append(riskLimitGroupStatusRaw());
        }
        else {
            builder.append(", riskLimitGroupStatus=").append(riskLimitGroupStatus.name());
        }
        builder.append(", riskLimitGroup=").append(riskLimitGroup());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
