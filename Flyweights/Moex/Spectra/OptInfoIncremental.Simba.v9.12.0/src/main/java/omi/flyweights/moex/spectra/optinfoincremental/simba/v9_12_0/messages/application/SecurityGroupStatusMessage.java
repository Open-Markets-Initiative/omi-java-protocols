package omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.enums.HaltType;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.enums.SectionIdOptional;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.enums.SecurityTradingStatus;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.Message;

/**
 * Represents the SecurityGroupStatusMessage message from the OptInfoIncremental protocol.
 *
 * <p>
 * SecurityGroupStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityGroupStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Group Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #securityGroupId()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_ID_OFFSET = 0;

    /**
     * Where {@link #haltType()} starts, from the message's start.
     */
    public static final int HALT_TYPE_OFFSET = 8;

    /**
     * Where {@link #tradeModeMask()} starts, from the message's start.
     */
    public static final int TRADE_MODE_MASK_OFFSET = 9;

    /**
     * Where {@link #groupMaskOptional()} starts, from the message's start.
     */
    public static final int GROUP_MASK_OPTIONAL_OFFSET = 13;

    /**
     * Where {@link #sectionIdOptional()} starts, from the message's start.
     */
    public static final int SECTION_ID_OPTIONAL_OFFSET = 21;

    /**
     * Where {@link #baseContractIdOptional()} starts, from the message's start.
     */
    public static final int BASE_CONTRACT_ID_OPTIONAL_OFFSET = 25;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 29;

    /**
     * Where {@link #statusChangeTime()} starts, from the message's start.
     */
    public static final int STATUS_CHANGE_TIME_OFFSET = 30;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityGroupStatusMessage() {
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
     * SecurityGroupID
     *
     * @return the value
     */
    public long securityGroupId() {
        return Codec.getLongLE(buffer, offset + SECURITY_GROUP_ID_OFFSET);
    }

    /**
     * HaltType
     *
     * @return the value, or null when the protocol declares none for {@link #haltTypeRaw()}
     */
    public HaltType haltType() {
        return HaltType.get(haltTypeRaw());
    }

    /**
     * HaltType
     *
     * @return the value as it was sent
     */
    public short haltTypeRaw() {
        return (short) (buffer.getByte(offset + HALT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * TradeModeMask
     *
     * @return the value
     */
    public int tradeModeMask() {
        return Codec.getIntLE(buffer, offset + TRADE_MODE_MASK_OFFSET);
    }

    /**
     * GroupMask
     *
     * @return the value
     */
    public long groupMaskOptional() {
        return Codec.getLongLE(buffer, offset + GROUP_MASK_OPTIONAL_OFFSET);
    }

    /**
     * SectionID
     *
     * @return the value, or null when the protocol declares none for {@link #sectionIdOptionalRaw()}
     */
    public SectionIdOptional sectionIdOptional() {
        return SectionIdOptional.get(sectionIdOptionalRaw());
    }

    /**
     * SectionID
     *
     * @return the value as it was sent
     */
    public int sectionIdOptionalRaw() {
        return Codec.getIntLE(buffer, offset + SECTION_ID_OPTIONAL_OFFSET);
    }

    /**
     * BaseContractID
     *
     * @return the value
     */
    public int baseContractIdOptional() {
        return Codec.getIntLE(buffer, offset + BASE_CONTRACT_ID_OPTIONAL_OFFSET);
    }

    /**
     * SecurityTradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * SecurityTradingStatus
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * TransactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long statusChangeTime() {
        return Codec.getLongLE(buffer, offset + STATUS_CHANGE_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityGroupId=").append(securityGroupId());
        HaltType haltType = haltType();
        if (haltType == null) {
            builder.append(", haltType=").append(haltTypeRaw());
        }
        else {
            builder.append(", haltType=").append(haltType.name());
        }
        builder.append(", tradeModeMask=").append(tradeModeMask());
        builder.append(", groupMaskOptional=").append(groupMaskOptional());
        SectionIdOptional sectionIdOptional = sectionIdOptional();
        if (sectionIdOptional == null) {
            builder.append(", sectionIdOptional=").append(sectionIdOptionalRaw());
        }
        else {
            builder.append(", sectionIdOptional=").append(sectionIdOptional.name());
        }
        builder.append(", baseContractIdOptional=").append(baseContractIdOptional());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        builder.append(", statusChangeTime=").append(statusChangeTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
