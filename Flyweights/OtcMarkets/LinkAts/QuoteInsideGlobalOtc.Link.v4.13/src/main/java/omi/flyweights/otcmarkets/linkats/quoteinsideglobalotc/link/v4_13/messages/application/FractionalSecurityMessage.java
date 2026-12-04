package omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application;

import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.enums.AssetClass;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.enums.ReportingStatus;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.enums.SecurityAction;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.enums.SecurityStatus;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.enums.Tier;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.Codec;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.Flyweight;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.Message;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.TextView;

/**
 * Represents the FractionalSecurityMessage message from the QuoteInsideGlobalOtc protocol.
 *
 * <p>
 * The Security Message is included in all the quote channels and provides basic security attribute information.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalSecurityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Security Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #channelSeqNum()} starts, from the message's start.
     */
    public static final int CHANNEL_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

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
    public static final int TIER_OFFSET = 29;

    /**
     * Where {@link #reportingStatus()} starts, from the message's start.
     */
    public static final int REPORTING_STATUS_OFFSET = 30;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 31;

    /**
     * Where {@link #minNotionalValue()} starts, from the message's start.
     */
    public static final int MIN_NOTIONAL_VALUE_OFFSET = 32;

    /**
     * Where {@link #minQuoteSize()} starts, from the message's start.
     */
    public static final int MIN_QUOTE_SIZE_OFFSET = 36;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalSecurityMessage() {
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
     * Monotonically increasing message sequence number at the channel level.
     *
     * @return the value
     */
    public long channelSeqNum() {
        return Codec.getIntBE(buffer, offset + CHANNEL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ticker symbol. Fixed income symbols may not have a symbol. For these securities, the SecurityID or CUSIP (Reference Data Security Message) must be used as an identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastUpdateMilli() {
        return Codec.getLongBE(buffer, offset + LAST_UPDATE_MILLI_OFFSET);
    }

    /**
     * Security action indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #securityActionRaw()}
     */
    public SecurityAction securityAction() {
        return SecurityAction.get(securityActionRaw());
    }

    /**
     * Security action indicator.
     *
     * @return the value as it was sent
     */
    public short securityActionRaw() {
        return (short) (buffer.getByte(offset + SECURITY_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Asset class of the security.
     *
     * @return the value, or null when the protocol declares none for {@link #assetClassRaw()}
     */
    public AssetClass assetClass() {
        return AssetClass.get(assetClassRaw());
    }

    /**
     * Asset class of the security.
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
     * Notes security level attributes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte securityFlags() {
        return buffer.getByte(offset + SECURITY_FLAGS_OFFSET);
    }

    /**
     * Security is eligible for proprietary quoting under SEC Rule 15c-211.
     *
     * @return bit 0 of {@link #securityFlags()}
     */
    public boolean securityFlagsProprietaryQuoteEligible() {
        return (securityFlags() & 1L) != 0L;
    }

    /**
     * Indicates whether a Caveat Emptor warning has been applied.
     *
     * @return bit 1 of {@link #securityFlags()}
     */
    public boolean securityFlagsCaveatEmptorWarning() {
        return ((securityFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Indicates if the security is restricted to Qualified Institutional Buyers.
     *
     * @return bit 2 of {@link #securityFlags()}
     */
    public boolean securityFlagsQualifiedInstitutionalBuyersOnly() {
        return ((securityFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Indicates if the security may only be quoted unsolicited.
     *
     * @return bit 3 of {@link #securityFlags()}
     */
    public boolean securityFlagsUnsolicitedOnly() {
        return ((securityFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Indicates if multiplier applies to security quote.
     *
     * @return bit 4 of {@link #securityFlags()}
     */
    public boolean securityFlagsMultiplierFlag() {
        return ((securityFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * OTC Link ECN eligible.
     *
     * @return bit 5 of {@link #securityFlags()}
     */
    public boolean securityFlagsOtcLinkEcnEligible() {
        return ((securityFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * OTC Link Messaging Disabled.
     *
     * @return bit 6 of {@link #securityFlags()}
     */
    public boolean securityFlagsOtcLinkMessagingDisabled() {
        return ((securityFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Indicates if a security is eligible to have their quotes saturated.
     *
     * @return bit 7 of {@link #securityFlags()}
     */
    public boolean securityFlagsSaturationEligible() {
        return ((securityFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Market tier assigned by OTC Markets Group.
     *
     * @return the value, or null when the protocol declares none for {@link #tierRaw()}
     */
    public Tier tier() {
        return Tier.get(tierRaw());
    }

    /**
     * Market tier assigned by OTC Markets Group.
     *
     * @return the value as it was sent
     */
    public short tierRaw() {
        return (short) (buffer.getByte(offset + TIER_OFFSET) & 0xFF);
    }

    /**
     * Reporting status of the issuer.
     *
     * @return the value, or null when the protocol declares none for {@link #reportingStatusRaw()}
     */
    public ReportingStatus reportingStatus() {
        return ReportingStatus.get(reportingStatusRaw());
    }

    /**
     * Reporting status of the issuer.
     *
     * @return the value as it was sent
     */
    public char reportingStatusRaw() {
        return (char) (buffer.getByte(offset + REPORTING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Current security status.
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * Current security status.
     *
     * @return the value as it was sent
     */
    public char securityStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Notional value below which quotes and trade messages cannot be entered.
     *
     * @return the value
     */
    public long minNotionalValue() {
        return Codec.getIntBE(buffer, offset + MIN_NOTIONAL_VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum size that can be entered on a quote. Zero means any size can be entered, even fractions below 1.
     *
     * @return the value
     */
    public long minQuoteSize() {
        return Codec.getIntBE(buffer, offset + MIN_QUOTE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelSeqNum=").append(channelSeqNum());
        builder.append(", symbol=").append(symbol());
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
        builder.append(", minNotionalValue=").append(minNotionalValue());
        builder.append(", minQuoteSize=").append(minQuoteSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
