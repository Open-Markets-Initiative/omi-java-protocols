package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AccumulatedCashField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AverageConvexityField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AverageCouponPriceField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AverageCurrentYieldField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AverageDurationField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AverageRemainingMaturityPriceField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AverageSpreadField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AverageSpreadSignField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.AverageYldField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CalculatingDateField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CallReInvestmentIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CallReinvestmentIndexKrxField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CashInflowField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CleanPriceIndexKrxField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CleanPriceIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.IndexIdField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.IndexMarketCapitalizationField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.IndexNumberOfSecuritiesField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.IssuedAmountField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.IssuedAmountWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.MarketCapitalizationWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.MarketPriceIndexKrxField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.MarketPriceIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.ReinvestCallCashField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.TotalEarningsIndexField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.TotalEarningsIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.WeightOfCallReInvestmentIndexValueForIntegrityIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.WeightOfCleanIndexValueForIntegrityIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.WeightOfSumIndexValueForIntegrityIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.WeightOfZeroReInvestmentIndexValueForIntegrityIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.ZeroReInvestmentIndexWeightField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.ZeroReinvestmentIndexKrxField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.PrintOptions;

/**
 * Represents the BondIndexKrxMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>KRX Aggregate Bond Index (AA- or higher) end-of-day index data. Reports clean-price, total-earnings, market-price, and re-investment indices, their weighted variants, integrity-index weights, average duration, convexity, yield, coupon, remaining maturity, spread, market capitalization, and accumulated cash flows for one Bond Index ID.</p>
 */
