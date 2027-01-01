package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.CallPutFlag;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.CasFlag;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.CcassFlag;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.DummySecurityFlag;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.EfnFlag;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.InvestorType;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.PosFlag;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.ProductType;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.ShortSellFlag;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.StampDutyFlag;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.Style;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.VcmFlag;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.WarrantType;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.groups.UnderlyingSecurityEntry;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.groups.UnderlyingSecurityList;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.types.Message;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.types.TextView;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.types.Utf16View;

/**
 * Represents the SecurityDefinitionMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * The Security Definition message contains all the reference data for a security. Security Definition messages may be received intraday (for example the FreeText field may be updated during the day).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Message";

    /**
     * The least length of the message in bytes, with no Underlying Security entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 540;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #marketCode()} starts, from the message's start.
     */
    public static final int MARKET_CODE_OFFSET = 4;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 20;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 24;

    /**
     * Where {@link #spreadTableCode()} starts, from the message's start.
     */
    public static final int SPREAD_TABLE_CODE_OFFSET = 26;

    /**
     * Where {@link #securityShortName()} starts, from the message's start.
     */
    public static final int SECURITY_SHORT_NAME_OFFSET = 28;

    /**
     * Where {@link #currencyCode()} starts, from the message's start.
     */
    public static final int CURRENCY_CODE_OFFSET = 68;

    /**
     * Where {@link #securityNameGccs()} starts, from the message's start.
     */
    public static final int SECURITY_NAME_GCCS_OFFSET = 71;

    /**
     * Where {@link #securityNameGb()} starts, from the message's start.
     */
    public static final int SECURITY_NAME_GB_OFFSET = 131;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 191;

    /**
     * Where {@link #previousClosingPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSING_PRICE_OFFSET = 199;

    /**
     * The decimal places of {@link #previousClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_CLOSING_PRICE_DECIMALS = 3;

    /**
     * Where {@link #vcmFlag()} starts, from the message's start.
     */
    public static final int VCM_FLAG_OFFSET = 203;

    /**
     * Where {@link #shortSellFlag()} starts, from the message's start.
     */
    public static final int SHORT_SELL_FLAG_OFFSET = 204;

    /**
     * Where {@link #casFlag()} starts, from the message's start.
     */
    public static final int CAS_FLAG_OFFSET = 205;

    /**
     * Where {@link #ccassFlag()} starts, from the message's start.
     */
    public static final int CCASS_FLAG_OFFSET = 206;

    /**
     * Where {@link #dummySecurityFlag()} starts, from the message's start.
     */
    public static final int DUMMY_SECURITY_FLAG_OFFSET = 207;

    /**
     * Where {@link #stampDutyFlag()} starts, from the message's start.
     */
    public static final int STAMP_DUTY_FLAG_OFFSET = 209;

    /**
     * Where {@link #listingDate()} starts, from the message's start.
     */
    public static final int LISTING_DATE_OFFSET = 211;

    /**
     * Where {@link #delistingDate()} starts, from the message's start.
     */
    public static final int DELISTING_DATE_OFFSET = 215;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 219;

    /**
     * Where {@link #posFlag()} starts, from the message's start.
     */
    public static final int POS_FLAG_OFFSET = 319;

    /**
     * Where {@link #posUpperLimit()} starts, from the message's start.
     */
    public static final int POS_UPPER_LIMIT_OFFSET = 320;

    /**
     * The decimal places of {@link #posUpperLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int POS_UPPER_LIMIT_DECIMALS = 3;

    /**
     * Where {@link #posLowerLimit()} starts, from the message's start.
     */
    public static final int POS_LOWER_LIMIT_OFFSET = 324;

    /**
     * The decimal places of {@link #posLowerLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int POS_LOWER_LIMIT_DECIMALS = 3;

    /**
     * Where {@link #domainStmtSecurityCode()} starts, from the message's start.
     */
    public static final int DOMAIN_STMT_SECURITY_CODE_OFFSET = 328;

    /**
     * Where {@link #efnFlag()} starts, from the message's start.
     */
    public static final int EFN_FLAG_OFFSET = 369;

    /**
     * Where {@link #accruedInterest()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_OFFSET = 370;

    /**
     * The decimal places of {@link #accruedInterest()}: its raw integer is the value times ten to this power.
     */
    public static final int ACCRUED_INTEREST_DECIMALS = 3;

    /**
     * Where {@link #couponRate()} starts, from the message's start.
     */
    public static final int COUPON_RATE_OFFSET = 374;

    /**
     * The decimal places of {@link #couponRate()}: its raw integer is the value times ten to this power.
     */
    public static final int COUPON_RATE_DECIMALS = 3;

    /**
     * Where {@link #faceValue()} starts, from the message's start.
     */
    public static final int FACE_VALUE_OFFSET = 379;

    /**
     * Where {@link #decimalsInFaceValue()} starts, from the message's start.
     */
    public static final int DECIMALS_IN_FACE_VALUE_OFFSET = 387;

    /**
     * Where {@link #faceValueCurrency()} starts, from the message's start.
     */
    public static final int FACE_VALUE_CURRENCY_OFFSET = 388;

    /**
     * Where {@link #bondMaturityDate()} starts, from the message's start.
     */
    public static final int BOND_MATURITY_DATE_OFFSET = 391;

    /**
     * Where {@link #investorType()} starts, from the message's start.
     */
    public static final int INVESTOR_TYPE_OFFSET = 395;

    /**
     * Where {@link #conversionRatio()} starts, from the message's start.
     */
    public static final int CONVERSION_RATIO_OFFSET = 440;

    /**
     * The decimal places of {@link #conversionRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int CONVERSION_RATIO_DECIMALS = 3;

    /**
     * Where {@link #strikePrice1()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_1_OFFSET = 444;

    /**
     * The decimal places of {@link #strikePrice1()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_1_DECIMALS = 3;

    /**
     * Where {@link #strikePrice2()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_2_OFFSET = 448;

    /**
     * The decimal places of {@link #strikePrice2()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_2_DECIMALS = 3;

    /**
     * Where {@link #warrantMaturityDate()} starts, from the message's start.
     */
    public static final int WARRANT_MATURITY_DATE_OFFSET = 452;

    /**
     * Where {@link #callPutFlag()} starts, from the message's start.
     */
    public static final int CALL_PUT_FLAG_OFFSET = 456;

    /**
     * Where {@link #style()} starts, from the message's start.
     */
    public static final int STYLE_OFFSET = 457;

    /**
     * Where {@link #warrantType()} starts, from the message's start.
     */
    public static final int WARRANT_TYPE_OFFSET = 460;

    /**
     * Where {@link #callPrice()} starts, from the message's start.
     */
    public static final int CALL_PRICE_OFFSET = 461;

    /**
     * Where {@link #decimalsInCallPrice()} starts, from the message's start.
     */
    public static final int DECIMALS_IN_CALL_PRICE_OFFSET = 465;

    /**
     * Where {@link #entitlement()} starts, from the message's start.
     */
    public static final int ENTITLEMENT_OFFSET = 466;

    /**
     * Where {@link #decimalsInEntitlement()} starts, from the message's start.
     */
    public static final int DECIMALS_IN_ENTITLEMENT_OFFSET = 470;

    /**
     * Where {@link #noWarrantsPerEntitlement()} starts, from the message's start.
     */
    public static final int NO_WARRANTS_PER_ENTITLEMENT_OFFSET = 471;

    /**
     * Where {@link #noUnderlyingSecurities()} starts, from the message's start.
     */
    public static final int NO_UNDERLYING_SECURITIES_OFFSET = 538;

    /**
     * Where {@link #underlyingSecurity()} starts, from the message's start.
     */
    public static final int UNDERLYING_SECURITY_OFFSET = 540;

    private final TextView marketCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView instrumentTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView spreadTableCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView securityShortNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView currencyCodeView = new TextView(3, (byte) ' ', false, true);

    private final Utf16View securityNameGccsView = new Utf16View(60, '\u0000', false, true, true);

    private final Utf16View securityNameGbView = new Utf16View(60, '\u0000', false, true, true);

    private final TextView freeTextView = new TextView(38, (byte) ' ', false, true);

    private final TextView faceValueCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final UnderlyingSecurityList underlyingSecurityList = new UnderlyingSecurityList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Underlying Security entries as {@link #noUnderlyingSecurities()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = UNDERLYING_SECURITY_OFFSET + (long) noUnderlyingSecurities() * UnderlyingSecurityEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Uniquely identifies a security available for trading.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market segment identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketCode() {
        return marketCodeView.wrap(buffer, offset + MARKET_CODE_OFFSET);
    }

    /**
     * Market segment identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketCodeRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * ISIN code of the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Instrument type of the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentType() {
        return instrumentTypeView.wrap(buffer, offset + INSTRUMENT_TYPE_OFFSET);
    }

    /**
     * Instrument type of the security.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentTypeRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Product type of the security.
     *
     * @return the value, or null when the protocol declares none for {@link #productTypeRaw()}
     */
    public ProductType productType() {
        return ProductType.get(productTypeRaw());
    }

    /**
     * Product type of the security.
     *
     * @return the value as it was sent
     */
    public short productTypeRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Spread table code of the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView spreadTableCode() {
        return spreadTableCodeView.wrap(buffer, offset + SPREAD_TABLE_CODE_OFFSET);
    }

    /**
     * Spread table code of the security.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long spreadTableCodeRaw() {
        return (Codec.getShortBE(buffer, offset + SPREAD_TABLE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Security short name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityShortName() {
        return securityShortNameView.wrap(buffer, offset + SECURITY_SHORT_NAME_OFFSET);
    }

    /**
     * Currency code of Index Turnover. Can be blank if not defined by third party index compilers.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currencyCode() {
        return currencyCodeView.wrap(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * Currency code of Index Turnover. Can be blank if not defined by third party index compilers.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * Security name in Traditional Chinese using Unicode UTF-16LE encoding.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public Utf16View securityNameGccs() {
        return securityNameGccsView.wrap(buffer, offset + SECURITY_NAME_GCCS_OFFSET);
    }

    /**
     * Security name in Simplified Chinese using Unicode UTF-16LE encoding.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public Utf16View securityNameGb() {
        return securityNameGbView.wrap(buffer, offset + SECURITY_NAME_GB_OFFSET);
    }

    /**
     * Board lot size for the security.
     *
     * @return the value
     */
    public long lotSize() {
        return Codec.getIntLE(buffer, offset + LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Previous closing price of the security, or NAV published by issuer for ETF or L&amp;I Product on the trading day before its first day listing. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_CLOSING_PRICE_DECIMALS
     */
    public int previousClosingPrice() {
        return Codec.getIntLE(buffer, offset + PREVIOUS_CLOSING_PRICE_OFFSET);
    }

    /**
     * Indicates whether Volatility Control Mechanism (VCM) is applicable to the security.
     *
     * @return the value, or null when the protocol declares none for {@link #vcmFlagRaw()}
     */
    public VcmFlag vcmFlag() {
        return VcmFlag.get(vcmFlagRaw());
    }

    /**
     * Indicates whether Volatility Control Mechanism (VCM) is applicable to the security.
     *
     * @return the value as it was sent
     */
    public char vcmFlagRaw() {
        return (char) (buffer.getByte(offset + VCM_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicator for short-sell authorization.
     *
     * @return the value, or null when the protocol declares none for {@link #shortSellFlagRaw()}
     */
    public ShortSellFlag shortSellFlag() {
        return ShortSellFlag.get(shortSellFlagRaw());
    }

    /**
     * Indicator for short-sell authorization.
     *
     * @return the value as it was sent
     */
    public char shortSellFlagRaw() {
        return (char) (buffer.getByte(offset + SHORT_SELL_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether Closing Auction Session (CAS) is applicable to the security.
     *
     * @return the value, or null when the protocol declares none for {@link #casFlagRaw()}
     */
    public CasFlag casFlag() {
        return CasFlag.get(casFlagRaw());
    }

    /**
     * Indicates whether Closing Auction Session (CAS) is applicable to the security.
     *
     * @return the value as it was sent
     */
    public char casFlagRaw() {
        return (char) (buffer.getByte(offset + CAS_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether or not the security is a CCASS security.
     *
     * @return the value, or null when the protocol declares none for {@link #ccassFlagRaw()}
     */
    public CcassFlag ccassFlag() {
        return CcassFlag.get(ccassFlagRaw());
    }

    /**
     * Indicates whether or not the security is a CCASS security.
     *
     * @return the value as it was sent
     */
    public char ccassFlagRaw() {
        return (char) (buffer.getByte(offset + CCASS_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Dummy Security Flag.
     *
     * @return the value, or null when the protocol declares none for {@link #dummySecurityFlagRaw()}
     */
    public DummySecurityFlag dummySecurityFlag() {
        return DummySecurityFlag.get(dummySecurityFlagRaw());
    }

    /**
     * Dummy Security Flag.
     *
     * @return the value as it was sent
     */
    public char dummySecurityFlagRaw() {
        return (char) (buffer.getByte(offset + DUMMY_SECURITY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicator for stamp duty requirement.
     *
     * @return the value, or null when the protocol declares none for {@link #stampDutyFlagRaw()}
     */
    public StampDutyFlag stampDutyFlag() {
        return StampDutyFlag.get(stampDutyFlagRaw());
    }

    /**
     * Indicator for stamp duty requirement.
     *
     * @return the value as it was sent
     */
    public char stampDutyFlagRaw() {
        return (char) (buffer.getByte(offset + STAMP_DUTY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Date of security listing. YYYYMMDD. Value is 19000101 for unknown listing date.
     *
     * @return the value
     */
    public long listingDate() {
        return Codec.getIntLE(buffer, offset + LISTING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Date of security delisting. YYYYMMDD. Value is 0 if no date exists.
     *
     * @return the value
     */
    public long delistingDate() {
        return Codec.getIntLE(buffer, offset + DELISTING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Free text associated to the security. When there is no free text, spaces are present instead.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText() {
        return freeTextView.wrap(buffer, offset + FREE_TEXT_OFFSET);
    }

    /**
     * Indicates whether Pre-Opening Session (POS) is applicable to the security.
     *
     * @return the value, or null when the protocol declares none for {@link #posFlagRaw()}
     */
    public PosFlag posFlag() {
        return PosFlag.get(posFlagRaw());
    }

    /**
     * Indicates whether Pre-Opening Session (POS) is applicable to the security.
     *
     * @return the value as it was sent
     */
    public char posFlagRaw() {
        return (char) (buffer.getByte(offset + POS_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Upper price limit of all orders in POS Order Input period, and At-auction Limit sell order in POS No Cancellation and Random Matching periods. 3 implied decimal places. 0 means Not available.
     *
     * @return the raw integer, the value times ten to the power of POS_UPPER_LIMIT_DECIMALS
     */
    public int posUpperLimit() {
        return Codec.getIntLE(buffer, offset + POS_UPPER_LIMIT_OFFSET);
    }

    /**
     * Lower price limit of all orders in POS Order Input period, and At-auction Limit buy order in POS No Cancellation and Random Matching periods. 3 implied decimal places. 0 means Not available.
     *
     * @return the raw integer, the value times ten to the power of POS_LOWER_LIMIT_DECIMALS
     */
    public int posLowerLimit() {
        return Codec.getIntLE(buffer, offset + POS_LOWER_LIMIT_OFFSET);
    }

    /**
     * Security code of the corresponding Domain Settlement Counter. Value is 0 if the security itself is already the domain settlement counter.
     *
     * @return the value
     */
    public long domainStmtSecurityCode() {
        return Codec.getIntLE(buffer, offset + DOMAIN_STMT_SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * EFN Indicator (Bonds Specific Data).
     *
     * @return the value, or null when the protocol declares none for {@link #efnFlagRaw()}
     */
    public EfnFlag efnFlag() {
        return EfnFlag.get(efnFlagRaw());
    }

    /**
     * EFN Indicator (Bonds Specific Data).
     *
     * @return the value as it was sent
     */
    public char efnFlagRaw() {
        return (char) (buffer.getByte(offset + EFN_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Accrued interest of the security. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of ACCRUED_INTEREST_DECIMALS
     */
    public long accruedInterest() {
        return Codec.getIntLE(buffer, offset + ACCRUED_INTEREST_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Coupon rate of a bond security. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of COUPON_RATE_DECIMALS
     */
    public long couponRate() {
        return Codec.getIntLE(buffer, offset + COUPON_RATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Face value of a bond security. See DecimalsInFaceValue for the number of decimal places. 0 means Not available.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long faceValue() {
        return Codec.getLongLE(buffer, offset + FACE_VALUE_OFFSET);
    }

    /**
     * Number of decimal places in Face Value. Not applicable if FaceValue = 0.
     *
     * @return the value
     */
    public short decimalsInFaceValue() {
        return (short) (buffer.getByte(offset + DECIMALS_IN_FACE_VALUE_OFFSET) & 0xFF);
    }

    /**
     * Currency code of Face Value.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView faceValueCurrency() {
        return faceValueCurrencyView.wrap(buffer, offset + FACE_VALUE_CURRENCY_OFFSET);
    }

    /**
     * Currency code of Face Value.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long faceValueCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + FACE_VALUE_CURRENCY_OFFSET);
    }

    /**
     * Date of maturity of a bond security. YYYYMMDD.
     *
     * @return the value
     */
    public long bondMaturityDate() {
        return Codec.getIntLE(buffer, offset + BOND_MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Investor type of a bond security.
     *
     * @return the value, or null when the protocol declares none for {@link #investorTypeRaw()}
     */
    public InvestorType investorType() {
        return InvestorType.get(investorTypeRaw());
    }

    /**
     * Investor type of a bond security.
     *
     * @return the value as it was sent
     */
    public char investorTypeRaw() {
        return (char) (buffer.getByte(offset + INVESTOR_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Conversion ratio for Structured Product. 3 implied decimal places. 0 means Not available.
     *
     * @return the raw integer, the value times ten to the power of CONVERSION_RATIO_DECIMALS
     */
    public long conversionRatio() {
        return Codec.getIntLE(buffer, offset + CONVERSION_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Strike price of the security if it has only one strike price, or Lower strike price of the security if it has lower and upper strike prices. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_1_DECIMALS
     */
    public int strikePrice1() {
        return Codec.getIntLE(buffer, offset + STRIKE_PRICE_1_OFFSET);
    }

    /**
     * Upper strike price of the security if it has lower and upper strike prices. 3 implied decimal places. Value is 0 if the security has only one strike price.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_2_DECIMALS
     */
    public int strikePrice2() {
        return Codec.getIntLE(buffer, offset + STRIKE_PRICE_2_OFFSET);
    }

    /**
     * Date of maturity of a bond security. YYYYMMDD.
     *
     * @return the value
     */
    public long warrantMaturityDate() {
        return Codec.getIntLE(buffer, offset + WARRANT_MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicator of whether the warrant or structured product is a call or put option.
     *
     * @return the value, or null when the protocol declares none for {@link #callPutFlagRaw()}
     */
    public CallPutFlag callPutFlag() {
        return CallPutFlag.get(callPutFlagRaw());
    }

    /**
     * Indicator of whether the warrant or structured product is a call or put option.
     *
     * @return the value as it was sent
     */
    public char callPutFlagRaw() {
        return (char) (buffer.getByte(offset + CALL_PUT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Style of the warrant.
     *
     * @return the value, or null when the protocol declares none for {@link #styleRaw()}
     */
    public Style style() {
        return Style.get(styleRaw());
    }

    /**
     * Style of the warrant.
     *
     * @return the value as it was sent
     */
    public char styleRaw() {
        return (char) (buffer.getByte(offset + STYLE_OFFSET) & 0xFF);
    }

    /**
     * Warrant type of the warrant.
     *
     * @return the value, or null when the protocol declares none for {@link #warrantTypeRaw()}
     */
    public WarrantType warrantType() {
        return WarrantType.get(warrantTypeRaw());
    }

    /**
     * Warrant type of the warrant.
     *
     * @return the value as it was sent
     */
    public char warrantTypeRaw() {
        return (char) (buffer.getByte(offset + WARRANT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Call price for CBBC. See DecimalsInCallPrice for the number of decimal places. 0 means Not available.
     *
     * @return the value
     */
    public int callPrice() {
        return Codec.getIntLE(buffer, offset + CALL_PRICE_OFFSET);
    }

    /**
     * Number of decimal places in Call Price. Not applicable if CallPrice = 0.
     *
     * @return the value
     */
    public short decimalsInCallPrice() {
        return (short) (buffer.getByte(offset + DECIMALS_IN_CALL_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Entitlement of the warrant. See DecimalsInEntitlement for the number of decimal places. 0 means Not available.
     *
     * @return the value
     */
    public int entitlement() {
        return Codec.getIntLE(buffer, offset + ENTITLEMENT_OFFSET);
    }

    /**
     * Number of decimal places in Entitlement. Not applicable if Entitlement = 0.
     *
     * @return the value
     */
    public short decimalsInEntitlement() {
        return (short) (buffer.getByte(offset + DECIMALS_IN_ENTITLEMENT_OFFSET) & 0xFF);
    }

    /**
     * Number of warrants per entitlement. Not applicable if Entitlement = 0.
     *
     * @return the value
     */
    public long noWarrantsPerEntitlement() {
        return Codec.getIntLE(buffer, offset + NO_WARRANTS_PER_ENTITLEMENT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of underlying securities if the underlying security is defined in Security Definition (11) message. 0 for structured product of which the underlying is not a security defined in Security Definition, 1 for structured product of which the underlying is defined.
     *
     * @return the value
     */
    public int noUnderlyingSecurities() {
        return Codec.getShortLE(buffer, offset + NO_UNDERLYING_SECURITIES_OFFSET) & 0xFFFF;
    }

    /**
     * Repeating group of underlying security references.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noUnderlyingSecurities()} counts
     */
    public UnderlyingSecurityList underlyingSecurity() {
        return underlyingSecurityList.wrap(buffer, offset + UNDERLYING_SECURITY_OFFSET, noUnderlyingSecurities());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", marketCode=").append(marketCode());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", instrumentType=").append(instrumentType());
        ProductType productType = productType();
        if (productType == null) {
            builder.append(", productType=").append(productTypeRaw());
        }
        else {
            builder.append(", productType=").append(productType.name());
        }
        builder.append(", spreadTableCode=").append(spreadTableCode());
        builder.append(", securityShortName=").append(securityShortName());
        builder.append(", currencyCode=").append(currencyCode());
        builder.append(", securityNameGccs=").append(securityNameGccs());
        builder.append(", securityNameGb=").append(securityNameGb());
        builder.append(", lotSize=").append(lotSize());
        builder.append(", previousClosingPrice=").append(previousClosingPrice());
        VcmFlag vcmFlag = vcmFlag();
        if (vcmFlag == null) {
            builder.append(", vcmFlag=").append(vcmFlagRaw());
        }
        else {
            builder.append(", vcmFlag=").append(vcmFlag.name());
        }
        ShortSellFlag shortSellFlag = shortSellFlag();
        if (shortSellFlag == null) {
            builder.append(", shortSellFlag=").append(shortSellFlagRaw());
        }
        else {
            builder.append(", shortSellFlag=").append(shortSellFlag.name());
        }
        CasFlag casFlag = casFlag();
        if (casFlag == null) {
            builder.append(", casFlag=").append(casFlagRaw());
        }
        else {
            builder.append(", casFlag=").append(casFlag.name());
        }
        CcassFlag ccassFlag = ccassFlag();
        if (ccassFlag == null) {
            builder.append(", ccassFlag=").append(ccassFlagRaw());
        }
        else {
            builder.append(", ccassFlag=").append(ccassFlag.name());
        }
        DummySecurityFlag dummySecurityFlag = dummySecurityFlag();
        if (dummySecurityFlag == null) {
            builder.append(", dummySecurityFlag=").append(dummySecurityFlagRaw());
        }
        else {
            builder.append(", dummySecurityFlag=").append(dummySecurityFlag.name());
        }
        StampDutyFlag stampDutyFlag = stampDutyFlag();
        if (stampDutyFlag == null) {
            builder.append(", stampDutyFlag=").append(stampDutyFlagRaw());
        }
        else {
            builder.append(", stampDutyFlag=").append(stampDutyFlag.name());
        }
        builder.append(", listingDate=").append(listingDate());
        builder.append(", delistingDate=").append(delistingDate());
        builder.append(", freeText=").append(freeText());
        PosFlag posFlag = posFlag();
        if (posFlag == null) {
            builder.append(", posFlag=").append(posFlagRaw());
        }
        else {
            builder.append(", posFlag=").append(posFlag.name());
        }
        builder.append(", posUpperLimit=").append(posUpperLimit());
        builder.append(", posLowerLimit=").append(posLowerLimit());
        builder.append(", domainStmtSecurityCode=").append(domainStmtSecurityCode());
        EfnFlag efnFlag = efnFlag();
        if (efnFlag == null) {
            builder.append(", efnFlag=").append(efnFlagRaw());
        }
        else {
            builder.append(", efnFlag=").append(efnFlag.name());
        }
        builder.append(", accruedInterest=").append(accruedInterest());
        builder.append(", couponRate=").append(couponRate());
        builder.append(", faceValue=").append(Long.toUnsignedString(faceValue()));
        builder.append(", decimalsInFaceValue=").append(decimalsInFaceValue());
        builder.append(", faceValueCurrency=").append(faceValueCurrency());
        builder.append(", bondMaturityDate=").append(bondMaturityDate());
        InvestorType investorType = investorType();
        if (investorType == null) {
            builder.append(", investorType=").append(investorTypeRaw());
        }
        else {
            builder.append(", investorType=").append(investorType.name());
        }
        builder.append(", conversionRatio=").append(conversionRatio());
        builder.append(", strikePrice1=").append(strikePrice1());
        builder.append(", strikePrice2=").append(strikePrice2());
        builder.append(", warrantMaturityDate=").append(warrantMaturityDate());
        CallPutFlag callPutFlag = callPutFlag();
        if (callPutFlag == null) {
            builder.append(", callPutFlag=").append(callPutFlagRaw());
        }
        else {
            builder.append(", callPutFlag=").append(callPutFlag.name());
        }
        Style style = style();
        if (style == null) {
            builder.append(", style=").append(styleRaw());
        }
        else {
            builder.append(", style=").append(style.name());
        }
        WarrantType warrantType = warrantType();
        if (warrantType == null) {
            builder.append(", warrantType=").append(warrantTypeRaw());
        }
        else {
            builder.append(", warrantType=").append(warrantType.name());
        }
        builder.append(", callPrice=").append(callPrice());
        builder.append(", decimalsInCallPrice=").append(decimalsInCallPrice());
        builder.append(", entitlement=").append(entitlement());
        builder.append(", decimalsInEntitlement=").append(decimalsInEntitlement());
        builder.append(", noWarrantsPerEntitlement=").append(noWarrantsPerEntitlement());
        builder.append(", noUnderlyingSecurities=").append(noUnderlyingSecurities());
        builder.append(", underlyingSecurity=[");
        UnderlyingSecurityList entries = underlyingSecurity();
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
