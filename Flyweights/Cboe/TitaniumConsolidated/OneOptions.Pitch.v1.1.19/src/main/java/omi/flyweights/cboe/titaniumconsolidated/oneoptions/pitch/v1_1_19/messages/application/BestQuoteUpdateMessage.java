package omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.enums.SideIndicator;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.TextView;

/**
 * Represents the BestQuoteUpdateMessage message from the OneOptions protocol.
 *
 * <p>
 * The Best Quote Update message is used to update one side of the Cboe consolidated quote information for a symbol. Since the message only updates one side of the quote, the previous value for the other side of the quote remains in effect. This message does not affect the executed volume of the symbol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestQuoteUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Quote Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #lastUpdateTimestamp()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #sideIndicator()} starts, from the message's start.
     */
    public static final int SIDE_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #consolidatedBestQuotePrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_BEST_QUOTE_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #consolidatedBestQuotePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_BEST_QUOTE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #consolidatedQuoteQuantity()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_QUOTE_QUANTITY_OFFSET = 25;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestQuoteUpdateMessage() {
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
     * Side indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #sideIndicatorRaw()}
     */
    public SideIndicator sideIndicator() {
        return SideIndicator.get(sideIndicatorRaw());
    }

    /**
     * Side indicator.
     *
     * @return the value as it was sent
     */
    public char sideIndicatorRaw() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Titanium Options best price.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_BEST_QUOTE_PRICE_DECIMALS
     */
    public long consolidatedBestQuotePrice() {
        return Codec.getLongLE(buffer, offset + CONSOLIDATED_BEST_QUOTE_PRICE_OFFSET);
    }

    /**
     * Titanium Options number of shares available for this symbol.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long consolidatedQuoteQuantity() {
        return Codec.getLongLE(buffer, offset + CONSOLIDATED_QUOTE_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUpdateTimestamp=").append(Long.toUnsignedString(lastUpdateTimestamp()));
        builder.append(", symbol=").append(symbol());
        SideIndicator sideIndicator = sideIndicator();
        if (sideIndicator == null) {
            builder.append(", sideIndicator=").append(sideIndicatorRaw());
        }
        else {
            builder.append(", sideIndicator=").append(sideIndicator.name());
        }
        builder.append(", consolidatedBestQuotePrice=").append(Long.toUnsignedString(consolidatedBestQuotePrice()));
        builder.append(", consolidatedQuoteQuantity=").append(Long.toUnsignedString(consolidatedQuoteQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
