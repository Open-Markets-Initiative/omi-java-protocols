package omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.messages.application;

import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.enums.AssetClass;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.enums.DisclosureStatus;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.enums.ReportingStatus;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.enums.SecurityAction;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.enums.SecurityStatus;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.enums.Tier;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.Codec;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.DecodeException;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.Flyweight;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.Message;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.TextView;

/**
 * Represents the FractionalExtendedSecurityMessage message from the Multicast protocol.
 *
 * <p>
 * Fractional extended security attribute information for OTC Markets securities.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalExtendedSecurityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Extended Security Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 170;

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
     * Where {@link #otcIssuerId()} starts, from the message's start.
     */
    public static final int OTC_ISSUER_ID_OFFSET = 23;

    /**
     * Where {@link #securityDesc()} starts, from the message's start.
     */
    public static final int SECURITY_DESC_OFFSET = 27;

    /**
     * Where {@link #shortName()} starts, from the message's start.
     */
    public static final int SHORT_NAME_OFFSET = 52;

    /**
     * Where {@link #assetClass()} starts, from the message's start.
     */
    public static final int ASSET_CLASS_OFFSET = 77;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 78;

    /**
     * Where {@link #primaryMarket()} starts, from the message's start.
     */
    public static final int PRIMARY_MARKET_OFFSET = 83;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 86;

    /**
     * Where {@link #extendedSecurityFlags()} starts, from the message's start.
     */
    public static final int EXTENDED_SECURITY_FLAGS_OFFSET = 90;

    /**
     * Where {@link #tier()} starts, from the message's start.
     */
    public static final int TIER_OFFSET = 92;

    /**
     * Where {@link #reportingStatus()} starts, from the message's start.
     */
    public static final int REPORTING_STATUS_OFFSET = 93;

    /**
     * Where {@link #disclosureStatus()} starts, from the message's start.
     */
    public static final int DISCLOSURE_STATUS_OFFSET = 94;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 95;

    /**
     * Where {@link #parValue()} starts, from the message's start.
     */
    public static final int PAR_VALUE_OFFSET = 96;

    /**
     * The decimal places of {@link #parValue()}: its raw integer is the value times ten to this power.
     */
    public static final int PAR_VALUE_DECIMALS = 6;

    /**
     * Where {@link #coupon()} starts, from the message's start.
     */
    public static final int COUPON_OFFSET = 104;

    /**
     * The decimal places of {@link #coupon()}: its raw integer is the value times ten to this power.
     */
    public static final int COUPON_DECIMALS = 6;

    /**
     * Where {@link #maturityDateMilli()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_MILLI_OFFSET = 112;

    /**
     * Where {@link #callableDateMilli()} starts, from the message's start.
     */
    public static final int CALLABLE_DATE_MILLI_OFFSET = 120;

    /**
     * Where {@link #adrRatio()} starts, from the message's start.
     */
    public static final int ADR_RATIO_OFFSET = 128;

    /**
     * The decimal places of {@link #adrRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int ADR_RATIO_DECIMALS = 6;

    /**
     * Where {@link #adrLevel()} starts, from the message's start.
     */
    public static final int ADR_LEVEL_OFFSET = 136;

    /**
     * Where {@link #securityDetailSecurityDetailSize()} starts, from the message's start.
     */
    public static final int SECURITY_DETAIL_SECURITY_DETAIL_SIZE_OFFSET = 151;

    /**
     * Where {@link #securityDetailName()} starts, from the message's start.
     */
    public static final int SECURITY_DETAIL_NAME_OFFSET = 152;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView securityDescView = new TextView(25, (byte) ' ', false, true);

    private final TextView shortNameView = new TextView(25, (byte) ' ', false, true);

    private final TextView securityTypeView = new TextView(5, (byte) ' ', false, true);

    private final TextView primaryMarketView = new TextView(3, (byte) ' ', false, true);

    private final TextView adrLevelView = new TextView(15, (byte) ' ', false, true);

    private final TextView securityDetailNameView = new TextView(0, (byte) ' ', false, false);

    private final TextView issuerNameView = new TextView(0, (byte) ' ', false, false);

    private final TextView cusipView = new TextView(9, (byte) ' ', false, true);

    private int securityDetailNameStart;

    private int securityDetailNameEnd;

    private int issuerNameStart;

    private int issuerNameEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalExtendedSecurityMessage() {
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

        at = SECURITY_DETAIL_NAME_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityDetailSecurityDetailSize();
        if (count < 0) {
            throw new DecodeException("Fractional Extended Security Message states a Security Detail Name of " + count + " bytes");
        }
        securityDetailNameStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityDetailNameEnd = (int) at;

        at = securityDetailNameEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = issuerIssuerSize();
        if (count < 0) {
            throw new DecodeException("Fractional Extended Security Message states a Issuer Name of " + count + " bytes");
        }
        issuerNameStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        issuerNameEnd = (int) at;

        return (int) Math.min(at + 17, Integer.MAX_VALUE);
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Unique OTC issuer identifier.
     *
     * @return the value
     */
    public long otcIssuerId() {
        return Codec.getIntBE(buffer, offset + OTC_ISSUER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security description.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityDesc() {
        return securityDescView.wrap(buffer, offset + SECURITY_DESC_OFFSET);
    }

    /**
     * Short name of the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView shortName() {
        return shortNameView.wrap(buffer, offset + SHORT_NAME_OFFSET);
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
     * Indicates the type of security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * Indicates the type of security.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * Primary market or exchange where the security trades.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView primaryMarket() {
        return primaryMarketView.wrap(buffer, offset + PRIMARY_MARKET_OFFSET);
    }

    /**
     * Primary market or exchange where the security trades.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long primaryMarketRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PRIMARY_MARKET_OFFSET);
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
     * notes security level attributes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short extendedSecurityFlags() {
        return Codec.getShortBE(buffer, offset + EXTENDED_SECURITY_FLAGS_OFFSET);
    }

    /**
     * Security is eligible for proprietary quoting under SEC Rule 15c-211.
     *
     * @return bit 0 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsProprietaryQuoteEligible() {
        return (extendedSecurityFlags() & 1L) != 0L;
    }

    /**
     * Indicates whether a Caveat Emptor warning has been applied.
     *
     * @return bit 1 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsCaveatEmptorWarning() {
        return ((extendedSecurityFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Indicates if the security is restricted to Qualified Institutional Buyers.
     *
     * @return bit 2 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsQualifiedInstitutionalBuyersOnly() {
        return ((extendedSecurityFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Indicates if the security may only be quoted unsolicited.
     *
     * @return bit 3 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsUnsolicitedOnly() {
        return ((extendedSecurityFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Indicates if multiplier applies to security quote.
     *
     * @return bit 4 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsMultiplierFlag() {
        return ((extendedSecurityFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * OTC Link ECN eligible.
     *
     * @return bit 5 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsOtcLinkEcnEligible() {
        return ((extendedSecurityFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * OTC Link Messaging Disabled.
     *
     * @return bit 6 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsOtcLinkMessagingDisabled() {
        return ((extendedSecurityFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Indicates if a security is eligible to have their quotes saturated.
     *
     * @return bit 7 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsSaturationEligible() {
        return ((extendedSecurityFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Indicates if the security is investment grade
     *
     * @return bit 8 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsInvestmentGrade() {
        return ((extendedSecurityFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * Indicates if the security is trading flat (no coupon)
     *
     * @return bit 9 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsTradingFlat() {
        return ((extendedSecurityFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Indicates if the security is callable
     *
     * @return bit 10 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsCallable() {
        return ((extendedSecurityFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Indicates security is enabled to quote and trade fractional shares.
     *
     * @return bit 11 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsTradesInFractions() {
        return ((extendedSecurityFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Indicates security is enabled for tokenization.
     *
     * @return bit 12 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsTokenizedSecurity() {
        return ((extendedSecurityFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Indicates tokenized security is ORF reportable.
     *
     * @return bit 13 of {@link #extendedSecurityFlags()}
     */
    public boolean extendedSecurityFlagsTokenizedSecurityOrfReportable() {
        return ((extendedSecurityFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 14 through 15 of {@link #extendedSecurityFlags()}
     */
    public int extendedSecurityFlagsReserved() {
        return (int) ((extendedSecurityFlags() >>> 14) & 0x3L);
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
     * Current disclosure status of the issuer.
     *
     * @return the value, or null when the protocol declares none for {@link #disclosureStatusRaw()}
     */
    public DisclosureStatus disclosureStatus() {
        return DisclosureStatus.get(disclosureStatusRaw());
    }

    /**
     * Current disclosure status of the issuer.
     *
     * @return the value as it was sent
     */
    public short disclosureStatusRaw() {
        return (short) (buffer.getByte(offset + DISCLOSURE_STATUS_OFFSET) & 0xFF);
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
     * Par value with 6 decimal places assumed. Zero indicates not available.
     *
     * @return the raw integer, the value times ten to the power of PAR_VALUE_DECIMALS
     */
    public long parValue() {
        return Codec.getLongBE(buffer, offset + PAR_VALUE_OFFSET);
    }

    /**
     * Coupon rate with 6 decimal places assumed. Fixed income only.
     *
     * @return the raw integer, the value times ten to the power of COUPON_DECIMALS
     */
    public long coupon() {
        return Codec.getLongBE(buffer, offset + COUPON_OFFSET);
    }

    /**
     * Maturity date in milliseconds since UTC epoch. Fixed income only.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maturityDateMilli() {
        return Codec.getLongBE(buffer, offset + MATURITY_DATE_MILLI_OFFSET);
    }

    /**
     * Callable date in milliseconds since UTC epoch. Fixed income only.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long callableDateMilli() {
        return Codec.getLongBE(buffer, offset + CALLABLE_DATE_MILLI_OFFSET);
    }

    /**
     * ADR ratio with 6 decimal places assumed. Equity ADR/GDR only.
     *
     * @return the raw integer, the value times ten to the power of ADR_RATIO_DECIMALS
     */
    public long adrRatio() {
        return Codec.getLongBE(buffer, offset + ADR_RATIO_OFFSET);
    }

    /**
     * ADR level. Equity ADR/GDR only.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView adrLevel() {
        return adrLevelView.wrap(buffer, offset + ADR_LEVEL_OFFSET);
    }

    /**
     * Size of the SecurityDetail field. If zero, SecurityDetail is not present.
     *
     * @return the value
     */
    public short securityDetailSecurityDetailSize() {
        return (short) (buffer.getByte(offset + SECURITY_DETAIL_SECURITY_DETAIL_SIZE_OFFSET) & 0xFF);
    }

    /**
     * Security detail name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView securityDetailName() {
        return securityDetailNameView.wrap(buffer, offset + SECURITY_DETAIL_NAME_OFFSET, securityDetailNameEnd - securityDetailNameStart);
    }

    /**
     * Size of the IssuerName field. If zero, IssuerName is not present.
     *
     * @return the value
     */
    public short issuerIssuerSize() {
        return (short) (buffer.getByte(offset + offsetOfIssuerIssuerSize()) & 0xFF);
    }

    private int offsetOfIssuerIssuerSize() {
        return securityDetailNameEnd;
    }

    /**
     * Issuer name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView issuerName() {
        return issuerNameView.wrap(buffer, offset + offsetOfIssuerName(), issuerNameEnd - issuerNameStart);
    }

    private int offsetOfIssuerName() {
        return securityDetailNameEnd + 1;
    }

    /**
     * CUSIP identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + offsetOfCusip());
    }

    private int offsetOfCusip() {
        return issuerNameEnd;
    }

    /**
     * Notional value below which quotes and trade messages cannot be entered.
     *
     * @return the value
     */
    public long minNotionalValue() {
        return Codec.getIntBE(buffer, offset + offsetOfMinNotionalValue()) & 0xFFFFFFFFL;
    }

    private int offsetOfMinNotionalValue() {
        return issuerNameEnd + 9;
    }

    /**
     * Minimum size that can be entered on a quote. Zero means any size can be entered, even fractions below 1.
     *
     * @return the value
     */
    public long minQuoteSize() {
        return Codec.getIntBE(buffer, offset + offsetOfMinQuoteSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfMinQuoteSize() {
        return issuerNameEnd + 13;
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
        builder.append(", otcIssuerId=").append(otcIssuerId());
        builder.append(", securityDesc=").append(securityDesc());
        builder.append(", shortName=").append(shortName());
        AssetClass assetClass = assetClass();
        if (assetClass == null) {
            builder.append(", assetClass=").append(assetClassRaw());
        }
        else {
            builder.append(", assetClass=").append(assetClass.name());
        }
        builder.append(", securityType=").append(securityType());
        builder.append(", primaryMarket=").append(primaryMarket());
        builder.append(", securityId=").append(securityId());
        builder.append(", extendedSecurityFlags=").append(extendedSecurityFlags());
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
        DisclosureStatus disclosureStatus = disclosureStatus();
        if (disclosureStatus == null) {
            builder.append(", disclosureStatus=").append(disclosureStatusRaw());
        }
        else {
            builder.append(", disclosureStatus=").append(disclosureStatus.name());
        }
        SecurityStatus securityStatus = securityStatus();
        if (securityStatus == null) {
            builder.append(", securityStatus=").append(securityStatusRaw());
        }
        else {
            builder.append(", securityStatus=").append(securityStatus.name());
        }
        builder.append(", parValue=").append(Long.toUnsignedString(parValue()));
        builder.append(", coupon=").append(Long.toUnsignedString(coupon()));
        builder.append(", maturityDateMilli=").append(Long.toUnsignedString(maturityDateMilli()));
        builder.append(", callableDateMilli=").append(Long.toUnsignedString(callableDateMilli()));
        builder.append(", adrRatio=").append(Long.toUnsignedString(adrRatio()));
        builder.append(", adrLevel=").append(adrLevel());
        builder.append(", securityDetailSecurityDetailSize=").append(securityDetailSecurityDetailSize());
        builder.append(", securityDetailName=").append(securityDetailName());
        builder.append(", issuerIssuerSize=").append(issuerIssuerSize());
        builder.append(", issuerName=").append(issuerName());
        builder.append(", cusip=").append(cusip());
        builder.append(", minNotionalValue=").append(minNotionalValue());
        builder.append(", minQuoteSize=").append(minQuoteSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
