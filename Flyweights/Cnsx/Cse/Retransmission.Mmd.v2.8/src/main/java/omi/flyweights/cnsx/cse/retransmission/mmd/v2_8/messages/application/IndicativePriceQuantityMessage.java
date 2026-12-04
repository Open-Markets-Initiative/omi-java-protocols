package omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application;

import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Codec;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Flyweight;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Message;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.TextView;

/**
 * Represents the IndicativePriceQuantityMessage message from the Retransmission protocol.
 *
 * <p>
 * The theoretical opening price and matchable quantity for a symbol during an auction.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndicativePriceQuantityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Indicative Price Quantity Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #theoreticalOpeningQuantity()} starts, from the message's start.
     */
    public static final int THEORETICAL_OPENING_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 12;

    /**
     * Where {@link #theoreticalOpeningPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_OPENING_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #theoreticalOpeningPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THEORETICAL_OPENING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #exchangeTimestamp()} starts, from the message's start.
     */
    public static final int EXCHANGE_TIMESTAMP_OFFSET = 28;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndicativePriceQuantityMessage() {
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
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity eligible to be matched at the current Theoretical Opening Price.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long theoreticalOpeningQuantity() {
        return Codec.getLongBE(buffer, offset + THEORETICAL_OPENING_QUANTITY_OFFSET);
    }

    /**
     * Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Current opening price for this symbol.
     *
     * @return the raw integer, the value times ten to the power of THEORETICAL_OPENING_PRICE_DECIMALS
     */
    public long theoreticalOpeningPrice() {
        return Codec.getIntBE(buffer, offset + THEORETICAL_OPENING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long exchangeTimestamp() {
        return Codec.getLongBE(buffer, offset + EXCHANGE_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", theoreticalOpeningQuantity=").append(Long.toUnsignedString(theoreticalOpeningQuantity()));
        builder.append(", symbol=").append(symbol());
        builder.append(", theoreticalOpeningPrice=").append(theoreticalOpeningPrice());
        builder.append(", exchangeTimestamp=").append(Long.toUnsignedString(exchangeTimestamp()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
