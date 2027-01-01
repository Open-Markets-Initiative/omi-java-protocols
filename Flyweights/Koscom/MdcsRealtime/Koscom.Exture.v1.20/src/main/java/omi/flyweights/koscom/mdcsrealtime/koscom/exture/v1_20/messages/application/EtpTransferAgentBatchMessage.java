package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the EtpTransferAgentBatchMessage message from the Koscom protocol.
 *
 * <p>
 * ETP/BDC transfer agent batch data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EtpTransferAgentBatchMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Etp Transfer Agent Batch Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 245;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #dataSeqNumber()} starts, from the message's start.
     */
    public static final int DATA_SEQ_NUMBER_OFFSET = 12;

    /**
     * Where {@link #etfFlowNetAssetTotalAmount()} starts, from the message's start.
     */
    public static final int ETF_FLOW_NET_ASSET_TOTAL_AMOUNT_OFFSET = 30;

    /**
     * Where {@link #etfForeignNetAssetValueAmount()} starts, from the message's start.
     */
    public static final int ETF_FOREIGN_NET_ASSET_VALUE_AMOUNT_OFFSET = 45;

    /**
     * Where {@link #etfNetAssetValueAmount()} starts, from the message's start.
     */
    public static final int ETF_NET_ASSET_VALUE_AMOUNT_OFFSET = 60;

    /**
     * The decimal places of {@link #etfNetAssetValueAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int ETF_NET_ASSET_VALUE_AMOUNT_DECIMALS = 2;

    /**
     * Where {@link #etfForeignFlowNetAssetTotalAmount()} starts, from the message's start.
     */
    public static final int ETF_FOREIGN_FLOW_NET_ASSET_TOTAL_AMOUNT_OFFSET = 69;

    /**
     * Where {@link #etfForeignNetAssetTotal()} starts, from the message's start.
     */
    public static final int ETF_FOREIGN_NET_ASSET_TOTAL_OFFSET = 84;

    /**
     * Where {@link #etfForeignFinalNetAssetValue()} starts, from the message's start.
     */
    public static final int ETF_FOREIGN_FINAL_NET_ASSET_VALUE_OFFSET = 99;

    /**
     * The decimal places of {@link #etfForeignFinalNetAssetValue()}: its raw integer is the value times ten to this power.
     */
    public static final int ETF_FOREIGN_FINAL_NET_ASSET_VALUE_DECIMALS = 2;

    /**
     * Where {@link #etfCuQuantity()} starts, from the message's start.
     */
    public static final int ETF_CU_QUANTITY_OFFSET = 108;

    /**
     * Where {@link #previousDaysTaxBaseNav()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_TAX_BASE_NAV_OFFSET = 116;

    /**
     * The decimal places of {@link #previousDaysTaxBaseNav()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_TAX_BASE_NAV_DECIMALS = 2;

    /**
     * Where {@link #previousDaysTaxBaseNavBeforeDividend()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_TAX_BASE_NAV_BEFORE_DIVIDEND_OFFSET = 125;

    /**
     * The decimal places of {@link #previousDaysTaxBaseNavBeforeDividend()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_TAX_BASE_NAV_BEFORE_DIVIDEND_DECIMALS = 2;

    /**
     * Where {@link #previousDaysCashDividendAmount()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_CASH_DIVIDEND_AMOUNT_OFFSET = 134;

    /**
     * The decimal places of {@link #previousDaysCashDividendAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_CASH_DIVIDEND_AMOUNT_DECIMALS = 2;

    /**
     * Where {@link #taxBaseNavAsOfTheDayBeforeThePreviousDay()} starts, from the message's start.
     */
    public static final int TAX_BASE_NAV_AS_OF_THE_DAY_BEFORE_THE_PREVIOUS_DAY_OFFSET = 146;

    /**
     * The decimal places of {@link #taxBaseNavAsOfTheDayBeforeThePreviousDay()}: its raw integer is the value times ten to this power.
     */
    public static final int TAX_BASE_NAV_AS_OF_THE_DAY_BEFORE_THE_PREVIOUS_DAY_DECIMALS = 2;

    /**
     * Where {@link #previousDaysNonTaxableBasePriceForOverseasStocks()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_FOR_OVERSEAS_STOCKS_OFFSET = 155;

    /**
     * The decimal places of {@link #previousDaysNonTaxableBasePriceForOverseasStocks()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_FOR_OVERSEAS_STOCKS_DECIMALS = 2;

    /**
     * Where {@link #previousDaysNonTaxableBasePriceBeforeDividendForOverseasStocks()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_BEFORE_DIVIDEND_FOR_OVERSEAS_STOCKS_OFFSET = 164;

    /**
     * The decimal places of {@link #previousDaysNonTaxableBasePriceBeforeDividendForOverseasStocks()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_BEFORE_DIVIDEND_FOR_OVERSEAS_STOCKS_DECIMALS = 2;

    /**
     * Where {@link #dayBeforePreviousDaysNonTaxableBasePriceForOverseasStocks()} starts, from the message's start.
     */
    public static final int DAY_BEFORE_PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_FOR_OVERSEAS_STOCKS_OFFSET = 173;

    /**
     * The decimal places of {@link #dayBeforePreviousDaysNonTaxableBasePriceForOverseasStocks()}: its raw integer is the value times ten to this power.
     */
    public static final int DAY_BEFORE_PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_FOR_OVERSEAS_STOCKS_DECIMALS = 2;

    /**
     * Where {@link #numberOfFreeFloatingEtfShares()} starts, from the message's start.
     */
    public static final int NUMBER_OF_FREE_FLOATING_ETF_SHARES_OFFSET = 182;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 244;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView etfForeignNetAssetTotalView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EtpTransferAgentBatchMessage() {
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
     * Standard Code(ISIN) ISIN ← ETN Symbol Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Transmission seq. number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long dataSeqNumber() {
        return Codec.getDigits(buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
    }

    /**
     * ETF Flow Net Asset total amount.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long etfFlowNetAssetTotalAmount() {
        return Codec.getDigits(buffer, offset + ETF_FLOW_NET_ASSET_TOTAL_AMOUNT_OFFSET, 15);
    }

    /**
     * Unit: KRW.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long etfForeignNetAssetValueAmount() {
        return Codec.getDigits(buffer, offset + ETF_FOREIGN_NET_ASSET_VALUE_AMOUNT_OFFSET, 15);
    }

    /**
     * 9(7)V9(2) Information Category 03S: Final NAV of the previous business day, Fund unit Information Category 05S: TU unit Information Category 01Q: Final NAV of the previous business day, Fund unit.
     *
     * @return the raw integer, the value times ten to the power of ETF_NET_ASSET_VALUE_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long etfNetAssetValueAmount() {
        return Codec.getTextDecimal(buffer, offset + ETF_NET_ASSET_VALUE_AMOUNT_OFFSET, 9, 2, false);
    }

    /**
     * ETF Foreign Flow Net Asset Total Amount.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long etfForeignFlowNetAssetTotalAmount() {
        return Codec.getDigits(buffer, offset + ETF_FOREIGN_FLOW_NET_ASSET_TOTAL_AMOUNT_OFFSET, 15);
    }

    /**
     * ETF Foreign Net Asset Total.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView etfForeignNetAssetTotal() {
        return etfForeignNetAssetTotalView.wrap(buffer, offset + ETF_FOREIGN_NET_ASSET_TOTAL_OFFSET);
    }

    /**
     * 9(7)V9(2).
     *
     * @return the raw integer, the value times ten to the power of ETF_FOREIGN_FINAL_NET_ASSET_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long etfForeignFinalNetAssetValue() {
        return Codec.getTextDecimal(buffer, offset + ETF_FOREIGN_FINAL_NET_ASSET_VALUE_OFFSET, 9, 2, false);
    }

    /**
     * Unit: Securities.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long etfCuQuantity() {
        return Codec.getDigits(buffer, offset + ETF_CU_QUANTITY_OFFSET, 8);
    }

    /**
     * 9999999V99 Information Category 03S: Fund unit, 05S: TU unit.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_TAX_BASE_NAV_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long previousDaysTaxBaseNav() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAYS_TAX_BASE_NAV_OFFSET, 9, 2, false);
    }

    /**
     * 9999999V99 Information Category 03S: Fund unit, 05S: TU unit.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_TAX_BASE_NAV_BEFORE_DIVIDEND_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long previousDaysTaxBaseNavBeforeDividend() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAYS_TAX_BASE_NAV_BEFORE_DIVIDEND_OFFSET, 9, 2, false);
    }

    /**
     * 9999999999V99 Information Category 03S: Fund unit, 05S: TU unit.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_CASH_DIVIDEND_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long previousDaysCashDividendAmount() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAYS_CASH_DIVIDEND_AMOUNT_OFFSET, 12, 2, false);
    }

    /**
     * 9999999V99 Information Category 03S: Fund unit, 05S: TU unit.
     *
     * @return the raw integer, the value times ten to the power of TAX_BASE_NAV_AS_OF_THE_DAY_BEFORE_THE_PREVIOUS_DAY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long taxBaseNavAsOfTheDayBeforeThePreviousDay() {
        return Codec.getTextDecimal(buffer, offset + TAX_BASE_NAV_AS_OF_THE_DAY_BEFORE_THE_PREVIOUS_DAY_OFFSET, 9, 2, false);
    }

    /**
     * 9999999V99.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_FOR_OVERSEAS_STOCKS_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long previousDaysNonTaxableBasePriceForOverseasStocks() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_FOR_OVERSEAS_STOCKS_OFFSET, 9, 2, false);
    }

    /**
     * 9999999V99.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_BEFORE_DIVIDEND_FOR_OVERSEAS_STOCKS_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long previousDaysNonTaxableBasePriceBeforeDividendForOverseasStocks() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_BEFORE_DIVIDEND_FOR_OVERSEAS_STOCKS_OFFSET, 9, 2, false);
    }

    /**
     * 9999999V99.
     *
     * @return the raw integer, the value times ten to the power of DAY_BEFORE_PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_FOR_OVERSEAS_STOCKS_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long dayBeforePreviousDaysNonTaxableBasePriceForOverseasStocks() {
        return Codec.getTextDecimal(buffer, offset + DAY_BEFORE_PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_FOR_OVERSEAS_STOCKS_OFFSET, 9, 2, false);
    }

    /**
     * Information Category 03S: Fund unit, 05S: TU unit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfFreeFloatingEtfShares() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_FREE_FLOATING_ETF_SHARES_OFFSET, 16);
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("isin=").append(isin());
        builder.append(", dataSeqNumber=");
        Codec.appendText(builder, buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
        builder.append(", etfFlowNetAssetTotalAmount=");
        Codec.appendText(builder, buffer, offset + ETF_FLOW_NET_ASSET_TOTAL_AMOUNT_OFFSET, 15);
        builder.append(", etfForeignNetAssetValueAmount=");
        Codec.appendText(builder, buffer, offset + ETF_FOREIGN_NET_ASSET_VALUE_AMOUNT_OFFSET, 15);
        builder.append(", etfNetAssetValueAmount=");
        Codec.appendText(builder, buffer, offset + ETF_NET_ASSET_VALUE_AMOUNT_OFFSET, 9);
        builder.append(", etfForeignFlowNetAssetTotalAmount=");
        Codec.appendText(builder, buffer, offset + ETF_FOREIGN_FLOW_NET_ASSET_TOTAL_AMOUNT_OFFSET, 15);
        builder.append(", etfForeignNetAssetTotal=").append(etfForeignNetAssetTotal());
        builder.append(", etfForeignFinalNetAssetValue=");
        Codec.appendText(builder, buffer, offset + ETF_FOREIGN_FINAL_NET_ASSET_VALUE_OFFSET, 9);
        builder.append(", etfCuQuantity=");
        Codec.appendText(builder, buffer, offset + ETF_CU_QUANTITY_OFFSET, 8);
        builder.append(", previousDaysTaxBaseNav=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_TAX_BASE_NAV_OFFSET, 9);
        builder.append(", previousDaysTaxBaseNavBeforeDividend=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_TAX_BASE_NAV_BEFORE_DIVIDEND_OFFSET, 9);
        builder.append(", previousDaysCashDividendAmount=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_CASH_DIVIDEND_AMOUNT_OFFSET, 12);
        builder.append(", taxBaseNavAsOfTheDayBeforeThePreviousDay=");
        Codec.appendText(builder, buffer, offset + TAX_BASE_NAV_AS_OF_THE_DAY_BEFORE_THE_PREVIOUS_DAY_OFFSET, 9);
        builder.append(", previousDaysNonTaxableBasePriceForOverseasStocks=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_FOR_OVERSEAS_STOCKS_OFFSET, 9);
        builder.append(", previousDaysNonTaxableBasePriceBeforeDividendForOverseasStocks=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_BEFORE_DIVIDEND_FOR_OVERSEAS_STOCKS_OFFSET, 9);
        builder.append(", dayBeforePreviousDaysNonTaxableBasePriceForOverseasStocks=");
        Codec.appendText(builder, buffer, offset + DAY_BEFORE_PREVIOUS_DAYS_NON_TAXABLE_BASE_PRICE_FOR_OVERSEAS_STOCKS_OFFSET, 9);
        builder.append(", numberOfFreeFloatingEtfShares=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_FREE_FLOATING_ETF_SHARES_OFFSET, 16);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
