package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.DailyMaturity;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.OptionType;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.TextView;

/**
 * Represents the OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage message from the Product40 protocol.
 *
 * <p>
 * Options, futures and swaps derivatives market instruments catalog
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Futures And Swaps Derivatives Market Instruments Catalog Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 113;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #valueType()} starts, from the message's start.
     */
    public static final int VALUE_TYPE_OFFSET = 4;

    /**
     * Where {@link #classValue()} starts, from the message's start.
     */
    public static final int CLASS_OFFSET = 6;

    /**
     * Where {@link #maturity()} starts, from the message's start.
     */
    public static final int MATURITY_OFFSET = 13;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 19;

    /**
     * Where {@link #exercisePrice()} starts, from the message's start.
     */
    public static final int EXERCISE_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #exercisePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXERCISE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bid()} starts, from the message's start.
     */
    public static final int BID_OFFSET = 28;

    /**
     * The decimal places of {@link #bid()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_DECIMALS = 8;

    /**
     * Where {@link #priorDaySettlementPrice()} starts, from the message's start.
     */
    public static final int PRIOR_DAY_SETTLEMENT_PRICE_OFFSET = 36;

    /**
     * The decimal places of {@link #priorDaySettlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRIOR_DAY_SETTLEMENT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #lastDayOfOperation()} starts, from the message's start.
     */
    public static final int LAST_DAY_OF_OPERATION_OFFSET = 44;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 52;

    /**
     * Where {@link #openContracts()} starts, from the message's start.
     */
    public static final int OPEN_CONTRACTS_OFFSET = 60;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 64;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 68;

    /**
     * Where {@link #dailyMaturity()} starts, from the message's start.
     */
    public static final int DAILY_MATURITY_OFFSET = 80;

    /**
     * Where {@link #keyExercisePrice()} starts, from the message's start.
     */
    public static final int KEY_EXERCISE_PRICE_OFFSET = 81;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 87;

    private final TextView valueTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView classValueView = new TextView(7, (byte) ' ', false, true);

    private final TextView maturityView = new TextView(6, (byte) ' ', false, true);

    private final TextView productCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView keyExercisePriceView = new TextView(6, (byte) ' ', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage() {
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
     * Unique code during instruments life
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Value type code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView valueType() {
        return valueTypeView.wrap(buffer, offset + VALUE_TYPE_OFFSET);
    }

    /**
     * Value type code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long valueTypeRaw() {
        return (Codec.getShortBE(buffer, offset + VALUE_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Class name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView classValue() {
        return classValueView.wrap(buffer, offset + CLASS_OFFSET);
    }

    /**
     * Class name
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long classValueRaw() {
        return Codec.getUnsigned7BE(buffer, offset + CLASS_OFFSET);
    }

    /**
     * Maturity code. Blank space for swaps.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturity() {
        return maturityView.wrap(buffer, offset + MATURITY_OFFSET);
    }

    /**
     * Maturity code. Blank space for swaps.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long maturityRaw() {
        return Codec.getUnsigned6BE(buffer, offset + MATURITY_OFFSET);
    }

    /**
     * Option type: "C" - Call "P" - Put
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Option type: "C" - Call "P" - Put
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Warrant exercise price
     *
     * @return the raw integer, the value times ten to the power of EXERCISE_PRICE_DECIMALS
     */
    public long exercisePrice() {
        return Codec.getLongBE(buffer, offset + EXERCISE_PRICE_OFFSET);
    }

    /**
     * Multiple bid price
     *
     * @return the raw integer, the value times ten to the power of BID_DECIMALS
     */
    public long bid() {
        return Codec.getLongBE(buffer, offset + BID_OFFSET);
    }

    /**
     * Previous settlement price
     *
     * @return the raw integer, the value times ten to the power of PRIOR_DAY_SETTLEMENT_PRICE_DECIMALS
     */
    public long priorDaySettlementPrice() {
        return Codec.getLongBE(buffer, offset + PRIOR_DAY_SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * Date of last operation
     *
     * @return the value
     */
    public long lastDayOfOperation() {
        return Codec.getLongBE(buffer, offset + LAST_DAY_OF_OPERATION_OFFSET);
    }

    /**
     * Maturity date
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getLongBE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * Number of open contracts at prior closing day
     *
     * @return the value
     */
    public int openContracts() {
        return Codec.getIntBE(buffer, offset + OPEN_CONTRACTS_OFFSET);
    }

    /**
     * Number of securities covered by an operated contract
     *
     * @return the value
     */
    public int contractSize() {
        return Codec.getIntBE(buffer, offset + CONTRACT_SIZE_OFFSET);
    }

    /**
     * CME Identification (Chicago Mercantile Exchange)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * 1-For daily maturity 0 - Not daily maturity
     *
     * @return the value, or null when the protocol declares none for {@link #dailyMaturityRaw()}
     */
    public DailyMaturity dailyMaturity() {
        return DailyMaturity.get(dailyMaturityRaw());
    }

    /**
     * 1-For daily maturity 0 - Not daily maturity
     *
     * @return the value as it was sent
     */
    public char dailyMaturityRaw() {
        return (char) (buffer.getByte(offset + DAILY_MATURITY_OFFSET) & 0xFF);
    }

    /**
     * Key Exercise Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView keyExercisePrice() {
        return keyExercisePriceView.wrap(buffer, offset + KEY_EXERCISE_PRICE_OFFSET);
    }

    /**
     * Key Exercise Price
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long keyExercisePriceRaw() {
        return Codec.getUnsigned6BE(buffer, offset + KEY_EXERCISE_PRICE_OFFSET);
    }

    /**
     * CFI Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * CFI Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_CODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", valueType=").append(valueType());
        builder.append(", classValue=").append(classValue());
        builder.append(", maturity=").append(maturity());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", exercisePrice=").append(exercisePrice());
        builder.append(", bid=").append(bid());
        builder.append(", priorDaySettlementPrice=").append(priorDaySettlementPrice());
        builder.append(", lastDayOfOperation=").append(lastDayOfOperation());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", openContracts=").append(openContracts());
        builder.append(", contractSize=").append(contractSize());
        builder.append(", productCode=").append(productCode());
        DailyMaturity dailyMaturity = dailyMaturity();
        if (dailyMaturity == null) {
            builder.append(", dailyMaturity=").append(dailyMaturityRaw());
        }
        else {
            builder.append(", dailyMaturity=").append(dailyMaturity.name());
        }
        builder.append(", keyExercisePrice=").append(keyExercisePrice());
        builder.append(", cfiCode=").append(cfiCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
