package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CommodityDerivIndicator;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.DirectElectronicAccess;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.LiquidityProvision;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.RiskProtectionReset;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SelfMatchPreventionInstruction;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.TradingCapacity;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.RequestQuoteSetsGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.RequestQuoteSetsGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the MassQuoteRequestMessage message from the Bgw protocol.
 *
 * <p>
 * MassQuoteRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 78;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 0;

    /**
     * Where {@link #riskProtectionReset()} starts, from the message's start.
     */
    public static final int RISK_PROTECTION_RESET_OFFSET = 8;

    /**
     * Where {@link #selfMatchPreventionId()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_ID_OFFSET = 9;

    /**
     * Where {@link #selfMatchPreventionInstruction()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_INSTRUCTION_OFFSET = 17;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 18;

    /**
     * Where {@link #directElectronicAccess()} starts, from the message's start.
     */
    public static final int DIRECT_ELECTRONIC_ACCESS_OFFSET = 38;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 39;

    /**
     * Where {@link #liquidityProvision()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVISION_OFFSET = 40;

    /**
     * Where {@link #commodityDerivIndicator()} starts, from the message's start.
     */
    public static final int COMMODITY_DERIV_INDICATOR_OFFSET = 41;

    /**
     * Where {@link #investmentDecision()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_OFFSET = 42;

    /**
     * Where {@link #executionDecision()} starts, from the message's start.
     */
    public static final int EXECUTION_DECISION_OFFSET = 50;

    /**
     * Where {@link #clientIdCode()} starts, from the message's start.
     */
    public static final int CLIENT_ID_CODE_OFFSET = 58;

    /**
     * Where {@link #mifidId()} starts, from the message's start.
     */
    public static final int MIFID_ID_OFFSET = 66;

    /**
     * Where {@link #requestQuoteSetsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int REQUEST_QUOTE_SETS_GROUPS_BLOCK_LENGTH_OFFSET = 74;

    /**
     * Where {@link #requestQuoteSetsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int REQUEST_QUOTE_SETS_GROUPS_NUM_IN_GROUP_OFFSET = 76;

    /**
     * Where {@link #requestQuoteSetsGroup()} starts, from the message's start.
     */
    public static final int REQUEST_QUOTE_SETS_GROUP_OFFSET = 78;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final RequestQuoteSetsGroupList requestQuoteSetsGroupList = new RequestQuoteSetsGroupList();

    private int requestQuoteSetsGroupStart;

    private int requestQuoteSetsGroupCount;

    private int requestQuoteSetsGroupStride;

    private int requestQuoteSetsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteRequestMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = REQUEST_QUOTE_SETS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = requestQuoteSetsGroupsNumInGroup();
        stride = requestQuoteSetsGroupsBlockLength();
        if (stride < RequestQuoteSetsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Request Message states its Request Quote Sets Group entries are " + stride + " bytes, fewer than the " + RequestQuoteSetsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        requestQuoteSetsGroupStart = (int) at;
        requestQuoteSetsGroupCount = (int) count;
        requestQuoteSetsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        requestQuoteSetsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * quoteID
     *
     * @return the value
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * riskProtectionReset
     *
     * @return the value, or null when the protocol declares none for {@link #riskProtectionResetRaw()}
     */
    public RiskProtectionReset riskProtectionReset() {
        return RiskProtectionReset.get(riskProtectionResetRaw());
    }

    /**
     * riskProtectionReset
     *
     * @return the value as it was sent
     */
    public short riskProtectionResetRaw() {
        return (short) (buffer.getByte(offset + RISK_PROTECTION_RESET_OFFSET) & 0xFF);
    }

    /**
     * selfMatchPreventionID
     *
     * @return the value
     */
    public long selfMatchPreventionId() {
        return Codec.getLongLE(buffer, offset + SELF_MATCH_PREVENTION_ID_OFFSET);
    }

    /**
     * selfMatchPreventionInstruction
     *
     * @return the value, or null when the protocol declares none for {@link #selfMatchPreventionInstructionRaw()}
     */
    public SelfMatchPreventionInstruction selfMatchPreventionInstruction() {
        return SelfMatchPreventionInstruction.get(selfMatchPreventionInstructionRaw());
    }

    /**
     * selfMatchPreventionInstruction
     *
     * @return the value as it was sent
     */
    public char selfMatchPreventionInstructionRaw() {
        return (char) (buffer.getByte(offset + SELF_MATCH_PREVENTION_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * directElectronicAccess
     *
     * @return the value, or null when the protocol declares none for {@link #directElectronicAccessRaw()}
     */
    public DirectElectronicAccess directElectronicAccess() {
        return DirectElectronicAccess.get(directElectronicAccessRaw());
    }

    /**
     * directElectronicAccess
     *
     * @return the value as it was sent
     */
    public short directElectronicAccessRaw() {
        return (short) (buffer.getByte(offset + DIRECT_ELECTRONIC_ACCESS_OFFSET) & 0xFF);
    }

    /**
     * tradingCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * tradingCapacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * liquidityProvision
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionRaw()}
     */
    public LiquidityProvision liquidityProvision() {
        return LiquidityProvision.get(liquidityProvisionRaw());
    }

    /**
     * liquidityProvision
     *
     * @return the value as it was sent
     */
    public short liquidityProvisionRaw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_PROVISION_OFFSET) & 0xFF);
    }

    /**
     * commodityDerivIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #commodityDerivIndicatorRaw()}
     */
    public CommodityDerivIndicator commodityDerivIndicator() {
        return CommodityDerivIndicator.get(commodityDerivIndicatorRaw());
    }

    /**
     * commodityDerivIndicator
     *
     * @return the value as it was sent
     */
    public short commodityDerivIndicatorRaw() {
        return (short) (buffer.getByte(offset + COMMODITY_DERIV_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * investmentDecision
     *
     * @return the value
     */
    public long investmentDecision() {
        return Codec.getLongLE(buffer, offset + INVESTMENT_DECISION_OFFSET);
    }

    /**
     * executionDecision
     *
     * @return the value
     */
    public long executionDecision() {
        return Codec.getLongLE(buffer, offset + EXECUTION_DECISION_OFFSET);
    }

    /**
     * clientIDCode
     *
     * @return the value
     */
    public long clientIdCode() {
        return Codec.getLongLE(buffer, offset + CLIENT_ID_CODE_OFFSET);
    }

    /**
     * mifidID
     *
     * @return the value
     */
    public long mifidId() {
        return Codec.getLongLE(buffer, offset + MIFID_ID_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int requestQuoteSetsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + REQUEST_QUOTE_SETS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int requestQuoteSetsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + REQUEST_QUOTE_SETS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * noQuoteSets
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #requestQuoteSetsGroupsNumInGroup()} counts
     */
    public RequestQuoteSetsGroupList requestQuoteSetsGroup() {
        return requestQuoteSetsGroupList.wrap(buffer, offset + requestQuoteSetsGroupStart, requestQuoteSetsGroupCount, requestQuoteSetsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quoteId=").append(quoteId());
        RiskProtectionReset riskProtectionReset = riskProtectionReset();
        if (riskProtectionReset == null) {
            builder.append(", riskProtectionReset=").append(riskProtectionResetRaw());
        }
        else {
            builder.append(", riskProtectionReset=").append(riskProtectionReset.name());
        }
        builder.append(", selfMatchPreventionId=").append(selfMatchPreventionId());
        SelfMatchPreventionInstruction selfMatchPreventionInstruction = selfMatchPreventionInstruction();
        if (selfMatchPreventionInstruction == null) {
            builder.append(", selfMatchPreventionInstruction=").append(selfMatchPreventionInstructionRaw());
        }
        else {
            builder.append(", selfMatchPreventionInstruction=").append(selfMatchPreventionInstruction.name());
        }
        builder.append(", originatorUserId=").append(originatorUserId());
        DirectElectronicAccess directElectronicAccess = directElectronicAccess();
        if (directElectronicAccess == null) {
            builder.append(", directElectronicAccess=").append(directElectronicAccessRaw());
        }
        else {
            builder.append(", directElectronicAccess=").append(directElectronicAccess.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        LiquidityProvision liquidityProvision = liquidityProvision();
        if (liquidityProvision == null) {
            builder.append(", liquidityProvision=").append(liquidityProvisionRaw());
        }
        else {
            builder.append(", liquidityProvision=").append(liquidityProvision.name());
        }
        CommodityDerivIndicator commodityDerivIndicator = commodityDerivIndicator();
        if (commodityDerivIndicator == null) {
            builder.append(", commodityDerivIndicator=").append(commodityDerivIndicatorRaw());
        }
        else {
            builder.append(", commodityDerivIndicator=").append(commodityDerivIndicator.name());
        }
        builder.append(", investmentDecision=").append(investmentDecision());
        builder.append(", executionDecision=").append(executionDecision());
        builder.append(", clientIdCode=").append(clientIdCode());
        builder.append(", mifidId=").append(mifidId());
        builder.append(", requestQuoteSetsGroupsBlockLength=").append(requestQuoteSetsGroupsBlockLength());
        builder.append(", requestQuoteSetsGroupsNumInGroup=").append(requestQuoteSetsGroupsNumInGroup());
        builder.append(", requestQuoteSetsGroup=[");
        RequestQuoteSetsGroupList entries = requestQuoteSetsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
