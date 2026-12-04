package omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ApplId;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.InventoryCheckType;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.LastFragment;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ListUpdateAction;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.MarketId;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.RequestingPartyIdExecutingSystem;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.RiskLimitAction;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Message;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.TextView;

/**
 * Represents the RiskNotificationBroadcast message from the Edci protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RiskNotificationBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Risk Notification Broadcast";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 82;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applSeqNum()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #partyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_ID_EXECUTING_UNIT_OFFSET = 18;

    /**
     * Where {@link #partyIdGroup()} starts, from the message's start.
     */
    public static final int PARTY_ID_GROUP_OFFSET = 22;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 26;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 28;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 29;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 30;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 34;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 42;

    /**
     * Where {@link #partyDetailIdExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_DETAIL_ID_EXECUTING_UNIT_OFFSET = 46;

    /**
     * Where {@link #targetPartyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_EXECUTING_UNIT_OFFSET = 50;

    /**
     * Where {@link #requestingPartyIdExecutingSystem()} starts, from the message's start.
     */
    public static final int REQUESTING_PARTY_ID_EXECUTING_SYSTEM_OFFSET = 54;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 58;

    /**
     * Where {@link #inventoryCheckType()} starts, from the message's start.
     */
    public static final int INVENTORY_CHECK_TYPE_OFFSET = 60;

    /**
     * Where {@link #listUpdateAction()} starts, from the message's start.
     */
    public static final int LIST_UPDATE_ACTION_OFFSET = 61;

    /**
     * Where {@link #riskLimitAction()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_ACTION_OFFSET = 62;

    /**
     * Where {@link #requestingPartyEnteringFirm()} starts, from the message's start.
     */
    public static final int REQUESTING_PARTY_ENTERING_FIRM_OFFSET = 63;

    /**
     * Where {@link #requestingPartyClearingFirm()} starts, from the message's start.
     */
    public static final int REQUESTING_PARTY_CLEARING_FIRM_OFFSET = 72;

    private final TextView requestingPartyEnteringFirmView = new TextView(9, (byte) ' ', false, true);

    private final TextView requestingPartyClearingFirmView = new TextView(9, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RiskNotificationBroadcast() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Appl Seq Num
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applSeqNum() {
        return Codec.getLongLE(buffer, offset + APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Party Id Executing Unit
     *
     * @return the value
     */
    public long partyIdExecutingUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_EXECUTING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Group
     *
     * @return the value
     */
    public long partyIdGroup() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_GROUP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appl Resend Flag
     *
     * @return the value, or null when the protocol declares none for {@link #applResendFlagRaw()}
     */
    public ApplResendFlag applResendFlag() {
        return ApplResendFlag.get(applResendFlagRaw());
    }

    /**
     * Appl Resend Flag
     *
     * @return the value as it was sent
     */
    public short applResendFlagRaw() {
        return (short) (buffer.getByte(offset + APPL_RESEND_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #applIdRaw()}
     */
    public ApplId applId() {
        return ApplId.get(applIdRaw());
    }

    /**
     * Appl Id
     *
     * @return the value as it was sent
     */
    public short applIdRaw() {
        return (short) (buffer.getByte(offset + APPL_ID_OFFSET) & 0xFF);
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Trade Date
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Detail Id Executing Unit
     *
     * @return the value
     */
    public long partyDetailIdExecutingUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_DETAIL_ID_EXECUTING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Target Party Id Executing Unit
     *
     * @return the value
     */
    public long targetPartyIdExecutingUnit() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_EXECUTING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Requesting Party Id Executing System
     *
     * @return the value, or null when the protocol declares none for {@link #requestingPartyIdExecutingSystemRaw()}
     */
    public RequestingPartyIdExecutingSystem requestingPartyIdExecutingSystem() {
        return RequestingPartyIdExecutingSystem.get(requestingPartyIdExecutingSystemRaw());
    }

    /**
     * Requesting Party Id Executing System
     *
     * @return the value as it was sent
     */
    public long requestingPartyIdExecutingSystemRaw() {
        return Codec.getIntLE(buffer, offset + REQUESTING_PARTY_ID_EXECUTING_SYSTEM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market Id
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * Market Id
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Inventory Check Type
     *
     * @return the value, or null when the protocol declares none for {@link #inventoryCheckTypeRaw()}
     */
    public InventoryCheckType inventoryCheckType() {
        return InventoryCheckType.get(inventoryCheckTypeRaw());
    }

    /**
     * Inventory Check Type
     *
     * @return the value as it was sent
     */
    public short inventoryCheckTypeRaw() {
        return (short) (buffer.getByte(offset + INVENTORY_CHECK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * List Update Action
     *
     * @return the value, or null when the protocol declares none for {@link #listUpdateActionRaw()}
     */
    public ListUpdateAction listUpdateAction() {
        return ListUpdateAction.get(listUpdateActionRaw());
    }

    /**
     * List Update Action
     *
     * @return the value as it was sent
     */
    public char listUpdateActionRaw() {
        return (char) (buffer.getByte(offset + LIST_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Risk Limit Action
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitActionRaw()}
     */
    public RiskLimitAction riskLimitAction() {
        return RiskLimitAction.get(riskLimitActionRaw());
    }

    /**
     * Risk Limit Action
     *
     * @return the value as it was sent
     */
    public short riskLimitActionRaw() {
        return (short) (buffer.getByte(offset + RISK_LIMIT_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Requesting Party Entering Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView requestingPartyEnteringFirm() {
        return requestingPartyEnteringFirmView.wrap(buffer, offset + REQUESTING_PARTY_ENTERING_FIRM_OFFSET);
    }

    /**
     * Requesting Party Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView requestingPartyClearingFirm() {
        return requestingPartyClearingFirmView.wrap(buffer, offset + REQUESTING_PARTY_CLEARING_FIRM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", applSeqNum=").append(Long.toUnsignedString(applSeqNum()));
        builder.append(", partyIdExecutingUnit=").append(partyIdExecutingUnit());
        builder.append(", partyIdGroup=").append(partyIdGroup());
        builder.append(", partitionId=").append(partitionId());
        ApplResendFlag applResendFlag = applResendFlag();
        if (applResendFlag == null) {
            builder.append(", applResendFlag=").append(applResendFlagRaw());
        }
        else {
            builder.append(", applResendFlag=").append(applResendFlag.name());
        }
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", transactTime=").append(transactTime());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", partyDetailIdExecutingUnit=").append(partyDetailIdExecutingUnit());
        builder.append(", targetPartyIdExecutingUnit=").append(targetPartyIdExecutingUnit());
        RequestingPartyIdExecutingSystem requestingPartyIdExecutingSystem = requestingPartyIdExecutingSystem();
        if (requestingPartyIdExecutingSystem == null) {
            builder.append(", requestingPartyIdExecutingSystem=").append(requestingPartyIdExecutingSystemRaw());
        }
        else {
            builder.append(", requestingPartyIdExecutingSystem=").append(requestingPartyIdExecutingSystem.name());
        }
        MarketId marketId = marketId();
        if (marketId == null) {
            builder.append(", marketId=").append(marketIdRaw());
        }
        else {
            builder.append(", marketId=").append(marketId.name());
        }
        InventoryCheckType inventoryCheckType = inventoryCheckType();
        if (inventoryCheckType == null) {
            builder.append(", inventoryCheckType=").append(inventoryCheckTypeRaw());
        }
        else {
            builder.append(", inventoryCheckType=").append(inventoryCheckType.name());
        }
        ListUpdateAction listUpdateAction = listUpdateAction();
        if (listUpdateAction == null) {
            builder.append(", listUpdateAction=").append(listUpdateActionRaw());
        }
        else {
            builder.append(", listUpdateAction=").append(listUpdateAction.name());
        }
        RiskLimitAction riskLimitAction = riskLimitAction();
        if (riskLimitAction == null) {
            builder.append(", riskLimitAction=").append(riskLimitActionRaw());
        }
        else {
            builder.append(", riskLimitAction=").append(riskLimitAction.name());
        }
        builder.append(", requestingPartyEnteringFirm=").append(requestingPartyEnteringFirm());
        builder.append(", requestingPartyClearingFirm=").append(requestingPartyClearingFirm());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
