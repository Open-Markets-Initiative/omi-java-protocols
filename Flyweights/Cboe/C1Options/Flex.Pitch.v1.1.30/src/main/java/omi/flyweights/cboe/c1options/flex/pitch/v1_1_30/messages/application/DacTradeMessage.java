package omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application;

import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Codec;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Flyweight;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Message;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.TextView;

/**
 * Represents the DacTradeMessage message from the Flex protocol.
 *
 * <p>
 * The DAC Trade message provides information about executions of Delta Adjusted at Close (DAC) FLEX orders on the Cboe Options trading floor.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DacTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dac Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #sideIndicator()} starts, from the message's start.
     */
    public static final int SIDE_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #quantityLong()} starts, from the message's start.
     */
    public static final int QUANTITY_LONG_OFFSET = 13;

    /**
     * Where {@link #flexInstrumentId()} starts, from the message's start.
     */
    public static final int FLEX_INSTRUMENT_ID_OFFSET = 17;

    /**
     * Where {@link #signedPriceLong()} starts, from the message's start.
     */
    public static final int SIGNED_PRICE_LONG_OFFSET = 23;

    /**
     * The decimal places of {@link #signedPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int SIGNED_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 31;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 39;

    /**
     * Where {@link #dacReferencePrice()} starts, from the message's start.
     */
    public static final int DAC_REFERENCE_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #dacReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DAC_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #dacClosingPrice()} starts, from the message's start.
     */
    public static final int DAC_CLOSING_PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #dacClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DAC_CLOSING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #dacDeltaValue()} starts, from the message's start.
     */
    public static final int DAC_DELTA_VALUE_OFFSET = 56;

    private final TextView flexInstrumentIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DacTradeMessage() {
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
     * Order ID of the executed order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Always "B"
     *
     * @return the character
     */
    public char sideIndicator() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Instrument quantity.
     *
     * @return the value
     */
    public long quantityLong() {
        return Codec.getIntLE(buffer, offset + QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * FLEX Instrument ID right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView flexInstrumentId() {
        return flexInstrumentIdView.wrap(buffer, offset + FLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * FLEX Instrument ID right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long flexInstrumentIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + FLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Auction price. Price will be zero for Auction Type = B and F. Price will be included for Auction Type = S.
     *
     * @return the raw integer, the value times ten to the power of SIGNED_PRICE_LONG_DECIMALS
     */
    public long signedPriceLong() {
        return Codec.getLongLE(buffer, offset + SIGNED_PRICE_LONG_OFFSET);
    }

    /**
     * Day specific identifier assigned to this execution
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Options Trade Condition code
     *
     * @return the character
     */
    public char tradeCondition() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Value used as the initial reference price for a delta adjust at close auction.
     *
     * @return the raw integer, the value times ten to the power of DAC_REFERENCE_PRICE_DECIMALS
     */
    public long dacReferencePrice() {
        return Codec.getLongLE(buffer, offset + DAC_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Price used as the closing price for DAC trade repricing. $0 unless repricing a DAC trade after the close.
     *
     * @return the raw integer, the value times ten to the power of DAC_CLOSING_PRICE_DECIMALS
     */
    public long dacClosingPrice() {
        return Codec.getLongLE(buffer, offset + DAC_CLOSING_PRICE_OFFSET);
    }

    /**
     * The delta value applied to this DAC trade (within the range -1.0000 through 1.0000; 0 if a complex instrument).
     *
     * @return the value
     */
    public short dacDeltaValue() {
        return Codec.getShortLE(buffer, offset + DAC_DELTA_VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", sideIndicator=").append(sideIndicator());
        builder.append(", quantityLong=").append(quantityLong());
        builder.append(", flexInstrumentId=").append(flexInstrumentId());
        builder.append(", signedPriceLong=").append(signedPriceLong());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", tradeCondition=").append(tradeCondition());
        builder.append(", dacReferencePrice=").append(dacReferencePrice());
        builder.append(", dacClosingPrice=").append(dacClosingPrice());
        builder.append(", dacDeltaValue=").append(dacDeltaValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
