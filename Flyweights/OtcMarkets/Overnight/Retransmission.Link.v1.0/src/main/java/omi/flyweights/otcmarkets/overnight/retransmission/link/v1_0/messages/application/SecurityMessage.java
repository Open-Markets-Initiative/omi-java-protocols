package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.AssetClass;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.ReportingStatus;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.SecurityAction;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.SecurityStatus;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.Tier;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.TextView;

/**
 * Represents the SecurityMessage message from the Retransmission protocol.
 *
 * <p>
 * Appears in the TCP spin response payload (and on all UDP channels). Provides basic security attribute information for all OTC equity securities.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #lastUpdateMilli()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_MILLI_OFFSET = 14;

    /**
     * Where {@link #securityAction()} starts, from the message's start.
     */
    public static final int SECURITY_ACTION_OFFSET = 22;

    /**
     * Where {@link #assetClass()} starts, from the message's start.
     */
    public static final int ASSET_CLASS_OFFSET = 23;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #securityFlags()} starts, from the message's start.
     */
    public static final int SECURITY_FLAGS_OFFSET = 28;

    /**
     * Where {@link #tier()} starts, from the message's start.
     */
    public static final int TIER_OFFSET = 30;

    /**
     * Where {@link #reportingStatus()} starts, from the message's start.
     */
    public static final int REPORTING_STATUS_OFFSET = 31;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 32;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityMessage() {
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
     * Ticker symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Milliseconds from UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastUpdateMilli() {
        return Codec.getLongBE(buffer, offset + LAST_UPDATE_MILLI_OFFSET);
    }

    /**
     * Security action.
     *
     * @return the value, or null when the protocol declares none for {@link #securityActionRaw()}
     */
    public SecurityAction securityAction() {
        return SecurityAction.get(securityActionRaw());
    }

    /**
     * Security action.
     *
     * @return the value as it was sent
     */
    public short securityActionRaw() {
        return (short) (buffer.getByte(offset + SECURITY_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Asset class.
     *
     * @return the value, or null when the protocol declares none for {@link #assetClassRaw()}
     */
    public AssetClass assetClass() {
        return AssetClass.get(assetClassRaw());
    }

    /**
     * Asset class.
     *
     * @return the value as it was sent
     */
    public short assetClassRaw() {
        return (short) (buffer.getByte(offset + ASSET_CLASS_OFFSET) & 0xFF);
    }

    /**
     * Unique security ID issued by OTC Markets.
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This flag notes security level attributes and is only included in the Security Message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short securityFlags() {
        return Codec.getShortBE(buffer, offset + SECURITY_FLAGS_OFFSET);
    }

    /**
     * 15c2-11 "PiggyBack" exempt security status flag.
     *
     * @return bit 0 of {@link #securityFlags()}
     */
    public boolean securityFlagsPiggybackFlag() {
        return (securityFlags() & 1L) != 0L;
    }

    /**
     * Indicates whether a Caveat Emptor warning has been applied to the security.
     *
     * @return bit 1 of {@link #securityFlags()}
     */
    public boolean securityFlagsCaveatFlag() {
        return ((securityFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * "144A QIB Only" in the PDF. Indicates that the security may only be purchased or sold by Qualified Institutional Buyers (QIBs) or agents acting on behalf of QIBs.
     *
     * @return bit 2 of {@link #securityFlags()}
     */
    public boolean securityFlagsQibOnly144A() {
        return ((securityFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Indicates if a security may only be quoted Unsolicited.
     *
     * @return bit 3 of {@link #securityFlags()}
     */
    public boolean securityFlagsUnsolicitedOnlyFlag() {
        return ((securityFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Indicates if security participates in the OTC Link Closing Cross Auction.
     *
     * @return bit 4 of {@link #securityFlags()}
     */
    public boolean securityFlagsClosingCrossAuction() {
        return ((securityFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Reserved.
     *
     * @return bits 5 through 15 of {@link #securityFlags()}
     */
    public int securityFlagsReserved() {
        return (int) ((securityFlags() >>> 5) & 0x7FFL);
    }

    /**
     * The market tier assigned by OTC Markets Group.
     *
     * @return the value, or null when the protocol declares none for {@link #tierRaw()}
     */
    public Tier tier() {
        return Tier.get(tierRaw());
    }

    /**
     * The market tier assigned by OTC Markets Group.
     *
     * @return the value as it was sent
     */
    public short tierRaw() {
        return (short) (buffer.getByte(offset + TIER_OFFSET) & 0xFF);
    }

    /**
     * Reporting status of the security.
     *
     * @return the value, or null when the protocol declares none for {@link #reportingStatusRaw()}
     */
    public ReportingStatus reportingStatus() {
        return ReportingStatus.get(reportingStatusRaw());
    }

    /**
     * Reporting status of the security.
     *
     * @return the value as it was sent
     */
    public char reportingStatusRaw() {
        return (char) (buffer.getByte(offset + REPORTING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Security trading status.
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * Security trading status.
     *
     * @return the value as it was sent
     */
    public char securityStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", lastUpdateMilli=").append(Long.toUnsignedString(lastUpdateMilli()));
        SecurityAction securityAction = securityAction();
        if (securityAction == null) {
            builder.append(", securityAction=").append(securityActionRaw());
        }
        else {
            builder.append(", securityAction=").append(securityAction.name());
        }
        AssetClass assetClass = assetClass();
        if (assetClass == null) {
            builder.append(", assetClass=").append(assetClassRaw());
        }
        else {
            builder.append(", assetClass=").append(assetClass.name());
        }
        builder.append(", securityId=").append(securityId());
        builder.append(", securityFlags=").append(securityFlags());
        Tier tier = tier();
        if (tier == null) {
            builder.append(", tier=").append(tierRaw());
        }
        else {
            builder.append(", tier=").append(tier.name());
        }
        ReportingStatus reportingStatus = reportingStatus();
        if (reportingStatus == null) {
            builder.append(", reportingStatus=").append(reportingStatusRaw());
        }
        else {
            builder.append(", reportingStatus=").append(reportingStatus.name());
        }
        SecurityStatus securityStatus = securityStatus();
        if (securityStatus == null) {
            builder.append(", securityStatus=").append(securityStatusRaw());
        }
        else {
            builder.append(", securityStatus=").append(securityStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
