package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.AccruedInterestCalculationProcedure;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.AdmissionRequestedByIssuer;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.Benchmark;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.CalculationMethod;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.CouponQuotation;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.CouponType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.LiquidInstrument;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.PriceType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.SecurityStatus;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.SettlementSystem;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.Strippable;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradingObligation;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the SecurityListMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the server to provide the definition of one security. It shares the same layout as the Security List Update Report message, but with a different Message Type
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityListMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security List Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 450;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 4;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 8;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 12;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 16;

    /**
     * Where {@link #symbolIsin()} starts, from the message's start.
     */
    public static final int SYMBOL_ISIN_OFFSET = 38;

    /**
     * Where {@link #fisn()} starts, from the message's start.
     */
    public static final int FISN_OFFSET = 50;

    /**
     * Where {@link #issuerLei()} starts, from the message's start.
     */
    public static final int ISSUER_LEI_OFFSET = 85;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 105;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 107;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 113;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 115;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 119;

    /**
     * Where {@link #contractMultiplier()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_OFFSET = 123;

    /**
     * The decimal places of {@link #contractMultiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int CONTRACT_MULTIPLIER_DECIMALS = 4;

    /**
     * Where {@link #liSpre()} starts, from the message's start.
     */
    public static final int LI_SPRE_OFFSET = 131;

    /**
     * The decimal places of {@link #liSpre()}: its raw integer is the value times ten to this power.
     */
    public static final int LI_SPRE_DECIMALS = 4;

    /**
     * Where {@link #sstIpre()} starts, from the message's start.
     */
    public static final int SST_IPRE_OFFSET = 139;

    /**
     * The decimal places of {@link #sstIpre()}: its raw integer is the value times ten to this power.
     */
    public static final int SST_IPRE_DECIMALS = 4;

    /**
     * Where {@link #liSpost()} starts, from the message's start.
     */
    public static final int LI_SPOST_OFFSET = 147;

    /**
     * The decimal places of {@link #liSpost()}: its raw integer is the value times ten to this power.
     */
    public static final int LI_SPOST_DECIMALS = 4;

    /**
     * Where {@link #sstIpost()} starts, from the message's start.
     */
    public static final int SST_IPOST_OFFSET = 155;

    /**
     * The decimal places of {@link #sstIpost()}: its raw integer is the value times ten to this power.
     */
    public static final int SST_IPOST_DECIMALS = 4;

    /**
     * Where {@link #liquidInstrument()} starts, from the message's start.
     */
    public static final int LIQUID_INSTRUMENT_OFFSET = 163;

    /**
     * Where {@link #admissionRequestedByIssuer()} starts, from the message's start.
     */
    public static final int ADMISSION_REQUESTED_BY_ISSUER_OFFSET = 164;

    /**
     * Where {@link #minTradeVol()} starts, from the message's start.
     */
    public static final int MIN_TRADE_VOL_OFFSET = 165;

    /**
     * Where {@link #roundLot()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFSET = 169;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 173;

    /**
     * Where {@link #modalityMaskB()} starts, from the message's start.
     */
    public static final int MODALITY_MASK_B_OFFSET = 176;

    /**
     * Where {@link #securityDescription()} starts, from the message's start.
     */
    public static final int SECURITY_DESCRIPTION_OFFSET = 180;

    /**
     * Where {@link #tradingObligation()} starts, from the message's start.
     */
    public static final int TRADING_OBLIGATION_OFFSET = 260;

    /**
     * Where {@link #securityName()} starts, from the message's start.
     */
    public static final int SECURITY_NAME_OFFSET = 261;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 301;

    /**
     * Where {@link #couponPaymentDate()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_DATE_OFFSET = 302;

    /**
     * Where {@link #minPriceIncrement()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_OFFSET = 306;

    /**
     * The decimal places of {@link #minPriceIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_DECIMALS = 6;

    /**
     * Where {@link #numberOfDecimals()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_OFFSET = 314;

    /**
     * Where {@link #orderNumberOfDecimals()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OF_DECIMALS_OFFSET = 315;

    /**
     * Where {@link #couponRate()} starts, from the message's start.
     */
    public static final int COUPON_RATE_OFFSET = 316;

    /**
     * The decimal places of {@link #couponRate()}: its raw integer is the value times ten to this power.
     */
    public static final int COUPON_RATE_DECIMALS = 4;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 324;

    /**
     * Where {@link #tradingScopeB()} starts, from the message's start.
     */
    public static final int TRADING_SCOPE_B_OFFSET = 336;

    /**
     * Where {@link #firstTradingDate()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_DATE_OFFSET = 337;

    /**
     * Where {@link #settlementSystem()} starts, from the message's start.
     */
    public static final int SETTLEMENT_SYSTEM_OFFSET = 341;

    /**
     * Where {@link #maturity()} starts, from the message's start.
     */
    public static final int MATURITY_OFFSET = 342;

    /**
     * The decimal places of {@link #maturity()}: its raw integer is the value times ten to this power.
     */
    public static final int MATURITY_DECIMALS = 6;

    /**
     * Where {@link #couponPeriodicity()} starts, from the message's start.
     */
    public static final int COUPON_PERIODICITY_OFFSET = 350;

    /**
     * Where {@link #benchmark()} starts, from the message's start.
     */
    public static final int BENCHMARK_OFFSET = 351;

    /**
     * Where {@link #strippable()} starts, from the message's start.
     */
    public static final int STRIPPABLE_OFFSET = 352;

    /**
     * Where {@link #volumeIssued()} starts, from the message's start.
     */
    public static final int VOLUME_ISSUED_OFFSET = 353;

    /**
     * The decimal places of {@link #volumeIssued()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLUME_ISSUED_DECIMALS = 4;

    /**
     * Where {@link #aliveVolume()} starts, from the message's start.
     */
    public static final int ALIVE_VOLUME_OFFSET = 361;

    /**
     * The decimal places of {@link #aliveVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int ALIVE_VOLUME_DECIMALS = 4;

    /**
     * Where {@link #couponType()} starts, from the message's start.
     */
    public static final int COUPON_TYPE_OFFSET = 369;

    /**
     * Where {@link #couponQuotation()} starts, from the message's start.
     */
    public static final int COUPON_QUOTATION_OFFSET = 370;

    /**
     * Where {@link #accruedInterestCalculationProcedure()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_CALCULATION_PROCEDURE_OFFSET = 371;

    /**
     * Where {@link #nextRedemptionDate()} starts, from the message's start.
     */
    public static final int NEXT_REDEMPTION_DATE_OFFSET = 372;

    /**
     * Where {@link #typeOfRedemption()} starts, from the message's start.
     */
    public static final int TYPE_OF_REDEMPTION_OFFSET = 376;

    /**
     * Where {@link #facial()} starts, from the message's start.
     */
    public static final int FACIAL_OFFSET = 378;

    /**
     * The decimal places of {@link #facial()}: its raw integer is the value times ten to this power.
     */
    public static final int FACIAL_DECIMALS = 4;

    /**
     * Where {@link #calculationMethod()} starts, from the message's start.
     */
    public static final int CALCULATION_METHOD_OFFSET = 386;

    /**
     * Where {@link #dateLastCouponWasPaid()} starts, from the message's start.
     */
    public static final int DATE_LAST_COUPON_WAS_PAID_OFFSET = 387;

    /**
     * Where {@link #bondSeniority()} starts, from the message's start.
     */
    public static final int BOND_SENIORITY_OFFSET = 391;

    /**
     * Where {@link #interestAccrualDate()} starts, from the message's start.
     */
    public static final int INTEREST_ACCRUAL_DATE_OFFSET = 395;

    /**
     * Where {@link #startDate()} starts, from the message's start.
     */
    public static final int START_DATE_OFFSET = 399;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 403;

    /**
     * Where {@link #spreadToIndex()} starts, from the message's start.
     */
    public static final int SPREAD_TO_INDEX_OFFSET = 404;

    /**
     * The decimal places of {@link #spreadToIndex()}: its raw integer is the value times ten to this power.
     */
    public static final int SPREAD_TO_INDEX_DECIMALS = 4;

    /**
     * Where {@link #benchmarkCurvePointsUnits()} starts, from the message's start.
     */
    public static final int BENCHMARK_CURVE_POINTS_UNITS_OFFSET = 412;

    /**
     * Where {@link #benchmarkCurvePointsValue()} starts, from the message's start.
     */
    public static final int BENCHMARK_CURVE_POINTS_VALUE_OFFSET = 416;

    /**
     * Where {@link #benchmarkSecurityId()} starts, from the message's start.
     */
    public static final int BENCHMARK_SECURITY_ID_OFFSET = 417;

    /**
     * Where {@link #accruedInterestRateR()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_RATE_R_OFFSET = 442;

    /**
     * The decimal places of {@link #accruedInterestRateR()}: its raw integer is the value times ten to this power.
     */
    public static final int ACCRUED_INTEREST_RATE_R_DECIMALS = 4;

    private final TextView marketIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketSegmentIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView symbolIsinView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView fisnView = new TextView(35, (byte) '\u0000', false, true);

    private final TextView issuerLeiView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityDescriptionView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView securityNameView = new TextView(40, (byte) '\u0000', false, true);

    private final TextView issuerView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView typeOfRedemptionView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView bondSeniorityView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView benchmarkCurvePointsUnitsView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView benchmarkSecurityIdView = new TextView(25, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityListMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Operating MIC Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId() {
        return marketIdView.wrap(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Operating MIC Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Segment MIC Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketSegmentId() {
        return marketSegmentIdView.wrap(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Segment MIC Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketSegmentIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_SEGMENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Instrument ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolIsin() {
        return symbolIsinView.wrap(buffer, offset + SYMBOL_ISIN_OFFSET);
    }

    /**
     * FISN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fisn() {
        return fisnView.wrap(buffer, offset + FISN_OFFSET);
    }

    /**
     * Issuer LEI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuerLei() {
        return issuerLeiView.wrap(buffer, offset + ISSUER_LEI_OFFSET);
    }

    /**
     * Security group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Security group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * CFICode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * CFICode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * Security type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * Security type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Expiration date
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * Date security issued
     *
     * @return the value
     */
    public int issueDate() {
        return Codec.getIntLE(buffer, offset + ISSUE_DATE_OFFSET);
    }

    /**
     * Conversion factor between price units and monetary units
     *
     * @return the raw integer, the value times ten to the power of CONTRACT_MULTIPLIER_DECIMALS
     */
    public long contractMultiplier() {
        return Codec.getLongLE(buffer, offset + CONTRACT_MULTIPLIER_OFFSET);
    }

    /**
     * LIS pretransparency threshold
     *
     * @return the raw integer, the value times ten to the power of LI_SPRE_DECIMALS
     */
    public long liSpre() {
        return Codec.getLongLE(buffer, offset + LI_SPRE_OFFSET);
    }

    /**
     * SSTI pretransparency threshold
     *
     * @return the raw integer, the value times ten to the power of SST_IPRE_DECIMALS
     */
    public long sstIpre() {
        return Codec.getLongLE(buffer, offset + SST_IPRE_OFFSET);
    }

    /**
     * LIS posttransparency threshold
     *
     * @return the raw integer, the value times ten to the power of LI_SPOST_DECIMALS
     */
    public long liSpost() {
        return Codec.getLongLE(buffer, offset + LI_SPOST_OFFSET);
    }

    /**
     * SSTI posttransparency threshold
     *
     * @return the raw integer, the value times ten to the power of SST_IPOST_DECIMALS
     */
    public long sstIpost() {
        return Codec.getLongLE(buffer, offset + SST_IPOST_OFFSET);
    }

    /**
     * Liquid Instrument
     *
     * @return the value, or null when the protocol declares none for {@link #liquidInstrumentRaw()}
     */
    public LiquidInstrument liquidInstrument() {
        return LiquidInstrument.get(liquidInstrumentRaw());
    }

    /**
     * Liquid Instrument
     *
     * @return the value as it was sent
     */
    public short liquidInstrumentRaw() {
        return (short) (buffer.getByte(offset + LIQUID_INSTRUMENT_OFFSET) & 0xFF);
    }

    /**
     * Security request for admission to trading by the issuer
     *
     * @return the value, or null when the protocol declares none for {@link #admissionRequestedByIssuerRaw()}
     */
    public AdmissionRequestedByIssuer admissionRequestedByIssuer() {
        return AdmissionRequestedByIssuer.get(admissionRequestedByIssuerRaw());
    }

    /**
     * Security request for admission to trading by the issuer
     *
     * @return the value as it was sent
     */
    public short admissionRequestedByIssuerRaw() {
        return (short) (buffer.getByte(offset + ADMISSION_REQUESTED_BY_ISSUER_OFFSET) & 0xFF);
    }

    /**
     * Minimum Tradeable Volume
     *
     * @return the value
     */
    public long minTradeVol() {
        return Codec.getIntLE(buffer, offset + MIN_TRADE_VOL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Lot Size
     *
     * @return the value
     */
    public long roundLot() {
        return Codec.getIntLE(buffer, offset + ROUND_LOT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Currency code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Modality mask ∑ 2^(ModalityCode - 100) ModalityCode valid values are the TradingSessionID values listed in Table 25 - TradingSessionID in “BMEGate Codification Tables”
     *
     * @return the value
     */
    public long modalityMaskB() {
        return Codec.getIntLE(buffer, offset + MODALITY_MASK_B_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security Description
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityDescription() {
        return securityDescriptionView.wrap(buffer, offset + SECURITY_DESCRIPTION_OFFSET);
    }

    /**
     * Trading obligation. Indicates whether the security has to be traded in a regulated exchange
     *
     * @return the value, or null when the protocol declares none for {@link #tradingObligationRaw()}
     */
    public TradingObligation tradingObligation() {
        return TradingObligation.get(tradingObligationRaw());
    }

    /**
     * Trading obligation. Indicates whether the security has to be traded in a regulated exchange
     *
     * @return the value as it was sent
     */
    public short tradingObligationRaw() {
        return (short) (buffer.getByte(offset + TRADING_OBLIGATION_OFFSET) & 0xFF);
    }

    /**
     * Security Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityName() {
        return securityNameView.wrap(buffer, offset + SECURITY_NAME_OFFSET);
    }

    /**
     * Security Status
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * Security Status
     *
     * @return the value as it was sent
     */
    public char securityStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Coupon Payment Date
     *
     * @return the value
     */
    public int couponPaymentDate() {
        return Codec.getIntLE(buffer, offset + COUPON_PAYMENT_DATE_OFFSET);
    }

    /**
     * Minimum Price Increment
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_DECIMALS
     */
    public long minPriceIncrement() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_OFFSET);
    }

    /**
     * Number of Decimals
     *
     * @return the value
     */
    public short numberOfDecimals() {
        return (short) (buffer.getByte(offset + NUMBER_OF_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * Number of Decimals in Order Entry
     *
     * @return the value
     */
    public short orderNumberOfDecimals() {
        return (short) (buffer.getByte(offset + ORDER_NUMBER_OF_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * Coupon Rate
     *
     * @return the raw integer, the value times ten to the power of COUPON_RATE_DECIMALS
     */
    public long couponRate() {
        return Codec.getLongLE(buffer, offset + COUPON_RATE_OFFSET);
    }

    /**
     * Issuer
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Trading Scope
     *
     * @return the value
     */
    public short tradingScopeB() {
        return (short) (buffer.getByte(offset + TRADING_SCOPE_B_OFFSET) & 0xFF);
    }

    /**
     * First Trading Date
     *
     * @return the value
     */
    public int firstTradingDate() {
        return Codec.getIntLE(buffer, offset + FIRST_TRADING_DATE_OFFSET);
    }

    /**
     * Settlement System
     *
     * @return the value, or null when the protocol declares none for {@link #settlementSystemRaw()}
     */
    public SettlementSystem settlementSystem() {
        return SettlementSystem.get(settlementSystemRaw());
    }

    /**
     * Settlement System
     *
     * @return the value as it was sent
     */
    public char settlementSystemRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_SYSTEM_OFFSET) & 0xFF);
    }

    /**
     * Maturity Price
     *
     * @return the raw integer, the value times ten to the power of MATURITY_DECIMALS
     */
    public long maturity() {
        return Codec.getLongLE(buffer, offset + MATURITY_OFFSET);
    }

    /**
     * Coupon Periodicity in Number of Months
     *
     * @return the value
     */
    public short couponPeriodicity() {
        return (short) (buffer.getByte(offset + COUPON_PERIODICITY_OFFSET) & 0xFF);
    }

    /**
     * Benchmark
     *
     * @return the value, or null when the protocol declares none for {@link #benchmarkRaw()}
     */
    public Benchmark benchmark() {
        return Benchmark.get(benchmarkRaw());
    }

    /**
     * Benchmark
     *
     * @return the value as it was sent
     */
    public short benchmarkRaw() {
        return (short) (buffer.getByte(offset + BENCHMARK_OFFSET) & 0xFF);
    }

    /**
     * Strippable
     *
     * @return the value, or null when the protocol declares none for {@link #strippableRaw()}
     */
    public Strippable strippable() {
        return Strippable.get(strippableRaw());
    }

    /**
     * Strippable
     *
     * @return the value as it was sent
     */
    public short strippableRaw() {
        return (short) (buffer.getByte(offset + STRIPPABLE_OFFSET) & 0xFF);
    }

    /**
     * Volume Issued
     *
     * @return the raw integer, the value times ten to the power of VOLUME_ISSUED_DECIMALS
     */
    public long volumeIssued() {
        return Codec.getLongLE(buffer, offset + VOLUME_ISSUED_OFFSET);
    }

    /**
     * Alive Volume
     *
     * @return the raw integer, the value times ten to the power of ALIVE_VOLUME_DECIMALS
     */
    public long aliveVolume() {
        return Codec.getLongLE(buffer, offset + ALIVE_VOLUME_OFFSET);
    }

    /**
     * Coupon Type
     *
     * @return the value, or null when the protocol declares none for {@link #couponTypeRaw()}
     */
    public CouponType couponType() {
        return CouponType.get(couponTypeRaw());
    }

    /**
     * Coupon Type
     *
     * @return the value as it was sent
     */
    public char couponTypeRaw() {
        return (char) (buffer.getByte(offset + COUPON_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Coupon Quotation
     *
     * @return the value, or null when the protocol declares none for {@link #couponQuotationRaw()}
     */
    public CouponQuotation couponQuotation() {
        return CouponQuotation.get(couponQuotationRaw());
    }

    /**
     * Coupon Quotation
     *
     * @return the value as it was sent
     */
    public short couponQuotationRaw() {
        return (short) (buffer.getByte(offset + COUPON_QUOTATION_OFFSET) & 0xFF);
    }

    /**
     * Accrued Interest Calculation Procedure
     *
     * @return the value, or null when the protocol declares none for {@link #accruedInterestCalculationProcedureRaw()}
     */
    public AccruedInterestCalculationProcedure accruedInterestCalculationProcedure() {
        return AccruedInterestCalculationProcedure.get(accruedInterestCalculationProcedureRaw());
    }

    /**
     * Accrued Interest Calculation Procedure
     *
     * @return the value as it was sent
     */
    public char accruedInterestCalculationProcedureRaw() {
        return (char) (buffer.getByte(offset + ACCRUED_INTEREST_CALCULATION_PROCEDURE_OFFSET) & 0xFF);
    }

    /**
     * Next Redemption Date
     *
     * @return the value
     */
    public int nextRedemptionDate() {
        return Codec.getIntLE(buffer, offset + NEXT_REDEMPTION_DATE_OFFSET);
    }

    /**
     * Type Of Redemption
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView typeOfRedemption() {
        return typeOfRedemptionView.wrap(buffer, offset + TYPE_OF_REDEMPTION_OFFSET);
    }

    /**
     * Type Of Redemption
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long typeOfRedemptionRaw() {
        return (Codec.getShortBE(buffer, offset + TYPE_OF_REDEMPTION_OFFSET) & 0xFFFFL);
    }

    /**
     * Facial
     *
     * @return the raw integer, the value times ten to the power of FACIAL_DECIMALS
     */
    public long facial() {
        return Codec.getLongLE(buffer, offset + FACIAL_OFFSET);
    }

    /**
     * Calculation Method
     *
     * @return the value, or null when the protocol declares none for {@link #calculationMethodRaw()}
     */
    public CalculationMethod calculationMethod() {
        return CalculationMethod.get(calculationMethodRaw());
    }

    /**
     * Calculation Method
     *
     * @return the value as it was sent
     */
    public char calculationMethodRaw() {
        return (char) (buffer.getByte(offset + CALCULATION_METHOD_OFFSET) & 0xFF);
    }

    /**
     * Date Last Coupon Was Paid
     *
     * @return the value
     */
    public int dateLastCouponWasPaid() {
        return Codec.getIntLE(buffer, offset + DATE_LAST_COUPON_WAS_PAID_OFFSET);
    }

    /**
     * Bond Seniority
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondSeniority() {
        return bondSeniorityView.wrap(buffer, offset + BOND_SENIORITY_OFFSET);
    }

    /**
     * Bond Seniority
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bondSeniorityRaw() {
        return (Codec.getIntBE(buffer, offset + BOND_SENIORITY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Start date for the coupon yield
     *
     * @return the value
     */
    public int interestAccrualDate() {
        return Codec.getIntLE(buffer, offset + INTEREST_ACCRUAL_DATE_OFFSET);
    }

    /**
     * Value date
     *
     * @return the value
     */
    public int startDate() {
        return Codec.getIntLE(buffer, offset + START_DATE_OFFSET);
    }

    /**
     * Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Price Type
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Spread To Index
     *
     * @return the raw integer, the value times ten to the power of SPREAD_TO_INDEX_DECIMALS
     */
    public long spreadToIndex() {
        return Codec.getLongLE(buffer, offset + SPREAD_TO_INDEX_OFFSET);
    }

    /**
     * Benchmark Curve Point for Index term
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView benchmarkCurvePointsUnits() {
        return benchmarkCurvePointsUnitsView.wrap(buffer, offset + BENCHMARK_CURVE_POINTS_UNITS_OFFSET);
    }

    /**
     * Benchmark Curve Point for Index term
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long benchmarkCurvePointsUnitsRaw() {
        return (Codec.getIntBE(buffer, offset + BENCHMARK_CURVE_POINTS_UNITS_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Benchmark Curve Point for Index term
     *
     * @return the value
     */
    public short benchmarkCurvePointsValue() {
        return (short) (buffer.getByte(offset + BENCHMARK_CURVE_POINTS_VALUE_OFFSET) & 0xFF);
    }

    /**
     * Benchmark Security ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView benchmarkSecurityId() {
        return benchmarkSecurityIdView.wrap(buffer, offset + BENCHMARK_SECURITY_ID_OFFSET);
    }

    /**
     * Accrued Interest Rate
     *
     * @return the raw integer, the value times ten to the power of ACCRUED_INTEREST_RATE_R_DECIMALS
     */
    public long accruedInterestRateR() {
        return Codec.getLongLE(buffer, offset + ACCRUED_INTEREST_RATE_R_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", marketId=").append(marketId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", symbol=").append(symbol());
        builder.append(", symbolIsin=").append(symbolIsin());
        builder.append(", fisn=").append(fisn());
        builder.append(", issuerLei=").append(issuerLei());
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", securityType=").append(securityType());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", issueDate=").append(issueDate());
        builder.append(", contractMultiplier=").append(contractMultiplier());
        builder.append(", liSpre=").append(liSpre());
        builder.append(", sstIpre=").append(sstIpre());
        builder.append(", liSpost=").append(liSpost());
        builder.append(", sstIpost=").append(sstIpost());
        LiquidInstrument liquidInstrument = liquidInstrument();
        if (liquidInstrument == null) {
            builder.append(", liquidInstrument=").append(liquidInstrumentRaw());
        }
        else {
            builder.append(", liquidInstrument=").append(liquidInstrument.name());
        }
        AdmissionRequestedByIssuer admissionRequestedByIssuer = admissionRequestedByIssuer();
        if (admissionRequestedByIssuer == null) {
            builder.append(", admissionRequestedByIssuer=").append(admissionRequestedByIssuerRaw());
        }
        else {
            builder.append(", admissionRequestedByIssuer=").append(admissionRequestedByIssuer.name());
        }
        builder.append(", minTradeVol=").append(minTradeVol());
        builder.append(", roundLot=").append(roundLot());
        builder.append(", currency=").append(currency());
        builder.append(", modalityMaskB=").append(modalityMaskB());
        builder.append(", securityDescription=").append(securityDescription());
        TradingObligation tradingObligation = tradingObligation();
        if (tradingObligation == null) {
            builder.append(", tradingObligation=").append(tradingObligationRaw());
        }
        else {
            builder.append(", tradingObligation=").append(tradingObligation.name());
        }
        builder.append(", securityName=").append(securityName());
        SecurityStatus securityStatus = securityStatus();
        if (securityStatus == null) {
            builder.append(", securityStatus=").append(securityStatusRaw());
        }
        else {
            builder.append(", securityStatus=").append(securityStatus.name());
        }
        builder.append(", couponPaymentDate=").append(couponPaymentDate());
        builder.append(", minPriceIncrement=").append(minPriceIncrement());
        builder.append(", numberOfDecimals=").append(numberOfDecimals());
        builder.append(", orderNumberOfDecimals=").append(orderNumberOfDecimals());
        builder.append(", couponRate=").append(couponRate());
        builder.append(", issuer=").append(issuer());
        builder.append(", tradingScopeB=").append(tradingScopeB());
        builder.append(", firstTradingDate=").append(firstTradingDate());
        SettlementSystem settlementSystem = settlementSystem();
        if (settlementSystem == null) {
            builder.append(", settlementSystem=").append(settlementSystemRaw());
        }
        else {
            builder.append(", settlementSystem=").append(settlementSystem.name());
        }
        builder.append(", maturity=").append(maturity());
        builder.append(", couponPeriodicity=").append(couponPeriodicity());
        Benchmark benchmark = benchmark();
        if (benchmark == null) {
            builder.append(", benchmark=").append(benchmarkRaw());
        }
        else {
            builder.append(", benchmark=").append(benchmark.name());
        }
        Strippable strippable = strippable();
        if (strippable == null) {
            builder.append(", strippable=").append(strippableRaw());
        }
        else {
            builder.append(", strippable=").append(strippable.name());
        }
        builder.append(", volumeIssued=").append(volumeIssued());
        builder.append(", aliveVolume=").append(aliveVolume());
        CouponType couponType = couponType();
        if (couponType == null) {
            builder.append(", couponType=").append(couponTypeRaw());
        }
        else {
            builder.append(", couponType=").append(couponType.name());
        }
        CouponQuotation couponQuotation = couponQuotation();
        if (couponQuotation == null) {
            builder.append(", couponQuotation=").append(couponQuotationRaw());
        }
        else {
            builder.append(", couponQuotation=").append(couponQuotation.name());
        }
        AccruedInterestCalculationProcedure accruedInterestCalculationProcedure = accruedInterestCalculationProcedure();
        if (accruedInterestCalculationProcedure == null) {
            builder.append(", accruedInterestCalculationProcedure=").append(accruedInterestCalculationProcedureRaw());
        }
        else {
            builder.append(", accruedInterestCalculationProcedure=").append(accruedInterestCalculationProcedure.name());
        }
        builder.append(", nextRedemptionDate=").append(nextRedemptionDate());
        builder.append(", typeOfRedemption=").append(typeOfRedemption());
        builder.append(", facial=").append(facial());
        CalculationMethod calculationMethod = calculationMethod();
        if (calculationMethod == null) {
            builder.append(", calculationMethod=").append(calculationMethodRaw());
        }
        else {
            builder.append(", calculationMethod=").append(calculationMethod.name());
        }
        builder.append(", dateLastCouponWasPaid=").append(dateLastCouponWasPaid());
        builder.append(", bondSeniority=").append(bondSeniority());
        builder.append(", interestAccrualDate=").append(interestAccrualDate());
        builder.append(", startDate=").append(startDate());
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        builder.append(", spreadToIndex=").append(spreadToIndex());
        builder.append(", benchmarkCurvePointsUnits=").append(benchmarkCurvePointsUnits());
        builder.append(", benchmarkCurvePointsValue=").append(benchmarkCurvePointsValue());
        builder.append(", benchmarkSecurityId=").append(benchmarkSecurityId());
        builder.append(", accruedInterestRateR=").append(accruedInterestRateR());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