public final class BondIndexKrxMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 518;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bond Index Krx Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * Calculation date in YYYYMMDD format.
     */
    private final CalculatingDateField calculatingDate = new CalculatingDateField();

    /**
     * Index ID comprising of 6 digits.
     */
    private final IndexIdField indexId = new IndexIdField();

    /**
     * Clean price index value (16 ASCII digits with 6 implied decimal places).
     */
    private final CleanPriceIndexKrxField cleanPriceIndexKrx = new CleanPriceIndexKrxField();

    /**
     * Total earnings index value (16 ASCII digits with 6 implied decimal places).
     */
    private final TotalEarningsIndexField totalEarningsIndex = new TotalEarningsIndexField();

    /**
     * Market price index value (16 ASCII digits with 6 implied decimal places).
     */
    private final MarketPriceIndexKrxField marketPriceIndexKrx = new MarketPriceIndexKrxField();

    /**
     * Zero re-investment index value (16 ASCII digits with 6 implied decimal places).
     */
    private final ZeroReinvestmentIndexKrxField zeroReinvestmentIndexKrx = new ZeroReinvestmentIndexKrxField();

    /**
     * Call re-investment index value (16 ASCII digits with 6 implied decimal places).
     */
    private final CallReinvestmentIndexKrxField callReinvestmentIndexKrx = new CallReinvestmentIndexKrxField();

    /**
     * Weighted clean price index value (16 ASCII digits with 6 implied decimal places).
     */
    private final CleanPriceIndexWeightField cleanPriceIndexWeight = new CleanPriceIndexWeightField();

    /**
     * Weighted total earnings index value (16 ASCII digits with 6 implied decimal places).
     */
    private final TotalEarningsIndexWeightField totalEarningsIndexWeight = new TotalEarningsIndexWeightField();

    /**
     * Weighted market price index value (16 ASCII digits with 6 implied decimal places).
     */
    private final MarketPriceIndexWeightField marketPriceIndexWeight = new MarketPriceIndexWeightField();

    /**
     * Weighted zero re-investment index value (16 ASCII digits with 6 implied decimal places).
     */
    private final ZeroReInvestmentIndexWeightField zeroReInvestmentIndexWeight = new ZeroReInvestmentIndexWeightField();

    /**
     * Weighted call re-investment index value (16 ASCII digits with 6 implied decimal places).
     */
    private final CallReInvestmentIndexWeightField callReInvestmentIndexWeight = new CallReInvestmentIndexWeightField();

    /**
     * Integrity-index weight for the clean index value (16 ASCII digits with 6 implied decimal places).
     */
    private final WeightOfCleanIndexValueForIntegrityIndexWeightField weightOfCleanIndexValueForIntegrityIndexWeight = new WeightOfCleanIndexValueForIntegrityIndexWeightField();

    /**
     * Integrity-index weight for the sum index value (16 ASCII digits with 6 implied decimal places).
     */
    private final WeightOfSumIndexValueForIntegrityIndexWeightField weightOfSumIndexValueForIntegrityIndexWeight = new WeightOfSumIndexValueForIntegrityIndexWeightField();

    /**
     * Integrity-index weight for the zero re-investment index value (16 ASCII digits with 6 implied decimal places).
     */
    private final WeightOfZeroReInvestmentIndexValueForIntegrityIndexWeightField weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight = new WeightOfZeroReInvestmentIndexValueForIntegrityIndexWeightField();

    /**
     * Integrity-index weight for the call re-investment index value (16 ASCII digits with 6 implied decimal places).
     */
    private final WeightOfCallReInvestmentIndexValueForIntegrityIndexWeightField weightOfCallReInvestmentIndexValueForIntegrityIndexWeight = new WeightOfCallReInvestmentIndexValueForIntegrityIndexWeightField();

    /**
     * Average duration across the index constituents (16 ASCII digits with 6 implied decimal places).
     */
    private final AverageDurationField averageDuration = new AverageDurationField();

    /**
     * Average convexity across the index constituents (16 ASCII digits with 6 implied decimal places).
     */
    private final AverageConvexityField averageConvexity = new AverageConvexityField();

    /**
     * Average yield across the index constituents (16 ASCII digits with 6 implied decimal places). Unit: percent.
     */
    private final AverageYldField averageYld = new AverageYldField();

    /**
     * Average coupon price (16 ASCII digits with 6 implied decimal places).
     */
    private final AverageCouponPriceField averageCouponPrice = new AverageCouponPriceField();

    /**
     * Average remaining maturity (16 ASCII digits with 6 implied decimal places). Unit: year.
     */
    private final AverageRemainingMaturityPriceField averageRemainingMaturityPrice = new AverageRemainingMaturityPriceField();

    /**
     * Average current yield (16 ASCII digits with 6 implied decimal places).
     */
    private final AverageCurrentYieldField averageCurrentYield = new AverageCurrentYieldField();

    /**
     * Sign of the average spread. '+' ascended, ' ' unchanged, '-' declined.
     */
    private final AverageSpreadSignField averageSpreadSign = new AverageSpreadSignField();

    /**
     * Magnitude of the average spread (16 ASCII digits with 6 implied decimal places).
     */
    private final AverageSpreadField averageSpread = new AverageSpreadField();

    /**
     * Number of constituent securities included in the index (8 ASCII digits).
     */
    private final IndexNumberOfSecuritiesField indexNumberOfSecurities = new IndexNumberOfSecuritiesField();

    /**
     * Total issued amount across constituents (20 ASCII digits). Unit: KRW.
     */
    private final IssuedAmountField issuedAmount = new IssuedAmountField();

    /**
     * Weighted issued amount (16 ASCII digits with 6 implied decimal places).
     */
    private final IssuedAmountWeightField issuedAmountWeight = new IssuedAmountWeightField();

    /**
     * Total market capitalization of the index constituents (20 ASCII digits). Unit: KRW.
     */
    private final IndexMarketCapitalizationField indexMarketCapitalization = new IndexMarketCapitalizationField();

    /**
     * Weighted market capitalization (16 ASCII digits with 6 implied decimal places).
     */
    private final MarketCapitalizationWeightField marketCapitalizationWeight = new MarketCapitalizationWeightField();

    /**
     * Accumulated cash position (26 ASCII digits with 6 implied decimal places).
     */
    private final AccumulatedCashField accumulatedCash = new AccumulatedCashField();

    /**
     * Cash inflow during the calculation period (26 ASCII digits with 6 implied decimal places).
     */
    private final CashInflowField cashInflow = new CashInflowField();

    /**
     * Reinvested call cash during the calculation period (26 ASCII digits with 6 implied decimal places).
     */
    private final ReinvestCallCashField reinvestCallCash = new ReinvestCallCashField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, calculatingDate, indexId, cleanPriceIndexKrx, totalEarningsIndex, marketPriceIndexKrx, zeroReinvestmentIndexKrx, callReinvestmentIndexKrx, cleanPriceIndexWeight, totalEarningsIndexWeight, marketPriceIndexWeight, zeroReInvestmentIndexWeight, callReInvestmentIndexWeight, weightOfCleanIndexValueForIntegrityIndexWeight, weightOfSumIndexValueForIntegrityIndexWeight, weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight, weightOfCallReInvestmentIndexValueForIntegrityIndexWeight, averageDuration, averageConvexity, averageYld, averageCouponPrice, averageRemainingMaturityPrice, averageCurrentYield, averageSpreadSign, averageSpread, indexNumberOfSecurities, issuedAmount, issuedAmountWeight, indexMarketCapitalization, marketCapitalizationWeight, accumulatedCash, cashInflow, reinvestCallCash, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * Calculation date in YYYYMMDD format.
     *
     * @return the CalculatingDate field
     */
    public CalculatingDateField calculatingDate() {
        return calculatingDate;
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * @return the IndexId field
     */
    public IndexIdField indexId() {
        return indexId;
    }

    /**
     * Clean price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the CleanPriceIndexKrx field
     */
    public CleanPriceIndexKrxField cleanPriceIndexKrx() {
        return cleanPriceIndexKrx;
    }

    /**
     * Total earnings index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the TotalEarningsIndex field
     */
    public TotalEarningsIndexField totalEarningsIndex() {
        return totalEarningsIndex;
    }

    /**
     * Market price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the MarketPriceIndexKrx field
     */
    public MarketPriceIndexKrxField marketPriceIndexKrx() {
        return marketPriceIndexKrx;
    }

    /**
     * Zero re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the ZeroReinvestmentIndexKrx field
     */
    public ZeroReinvestmentIndexKrxField zeroReinvestmentIndexKrx() {
        return zeroReinvestmentIndexKrx;
    }

    /**
     * Call re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the CallReinvestmentIndexKrx field
     */
    public CallReinvestmentIndexKrxField callReinvestmentIndexKrx() {
        return callReinvestmentIndexKrx;
    }

    /**
     * Weighted clean price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the CleanPriceIndexWeight field
     */
    public CleanPriceIndexWeightField cleanPriceIndexWeight() {
        return cleanPriceIndexWeight;
    }

    /**
     * Weighted total earnings index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the TotalEarningsIndexWeight field
     */
    public TotalEarningsIndexWeightField totalEarningsIndexWeight() {
        return totalEarningsIndexWeight;
    }

    /**
     * Weighted market price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the MarketPriceIndexWeight field
     */
    public MarketPriceIndexWeightField marketPriceIndexWeight() {
        return marketPriceIndexWeight;
    }

    /**
     * Weighted zero re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the ZeroReInvestmentIndexWeight field
     */
    public ZeroReInvestmentIndexWeightField zeroReInvestmentIndexWeight() {
        return zeroReInvestmentIndexWeight;
    }

    /**
     * Weighted call re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the CallReInvestmentIndexWeight field
     */
    public CallReInvestmentIndexWeightField callReInvestmentIndexWeight() {
        return callReInvestmentIndexWeight;
    }

    /**
     * Integrity-index weight for the clean index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the WeightOfCleanIndexValueForIntegrityIndexWeight field
     */
    public WeightOfCleanIndexValueForIntegrityIndexWeightField weightOfCleanIndexValueForIntegrityIndexWeight() {
        return weightOfCleanIndexValueForIntegrityIndexWeight;
    }

    /**
     * Integrity-index weight for the sum index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the WeightOfSumIndexValueForIntegrityIndexWeight field
     */
    public WeightOfSumIndexValueForIntegrityIndexWeightField weightOfSumIndexValueForIntegrityIndexWeight() {
        return weightOfSumIndexValueForIntegrityIndexWeight;
    }

    /**
     * Integrity-index weight for the zero re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the WeightOfZeroReInvestmentIndexValueForIntegrityIndexWeight field
     */
    public WeightOfZeroReInvestmentIndexValueForIntegrityIndexWeightField weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight() {
        return weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight;
    }

    /**
     * Integrity-index weight for the call re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the WeightOfCallReInvestmentIndexValueForIntegrityIndexWeight field
     */
    public WeightOfCallReInvestmentIndexValueForIntegrityIndexWeightField weightOfCallReInvestmentIndexValueForIntegrityIndexWeight() {
        return weightOfCallReInvestmentIndexValueForIntegrityIndexWeight;
    }

    /**
     * Average duration across the index constituents (16 ASCII digits with 6 implied decimal places).
     *
     * @return the AverageDuration field
     */
    public AverageDurationField averageDuration() {
        return averageDuration;
    }

    /**
     * Average convexity across the index constituents (16 ASCII digits with 6 implied decimal places).
     *
     * @return the AverageConvexity field
     */
    public AverageConvexityField averageConvexity() {
        return averageConvexity;
    }

    /**
     * Average yield across the index constituents (16 ASCII digits with 6 implied decimal places). Unit: percent.
     *
     * @return the AverageYld field
     */
    public AverageYldField averageYld() {
        return averageYld;
    }

    /**
     * Average coupon price (16 ASCII digits with 6 implied decimal places).
     *
     * @return the AverageCouponPrice field
     */
    public AverageCouponPriceField averageCouponPrice() {
        return averageCouponPrice;
    }

    /**
     * Average remaining maturity (16 ASCII digits with 6 implied decimal places). Unit: year.
     *
     * @return the AverageRemainingMaturityPrice field
     */
    public AverageRemainingMaturityPriceField averageRemainingMaturityPrice() {
        return averageRemainingMaturityPrice;
    }

    /**
     * Average current yield (16 ASCII digits with 6 implied decimal places).
     *
     * @return the AverageCurrentYield field
     */
    public AverageCurrentYieldField averageCurrentYield() {
        return averageCurrentYield;
    }

    /**
     * Sign of the average spread. '+' ascended, ' ' unchanged, '-' declined.
     *
     * @return the AverageSpreadSign field
     */
    public AverageSpreadSignField averageSpreadSign() {
        return averageSpreadSign;
    }

    /**
     * Magnitude of the average spread (16 ASCII digits with 6 implied decimal places).
     *
     * @return the AverageSpread field
     */
    public AverageSpreadField averageSpread() {
        return averageSpread;
    }

    /**
     * Number of constituent securities included in the index (8 ASCII digits).
     *
     * @return the IndexNumberOfSecurities field
     */
    public IndexNumberOfSecuritiesField indexNumberOfSecurities() {
        return indexNumberOfSecurities;
    }

    /**
     * Total issued amount across constituents (20 ASCII digits). Unit: KRW.
     *
     * @return the IssuedAmount field
     */
    public IssuedAmountField issuedAmount() {
        return issuedAmount;
    }

    /**
     * Weighted issued amount (16 ASCII digits with 6 implied decimal places).
     *
     * @return the IssuedAmountWeight field
     */
    public IssuedAmountWeightField issuedAmountWeight() {
        return issuedAmountWeight;
    }

    /**
     * Total market capitalization of the index constituents (20 ASCII digits). Unit: KRW.
     *
     * @return the IndexMarketCapitalization field
     */
    public IndexMarketCapitalizationField indexMarketCapitalization() {
        return indexMarketCapitalization;
    }

    /**
     * Weighted market capitalization (16 ASCII digits with 6 implied decimal places).
     *
     * @return the MarketCapitalizationWeight field
     */
    public MarketCapitalizationWeightField marketCapitalizationWeight() {
        return marketCapitalizationWeight;
    }

    /**
     * Accumulated cash position (26 ASCII digits with 6 implied decimal places).
     *
     * @return the AccumulatedCash field
     */
    public AccumulatedCashField accumulatedCash() {
        return accumulatedCash;
    }

    /**
     * Cash inflow during the calculation period (26 ASCII digits with 6 implied decimal places).
     *
     * @return the CashInflow field
     */
    public CashInflowField cashInflow() {
        return cashInflow;
    }

    /**
     * Reinvested call cash during the calculation period (26 ASCII digits with 6 implied decimal places).
     *
     * @return the ReinvestCallCash field
     */
    public ReinvestCallCashField reinvestCallCash() {
        return reinvestCallCash;
    }

    /**
     * End of text sentinel (0xFF).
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!calculatingDate.parse(data, cursor)) {
            return false;
        }
        cursor += CalculatingDateField.BYTE_LENGTH;
        if (!indexId.parse(data, cursor)) {
            return false;
        }
        cursor += IndexIdField.BYTE_LENGTH;
        if (!cleanPriceIndexKrx.parse(data, cursor)) {
            return false;
        }
        cursor += CleanPriceIndexKrxField.BYTE_LENGTH;
        if (!totalEarningsIndex.parse(data, cursor)) {
            return false;
        }
        cursor += TotalEarningsIndexField.BYTE_LENGTH;
        if (!marketPriceIndexKrx.parse(data, cursor)) {
            return false;
        }
        cursor += MarketPriceIndexKrxField.BYTE_LENGTH;
        if (!zeroReinvestmentIndexKrx.parse(data, cursor)) {
            return false;
        }
        cursor += ZeroReinvestmentIndexKrxField.BYTE_LENGTH;
        if (!callReinvestmentIndexKrx.parse(data, cursor)) {
            return false;
        }
        cursor += CallReinvestmentIndexKrxField.BYTE_LENGTH;
        if (!cleanPriceIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += CleanPriceIndexWeightField.BYTE_LENGTH;
        if (!totalEarningsIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += TotalEarningsIndexWeightField.BYTE_LENGTH;
        if (!marketPriceIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += MarketPriceIndexWeightField.BYTE_LENGTH;
        if (!zeroReInvestmentIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += ZeroReInvestmentIndexWeightField.BYTE_LENGTH;
        if (!callReInvestmentIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += CallReInvestmentIndexWeightField.BYTE_LENGTH;
        if (!weightOfCleanIndexValueForIntegrityIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += WeightOfCleanIndexValueForIntegrityIndexWeightField.BYTE_LENGTH;
        if (!weightOfSumIndexValueForIntegrityIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += WeightOfSumIndexValueForIntegrityIndexWeightField.BYTE_LENGTH;
        if (!weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += WeightOfZeroReInvestmentIndexValueForIntegrityIndexWeightField.BYTE_LENGTH;
        if (!weightOfCallReInvestmentIndexValueForIntegrityIndexWeight.parse(data, cursor)) {
            return false;
        }
        cursor += WeightOfCallReInvestmentIndexValueForIntegrityIndexWeightField.BYTE_LENGTH;
        if (!averageDuration.parse(data, cursor)) {
            return false;
        }
        cursor += AverageDurationField.BYTE_LENGTH;
        if (!averageConvexity.parse(data, cursor)) {
            return false;
        }
        cursor += AverageConvexityField.BYTE_LENGTH;
        if (!averageYld.parse(data, cursor)) {
            return false;
        }
        cursor += AverageYldField.BYTE_LENGTH;
        if (!averageCouponPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AverageCouponPriceField.BYTE_LENGTH;
        if (!averageRemainingMaturityPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AverageRemainingMaturityPriceField.BYTE_LENGTH;
        if (!averageCurrentYield.parse(data, cursor)) {
            return false;
        }
        cursor += AverageCurrentYieldField.BYTE_LENGTH;
        if (!averageSpreadSign.parse(data, cursor)) {
            return false;
        }
        cursor += AverageSpreadSignField.BYTE_LENGTH;
        if (!averageSpread.parse(data, cursor)) {
            return false;
        }
        cursor += AverageSpreadField.BYTE_LENGTH;
        if (!indexNumberOfSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += IndexNumberOfSecuritiesField.BYTE_LENGTH;
        if (!issuedAmount.parse(data, cursor)) {
            return false;
        }
        cursor += IssuedAmountField.BYTE_LENGTH;
        if (!issuedAmountWeight.parse(data, cursor)) {
            return false;
        }
        cursor += IssuedAmountWeightField.BYTE_LENGTH;
        if (!indexMarketCapitalization.parse(data, cursor)) {
            return false;
        }
        cursor += IndexMarketCapitalizationField.BYTE_LENGTH;
        if (!marketCapitalizationWeight.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCapitalizationWeightField.BYTE_LENGTH;
        if (!accumulatedCash.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedCashField.BYTE_LENGTH;
        if (!cashInflow.parse(data, cursor)) {
            return false;
        }
        cursor += CashInflowField.BYTE_LENGTH;
        if (!reinvestCallCash.parse(data, cursor)) {
            return false;
        }
        cursor += ReinvestCallCashField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = calculatingDate.encode(data, cursor);
        cursor = indexId.encode(data, cursor);
        cursor = cleanPriceIndexKrx.encode(data, cursor);
        cursor = totalEarningsIndex.encode(data, cursor);
        cursor = marketPriceIndexKrx.encode(data, cursor);
        cursor = zeroReinvestmentIndexKrx.encode(data, cursor);
        cursor = callReinvestmentIndexKrx.encode(data, cursor);
        cursor = cleanPriceIndexWeight.encode(data, cursor);
        cursor = totalEarningsIndexWeight.encode(data, cursor);
        cursor = marketPriceIndexWeight.encode(data, cursor);
        cursor = zeroReInvestmentIndexWeight.encode(data, cursor);
        cursor = callReInvestmentIndexWeight.encode(data, cursor);
        cursor = weightOfCleanIndexValueForIntegrityIndexWeight.encode(data, cursor);
        cursor = weightOfSumIndexValueForIntegrityIndexWeight.encode(data, cursor);
        cursor = weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight.encode(data, cursor);
        cursor = weightOfCallReInvestmentIndexValueForIntegrityIndexWeight.encode(data, cursor);
        cursor = averageDuration.encode(data, cursor);
        cursor = averageConvexity.encode(data, cursor);
        cursor = averageYld.encode(data, cursor);
        cursor = averageCouponPrice.encode(data, cursor);
        cursor = averageRemainingMaturityPrice.encode(data, cursor);
        cursor = averageCurrentYield.encode(data, cursor);
        cursor = averageSpreadSign.encode(data, cursor);
        cursor = averageSpread.encode(data, cursor);
        cursor = indexNumberOfSecurities.encode(data, cursor);
        cursor = issuedAmount.encode(data, cursor);
        cursor = issuedAmountWeight.encode(data, cursor);
        cursor = indexMarketCapitalization.encode(data, cursor);
        cursor = marketCapitalizationWeight.encode(data, cursor);
        cursor = accumulatedCash.encode(data, cursor);
        cursor = cashInflow.encode(data, cursor);
        cursor = reinvestCallCash.encode(data, cursor);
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "CalculatingDate" -> Optional.of(calculatingDate);
            case "IndexId" -> Optional.of(indexId);
            case "CleanPriceIndexKrx" -> Optional.of(cleanPriceIndexKrx);
            case "TotalEarningsIndex" -> Optional.of(totalEarningsIndex);
            case "MarketPriceIndexKrx" -> Optional.of(marketPriceIndexKrx);
            case "ZeroReinvestmentIndexKrx" -> Optional.of(zeroReinvestmentIndexKrx);
            case "CallReinvestmentIndexKrx" -> Optional.of(callReinvestmentIndexKrx);
            case "CleanPriceIndexWeight" -> Optional.of(cleanPriceIndexWeight);
            case "TotalEarningsIndexWeight" -> Optional.of(totalEarningsIndexWeight);
            case "MarketPriceIndexWeight" -> Optional.of(marketPriceIndexWeight);
            case "ZeroReInvestmentIndexWeight" -> Optional.of(zeroReInvestmentIndexWeight);
            case "CallReInvestmentIndexWeight" -> Optional.of(callReInvestmentIndexWeight);
            case "WeightOfCleanIndexValueForIntegrityIndexWeight" -> Optional.of(weightOfCleanIndexValueForIntegrityIndexWeight);
            case "WeightOfSumIndexValueForIntegrityIndexWeight" -> Optional.of(weightOfSumIndexValueForIntegrityIndexWeight);
            case "WeightOfZeroReInvestmentIndexValueForIntegrityIndexWeight" -> Optional.of(weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight);
            case "WeightOfCallReInvestmentIndexValueForIntegrityIndexWeight" -> Optional.of(weightOfCallReInvestmentIndexValueForIntegrityIndexWeight);
            case "AverageDuration" -> Optional.of(averageDuration);
            case "AverageConvexity" -> Optional.of(averageConvexity);
            case "AverageYld" -> Optional.of(averageYld);
            case "AverageCouponPrice" -> Optional.of(averageCouponPrice);
            case "AverageRemainingMaturityPrice" -> Optional.of(averageRemainingMaturityPrice);
            case "AverageCurrentYield" -> Optional.of(averageCurrentYield);
            case "AverageSpreadSign" -> Optional.of(averageSpreadSign);
            case "AverageSpread" -> Optional.of(averageSpread);
            case "IndexNumberOfSecurities" -> Optional.of(indexNumberOfSecurities);
            case "IssuedAmount" -> Optional.of(issuedAmount);
            case "IssuedAmountWeight" -> Optional.of(issuedAmountWeight);
            case "IndexMarketCapitalization" -> Optional.of(indexMarketCapitalization);
            case "MarketCapitalizationWeight" -> Optional.of(marketCapitalizationWeight);
            case "AccumulatedCash" -> Optional.of(accumulatedCash);
            case "CashInflow" -> Optional.of(cashInflow);
            case "ReinvestCallCash" -> Optional.of(reinvestCallCash);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondIndexKrxMessage message)) {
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
        if (!(other instanceof BondIndexKrxMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
