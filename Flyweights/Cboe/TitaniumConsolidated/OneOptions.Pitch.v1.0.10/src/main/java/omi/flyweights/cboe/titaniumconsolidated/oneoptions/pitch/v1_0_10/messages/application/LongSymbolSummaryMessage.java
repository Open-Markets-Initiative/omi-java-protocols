package omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_0_10.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_0_10.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_0_10.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_0_10.types.TextView;

/**
 * Represents the LongSymbolSummaryMessage message from the OneOptions protocol.
 *
 * <p>
 * The Long Symbol Summary message delivers the Cboe consolidated best bid/offer and total executed volume across all applicable Cboe One Options books.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongSymbolSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long Symbol Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #lastUpdateTimestamp()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #cboeCumulativeExecutedVolumeLong()} starts, from the message's start.
     */
    public static final int CBOE_CUMULATIVE_EXECUTED_VOLUME_LONG_OFFSET = 16;

    /**
     * Where {@link #consolidatedBestBidPriceLong()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_BEST_BID_PRICE_LONG_OFFSET = 24;

    /**
     * The decimal places of {@link #consolidatedBestBidPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_BEST_BID_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #consolidatedBestBidQuantityLong()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_BEST_BID_QUANTITY_LONG_OFFSET = 32;

    /**
     * Where {@link #consolidatedBestAskPriceLong()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_BEST_ASK_PRICE_LONG_OFFSET = 40;

    /**
     * The decimal places of {@link #consolidatedBestAskPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_BEST_ASK_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #consolidatedBestAskQuantityLong()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_BEST_ASK_QUANTITY_LONG_OFFSET = 48;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongSymbolSummaryMessage() {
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
     * Timestamp of the last matching engine message that updated the quote information for this symbol in the Cboe One Options server's cache. Encoded as the number of nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastUpdateTimestamp() {
        return Codec.getLongLE(buffer, offset + LAST_UPDATE_TIMESTAMP_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Cumulative number of shares traded today across all applicable Cboe books.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long cboeCumulativeExecutedVolumeLong() {
        return Codec.getLongLE(buffer, offset + CBOE_CUMULATIVE_EXECUTED_VOLUME_LONG_OFFSET);
    }

    /**
     * Titanium Options best bid price.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_BEST_BID_PRICE_LONG_DECIMALS
     */
    public long consolidatedBestBidPriceLong() {
        return Codec.getLongLE(buffer, offset + CONSOLIDATED_BEST_BID_PRICE_LONG_OFFSET);
    }

    /**
     * Titanium Options number of buy-side shares available for this symbol.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long consolidatedBestBidQuantityLong() {
        return Codec.getLongLE(buffer, offset + CONSOLIDATED_BEST_BID_QUANTITY_LONG_OFFSET);
    }

    /**
     * Titanium Options best ask price.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_BEST_ASK_PRICE_LONG_DECIMALS
     */
    public long consolidatedBestAskPriceLong() {
        return Codec.getLongLE(buffer, offset + CONSOLIDATED_BEST_ASK_PRICE_LONG_OFFSET);
    }

    /**
     * Titanium Options number of sell-side shares available for this symbol.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long consolidatedBestAskQuantityLong() {
        return Codec.getLongLE(buffer, offset + CONSOLIDATED_BEST_ASK_QUANTITY_LONG_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUpdateTimestamp=").append(Long.toUnsignedString(lastUpdateTimestamp()));
        builder.append(", symbol=").append(symbol());
        builder.append(", cboeCumulativeExecutedVolumeLong=").append(Long.toUnsignedString(cboeCumulativeExecutedVolumeLong()));
        builder.append(", consolidatedBestBidPriceLong=").append(Long.toUnsignedString(consolidatedBestBidPriceLong()));
        builder.append(", consolidatedBestBidQuantityLong=").append(Long.toUnsignedString(consolidatedBestBidQuantityLong()));
        builder.append(", consolidatedBestAskPriceLong=").append(Long.toUnsignedString(consolidatedBestAskPriceLong()));
        builder.append(", consolidatedBestAskQuantityLong=").append(Long.toUnsignedString(consolidatedBestAskQuantityLong()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
