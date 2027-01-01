package omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.enums.ContractType;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.enums.FinancialType;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.enums.PriceDecimalPosition;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.Message;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.TextView;

/**
 * Represents the FutureSymbolDirectoryMessage message from the T24 protocol.
 *
 * <p>
 * As each product moves to the new Trade Date, ASX Trade24 will disseminate the future symbol messages defining the available futures, CFDs and Share Future contracts for each instrument. The action of disseminating this message will automatically imply the contract is in a “Pending” session state.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FutureSymbolDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Future Symbol Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #contractNumber()} starts, from the message's start.
     */
    public static final int CONTRACT_NUMBER_OFFSET = 6;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 10;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 16;

    /**
     * Where {@link #contractType()} starts, from the message's start.
     */
    public static final int CONTRACT_TYPE_OFFSET = 22;

    /**
     * Where {@link #expiryYear()} starts, from the message's start.
     */
    public static final int EXPIRY_YEAR_OFFSET = 23;

    /**
     * Where {@link #expiryMonth()} starts, from the message's start.
     */
    public static final int EXPIRY_MONTH_OFFSET = 25;

    /**
     * Where {@link #priceDecimalPosition()} starts, from the message's start.
     */
    public static final int PRICE_DECIMAL_POSITION_OFFSET = 26;

    /**
     * Where {@link #priceFractionalDenominator()} starts, from the message's start.
     */
    public static final int PRICE_FRACTIONAL_DENOMINATOR_OFFSET = 27;

    /**
     * Where {@link #priceMinimumTick()} starts, from the message's start.
     */
    public static final int PRICE_MINIMUM_TICK_OFFSET = 31;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 33;

    /**
     * Where {@link #priorDaySettlement()} starts, from the message's start.
     */
    public static final int PRIOR_DAY_SETTLEMENT_OFFSET = 37;

    /**
     * Where {@link #financialType()} starts, from the message's start.
     */
    public static final int FINANCIAL_TYPE_OFFSET = 41;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 42;

    /**
     * Where {@link #lotSizeOrFaceValue()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OR_FACE_VALUE_OFFSET = 45;

    /**
     * Where {@link #maturityValue()} starts, from the message's start.
     */
    public static final int MATURITY_VALUE_OFFSET = 49;

    /**
     * Where {@link #couponRate()} starts, from the message's start.
     */
    public static final int COUPON_RATE_OFFSET = 50;

    /**
     * The decimal places of {@link #couponRate()}: its raw integer is the value times ten to this power.
     */
    public static final int COUPON_RATE_DECIMALS = 2;

    /**
     * Where {@link #paymentsPerYear()} starts, from the message's start.
     */
    public static final int PAYMENTS_PER_YEAR_OFFSET = 52;

    private final TextView exchangeView = new TextView(6, (byte) ' ', false, true);

    private final TextView instrumentView = new TextView(6, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FutureSymbolDirectoryMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date of event as applicable, if Event Code is “P” or “R”, applies to all active trade dates.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Contract Number Field Element Identifier
     *
     * @return the value
     */
    public long contractNumber() {
        return Codec.getIntBE(buffer, offset + CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the exchange identifier of the contract
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchange() {
        return exchangeView.wrap(buffer, offset + EXCHANGE_OFFSET);
    }

    /**
     * Denotes the exchange identifier of the contract
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + EXCHANGE_OFFSET);
    }

    /**
     * Denotes the instrument identifier of the contract
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Denotes the instrument identifier of the contract
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Indicates the type of contract.
     *
     * @return the value, or null when the protocol declares none for {@link #contractTypeRaw()}
     */
    public ContractType contractType() {
        return ContractType.get(contractTypeRaw());
    }

    /**
     * Indicates the type of contract.
     *
     * @return the value as it was sent
     */
    public char contractTypeRaw() {
        return (char) (buffer.getByte(offset + CONTRACT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Year of expiry (YYYY) for Contract Type “F”, zero otherwise
     *
     * @return the value
     */
    public int expiryYear() {
        return Codec.getShortBE(buffer, offset + EXPIRY_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * Month of expiry for Contract Types, zero otherwise
     *
     * @return the value
     */
    public short expiryMonth() {
        return (short) (buffer.getByte(offset + EXPIRY_MONTH_OFFSET) & 0xFF);
    }

    /**
     * Position of the decimal point in the price
     *
     * @return the value, or null when the protocol declares none for {@link #priceDecimalPositionRaw()}
     */
    public PriceDecimalPosition priceDecimalPosition() {
        return PriceDecimalPosition.get(priceDecimalPositionRaw());
    }

    /**
     * Position of the decimal point in the price
     *
     * @return the value as it was sent
     */
    public short priceDecimalPositionRaw() {
        return (short) (buffer.getByte(offset + PRICE_DECIMAL_POSITION_OFFSET) & 0xFF);
    }

    /**
     * Denominator of the fractional part
     *
     * @return the value
     */
    public long priceFractionalDenominator() {
        return Codec.getIntBE(buffer, offset + PRICE_FRACTIONAL_DENOMINATOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum tick size
     *
     * @return the value
     */
    public int priceMinimumTick() {
        return Codec.getShortBE(buffer, offset + PRICE_MINIMUM_TICK_OFFSET) & 0xFFFF;
    }

    /**
     * Last Trading Date and Time. Applicable to Contract Types “F” only, zero otherwise. Note where the time is defined, it is local time AEST or ADST depending if the expiry date is during AEST or ADST.
     *
     * @return the value
     */
    public long lastTradingDate() {
        return Codec.getIntBE(buffer, offset + LAST_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Prior Day Settlement price
     *
     * @return the value
     */
    public int priorDaySettlement() {
        return Codec.getIntBE(buffer, offset + PRIOR_DAY_SETTLEMENT_OFFSET);
    }

    /**
     * Indicates the how to valuate a contract.
     *
     * @return the value, or null when the protocol declares none for {@link #financialTypeRaw()}
     */
    public FinancialType financialType() {
        return FinancialType.get(financialTypeRaw());
    }

    /**
     * Indicates the how to valuate a contract.
     *
     * @return the value as it was sent
     */
    public char financialTypeRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Currency of contract
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency of contract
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
     * Size of each lot or face value of each lot
     *
     * @return the value
     */
    public long lotSizeOrFaceValue() {
        return Codec.getIntBE(buffer, offset + LOT_SIZE_OR_FACE_VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of days or years to maturity for bills or bonds, Financial Type is “X” or “B”
     *
     * @return the value
     */
    public short maturityValue() {
        return (short) (buffer.getByte(offset + MATURITY_VALUE_OFFSET) & 0xFF);
    }

    /**
     * Implied 2 decimal value indicating the coupon rate for bonds, e.g. 1234=12.34%, Financial Type is “X” only
     *
     * @return the raw integer, the value times ten to the power of COUPON_RATE_DECIMALS
     */
    public int couponRate() {
        return Codec.getShortBE(buffer, offset + COUPON_RATE_OFFSET) & 0xFFFF;
    }

    /**
     * Number payments per year for bonds, Financial Type is “X” only
     *
     * @return the value
     */
    public short paymentsPerYear() {
        return (short) (buffer.getByte(offset + PAYMENTS_PER_YEAR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", contractNumber=").append(contractNumber());
        builder.append(", exchange=").append(exchange());
        builder.append(", instrument=").append(instrument());
        ContractType contractType = contractType();
        if (contractType == null) {
            builder.append(", contractType=").append(contractTypeRaw());
        }
        else {
            builder.append(", contractType=").append(contractType.name());
        }
        builder.append(", expiryYear=").append(expiryYear());
        builder.append(", expiryMonth=").append(expiryMonth());
        PriceDecimalPosition priceDecimalPosition = priceDecimalPosition();
        if (priceDecimalPosition == null) {
            builder.append(", priceDecimalPosition=").append(priceDecimalPositionRaw());
        }
        else {
            builder.append(", priceDecimalPosition=").append(priceDecimalPosition.name());
        }
        builder.append(", priceFractionalDenominator=").append(priceFractionalDenominator());
        builder.append(", priceMinimumTick=").append(priceMinimumTick());
        builder.append(", lastTradingDate=").append(lastTradingDate());
        builder.append(", priorDaySettlement=").append(priorDaySettlement());
        FinancialType financialType = financialType();
        if (financialType == null) {
            builder.append(", financialType=").append(financialTypeRaw());
        }
        else {
            builder.append(", financialType=").append(financialType.name());
        }
        builder.append(", currency=").append(currency());
        builder.append(", lotSizeOrFaceValue=").append(lotSizeOrFaceValue());
        builder.append(", maturityValue=").append(maturityValue());
        builder.append(", couponRate=").append(couponRate());
        builder.append(", paymentsPerYear=").append(paymentsPerYear());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
