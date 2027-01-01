package omi.flyweights.tmx.tsx.indexfeed.qrtmd.v1_19.messages.application;

import omi.flyweights.tmx.tsx.indexfeed.qrtmd.v1_19.enums.Markers;
import omi.flyweights.tmx.tsx.indexfeed.qrtmd.v1_19.types.Codec;
import omi.flyweights.tmx.tsx.indexfeed.qrtmd.v1_19.types.Flyweight;
import omi.flyweights.tmx.tsx.indexfeed.qrtmd.v1_19.types.Message;
import omi.flyweights.tmx.tsx.indexfeed.qrtmd.v1_19.types.TextView;

/**
 * Represents the SAndPTsxOfficialIndexLevelMessage message from the IndexFeed protocol.
 *
 * <p>
 * Level of an index as of the time of the calculation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SAndPTsxOfficialIndexLevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "S And P Tsx Official Index Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 122;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 6;

    /**
     * Where {@link #lastLevel()} starts, from the message's start.
     */
    public static final int LAST_LEVEL_OFFSET = 10;

    /**
     * The decimal places of {@link #lastLevel()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_LEVEL_DECIMALS = 2;

    /**
     * Where {@link #netChange()} starts, from the message's start.
     */
    public static final int NET_CHANGE_OFFSET = 18;

    /**
     * The decimal places of {@link #netChange()}: its raw integer is the value times ten to this power.
     */
    public static final int NET_CHANGE_DECIMALS = 2;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 25;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 36;

    /**
     * Where {@link #openLevel()} starts, from the message's start.
     */
    public static final int OPEN_LEVEL_OFFSET = 48;

    /**
     * The decimal places of {@link #openLevel()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_LEVEL_DECIMALS = 2;

    /**
     * Where {@link #settlementValue()} starts, from the message's start.
     */
    public static final int SETTLEMENT_VALUE_OFFSET = 56;

    /**
     * The decimal places of {@link #settlementValue()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_VALUE_DECIMALS = 2;

    /**
     * Where {@link #specialOpeningQuote()} starts, from the message's start.
     */
    public static final int SPECIAL_OPENING_QUOTE_OFFSET = 64;

    /**
     * The decimal places of {@link #specialOpeningQuote()}: its raw integer is the value times ten to this power.
     */
    public static final int SPECIAL_OPENING_QUOTE_DECIMALS = 2;

    /**
     * Where {@link #percentTrading()} starts, from the message's start.
     */
    public static final int PERCENT_TRADING_OFFSET = 72;

    /**
     * The decimal places of {@link #percentTrading()}: its raw integer is the value times ten to this power.
     */
    public static final int PERCENT_TRADING_DECIMALS = 4;

    /**
     * Where {@link #highLevel()} starts, from the message's start.
     */
    public static final int HIGH_LEVEL_OFFSET = 79;

    /**
     * The decimal places of {@link #highLevel()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LEVEL_DECIMALS = 2;

    /**
     * Where {@link #lowLevel()} starts, from the message's start.
     */
    public static final int LOW_LEVEL_OFFSET = 87;

    /**
     * The decimal places of {@link #lowLevel()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LEVEL_DECIMALS = 2;

    /**
     * Where {@link #pe()} starts, from the message's start.
     */
    public static final int PE_OFFSET = 95;

    /**
     * The decimal places of {@link #pe()}: its raw integer is the value times ten to this power.
     */
    public static final int PE_DECIMALS = 2;

    /**
     * Where {@link #yield()} starts, from the message's start.
     */
    public static final int YIELD_OFFSET = 102;

    /**
     * The decimal places of {@link #yield()}: its raw integer is the value times ten to this power.
     */
    public static final int YIELD_DECIMALS = 2;

    /**
     * Where {@link #markers()} starts, from the message's start.
     */
    public static final int MARKERS_OFFSET = 107;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 108;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 2;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 115;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 2;

    private final TextView indexIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SAndPTsxOfficialIndexLevelMessage() {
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
     * Time of the index level calculation.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Identifies the index.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Identifies the index.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexIdRaw() {
        return (Codec.getIntBE(buffer, offset + INDEX_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The level of the index as of the time of the calculation.
     *
     * @return the raw integer, the value times ten to the power of LAST_LEVEL_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long lastLevel() {
        return Codec.getTextDecimal(buffer, offset + LAST_LEVEL_OFFSET, 8, 2, false);
    }

    /**
     * Net change from previous index level close.
     *
     * @return the raw integer, the value times ten to the power of NET_CHANGE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long netChange() {
        return Codec.getTextDecimal(buffer, offset + NET_CHANGE_OFFSET, 7, 2, false);
    }

    /**
     * Total number of shares traded for the index.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long volume() {
        return Codec.getDigits(buffer, offset + VOLUME_OFFSET, 11);
    }

    /**
     * Total dollar of shares traded for the index.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long value() {
        return Codec.getDigits(buffer, offset + VALUE_OFFSET, 12);
    }

    /**
     * Level of the index at the first calculation of the day.
     *
     * @return the raw integer, the value times ten to the power of OPEN_LEVEL_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long openLevel() {
        return Codec.getTextDecimal(buffer, offset + OPEN_LEVEL_OFFSET, 8, 2, false);
    }

    /**
     * Settlement open.
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long settlementValue() {
        return Codec.getTextDecimal(buffer, offset + SETTLEMENT_VALUE_OFFSET, 8, 2, false);
    }

    /**
     * Adjusted index open value.
     *
     * @return the raw integer, the value times ten to the power of SPECIAL_OPENING_QUOTE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long specialOpeningQuote() {
        return Codec.getTextDecimal(buffer, offset + SPECIAL_OPENING_QUOTE_OFFSET, 8, 2, false);
    }

    /**
     * Percentage of the index constituents that are open.
     *
     * @return the raw integer, the value times ten to the power of PERCENT_TRADING_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long percentTrading() {
        return Codec.getTextDecimal(buffer, offset + PERCENT_TRADING_OFFSET, 7, 4, false);
    }

    /**
     * Highest level of the index for the day.
     *
     * @return the raw integer, the value times ten to the power of HIGH_LEVEL_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long highLevel() {
        return Codec.getTextDecimal(buffer, offset + HIGH_LEVEL_OFFSET, 8, 2, false);
    }

    /**
     * Lowest level of the index for the day.
     *
     * @return the raw integer, the value times ten to the power of LOW_LEVEL_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long lowLevel() {
        return Codec.getTextDecimal(buffer, offset + LOW_LEVEL_OFFSET, 8, 2, false);
    }

    /**
     * Price/Earnings ratio for the index.
     *
     * @return the raw integer, the value times ten to the power of PE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long pe() {
        return Codec.getTextDecimal(buffer, offset + PE_OFFSET, 7, 2, false);
    }

    /**
     * Dividend Yield for the index, expressed as a percentage.
     *
     * @return the raw integer, the value times ten to the power of YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long yield() {
        return Codec.getTextDecimal(buffer, offset + YIELD_OFFSET, 5, 2, false);
    }

    /**
     * Marks the message carrying the closing values.
     *
     * @return the value, or null when the protocol declares none for {@link #markersRaw()}
     */
    public Markers markers() {
        return Markers.get(markersRaw());
    }

    /**
     * Marks the message carrying the closing values.
     *
     * @return the value as it was sent
     */
    public char markersRaw() {
        return (char) (buffer.getByte(offset + MARKERS_OFFSET) & 0xFF);
    }

    /**
     * Value for the Index based on the latest bid price of the stocks comprising the Index.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidPrice() {
        return Codec.getTextDecimal(buffer, offset + BID_PRICE_OFFSET, 7, 2, false);
    }

    /**
     * Value for the Index based on the latest ask price of the stocks comprising the Index.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askPrice() {
        return Codec.getTextDecimal(buffer, offset + ASK_PRICE_OFFSET, 7, 2, false);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        builder.append(", indexId=").append(indexId());
        builder.append(", lastLevel=");
        Codec.appendText(builder, buffer, offset + LAST_LEVEL_OFFSET, 8);
        builder.append(", netChange=");
        Codec.appendText(builder, buffer, offset + NET_CHANGE_OFFSET, 7);
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 11);
        builder.append(", value=");
        Codec.appendText(builder, buffer, offset + VALUE_OFFSET, 12);
        builder.append(", openLevel=");
        Codec.appendText(builder, buffer, offset + OPEN_LEVEL_OFFSET, 8);
        builder.append(", settlementValue=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_VALUE_OFFSET, 8);
        builder.append(", specialOpeningQuote=");
        Codec.appendText(builder, buffer, offset + SPECIAL_OPENING_QUOTE_OFFSET, 8);
        builder.append(", percentTrading=");
        Codec.appendText(builder, buffer, offset + PERCENT_TRADING_OFFSET, 7);
        builder.append(", highLevel=");
        Codec.appendText(builder, buffer, offset + HIGH_LEVEL_OFFSET, 8);
        builder.append(", lowLevel=");
        Codec.appendText(builder, buffer, offset + LOW_LEVEL_OFFSET, 8);
        builder.append(", pe=");
        Codec.appendText(builder, buffer, offset + PE_OFFSET, 7);
        builder.append(", yield=");
        Codec.appendText(builder, buffer, offset + YIELD_OFFSET, 5);
        Markers markers = markers();
        if (markers == null) {
            builder.append(", markers=").append(markersRaw());
        }
        else {
            builder.append(", markers=").append(markers.name());
        }
        builder.append(", bidPrice=");
        Codec.appendText(builder, buffer, offset + BID_PRICE_OFFSET, 7);
        builder.append(", askPrice=");
        Codec.appendText(builder, buffer, offset + ASK_PRICE_OFFSET, 7);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
