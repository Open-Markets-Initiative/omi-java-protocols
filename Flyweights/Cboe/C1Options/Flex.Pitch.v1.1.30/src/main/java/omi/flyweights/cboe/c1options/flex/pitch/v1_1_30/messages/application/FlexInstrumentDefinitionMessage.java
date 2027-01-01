package omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application;

import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.enums.CallPutIndicator;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.enums.ExerciseStyle;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.enums.SettlementType;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.enums.SymbolCondition;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Codec;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Flyweight;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Message;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.TextView;

/**
 * Represents the FlexInstrumentDefinitionMessage message from the Flex protocol.
 *
 * <p>
 * A FLEX Instrument Definition message represents an instrument that is available to place orders.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FlexInstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Flex Instrument Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #feedSymbol()} starts, from the message's start.
     */
    public static final int FEED_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #osiRoot()} starts, from the message's start.
     */
    public static final int OSI_ROOT_OFFSET = 10;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 16;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 18;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 20;

    /**
     * Where {@link #callPutIndicator()} starts, from the message's start.
     */
    public static final int CALL_PUT_INDICATOR_OFFSET = 22;

    /**
     * Where {@link #dollarStrike()} starts, from the message's start.
     */
    public static final int DOLLAR_STRIKE_OFFSET = 23;

    /**
     * Where {@link #decimalStrike()} starts, from the message's start.
     */
    public static final int DECIMAL_STRIKE_OFFSET = 28;

    /**
     * Where {@link #symbolCondition()} starts, from the message's start.
     */
    public static final int SYMBOL_CONDITION_OFFSET = 31;

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 32;

    /**
     * Where {@link #exerciseStyle()} starts, from the message's start.
     */
    public static final int EXERCISE_STYLE_OFFSET = 40;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 41;

    /**
     * Where {@link #percentage()} starts, from the message's start.
     */
    public static final int PERCENTAGE_OFFSET = 42;

    /**
     * Where {@link #observationDay()} starts, from the message's start.
     */
    public static final int OBSERVATION_DAY_OFFSET = 46;

    /**
     * Where {@link #returnCapPercentage()} starts, from the message's start.
     */
    public static final int RETURN_CAP_PERCENTAGE_OFFSET = 48;

    /**
     * Where {@link #creationDay()} starts, from the message's start.
     */
    public static final int CREATION_DAY_OFFSET = 52;

    /**
     * Where {@link #bitFields()} starts, from the message's start.
     */
    public static final int BIT_FIELDS_OFFSET = 54;

    private final TextView feedSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView osiRootView = new TextView(6, (byte) ' ', false, true);

    private final TextView yearView = new TextView(2, (byte) ' ', false, true);

    private final TextView monthView = new TextView(2, (byte) ' ', false, true);

    private final TextView dayView = new TextView(2, (byte) ' ', false, true);

    private final TextView dollarStrikeView = new TextView(5, (byte) ' ', false, true);

    private final TextView decimalStrikeView = new TextView(3, (byte) ' ', false, true);

    private final TextView underlyingView = new TextView(8, (byte) ' ', false, true);

    private final TextView observationDayView = new TextView(2, (byte) ' ', false, true);

    private final TextView creationDayView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FlexInstrumentDefinitionMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feedSymbol() {
        return feedSymbolView.wrap(buffer, offset + FEED_SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long feedSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + FEED_SYMBOL_OFFSET);
    }

    /**
     * OSI Root right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView osiRoot() {
        return osiRootView.wrap(buffer, offset + OSI_ROOT_OFFSET);
    }

    /**
     * OSI Root right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long osiRootRaw() {
        return Codec.getUnsigned6BE(buffer, offset + OSI_ROOT_OFFSET);
    }

    /**
     * Two digit year
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView year() {
        return yearView.wrap(buffer, offset + YEAR_OFFSET);
    }

    /**
     * Two digit year
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long yearRaw() {
        return (Codec.getShortBE(buffer, offset + YEAR_OFFSET) & 0xFFFFL);
    }

    /**
     * Two digit month
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView month() {
        return monthView.wrap(buffer, offset + MONTH_OFFSET);
    }

    /**
     * Two digit month
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long monthRaw() {
        return (Codec.getShortBE(buffer, offset + MONTH_OFFSET) & 0xFFFFL);
    }

    /**
     * Two digit day
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView day() {
        return dayView.wrap(buffer, offset + DAY_OFFSET);
    }

    /**
     * Two digit day
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long dayRaw() {
        return (Codec.getShortBE(buffer, offset + DAY_OFFSET) & 0xFFFFL);
    }

    /**
     * Call/Put indicator
     *
     * @return the value, or null when the protocol declares none for {@link #callPutIndicatorRaw()}
     */
    public CallPutIndicator callPutIndicator() {
        return CallPutIndicator.get(callPutIndicatorRaw());
    }

    /**
     * Call/Put indicator
     *
     * @return the value as it was sent
     */
    public char callPutIndicatorRaw() {
        return (char) (buffer.getByte(offset + CALL_PUT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Dollar strike (if not percentage) left padded with zero. If percentage, field is space padded.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView dollarStrike() {
        return dollarStrikeView.wrap(buffer, offset + DOLLAR_STRIKE_OFFSET);
    }

    /**
     * Dollar strike (if not percentage) left padded with zero. If percentage, field is space padded.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long dollarStrikeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + DOLLAR_STRIKE_OFFSET);
    }

    /**
     * Decimal strike (if not percentage) left padded with zero. If percentage, field is space padded.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView decimalStrike() {
        return decimalStrikeView.wrap(buffer, offset + DECIMAL_STRIKE_OFFSET);
    }

    /**
     * Decimal strike (if not percentage) left padded with zero. If percentage, field is space padded.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long decimalStrikeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + DECIMAL_STRIKE_OFFSET);
    }

    /**
     * Symbol condition indicator
     *
     * @return the value, or null when the protocol declares none for {@link #symbolConditionRaw()}
     */
    public SymbolCondition symbolCondition() {
        return SymbolCondition.get(symbolConditionRaw());
    }

    /**
     * Symbol condition indicator
     *
     * @return the value as it was sent
     */
    public char symbolConditionRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Symbol of underlying equity right padded with spaces. All spaces if not available or not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlying() {
        return underlyingView.wrap(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * Symbol of underlying equity right padded with spaces. All spaces if not available or not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingRaw() {
        return Codec.getLongBE(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * Exercise style indicator
     *
     * @return the value, or null when the protocol declares none for {@link #exerciseStyleRaw()}
     */
    public ExerciseStyle exerciseStyle() {
        return ExerciseStyle.get(exerciseStyleRaw());
    }

    /**
     * Exercise style indicator
     *
     * @return the value as it was sent
     */
    public char exerciseStyleRaw() {
        return (char) (buffer.getByte(offset + EXERCISE_STYLE_OFFSET) & 0xFF);
    }

    /**
     * Settlement type indicator
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Settlement type indicator
     *
     * @return the value as it was sent
     */
    public char settlementTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Percentage when strike and price is percentage based (implied 4 decimal places). Otherwise zero.
     *
     * @return the value
     */
    public long percentage() {
        return Codec.getIntLE(buffer, offset + PERCENTAGE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Two digit observation day of month. Valid only for Asian and Cliquet options, otherwise space padded.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView observationDay() {
        return observationDayView.wrap(buffer, offset + OBSERVATION_DAY_OFFSET);
    }

    /**
     * Two digit observation day of month. Valid only for Asian and Cliquet options, otherwise space padded.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long observationDayRaw() {
        return (Codec.getShortBE(buffer, offset + OBSERVATION_DAY_OFFSET) & 0xFFFFL);
    }

    /**
     * Return cap percentage (implied 2 decimal places). Valid only for Cliquet, otherwise zero.
     *
     * @return the value
     */
    public long returnCapPercentage() {
        return Codec.getIntLE(buffer, offset + RETURN_CAP_PERCENTAGE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Two digit creation day of the month. Valid only for Cliquet, otherwise space padded.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView creationDay() {
        return creationDayView.wrap(buffer, offset + CREATION_DAY_OFFSET);
    }

    /**
     * Two digit creation day of the month. Valid only for Cliquet, otherwise space padded.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long creationDayRaw() {
        return (Codec.getShortBE(buffer, offset + CREATION_DAY_OFFSET) & 0xFFFFL);
    }

    /**
     * Bit Fields
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte bitFields() {
        return buffer.getByte(offset + BIT_FIELDS_OFFSET);
    }

    /**
     * Percentage
     *
     * @return bit 0 of {@link #bitFields()}
     */
    public boolean bitFieldsPercentage() {
        return (bitFields() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 7 of {@link #bitFields()}
     */
    public int bitFieldsReserved() {
        return (int) ((bitFields() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", feedSymbol=").append(feedSymbol());
        builder.append(", osiRoot=").append(osiRoot());
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", day=").append(day());
        CallPutIndicator callPutIndicator = callPutIndicator();
        if (callPutIndicator == null) {
            builder.append(", callPutIndicator=").append(callPutIndicatorRaw());
        }
        else {
            builder.append(", callPutIndicator=").append(callPutIndicator.name());
        }
        builder.append(", dollarStrike=").append(dollarStrike());
        builder.append(", decimalStrike=").append(decimalStrike());
        SymbolCondition symbolCondition = symbolCondition();
        if (symbolCondition == null) {
            builder.append(", symbolCondition=").append(symbolConditionRaw());
        }
        else {
            builder.append(", symbolCondition=").append(symbolCondition.name());
        }
        builder.append(", underlying=").append(underlying());
        ExerciseStyle exerciseStyle = exerciseStyle();
        if (exerciseStyle == null) {
            builder.append(", exerciseStyle=").append(exerciseStyleRaw());
        }
        else {
            builder.append(", exerciseStyle=").append(exerciseStyle.name());
        }
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        builder.append(", percentage=").append(percentage());
        builder.append(", observationDay=").append(observationDay());
        builder.append(", returnCapPercentage=").append(returnCapPercentage());
        builder.append(", creationDay=").append(creationDay());
        builder.append(", bitFields=").append(bitFields());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
