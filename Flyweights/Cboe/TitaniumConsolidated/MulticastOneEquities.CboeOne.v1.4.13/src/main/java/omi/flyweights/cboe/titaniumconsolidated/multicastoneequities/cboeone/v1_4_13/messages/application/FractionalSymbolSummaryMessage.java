package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.TextView;

/**
 * Represents the FractionalSymbolSummaryMessage message from the MulticastOneEquities protocol.
 *
 * <p>
 * The Fractional Symbol Summary message delivers the Cboe consolidated best bid/offer and total executed volume across all applicable Cboe One US and Cboe One Canada books.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalSymbolSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Symbol Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #lastUpdateTimestamp()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 8;

    /**
     * Where {@link #cboeCumulativeExecutedVolume()} starts, from the message's start.
     */
    public static final int CBOE_CUMULATIVE_EXECUTED_VOLUME_OFFSET = 16;

    /**
     * Where {@link #consolidatedBestBidPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_BEST_BID_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #consolidatedBestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_BEST_BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #consolidatedBestBidQuantity()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_BEST_BID_QUANTITY_OFFSET = 32;

    /**
     * Where {@link #consolidatedBestAskPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_BEST_ASK_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #consolidatedBestAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_BEST_ASK_PRICE_DECIMALS = 4;

    /**
     * Where {@link #consolidatedBestAskQuantity()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_BEST_ASK_QUANTITY_OFFSET = 48;

    /**
     * Where {@link #nationalCumulativeVolume()} starts, from the message's start.
     */
    public static final int NATIONAL_CUMULATIVE_VOLUME_OFFSET = 56;

    /**
     * The decimal places of {@link #nationalCumulativeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int NATIONAL_CUMULATIVE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #fractionalSymbolSummaryFlags()} starts, from the message's start.
     */
    public static final int FRACTIONAL_SYMBOL_SUMMARY_FLAGS_OFFSET = 64;

    private final TextView symbolShortView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalSymbolSummaryMessage() {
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
     * Timestamp of the last matching engine message that updated the quote information for this symbol in the Cboe One server's cache. Encoded as the number of nanoseconds since midnight.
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
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Cumulative number of shares traded today across all applicable Cboe books.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long cboeCumulativeExecutedVolume() {
        return Codec.getLongLE(buffer, offset + CBOE_CUMULATIVE_EXECUTED_VOLUME_OFFSET);
    }

    /**
     * Titanium Equities best bid price.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_BEST_BID_PRICE_DECIMALS
     */
    public long consolidatedBestBidPrice() {
        return Codec.getLongLE(buffer, offset + CONSOLIDATED_BEST_BID_PRICE_OFFSET);
    }

    /**
     * Titanium Equities number of buy-side shares available for this symbol.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long consolidatedBestBidQuantity() {
        return Codec.getLongLE(buffer, offset + CONSOLIDATED_BEST_BID_QUANTITY_OFFSET);
    }

    /**
     * Titanium Equities best ask price.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_BEST_ASK_PRICE_DECIMALS
     */
    public long consolidatedBestAskPrice() {
        return Codec.getLongLE(buffer, offset + CONSOLIDATED_BEST_ASK_PRICE_OFFSET);
    }

    /**
     * Titanium Equities number of sell-side shares available for this symbol.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long consolidatedBestAskQuantity() {
        return Codec.getLongLE(buffer, offset + CONSOLIDATED_BEST_ASK_QUANTITY_OFFSET);
    }

    /**
     * In the US, cumulative number of shares traded today as reported to the CTA and UTP SIPs.
     *
     * @return the raw integer, the value times ten to the power of NATIONAL_CUMULATIVE_VOLUME_DECIMALS
     */
    public long nationalCumulativeVolume() {
        return Codec.getLongLE(buffer, offset + NATIONAL_CUMULATIVE_VOLUME_OFFSET);
    }

    /**
     * Fractional Symbol Summary Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte fractionalSymbolSummaryFlags() {
        return buffer.getByte(offset + FRACTIONAL_SYMBOL_SUMMARY_FLAGS_OFFSET);
    }

    /**
     * National Volume Status
     *
     * @return bit 0 of {@link #fractionalSymbolSummaryFlags()}
     */
    public boolean fractionalSymbolSummaryFlagsNationalVolumeStatus() {
        return (fractionalSymbolSummaryFlags() & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 1 through 7 of {@link #fractionalSymbolSummaryFlags()}
     */
    public int fractionalSymbolSummaryFlagsUnused() {
        return (int) ((fractionalSymbolSummaryFlags() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUpdateTimestamp=").append(Long.toUnsignedString(lastUpdateTimestamp()));
        builder.append(", symbolShort=").append(symbolShort());
        builder.append(", cboeCumulativeExecutedVolume=").append(Long.toUnsignedString(cboeCumulativeExecutedVolume()));
        builder.append(", consolidatedBestBidPrice=").append(Long.toUnsignedString(consolidatedBestBidPrice()));
        builder.append(", consolidatedBestBidQuantity=").append(Long.toUnsignedString(consolidatedBestBidQuantity()));
        builder.append(", consolidatedBestAskPrice=").append(Long.toUnsignedString(consolidatedBestAskPrice()));
        builder.append(", consolidatedBestAskQuantity=").append(Long.toUnsignedString(consolidatedBestAskQuantity()));
        builder.append(", nationalCumulativeVolume=").append(Long.toUnsignedString(nationalCumulativeVolume()));
        builder.append(", fractionalSymbolSummaryFlags=").append(fractionalSymbolSummaryFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
