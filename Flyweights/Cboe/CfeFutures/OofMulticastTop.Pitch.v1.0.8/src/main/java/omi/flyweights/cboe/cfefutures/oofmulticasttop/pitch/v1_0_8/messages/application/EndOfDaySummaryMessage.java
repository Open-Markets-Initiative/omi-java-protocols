package omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.messages.application;

import omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.types.Codec;
import omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.types.Flyweight;
import omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.types.Message;
import omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.types.TextView;

/**
 * Represents the EndOfDaySummaryMessage message from the OofMulticastTop protocol.
 *
 * <p>
 * The End of Day Summary message is sent out right after trading ends for a symbol. No more market data update messages will follow an End of Day Summary message for a particular symbol. A value of zero in the Total Volume field means that no volume traded on that symbol for the day. The Total Volume field reflects all contracts traded during the day. Block trades are included in the Total Volume field, but they are also reported separately to provide more detail. The Summary Flags field provides additional information on how to interpret the High Price and Low Price fields, especially in instruments that had no volume for the day and/or where 0 is a valid price (e.g. complex instruments). There are flags that indicate whether or not the High Price and Low Price fields are valid. If they are not valid, then there was no High (and/or Low) Price for the day. There are also flags that indicate whether the High Price was set by the highest bid and the Low Price was set by the lowest offer rather than a trade. All End of Day Summary message values will span the full trading day, including all extended hours trading and all trading segments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfDaySummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Day Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 10;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 14;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 4;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #openPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_PRICE_DECIMALS = 4;

    /**
     * Where {@link #closePrice()} starts, from the message's start.
     */
    public static final int CLOSE_PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #closePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 50;

    /**
     * Where {@link #blockVolume()} starts, from the message's start.
     */
    public static final int BLOCK_VOLUME_OFFSET = 54;

    /**
     * Where {@link #ecrpVolume()} starts, from the message's start.
     */
    public static final int ECRP_VOLUME_OFFSET = 58;

    /**
     * Where {@link #summaryFlags()} starts, from the message's start.
     */
    public static final int SUMMARY_FLAGS_OFFSET = 62;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfDaySummaryMessage() {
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
     * Six character, base 62.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Six character, base 62.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Current Trade Date
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Prior Trade Date Open Interest for this symbol.
     *
     * @return the value
     */
    public long openInterest() {
        return Codec.getIntLE(buffer, offset + OPEN_INTEREST_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The higher of highest bid price and highest trade price for the day. Block trades (Trade Condition = B or E) do not update High Price.
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS
     */
    public long highPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * The lower of lowest offer price and lowest trade price for the day. Block trades (Trade Condition = B or E) do not update Low Price.
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS
     */
    public long lowPrice() {
        return Codec.getLongLE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * The first trade on the day (in any session) will set the Open Price for the day (valid only if Total Volume &gt; 0). Block trades (Trade Condition = B or E) do not update Open Price.
     *
     * @return the raw integer, the value times ten to the power of OPEN_PRICE_DECIMALS
     */
    public long openPrice() {
        return Codec.getLongLE(buffer, offset + OPEN_PRICE_OFFSET);
    }

    /**
     * The last trade on the day (in any session) will set the Close Price for the day (valid only if Total Volume &gt; 0). Block trades (Trade Condition = B or E) do not update Close Price.
     *
     * @return the raw integer, the value times ten to the power of CLOSE_PRICE_DECIMALS
     */
    public long closePrice() {
        return Codec.getLongLE(buffer, offset + CLOSE_PRICE_OFFSET);
    }

    /**
     * Total number of contracts traded on the current business day (may decrease if the Trade Condition field indicates a canceled trade).
     *
     * @return the value
     */
    public long totalVolume() {
        return Codec.getIntLE(buffer, offset + TOTAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of block contracts traded for the day.
     *
     * @return the value
     */
    public long blockVolume() {
        return Codec.getIntLE(buffer, offset + BLOCK_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Always zero.
     *
     * @return the value
     */
    public long ecrpVolume() {
        return Codec.getIntLE(buffer, offset + ECRP_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Summary Flags bitfields
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte summaryFlags() {
        return buffer.getByte(offset + SUMMARY_FLAGS_OFFSET);
    }

    /**
     * Set if High Price is a valid value.
     *
     * @return bit 0 of {@link #summaryFlags()}
     */
    public boolean summaryFlagsHighPriceValid() {
        return (summaryFlags() & 1L) != 0L;
    }

    /**
     * Set if High Price was set by the highest bid (rather than a trade).
     *
     * @return bit 1 of {@link #summaryFlags()}
     */
    public boolean summaryFlagsHighPriceIsBid() {
        return ((summaryFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Set if Low Price is a valid value.
     *
     * @return bit 2 of {@link #summaryFlags()}
     */
    public boolean summaryFlagsLowPriceValid() {
        return ((summaryFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Set if Low Price was set by the lowest offer (rather than a trade).
     *
     * @return bit 3 of {@link #summaryFlags()}
     */
    public boolean summaryFlagsLowPriceIsOffer() {
        return ((summaryFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Set if both Open Price and Close Price fields contain valid values
     *
     * @return bit 4 of {@link #summaryFlags()}
     */
    public boolean summaryFlagsOpenCloseValid() {
        return ((summaryFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 5 through 7 of {@link #summaryFlags()}
     */
    public int summaryFlagsReserved() {
        return (int) ((summaryFlags() >>> 5) & 0x7L);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", openInterest=").append(openInterest());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", openPrice=").append(openPrice());
        builder.append(", closePrice=").append(closePrice());
        builder.append(", totalVolume=").append(totalVolume());
        builder.append(", blockVolume=").append(blockVolume());
        builder.append(", ecrpVolume=").append(ecrpVolume());
        builder.append(", summaryFlags=").append(summaryFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
