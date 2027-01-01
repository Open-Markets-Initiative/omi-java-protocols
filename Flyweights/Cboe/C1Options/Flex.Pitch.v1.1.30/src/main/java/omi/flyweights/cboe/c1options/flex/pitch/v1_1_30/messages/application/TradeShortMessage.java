package omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application;

import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Codec;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Flyweight;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Message;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.TextView;

/**
 * Represents the TradeShortMessage message from the Flex protocol.
 *
 * <p>
 * The Trade (short) message provides information about executions of FLEX orders on the Cboe Options trading floor.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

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
     * Where {@link #quantityShort()} starts, from the message's start.
     */
    public static final int QUANTITY_SHORT_OFFSET = 13;

    /**
     * Where {@link #flexInstrumentId()} starts, from the message's start.
     */
    public static final int FLEX_INSTRUMENT_ID_OFFSET = 15;

    /**
     * Where {@link #signedPriceShort()} starts, from the message's start.
     */
    public static final int SIGNED_PRICE_SHORT_OFFSET = 21;

    /**
     * The decimal places of {@link #signedPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int SIGNED_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 23;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 31;

    private final TextView flexInstrumentIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeShortMessage() {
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
     * Instrument quantity traded
     *
     * @return the value
     */
    public int quantityShort() {
        return Codec.getShortLE(buffer, offset + QUANTITY_SHORT_OFFSET) & 0xFFFF;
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
     * Trade price. If instrument trades in percentage terms, then this represents the traded percentage with two implied decimals.
     *
     * @return the raw integer, the value times ten to the power of SIGNED_PRICE_SHORT_DECIMALS
     */
    public short signedPriceShort() {
        return Codec.getShortLE(buffer, offset + SIGNED_PRICE_SHORT_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", sideIndicator=").append(sideIndicator());
        builder.append(", quantityShort=").append(quantityShort());
        builder.append(", flexInstrumentId=").append(flexInstrumentId());
        builder.append(", signedPriceShort=").append(signedPriceShort());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", tradeCondition=").append(tradeCondition());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
