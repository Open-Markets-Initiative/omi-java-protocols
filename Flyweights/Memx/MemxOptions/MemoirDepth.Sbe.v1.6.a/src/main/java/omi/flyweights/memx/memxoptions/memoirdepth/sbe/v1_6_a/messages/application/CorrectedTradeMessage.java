package omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application;

import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.Codec;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.Message;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.TextView;

/**
 * Represents the CorrectedTradeMessage message from the MemoirDepth protocol.
 *
 * <p>
 * CorrectedTradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CorrectedTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Corrected Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #originalQuantity()} starts, from the message's start.
     */
    public static final int ORIGINAL_QUANTITY_OFFSET = 24;

    /**
     * Where {@link #originalPrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #originalPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_PRICE_DECIMALS = 8;

    /**
     * Where {@link #correctedQuantity()} starts, from the message's start.
     */
    public static final int CORRECTED_QUANTITY_OFFSET = 36;

    /**
     * Where {@link #correctedPrice()} starts, from the message's start.
     */
    public static final int CORRECTED_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #correctedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_PRICE_DECIMALS = 8;

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CorrectedTradeMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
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
     * TradeID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * OriginalQuantity
     *
     * @return the value
     */
    public long originalQuantity() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * OriginalPrice
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_PRICE_DECIMALS
     */
    public long originalPrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_PRICE_OFFSET);
    }

    /**
     * CorrectedQuantity
     *
     * @return the value
     */
    public long correctedQuantity() {
        return Codec.getIntBE(buffer, offset + CORRECTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CorrectedPrice
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_PRICE_DECIMALS
     */
    public long correctedPrice() {
        return Codec.getLongBE(buffer, offset + CORRECTED_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", originalQuantity=").append(originalQuantity());
        builder.append(", originalPrice=").append(Long.toUnsignedString(originalPrice()));
        builder.append(", correctedQuantity=").append(correctedQuantity());
        builder.append(", correctedPrice=").append(Long.toUnsignedString(correctedPrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
