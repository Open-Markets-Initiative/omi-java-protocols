package omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.CreditGradeField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.CurrencyCodeField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.DateField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.FaceYieldField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.IndexCodeField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.IndexIdField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.IndexNameField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.IndexNameInEnField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.InterestCalculationCycleField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.IssueDateField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.IssueIsinField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.IssueNameField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.IssuerNameField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.LastValuationBaseDateField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.MaturityDateField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.PreviousDayBondAccruedInterestField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.PreviousDayCleanPriceField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.PreviousDayConvexityField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.PreviousDayDurationField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.PreviousDayOccurrenceCashField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.PreviousDayPriceField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.PreviousDayWeightField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.PreviousDayYtmMarketValueField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.RemainingExpirationField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.SectorClassField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.SequenceNumberField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.TodayBondAccruedInterestField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.TodayCleanPriceField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.TodayConvexityField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.TodayDurationField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.TodayOccurrenceCashField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.TodayPriceField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.TodayWeightField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.TodayYtmMarketValueField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.fields.ValuationBaseDateField;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Field;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Message;
import omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.PrintOptions;

/**
 * Represents the KrxUsTreasuryBond10YIndexConstituentMessage message from the IndexProduct2 protocol.
 *
 * <p>A constituent of the KRX U.S. Treasury Bond 10Y Index, end of day: the issue, and its valuation on the valuation base date and on the one before. Batch data sent at 19:00:00.</p>
 */
