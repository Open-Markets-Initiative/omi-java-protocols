package omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_23.messages.application;

import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_23.types.Codec;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_23.types.Flyweight;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_23.types.Message;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_23.types.TextView;

/**
 * Represents the FuturesVarianceSymbolMappingMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Futures Variance Symbol Mapping message is used to disseminate symbol reference data for S&amp;P 500 Variance Futures (VA Futures) symbols.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FuturesVarianceSymbolMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Futures Variance Symbol Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #unitTimestamp()} starts, from the message's start.
     */
    public static final int UNIT_TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #feedSymbol()} starts, from the message's start.
     */
    public static final int FEED_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #futuresSymbol()} starts, from the message's start.
     */
    public static final int FUTURES_SYMBOL_OFFSET = 14;

    /**
     * Where {@link #accruedDayVariance()} starts, from the message's start.
     */
    public static final int ACCRUED_DAY_VARIANCE_OFFSET = 26;

    /**
     * The decimal places of {@link #accruedDayVariance()}: its raw integer is the value times ten to this power.
     */
    public static final int ACCRUED_DAY_VARIANCE_DECIMALS = 12;

    /**
     * Where {@link #numFinalReturns()} starts, from the message's start.
     */
    public static final int NUM_FINAL_RETURNS_OFFSET = 34;

    /**
     * Where {@link #numElapsedReturns()} starts, from the message's start.
     */
    public static final int NUM_ELAPSED_RETURNS_OFFSET = 36;

    private final TextView feedSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView futuresSymbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FuturesVarianceSymbolMappingMessage() {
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
     * Unit timestamp expressed as number of whole seconds since the Epoch (Midnight, January 1, 1970 UTC).
     *
     * @return the value
     */
    public long unitTimestamp() {
        return Codec.getIntLE(buffer, offset + UNIT_TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Six character, base 62 symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feedSymbol() {
        return feedSymbolView.wrap(buffer, offset + FEED_SYMBOL_OFFSET);
    }

    /**
     * Six character, base 62 symbol.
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
     * Twelve character textual definition of the symbol where the first six characters contain the product symbol, left justified, and padded on the right with spaces, and the right most six characters are the expiration date in YYMMDD format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView futuresSymbol() {
        return futuresSymbolView.wrap(buffer, offset + FUTURES_SYMBOL_OFFSET);
    }

    /**
     * Accrued day variance as of the start of the trading day (signed 64-bit decimal with twelve implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of ACCRUED_DAY_VARIANCE_DECIMALS
     */
    public long accruedDayVariance() {
        return Codec.getLongLE(buffer, offset + ACCRUED_DAY_VARIANCE_OFFSET);
    }

    /**
     * Number of S&amp;P 500 Index returns used in the Final Settlement Value calculation.
     *
     * @return the value
     */
    public int numFinalReturns() {
        return Codec.getShortLE(buffer, offset + NUM_FINAL_RETURNS_OFFSET) & 0xFFFF;
    }

    /**
     * Number of elapsed S&amp;P 500 Index returns including the current day.
     *
     * @return the value
     */
    public int numElapsedReturns() {
        return Codec.getShortLE(buffer, offset + NUM_ELAPSED_RETURNS_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", unitTimestamp=").append(unitTimestamp());
        builder.append(", feedSymbol=").append(feedSymbol());
        builder.append(", futuresSymbol=").append(futuresSymbol());
        builder.append(", accruedDayVariance=").append(accruedDayVariance());
        builder.append(", numFinalReturns=").append(numFinalReturns());
        builder.append(", numElapsedReturns=").append(numElapsedReturns());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
