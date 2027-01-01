package omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application;

import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.enums.DailyContractIndicator;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Codec;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Flyweight;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Message;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.TextView;

/**
 * Represents the ContractInformationMessage message from the MtbtNdal protocol.
 *
 * <p>
 * Beginning of day contract master information, sent before the market opens on Stream Id no. 99, for contracts valid in the NSE IX market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ContractInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Contract Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 49;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #contractStreamId()} starts, from the message's start.
     */
    public static final int CONTRACT_STREAM_ID_OFFSET = 8;

    /**
     * Where {@link #tokenNumber()} starts, from the message's start.
     */
    public static final int TOKEN_NUMBER_OFFSET = 10;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 14;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 20;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 30;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 38;

    /**
     * Where {@link #lowPriceRange()} starts, from the message's start.
     */
    public static final int LOW_PRICE_RANGE_OFFSET = 40;

    /**
     * Where {@link #highPriceRange()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_RANGE_OFFSET = 44;

    /**
     * Where {@link #dailyContractIndicator()} starts, from the message's start.
     */
    public static final int DAILY_CONTRACT_INDICATOR_OFFSET = 48;

    private final TextView instrumentView = new TextView(6, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView optionTypeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ContractInformationMessage() {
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
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Availability of this contract on a particular stream
     *
     * @return the value
     */
    public short contractStreamId() {
        return Codec.getShortLE(buffer, offset + CONTRACT_STREAM_ID_OFFSET);
    }

    /**
     * Unique identifier for contract
     *
     * @return the value
     */
    public int tokenNumber() {
        return Codec.getIntLE(buffer, offset + TOKEN_NUMBER_OFFSET);
    }

    /**
     * Security instrument, e.g. FUTIDX, FUTSTK; commodity instrument, e.g. FUTCOM
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Security instrument, e.g. FUTIDX, FUTSTK; commodity instrument, e.g. FUTCOM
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
     * Contract Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Expiry date of contract in seconds from 01-Jan-1980 00:00:00
     *
     * @return the value
     */
    public int expiryDate() {
        return Codec.getIntLE(buffer, offset + EXPIRY_DATE_OFFSET);
    }

    /**
     * Strike Price of Contract (In Cents), divided by 10000 for converting into USD; zero for a futures contract
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public int strikePrice() {
        return Codec.getIntLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Option Type for the contract
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionType() {
        return optionTypeView.wrap(buffer, offset + OPTION_TYPE_OFFSET);
    }

    /**
     * Option Type for the contract
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionTypeRaw() {
        return (Codec.getShortBE(buffer, offset + OPTION_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Minimum price at which an order can be placed without causing a price freeze; divided by 10000 for all contracts except INRUSD, which is divided by 100
     *
     * @return the value
     */
    public int lowPriceRange() {
        return Codec.getIntLE(buffer, offset + LOW_PRICE_RANGE_OFFSET);
    }

    /**
     * Maximum price at which an order can be placed without causing a price freeze; divided by 10000 for all contracts except INRUSD, which is divided by 100
     *
     * @return the value
     */
    public int highPriceRange() {
        return Codec.getIntLE(buffer, offset + HIGH_PRICE_RANGE_OFFSET);
    }

    /**
     * Indicates whether the contract is categorized as a Daily contract
     *
     * @return the value, or null when the protocol declares none for {@link #dailyContractIndicatorRaw()}
     */
    public DailyContractIndicator dailyContractIndicator() {
        return DailyContractIndicator.get(dailyContractIndicatorRaw());
    }

    /**
     * Indicates whether the contract is categorized as a Daily contract
     *
     * @return the value as it was sent
     */
    public char dailyContractIndicatorRaw() {
        return (char) (buffer.getByte(offset + DAILY_CONTRACT_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", contractStreamId=").append(contractStreamId());
        builder.append(", tokenNumber=").append(tokenNumber());
        builder.append(", instrument=").append(instrument());
        builder.append(", symbol=").append(symbol());
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", optionType=").append(optionType());
        builder.append(", lowPriceRange=").append(lowPriceRange());
        builder.append(", highPriceRange=").append(highPriceRange());
        DailyContractIndicator dailyContractIndicator = dailyContractIndicator();
        if (dailyContractIndicator == null) {
            builder.append(", dailyContractIndicator=").append(dailyContractIndicatorRaw());
        }
        else {
            builder.append(", dailyContractIndicator=").append(dailyContractIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
