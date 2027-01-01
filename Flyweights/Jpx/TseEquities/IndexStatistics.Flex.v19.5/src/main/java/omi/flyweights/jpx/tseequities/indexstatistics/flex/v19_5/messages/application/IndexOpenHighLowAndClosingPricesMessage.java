package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.Flag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.SecondSign;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.UnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.TextView;

/**
 * Represents the IndexOpenHighLowAndClosingPricesMessage message from the IndexStatistics protocol.
 *
 * <p>
 * In this tag, index information will be set. This data is appeared as one of index data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexOpenHighLowAndClosingPricesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Open High Low And Closing Prices Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 123;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #indexType()} starts, from the message's start.
     */
    public static final int INDEX_TYPE_OFFSET = 2;

    /**
     * Where {@link #openUnitFlag()} starts, from the message's start.
     */
    public static final int OPEN_UNIT_FLAG_OFFSET = 6;

    /**
     * Where {@link #openIndexValue()} starts, from the message's start.
     */
    public static final int OPEN_INDEX_VALUE_OFFSET = 7;

    /**
     * The decimal places of {@link #openIndexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_INDEX_VALUE_DECIMALS = 4;

    /**
     * Where {@link #openSign()} starts, from the message's start.
     */
    public static final int OPEN_SIGN_OFFSET = 21;

    /**
     * Where {@link #openTimeC6Hhmmss()} starts, from the message's start.
     */
    public static final int OPEN_TIME_C6_HHMMSS_OFFSET = 22;

    /**
     * Where {@link #openFlag()} starts, from the message's start.
     */
    public static final int OPEN_FLAG_OFFSET = 28;

    /**
     * Where {@link #highestUnitFlag()} starts, from the message's start.
     */
    public static final int HIGHEST_UNIT_FLAG_OFFSET = 29;

    /**
     * Where {@link #highestIndexValue()} starts, from the message's start.
     */
    public static final int HIGHEST_INDEX_VALUE_OFFSET = 30;

    /**
     * The decimal places of {@link #highestIndexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGHEST_INDEX_VALUE_DECIMALS = 4;

    /**
     * Where {@link #highestSign()} starts, from the message's start.
     */
    public static final int HIGHEST_SIGN_OFFSET = 44;

    /**
     * Where {@link #highestTimeC6Hhmmss()} starts, from the message's start.
     */
    public static final int HIGHEST_TIME_C6_HHMMSS_OFFSET = 45;

    /**
     * Where {@link #highestFlag()} starts, from the message's start.
     */
    public static final int HIGHEST_FLAG_OFFSET = 51;

    /**
     * Where {@link #lowestUnitFlag()} starts, from the message's start.
     */
    public static final int LOWEST_UNIT_FLAG_OFFSET = 52;

    /**
     * Where {@link #lowestIndexValue()} starts, from the message's start.
     */
    public static final int LOWEST_INDEX_VALUE_OFFSET = 53;

    /**
     * The decimal places of {@link #lowestIndexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWEST_INDEX_VALUE_DECIMALS = 4;

    /**
     * Where {@link #lowestSign()} starts, from the message's start.
     */
    public static final int LOWEST_SIGN_OFFSET = 67;

    /**
     * Where {@link #lowestTimeC6Hhmmss()} starts, from the message's start.
     */
    public static final int LOWEST_TIME_C6_HHMMSS_OFFSET = 68;

    /**
     * Where {@link #lowestFlag()} starts, from the message's start.
     */
    public static final int LOWEST_FLAG_OFFSET = 74;

    /**
     * Where {@link #currentPriceUnitFlag()} starts, from the message's start.
     */
    public static final int CURRENT_PRICE_UNIT_FLAG_OFFSET = 75;

    /**
     * Where {@link #currentPriceIndexValue()} starts, from the message's start.
     */
    public static final int CURRENT_PRICE_INDEX_VALUE_OFFSET = 76;

    /**
     * The decimal places of {@link #currentPriceIndexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CURRENT_PRICE_INDEX_VALUE_DECIMALS = 4;

    /**
     * Where {@link #currentPriceSign()} starts, from the message's start.
     */
    public static final int CURRENT_PRICE_SIGN_OFFSET = 90;

    /**
     * Where {@link #currentPriceTimeC6Hhmmss()} starts, from the message's start.
     */
    public static final int CURRENT_PRICE_TIME_C6_HHMMSS_OFFSET = 91;

    /**
     * Where {@link #currentPriceFlag()} starts, from the message's start.
     */
    public static final int CURRENT_PRICE_FLAG_OFFSET = 97;

    /**
     * Where {@link #netChangeRate()} starts, from the message's start.
     */
    public static final int NET_CHANGE_RATE_OFFSET = 98;

    /**
     * The decimal places of {@link #netChangeRate()}: its raw integer is the value times ten to this power.
     */
    public static final int NET_CHANGE_RATE_DECIMALS = 2;

    /**
     * Where {@link #indexDayOnDayComparisonSign()} starts, from the message's start.
     */
    public static final int INDEX_DAY_ON_DAY_COMPARISON_SIGN_OFFSET = 106;

    /**
     * Where {@link #indexDayOnDayComparisonUnitFlag()} starts, from the message's start.
     */
    public static final int INDEX_DAY_ON_DAY_COMPARISON_UNIT_FLAG_OFFSET = 107;

    /**
     * Where {@link #netChange()} starts, from the message's start.
     */
    public static final int NET_CHANGE_OFFSET = 108;

    /**
     * The decimal places of {@link #netChange()}: its raw integer is the value times ten to this power.
     */
    public static final int NET_CHANGE_DECIMALS = 4;

    /**
     * Where {@link #secondSign()} starts, from the message's start.
     */
    public static final int SECOND_SIGN_OFFSET = 122;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView indexTypeView = new TextView(4, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexOpenHighLowAndClosingPricesMessage() {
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
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the type of index.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexType() {
        return indexTypeView.wrap(buffer, offset + INDEX_TYPE_OFFSET);
    }

    /**
     * Indicates the type of index.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexTypeRaw() {
        return (Codec.getIntBE(buffer, offset + INDEX_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #openUnitFlagRaw()}
     */
    public UnitFlag openUnitFlag() {
        return UnitFlag.get(openUnitFlagRaw());
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value as it was sent
     */
    public char openUnitFlagRaw() {
        return (char) (buffer.getByte(offset + OPEN_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the opening price of the index. Unit used for computation: 1/100 (the second decimal places will be set)
     *
     * @return the raw integer, the value times ten to the power of OPEN_INDEX_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long openIndexValue() {
        return Codec.getTextDecimal(buffer, offset + OPEN_INDEX_VALUE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #openSignRaw()}
     */
    public Sign openSign() {
        return Sign.get(openSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char openSignRaw() {
        return (char) (buffer.getByte(offset + OPEN_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time at which the opening price was computed.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long openTimeC6Hhmmss() {
        return Codec.getClock(buffer, offset + OPEN_TIME_C6_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Indicates the flag of the opening price.
     *
     * @return the value, or null when the protocol declares none for {@link #openFlagRaw()}
     */
    public Flag openFlag() {
        return Flag.get(openFlagRaw());
    }

    /**
     * Indicates the flag of the opening price.
     *
     * @return the value as it was sent
     */
    public char openFlagRaw() {
        return (char) (buffer.getByte(offset + OPEN_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #highestUnitFlagRaw()}
     */
    public UnitFlag highestUnitFlag() {
        return UnitFlag.get(highestUnitFlagRaw());
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value as it was sent
     */
    public char highestUnitFlagRaw() {
        return (char) (buffer.getByte(offset + HIGHEST_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the opening price of the index. Unit used for computation: 1/100 (the second decimal places will be set)
     *
     * @return the raw integer, the value times ten to the power of HIGHEST_INDEX_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long highestIndexValue() {
        return Codec.getTextDecimal(buffer, offset + HIGHEST_INDEX_VALUE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #highestSignRaw()}
     */
    public Sign highestSign() {
        return Sign.get(highestSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char highestSignRaw() {
        return (char) (buffer.getByte(offset + HIGHEST_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time at which the opening price was computed.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long highestTimeC6Hhmmss() {
        return Codec.getClock(buffer, offset + HIGHEST_TIME_C6_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Indicates the flag of the opening price.
     *
     * @return the value, or null when the protocol declares none for {@link #highestFlagRaw()}
     */
    public Flag highestFlag() {
        return Flag.get(highestFlagRaw());
    }

    /**
     * Indicates the flag of the opening price.
     *
     * @return the value as it was sent
     */
    public char highestFlagRaw() {
        return (char) (buffer.getByte(offset + HIGHEST_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #lowestUnitFlagRaw()}
     */
    public UnitFlag lowestUnitFlag() {
        return UnitFlag.get(lowestUnitFlagRaw());
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value as it was sent
     */
    public char lowestUnitFlagRaw() {
        return (char) (buffer.getByte(offset + LOWEST_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the opening price of the index. Unit used for computation: 1/100 (the second decimal places will be set)
     *
     * @return the raw integer, the value times ten to the power of LOWEST_INDEX_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long lowestIndexValue() {
        return Codec.getTextDecimal(buffer, offset + LOWEST_INDEX_VALUE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #lowestSignRaw()}
     */
    public Sign lowestSign() {
        return Sign.get(lowestSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char lowestSignRaw() {
        return (char) (buffer.getByte(offset + LOWEST_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time at which the opening price was computed.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long lowestTimeC6Hhmmss() {
        return Codec.getClock(buffer, offset + LOWEST_TIME_C6_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Indicates the flag of the opening price.
     *
     * @return the value, or null when the protocol declares none for {@link #lowestFlagRaw()}
     */
    public Flag lowestFlag() {
        return Flag.get(lowestFlagRaw());
    }

    /**
     * Indicates the flag of the opening price.
     *
     * @return the value as it was sent
     */
    public char lowestFlagRaw() {
        return (char) (buffer.getByte(offset + LOWEST_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #currentPriceUnitFlagRaw()}
     */
    public UnitFlag currentPriceUnitFlag() {
        return UnitFlag.get(currentPriceUnitFlagRaw());
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value as it was sent
     */
    public char currentPriceUnitFlagRaw() {
        return (char) (buffer.getByte(offset + CURRENT_PRICE_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the opening price of the index. Unit used for computation: 1/100 (the second decimal places will be set)
     *
     * @return the raw integer, the value times ten to the power of CURRENT_PRICE_INDEX_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long currentPriceIndexValue() {
        return Codec.getTextDecimal(buffer, offset + CURRENT_PRICE_INDEX_VALUE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #currentPriceSignRaw()}
     */
    public Sign currentPriceSign() {
        return Sign.get(currentPriceSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char currentPriceSignRaw() {
        return (char) (buffer.getByte(offset + CURRENT_PRICE_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time at which the opening price was computed.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long currentPriceTimeC6Hhmmss() {
        return Codec.getClock(buffer, offset + CURRENT_PRICE_TIME_C6_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Indicates the flag of the opening price.
     *
     * @return the value, or null when the protocol declares none for {@link #currentPriceFlagRaw()}
     */
    public Flag currentPriceFlag() {
        return Flag.get(currentPriceFlagRaw());
    }

    /**
     * Indicates the flag of the opening price.
     *
     * @return the value as it was sent
     */
    public char currentPriceFlagRaw() {
        return (char) (buffer.getByte(offset + CURRENT_PRICE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates net change rate. The unit will be 1/100%.
     *
     * @return the raw integer, the value times ten to the power of NET_CHANGE_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long netChangeRate() {
        return Codec.getTextDecimal(buffer, offset + NET_CHANGE_RATE_OFFSET, 8, 2, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #indexDayOnDayComparisonSignRaw()}
     */
    public Sign indexDayOnDayComparisonSign() {
        return Sign.get(indexDayOnDayComparisonSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char indexDayOnDayComparisonSignRaw() {
        return (char) (buffer.getByte(offset + INDEX_DAY_ON_DAY_COMPARISON_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #indexDayOnDayComparisonUnitFlagRaw()}
     */
    public UnitFlag indexDayOnDayComparisonUnitFlag() {
        return UnitFlag.get(indexDayOnDayComparisonUnitFlagRaw());
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value as it was sent
     */
    public char indexDayOnDayComparisonUnitFlagRaw() {
        return (char) (buffer.getByte(offset + INDEX_DAY_ON_DAY_COMPARISON_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the net change.
     *
     * @return the raw integer, the value times ten to the power of NET_CHANGE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long netChange() {
        return Codec.getTextDecimal(buffer, offset + NET_CHANGE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #secondSignRaw()}
     */
    public SecondSign secondSign() {
        return SecondSign.get(secondSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char secondSignRaw() {
        return (char) (buffer.getByte(offset + SECOND_SIGN_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", indexType=").append(indexType());
        UnitFlag openUnitFlag = openUnitFlag();
        if (openUnitFlag == null) {
            builder.append(", openUnitFlag=").append(openUnitFlagRaw());
        }
        else {
            builder.append(", openUnitFlag=").append(openUnitFlag.name());
        }
        builder.append(", openIndexValue=");
        Codec.appendText(builder, buffer, offset + OPEN_INDEX_VALUE_OFFSET, 14);
        Sign openSign = openSign();
        if (openSign == null) {
            builder.append(", openSign=").append(openSignRaw());
        }
        else {
            builder.append(", openSign=").append(openSign.name());
        }
        builder.append(", openTimeC6Hhmmss=");
        Codec.appendText(builder, buffer, offset + OPEN_TIME_C6_HHMMSS_OFFSET, 6);
        Flag openFlag = openFlag();
        if (openFlag == null) {
            builder.append(", openFlag=").append(openFlagRaw());
        }
        else {
            builder.append(", openFlag=").append(openFlag.name());
        }
        UnitFlag highestUnitFlag = highestUnitFlag();
        if (highestUnitFlag == null) {
            builder.append(", highestUnitFlag=").append(highestUnitFlagRaw());
        }
        else {
            builder.append(", highestUnitFlag=").append(highestUnitFlag.name());
        }
        builder.append(", highestIndexValue=");
        Codec.appendText(builder, buffer, offset + HIGHEST_INDEX_VALUE_OFFSET, 14);
        Sign highestSign = highestSign();
        if (highestSign == null) {
            builder.append(", highestSign=").append(highestSignRaw());
        }
        else {
            builder.append(", highestSign=").append(highestSign.name());
        }
        builder.append(", highestTimeC6Hhmmss=");
        Codec.appendText(builder, buffer, offset + HIGHEST_TIME_C6_HHMMSS_OFFSET, 6);
        Flag highestFlag = highestFlag();
        if (highestFlag == null) {
            builder.append(", highestFlag=").append(highestFlagRaw());
        }
        else {
            builder.append(", highestFlag=").append(highestFlag.name());
        }
        UnitFlag lowestUnitFlag = lowestUnitFlag();
        if (lowestUnitFlag == null) {
            builder.append(", lowestUnitFlag=").append(lowestUnitFlagRaw());
        }
        else {
            builder.append(", lowestUnitFlag=").append(lowestUnitFlag.name());
        }
        builder.append(", lowestIndexValue=");
        Codec.appendText(builder, buffer, offset + LOWEST_INDEX_VALUE_OFFSET, 14);
        Sign lowestSign = lowestSign();
        if (lowestSign == null) {
            builder.append(", lowestSign=").append(lowestSignRaw());
        }
        else {
            builder.append(", lowestSign=").append(lowestSign.name());
        }
        builder.append(", lowestTimeC6Hhmmss=");
        Codec.appendText(builder, buffer, offset + LOWEST_TIME_C6_HHMMSS_OFFSET, 6);
        Flag lowestFlag = lowestFlag();
        if (lowestFlag == null) {
            builder.append(", lowestFlag=").append(lowestFlagRaw());
        }
        else {
            builder.append(", lowestFlag=").append(lowestFlag.name());
        }
        UnitFlag currentPriceUnitFlag = currentPriceUnitFlag();
        if (currentPriceUnitFlag == null) {
            builder.append(", currentPriceUnitFlag=").append(currentPriceUnitFlagRaw());
        }
        else {
            builder.append(", currentPriceUnitFlag=").append(currentPriceUnitFlag.name());
        }
        builder.append(", currentPriceIndexValue=");
        Codec.appendText(builder, buffer, offset + CURRENT_PRICE_INDEX_VALUE_OFFSET, 14);
        Sign currentPriceSign = currentPriceSign();
        if (currentPriceSign == null) {
            builder.append(", currentPriceSign=").append(currentPriceSignRaw());
        }
        else {
            builder.append(", currentPriceSign=").append(currentPriceSign.name());
        }
        builder.append(", currentPriceTimeC6Hhmmss=");
        Codec.appendText(builder, buffer, offset + CURRENT_PRICE_TIME_C6_HHMMSS_OFFSET, 6);
        Flag currentPriceFlag = currentPriceFlag();
        if (currentPriceFlag == null) {
            builder.append(", currentPriceFlag=").append(currentPriceFlagRaw());
        }
        else {
            builder.append(", currentPriceFlag=").append(currentPriceFlag.name());
        }
        builder.append(", netChangeRate=");
        Codec.appendText(builder, buffer, offset + NET_CHANGE_RATE_OFFSET, 8);
        Sign indexDayOnDayComparisonSign = indexDayOnDayComparisonSign();
        if (indexDayOnDayComparisonSign == null) {
            builder.append(", indexDayOnDayComparisonSign=").append(indexDayOnDayComparisonSignRaw());
        }
        else {
            builder.append(", indexDayOnDayComparisonSign=").append(indexDayOnDayComparisonSign.name());
        }
        UnitFlag indexDayOnDayComparisonUnitFlag = indexDayOnDayComparisonUnitFlag();
        if (indexDayOnDayComparisonUnitFlag == null) {
            builder.append(", indexDayOnDayComparisonUnitFlag=").append(indexDayOnDayComparisonUnitFlagRaw());
        }
        else {
            builder.append(", indexDayOnDayComparisonUnitFlag=").append(indexDayOnDayComparisonUnitFlag.name());
        }
        builder.append(", netChange=");
        Codec.appendText(builder, buffer, offset + NET_CHANGE_OFFSET, 14);
        SecondSign secondSign = secondSign();
        if (secondSign == null) {
            builder.append(", secondSign=").append(secondSignRaw());
        }
        else {
            builder.append(", secondSign=").append(secondSign.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
