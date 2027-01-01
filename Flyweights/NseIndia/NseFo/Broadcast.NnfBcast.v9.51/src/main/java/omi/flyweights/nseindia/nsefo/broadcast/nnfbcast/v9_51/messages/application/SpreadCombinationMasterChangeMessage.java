package omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application;

import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_51.enums.DeleteFlag;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Codec;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Flyweight;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Message;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.TextView;

/**
 * Represents the SpreadCombinationMasterChangeMessage message from the Broadcast protocol.
 *
 * <p>
 * Broadcasts a change to the spread combination master, and periodically the combinations changed during the day
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpreadCombinationMasterChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spread Combination Master Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 92;

    /**
     * Where {@link #token1()} starts, from the message's start.
     */
    public static final int TOKEN_1_OFFSET = 0;

    /**
     * Where {@link #token2()} starts, from the message's start.
     */
    public static final int TOKEN_2_OFFSET = 4;

    /**
     * Where {@link #secInfo1InstrumentName()} starts, from the message's start.
     */
    public static final int SEC_INFO_1_INSTRUMENT_NAME_OFFSET = 8;

    /**
     * Where {@link #secInfo1Symbol()} starts, from the message's start.
     */
    public static final int SEC_INFO_1_SYMBOL_OFFSET = 14;

    /**
     * Where {@link #secInfo1Series()} starts, from the message's start.
     */
    public static final int SEC_INFO_1_SERIES_OFFSET = 24;

    /**
     * Where {@link #secInfo1ExpiryDate()} starts, from the message's start.
     */
    public static final int SEC_INFO_1_EXPIRY_DATE_OFFSET = 26;

    /**
     * Where {@link #secInfo1StrikePrice()} starts, from the message's start.
     */
    public static final int SEC_INFO_1_STRIKE_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #secInfo1StrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SEC_INFO_1_STRIKE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #secInfo1OptionType()} starts, from the message's start.
     */
    public static final int SEC_INFO_1_OPTION_TYPE_OFFSET = 34;

    /**
     * Where {@link #secInfo1CaLevel()} starts, from the message's start.
     */
    public static final int SEC_INFO_1_CA_LEVEL_OFFSET = 36;

    /**
     * Where {@link #secInfo2InstrumentName()} starts, from the message's start.
     */
    public static final int SEC_INFO_2_INSTRUMENT_NAME_OFFSET = 38;

    /**
     * Where {@link #secInfo2Symbol()} starts, from the message's start.
     */
    public static final int SEC_INFO_2_SYMBOL_OFFSET = 44;

    /**
     * Where {@link #secInfo2Series()} starts, from the message's start.
     */
    public static final int SEC_INFO_2_SERIES_OFFSET = 54;

    /**
     * Where {@link #secInfo2ExpiryDate()} starts, from the message's start.
     */
    public static final int SEC_INFO_2_EXPIRY_DATE_OFFSET = 56;

    /**
     * Where {@link #secInfo2StrikePrice()} starts, from the message's start.
     */
    public static final int SEC_INFO_2_STRIKE_PRICE_OFFSET = 60;

    /**
     * The decimal places of {@link #secInfo2StrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SEC_INFO_2_STRIKE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #secInfo2OptionType()} starts, from the message's start.
     */
    public static final int SEC_INFO_2_OPTION_TYPE_OFFSET = 64;

    /**
     * Where {@link #secInfo2CaLevel()} starts, from the message's start.
     */
    public static final int SEC_INFO_2_CA_LEVEL_OFFSET = 66;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 68;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #dayLowPriceDiffRange()} starts, from the message's start.
     */
    public static final int DAY_LOW_PRICE_DIFF_RANGE_OFFSET = 72;

    /**
     * Where {@link #dayHighPriceDiffRange()} starts, from the message's start.
     */
    public static final int DAY_HIGH_PRICE_DIFF_RANGE_OFFSET = 76;

    /**
     * Where {@link #opLowPriceDiffRange()} starts, from the message's start.
     */
    public static final int OP_LOW_PRICE_DIFF_RANGE_OFFSET = 80;

    /**
     * Where {@link #opHighPriceDiffRange()} starts, from the message's start.
     */
    public static final int OP_HIGH_PRICE_DIFF_RANGE_OFFSET = 84;

    /**
     * Where {@link #stSpdEligibility()} starts, from the message's start.
     */
    public static final int ST_SPD_ELIGIBILITY_OFFSET = 88;

    /**
     * Where {@link #deleteFlag()} starts, from the message's start.
     */
    public static final int DELETE_FLAG_OFFSET = 90;

    private final TextView secInfo1InstrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView secInfo1SymbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView secInfo1SeriesView = new TextView(2, (byte) ' ', false, true);

    private final TextView secInfo1OptionTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView secInfo2InstrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView secInfo2SymbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView secInfo2SeriesView = new TextView(2, (byte) ' ', false, true);

    private final TextView secInfo2OptionTypeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpreadCombinationMasterChangeMessage() {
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
     * Token number of the first leg
     *
     * @return the value
     */
    public int token1() {
        return Codec.getIntBE(buffer, offset + TOKEN_1_OFFSET);
    }

    /**
     * Token number of the second leg
     *
     * @return the value
     */
    public int token2() {
        return Codec.getIntBE(buffer, offset + TOKEN_2_OFFSET);
    }

    /**
     * Name of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secInfo1InstrumentName() {
        return secInfo1InstrumentNameView.wrap(buffer, offset + SEC_INFO_1_INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Name of the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long secInfo1InstrumentNameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SEC_INFO_1_INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Symbol of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secInfo1Symbol() {
        return secInfo1SymbolView.wrap(buffer, offset + SEC_INFO_1_SYMBOL_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secInfo1Series() {
        return secInfo1SeriesView.wrap(buffer, offset + SEC_INFO_1_SERIES_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long secInfo1SeriesRaw() {
        return (Codec.getShortBE(buffer, offset + SEC_INFO_1_SERIES_OFFSET) & 0xFFFFL);
    }

    /**
     * Date the contract expires
     *
     * @return the value
     */
    public int secInfo1ExpiryDate() {
        return Codec.getIntBE(buffer, offset + SEC_INFO_1_EXPIRY_DATE_OFFSET);
    }

    /**
     * Strike price of an option
     *
     * @return the raw integer, the value times ten to the power of SEC_INFO_1_STRIKE_PRICE_DECIMALS
     */
    public int secInfo1StrikePrice() {
        return Codec.getIntBE(buffer, offset + SEC_INFO_1_STRIKE_PRICE_OFFSET);
    }

    /**
     * Whether the option is a call or a put
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secInfo1OptionType() {
        return secInfo1OptionTypeView.wrap(buffer, offset + SEC_INFO_1_OPTION_TYPE_OFFSET);
    }

    /**
     * Whether the option is a call or a put
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long secInfo1OptionTypeRaw() {
        return (Codec.getShortBE(buffer, offset + SEC_INFO_1_OPTION_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Corporate action level
     *
     * @return the value
     */
    public short secInfo1CaLevel() {
        return Codec.getShortBE(buffer, offset + SEC_INFO_1_CA_LEVEL_OFFSET);
    }

    /**
     * Name of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secInfo2InstrumentName() {
        return secInfo2InstrumentNameView.wrap(buffer, offset + SEC_INFO_2_INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Name of the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long secInfo2InstrumentNameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SEC_INFO_2_INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Symbol of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secInfo2Symbol() {
        return secInfo2SymbolView.wrap(buffer, offset + SEC_INFO_2_SYMBOL_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secInfo2Series() {
        return secInfo2SeriesView.wrap(buffer, offset + SEC_INFO_2_SERIES_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long secInfo2SeriesRaw() {
        return (Codec.getShortBE(buffer, offset + SEC_INFO_2_SERIES_OFFSET) & 0xFFFFL);
    }

    /**
     * Date the contract expires
     *
     * @return the value
     */
    public int secInfo2ExpiryDate() {
        return Codec.getIntBE(buffer, offset + SEC_INFO_2_EXPIRY_DATE_OFFSET);
    }

    /**
     * Strike price of an option
     *
     * @return the raw integer, the value times ten to the power of SEC_INFO_2_STRIKE_PRICE_DECIMALS
     */
    public int secInfo2StrikePrice() {
        return Codec.getIntBE(buffer, offset + SEC_INFO_2_STRIKE_PRICE_OFFSET);
    }

    /**
     * Whether the option is a call or a put
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secInfo2OptionType() {
        return secInfo2OptionTypeView.wrap(buffer, offset + SEC_INFO_2_OPTION_TYPE_OFFSET);
    }

    /**
     * Whether the option is a call or a put
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long secInfo2OptionTypeRaw() {
        return (Codec.getShortBE(buffer, offset + SEC_INFO_2_OPTION_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Corporate action level
     *
     * @return the value
     */
    public short secInfo2CaLevel() {
        return Codec.getShortBE(buffer, offset + SEC_INFO_2_CA_LEVEL_OFFSET);
    }

    /**
     * Settlement price of the first leg, the base of the price difference ranges
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public int referencePrice() {
        return Codec.getIntBE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Day low price difference range
     *
     * @return the value
     */
    public int dayLowPriceDiffRange() {
        return Codec.getIntBE(buffer, offset + DAY_LOW_PRICE_DIFF_RANGE_OFFSET);
    }

    /**
     * Day high price difference range
     *
     * @return the value
     */
    public int dayHighPriceDiffRange() {
        return Codec.getIntBE(buffer, offset + DAY_HIGH_PRICE_DIFF_RANGE_OFFSET);
    }

    /**
     * Operating low price difference range
     *
     * @return the value
     */
    public int opLowPriceDiffRange() {
        return Codec.getIntBE(buffer, offset + OP_LOW_PRICE_DIFF_RANGE_OFFSET);
    }

    /**
     * Operating high price difference range
     *
     * @return the value
     */
    public int opHighPriceDiffRange() {
        return Codec.getIntBE(buffer, offset + OP_HIGH_PRICE_DIFF_RANGE_OFFSET);
    }

    /**
     * Whether the spread combination is allowed to trade
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte stSpdEligibility() {
        return buffer.getByte(offset + ST_SPD_ELIGIBILITY_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 6 of {@link #stSpdEligibility()}
     */
    public int stSpdEligibilityReserved() {
        return (int) (stSpdEligibility() & 0x7FL);
    }

    /**
     * Security is eligible in this market
     *
     * @return bit 7 of {@link #stSpdEligibility()}
     */
    public boolean stSpdEligibilityEligibility() {
        return ((stSpdEligibility() >>> 7) & 1L) != 0L;
    }

    /**
     * Whether the record is deleted
     *
     * @return the value, or null when the protocol declares none for {@link #deleteFlagRaw()}
     */
    public DeleteFlag deleteFlag() {
        return DeleteFlag.get(deleteFlagRaw());
    }

    /**
     * Whether the record is deleted
     *
     * @return the value as it was sent
     */
    public char deleteFlagRaw() {
        return (char) (buffer.getByte(offset + DELETE_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("token1=").append(token1());
        builder.append(", token2=").append(token2());
        builder.append(", secInfo1InstrumentName=").append(secInfo1InstrumentName());
        builder.append(", secInfo1Symbol=").append(secInfo1Symbol());
        builder.append(", secInfo1Series=").append(secInfo1Series());
        builder.append(", secInfo1ExpiryDate=").append(secInfo1ExpiryDate());
        builder.append(", secInfo1StrikePrice=").append(secInfo1StrikePrice());
        builder.append(", secInfo1OptionType=").append(secInfo1OptionType());
        builder.append(", secInfo1CaLevel=").append(secInfo1CaLevel());
        builder.append(", secInfo2InstrumentName=").append(secInfo2InstrumentName());
        builder.append(", secInfo2Symbol=").append(secInfo2Symbol());
        builder.append(", secInfo2Series=").append(secInfo2Series());
        builder.append(", secInfo2ExpiryDate=").append(secInfo2ExpiryDate());
        builder.append(", secInfo2StrikePrice=").append(secInfo2StrikePrice());
        builder.append(", secInfo2OptionType=").append(secInfo2OptionType());
        builder.append(", secInfo2CaLevel=").append(secInfo2CaLevel());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", dayLowPriceDiffRange=").append(dayLowPriceDiffRange());
        builder.append(", dayHighPriceDiffRange=").append(dayHighPriceDiffRange());
        builder.append(", opLowPriceDiffRange=").append(opLowPriceDiffRange());
        builder.append(", opHighPriceDiffRange=").append(opHighPriceDiffRange());
        builder.append(", stSpdEligibility=").append(stSpdEligibility());
        DeleteFlag deleteFlag = deleteFlag();
        if (deleteFlag == null) {
            builder.append(", deleteFlag=").append(deleteFlagRaw());
        }
        else {
            builder.append(", deleteFlag=").append(deleteFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