public final class KrxUsTreasuryBond10YIndexConstituentMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 685;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Krx Us Treasury Bond 10 Y Index Constituent Message";

    /**
     * Sequence Number.
     */
    private final SequenceNumberField sequenceNumber = new SequenceNumberField();

    /**
     * Date. YYYYMMDD.
     */
    private final DateField date = new DateField();

    /**
     * ISIN code of the index: KRD020020JY7.
     */
    private final IndexCodeField indexCode = new IndexCodeField();

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     */
    private final IndexIdField indexId = new IndexIdField();

    /**
     * Index Name: KRX U.S. Treasury Bond 10Y Index.
     */
    private final IndexNameField indexName = new IndexNameField();

    /**
     * Index Name in EN: KRX U.S. Treasury Bond 10Y Index.
     */
    private final IndexNameInEnField indexNameInEn = new IndexNameInEnField();

    /**
     * Issue ISIN.
     */
    private final IssueIsinField issueIsin = new IssueIsinField();

    /**
     * Issue Name.
     */
    private final IssueNameField issueName = new IssueNameField();

    /**
     * Issuer Name.
     */
    private final IssuerNameField issuerName = new IssuerNameField();

    /**
     * Issue Date. YYYYMMDD.
     */
    private final IssueDateField issueDate = new IssueDateField();

    /**
     * Maturity Date. YYYYMMDD.
     */
    private final MaturityDateField maturityDate = new MaturityDateField();

    /**
     * Remaining Expiration. Unit: year.
     */
    private final RemainingExpirationField remainingExpiration = new RemainingExpirationField();

    /**
     * Face Yield. Unit: percent.
     */
    private final FaceYieldField faceYield = new FaceYieldField();

    /**
     * Interest Calculation Cycle.
     */
    private final InterestCalculationCycleField interestCalculationCycle = new InterestCalculationCycleField();

    /**
     * Currency Code.
     */
    private final CurrencyCodeField currencyCode = new CurrencyCodeField();

    /**
     * Credit Grade.
     */
    private final CreditGradeField creditGrade = new CreditGradeField();

    /**
     * Sector Class.
     */
    private final SectorClassField sectorClass = new SectorClassField();

    /**
     * Valuation Base Date. YYYYMMDD.
     */
    private final ValuationBaseDateField valuationBaseDate = new ValuationBaseDateField();

    /**
     * Today Clean Price.
     */
    private final TodayCleanPriceField todayCleanPrice = new TodayCleanPriceField();

    /**
     * Today Price.
     */
    private final TodayPriceField todayPrice = new TodayPriceField();

    /**
     * Today Weight.
     */
    private final TodayWeightField todayWeight = new TodayWeightField();

    /**
     * Today YTM Market Value. Unit: percent.
     */
    private final TodayYtmMarketValueField todayYtmMarketValue = new TodayYtmMarketValueField();

    /**
     * Today Bond Accrued Interest.
     */
    private final TodayBondAccruedInterestField todayBondAccruedInterest = new TodayBondAccruedInterestField();

    /**
     * Today Occurrence Cash.
     */
    private final TodayOccurrenceCashField todayOccurrenceCash = new TodayOccurrenceCashField();

    /**
     * Today Duration.
     */
    private final TodayDurationField todayDuration = new TodayDurationField();

    /**
     * Today Convexity.
     */
    private final TodayConvexityField todayConvexity = new TodayConvexityField();

    /**
     * Last Valuation Base Date. YYYYMMDD.
     */
    private final LastValuationBaseDateField lastValuationBaseDate = new LastValuationBaseDateField();

    /**
     * Previous Day Clean Price.
     */
    private final PreviousDayCleanPriceField previousDayCleanPrice = new PreviousDayCleanPriceField();

    /**
     * Previous Day Price.
     */
    private final PreviousDayPriceField previousDayPrice = new PreviousDayPriceField();

    /**
     * Previous Day Weight.
     */
    private final PreviousDayWeightField previousDayWeight = new PreviousDayWeightField();

    /**
     * Previous Day YTM Market Value. Unit: percent.
     */
    private final PreviousDayYtmMarketValueField previousDayYtmMarketValue = new PreviousDayYtmMarketValueField();

    /**
     * Previous Day Bond Accrued Interest.
     */
    private final PreviousDayBondAccruedInterestField previousDayBondAccruedInterest = new PreviousDayBondAccruedInterestField();

    /**
     * Previous Day Occurrence Cash.
     */
    private final PreviousDayOccurrenceCashField previousDayOccurrenceCash = new PreviousDayOccurrenceCashField();

    /**
     * Previous Day Duration.
     */
    private final PreviousDayDurationField previousDayDuration = new PreviousDayDurationField();

    /**
     * Previous Day Convexity.
     */
    private final PreviousDayConvexityField previousDayConvexity = new PreviousDayConvexityField();

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sequenceNumber, date, indexCode, indexId, indexName, indexNameInEn, issueIsin, issueName, issuerName, issueDate, maturityDate, remainingExpiration, faceYield, interestCalculationCycle, currencyCode, creditGrade, sectorClass, valuationBaseDate, todayCleanPrice, todayPrice, todayWeight, todayYtmMarketValue, todayBondAccruedInterest, todayOccurrenceCash, todayDuration, todayConvexity, lastValuationBaseDate, previousDayCleanPrice, previousDayPrice, previousDayWeight, previousDayYtmMarketValue, previousDayBondAccruedInterest, previousDayOccurrenceCash, previousDayDuration, previousDayConvexity, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Sequence Number.
     *
     * @return the SequenceNumber field
     */
    public SequenceNumberField sequenceNumber() {
        return sequenceNumber;
    }

    /**
     * Date. YYYYMMDD.
     *
     * @return the Date field
     */
    public DateField date() {
        return date;
    }

    /**
     * ISIN code of the index: KRD020020JY7.
     *
     * @return the IndexCode field
     */
    public IndexCodeField indexCode() {
        return indexCode;
    }

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     *
     * @return the IndexId field
     */
    public IndexIdField indexId() {
        return indexId;
    }

    /**
     * Index Name: KRX U.S. Treasury Bond 10Y Index.
     *
     * @return the IndexName field
     */
    public IndexNameField indexName() {
        return indexName;
    }

    /**
     * Index Name in EN: KRX U.S. Treasury Bond 10Y Index.
     *
     * @return the IndexNameInEn field
     */
    public IndexNameInEnField indexNameInEn() {
        return indexNameInEn;
    }

    /**
     * Issue ISIN.
     *
     * @return the IssueIsin field
     */
    public IssueIsinField issueIsin() {
        return issueIsin;
    }

    /**
     * Issue Name.
     *
     * @return the IssueName field
     */
    public IssueNameField issueName() {
        return issueName;
    }

    /**
     * Issuer Name.
     *
     * @return the IssuerName field
     */
    public IssuerNameField issuerName() {
        return issuerName;
    }

    /**
     * Issue Date. YYYYMMDD.
     *
     * @return the IssueDate field
     */
    public IssueDateField issueDate() {
        return issueDate;
    }

    /**
     * Maturity Date. YYYYMMDD.
     *
     * @return the MaturityDate field
     */
    public MaturityDateField maturityDate() {
        return maturityDate;
    }

    /**
     * Remaining Expiration. Unit: year.
     *
     * @return the RemainingExpiration field
     */
    public RemainingExpirationField remainingExpiration() {
        return remainingExpiration;
    }

    /**
     * Face Yield. Unit: percent.
     *
     * @return the FaceYield field
     */
    public FaceYieldField faceYield() {
        return faceYield;
    }

    /**
     * Interest Calculation Cycle.
     *
     * @return the InterestCalculationCycle field
     */
    public InterestCalculationCycleField interestCalculationCycle() {
        return interestCalculationCycle;
    }

    /**
     * Currency Code.
     *
     * @return the CurrencyCode field
     */
    public CurrencyCodeField currencyCode() {
        return currencyCode;
    }

    /**
     * Credit Grade.
     *
     * @return the CreditGrade field
     */
    public CreditGradeField creditGrade() {
        return creditGrade;
    }

    /**
     * Sector Class.
     *
     * @return the SectorClass field
     */
    public SectorClassField sectorClass() {
        return sectorClass;
    }

    /**
     * Valuation Base Date. YYYYMMDD.
     *
     * @return the ValuationBaseDate field
     */
    public ValuationBaseDateField valuationBaseDate() {
        return valuationBaseDate;
    }

    /**
     * Today Clean Price.
     *
     * @return the TodayCleanPrice field
     */
    public TodayCleanPriceField todayCleanPrice() {
        return todayCleanPrice;
    }

    /**
     * Today Price.
     *
     * @return the TodayPrice field
     */
    public TodayPriceField todayPrice() {
        return todayPrice;
    }

    /**
     * Today Weight.
     *
     * @return the TodayWeight field
     */
    public TodayWeightField todayWeight() {
        return todayWeight;
    }

    /**
     * Today YTM Market Value. Unit: percent.
     *
     * @return the TodayYtmMarketValue field
     */
    public TodayYtmMarketValueField todayYtmMarketValue() {
        return todayYtmMarketValue;
    }

    /**
     * Today Bond Accrued Interest.
     *
     * @return the TodayBondAccruedInterest field
     */
    public TodayBondAccruedInterestField todayBondAccruedInterest() {
        return todayBondAccruedInterest;
    }

    /**
     * Today Occurrence Cash.
     *
     * @return the TodayOccurrenceCash field
     */
    public TodayOccurrenceCashField todayOccurrenceCash() {
        return todayOccurrenceCash;
    }

    /**
     * Today Duration.
     *
     * @return the TodayDuration field
     */
    public TodayDurationField todayDuration() {
        return todayDuration;
    }

    /**
     * Today Convexity.
     *
     * @return the TodayConvexity field
     */
    public TodayConvexityField todayConvexity() {
        return todayConvexity;
    }

    /**
     * Last Valuation Base Date. YYYYMMDD.
     *
     * @return the LastValuationBaseDate field
     */
    public LastValuationBaseDateField lastValuationBaseDate() {
        return lastValuationBaseDate;
    }

    /**
     * Previous Day Clean Price.
     *
     * @return the PreviousDayCleanPrice field
     */
    public PreviousDayCleanPriceField previousDayCleanPrice() {
        return previousDayCleanPrice;
    }

    /**
     * Previous Day Price.
     *
     * @return the PreviousDayPrice field
     */
    public PreviousDayPriceField previousDayPrice() {
        return previousDayPrice;
    }

    /**
     * Previous Day Weight.
     *
     * @return the PreviousDayWeight field
     */
    public PreviousDayWeightField previousDayWeight() {
        return previousDayWeight;
    }

    /**
     * Previous Day YTM Market Value. Unit: percent.
     *
     * @return the PreviousDayYtmMarketValue field
     */
    public PreviousDayYtmMarketValueField previousDayYtmMarketValue() {
        return previousDayYtmMarketValue;
    }

    /**
     * Previous Day Bond Accrued Interest.
     *
     * @return the PreviousDayBondAccruedInterest field
     */
    public PreviousDayBondAccruedInterestField previousDayBondAccruedInterest() {
        return previousDayBondAccruedInterest;
    }

    /**
     * Previous Day Occurrence Cash.
     *
     * @return the PreviousDayOccurrenceCash field
     */
    public PreviousDayOccurrenceCashField previousDayOccurrenceCash() {
        return previousDayOccurrenceCash;
    }

    /**
     * Previous Day Duration.
     *
     * @return the PreviousDayDuration field
     */
    public PreviousDayDurationField previousDayDuration() {
        return previousDayDuration;
    }

    /**
     * Previous Day Convexity.
     *
     * @return the PreviousDayConvexity field
     */
    public PreviousDayConvexityField previousDayConvexity() {
        return previousDayConvexity;
    }

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!sequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SequenceNumberField.BYTE_LENGTH;
        if (!date.parse(data, cursor)) {
            return false;
        }
        cursor += DateField.BYTE_LENGTH;
        if (!indexCode.parse(data, cursor)) {
            return false;
        }
        cursor += IndexCodeField.BYTE_LENGTH;
        if (!indexId.parse(data, cursor)) {
            return false;
        }
        cursor += IndexIdField.BYTE_LENGTH;
        if (!indexName.parse(data, cursor)) {
            return false;
        }
        cursor += IndexNameField.BYTE_LENGTH;
        if (!indexNameInEn.parse(data, cursor)) {
            return false;
        }
        cursor += IndexNameInEnField.BYTE_LENGTH;
        if (!issueIsin.parse(data, cursor)) {
            return false;
        }
        cursor += IssueIsinField.BYTE_LENGTH;
        if (!issueName.parse(data, cursor)) {
            return false;
        }
        cursor += IssueNameField.BYTE_LENGTH;
        if (!issuerName.parse(data, cursor)) {
            return false;
        }
        cursor += IssuerNameField.BYTE_LENGTH;
        if (!issueDate.parse(data, cursor)) {
            return false;
        }
        cursor += IssueDateField.BYTE_LENGTH;
        if (!maturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateField.BYTE_LENGTH;
        if (!remainingExpiration.parse(data, cursor)) {
            return false;
        }
        cursor += RemainingExpirationField.BYTE_LENGTH;
        if (!faceYield.parse(data, cursor)) {
            return false;
        }
        cursor += FaceYieldField.BYTE_LENGTH;
        if (!interestCalculationCycle.parse(data, cursor)) {
            return false;
        }
        cursor += InterestCalculationCycleField.BYTE_LENGTH;
        if (!currencyCode.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyCodeField.BYTE_LENGTH;
        if (!creditGrade.parse(data, cursor)) {
            return false;
        }
        cursor += CreditGradeField.BYTE_LENGTH;
        if (!sectorClass.parse(data, cursor)) {
            return false;
        }
        cursor += SectorClassField.BYTE_LENGTH;
        if (!valuationBaseDate.parse(data, cursor)) {
            return false;
        }
        cursor += ValuationBaseDateField.BYTE_LENGTH;
        if (!todayCleanPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TodayCleanPriceField.BYTE_LENGTH;
        if (!todayPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TodayPriceField.BYTE_LENGTH;
        if (!todayWeight.parse(data, cursor)) {
            return false;
        }
        cursor += TodayWeightField.BYTE_LENGTH;
        if (!todayYtmMarketValue.parse(data, cursor)) {
            return false;
        }
        cursor += TodayYtmMarketValueField.BYTE_LENGTH;
        if (!todayBondAccruedInterest.parse(data, cursor)) {
            return false;
        }
        cursor += TodayBondAccruedInterestField.BYTE_LENGTH;
        if (!todayOccurrenceCash.parse(data, cursor)) {
            return false;
        }
        cursor += TodayOccurrenceCashField.BYTE_LENGTH;
        if (!todayDuration.parse(data, cursor)) {
            return false;
        }
        cursor += TodayDurationField.BYTE_LENGTH;
        if (!todayConvexity.parse(data, cursor)) {
            return false;
        }
        cursor += TodayConvexityField.BYTE_LENGTH;
        if (!lastValuationBaseDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastValuationBaseDateField.BYTE_LENGTH;
        if (!previousDayCleanPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDayCleanPriceField.BYTE_LENGTH;
        if (!previousDayPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDayPriceField.BYTE_LENGTH;
        if (!previousDayWeight.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDayWeightField.BYTE_LENGTH;
        if (!previousDayYtmMarketValue.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDayYtmMarketValueField.BYTE_LENGTH;
        if (!previousDayBondAccruedInterest.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDayBondAccruedInterestField.BYTE_LENGTH;
        if (!previousDayOccurrenceCash.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDayOccurrenceCashField.BYTE_LENGTH;
        if (!previousDayDuration.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDayDurationField.BYTE_LENGTH;
        if (!previousDayConvexity.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDayConvexityField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sequenceNumber.encode(data, cursor);
        cursor = date.encode(data, cursor);
        cursor = indexCode.encode(data, cursor);
        cursor = indexId.encode(data, cursor);
        cursor = indexName.encode(data, cursor);
        cursor = indexNameInEn.encode(data, cursor);
        cursor = issueIsin.encode(data, cursor);
        cursor = issueName.encode(data, cursor);
        cursor = issuerName.encode(data, cursor);
        cursor = issueDate.encode(data, cursor);
        cursor = maturityDate.encode(data, cursor);
        cursor = remainingExpiration.encode(data, cursor);
        cursor = faceYield.encode(data, cursor);
        cursor = interestCalculationCycle.encode(data, cursor);
        cursor = currencyCode.encode(data, cursor);
        cursor = creditGrade.encode(data, cursor);
        cursor = sectorClass.encode(data, cursor);
        cursor = valuationBaseDate.encode(data, cursor);
        cursor = todayCleanPrice.encode(data, cursor);
        cursor = todayPrice.encode(data, cursor);
        cursor = todayWeight.encode(data, cursor);
        cursor = todayYtmMarketValue.encode(data, cursor);
        cursor = todayBondAccruedInterest.encode(data, cursor);
        cursor = todayOccurrenceCash.encode(data, cursor);
        cursor = todayDuration.encode(data, cursor);
        cursor = todayConvexity.encode(data, cursor);
        cursor = lastValuationBaseDate.encode(data, cursor);
        cursor = previousDayCleanPrice.encode(data, cursor);
        cursor = previousDayPrice.encode(data, cursor);
        cursor = previousDayWeight.encode(data, cursor);
        cursor = previousDayYtmMarketValue.encode(data, cursor);
        cursor = previousDayBondAccruedInterest.encode(data, cursor);
        cursor = previousDayOccurrenceCash.encode(data, cursor);
        cursor = previousDayDuration.encode(data, cursor);
        cursor = previousDayConvexity.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "SequenceNumber" -> Optional.of(sequenceNumber);
            case "Date" -> Optional.of(date);
            case "IndexCode" -> Optional.of(indexCode);
            case "IndexId" -> Optional.of(indexId);
            case "IndexName" -> Optional.of(indexName);
            case "IndexNameInEn" -> Optional.of(indexNameInEn);
            case "IssueIsin" -> Optional.of(issueIsin);
            case "IssueName" -> Optional.of(issueName);
            case "IssuerName" -> Optional.of(issuerName);
            case "IssueDate" -> Optional.of(issueDate);
            case "MaturityDate" -> Optional.of(maturityDate);
            case "RemainingExpiration" -> Optional.of(remainingExpiration);
            case "FaceYield" -> Optional.of(faceYield);
            case "InterestCalculationCycle" -> Optional.of(interestCalculationCycle);
            case "CurrencyCode" -> Optional.of(currencyCode);
            case "CreditGrade" -> Optional.of(creditGrade);
            case "SectorClass" -> Optional.of(sectorClass);
            case "ValuationBaseDate" -> Optional.of(valuationBaseDate);
            case "TodayCleanPrice" -> Optional.of(todayCleanPrice);
            case "TodayPrice" -> Optional.of(todayPrice);
            case "TodayWeight" -> Optional.of(todayWeight);
            case "TodayYtmMarketValue" -> Optional.of(todayYtmMarketValue);
            case "TodayBondAccruedInterest" -> Optional.of(todayBondAccruedInterest);
            case "TodayOccurrenceCash" -> Optional.of(todayOccurrenceCash);
            case "TodayDuration" -> Optional.of(todayDuration);
            case "TodayConvexity" -> Optional.of(todayConvexity);
            case "LastValuationBaseDate" -> Optional.of(lastValuationBaseDate);
            case "PreviousDayCleanPrice" -> Optional.of(previousDayCleanPrice);
            case "PreviousDayPrice" -> Optional.of(previousDayPrice);
            case "PreviousDayWeight" -> Optional.of(previousDayWeight);
            case "PreviousDayYtmMarketValue" -> Optional.of(previousDayYtmMarketValue);
            case "PreviousDayBondAccruedInterest" -> Optional.of(previousDayBondAccruedInterest);
            case "PreviousDayOccurrenceCash" -> Optional.of(previousDayOccurrenceCash);
            case "PreviousDayDuration" -> Optional.of(previousDayDuration);
            case "PreviousDayConvexity" -> Optional.of(previousDayConvexity);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof KrxUsTreasuryBond10YIndexConstituentMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KrxUsTreasuryBond10YIndexConstituentMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
