package omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.messages.application;

import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.enums.TradeCondition;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.Codec;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.Message;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.TextView;

/**
 * Represents the TopTradeMessage message from the ComplexTop protocol.
 *
 * <p>
 * The TOP Trade message provides information about executions of complex orders. TOP Trade messages are necessary to calculate Cboe execution-based data. TOP Trade messages do not alter the complex book. One or more Single Side Update Expanded or Two Side Update Expanded messages will follow a TOP Trade message to reflect the updated complex book. The TOP Trade message sends the trade price, trade quantity, and trade condition of a trade as well as the cumulative volume for the business day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #complexInstrumentIdShort()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_SHORT_OFFSET = 4;

    /**
     * Where {@link #quantityLong()} starts, from the message's start.
     */
    public static final int QUANTITY_LONG_OFFSET = 10;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 14;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 22;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 30;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 34;

    private final TextView complexInstrumentIdShortView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopTradeMessage() {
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
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentIdShort() {
        return complexInstrumentIdShortView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_SHORT_OFFSET);
    }

    /**
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentIdShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + COMPLEX_INSTRUMENT_ID_SHORT_OFFSET);
    }

    /**
     * Total number of contracts on the inside book (customer and non-customer). A zero value denotes there is no Bid/Ask.
     *
     * @return the value
     */
    public long quantityLong() {
        return Codec.getIntLE(buffer, offset + QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price (may be a zero or negative price for some instruments).
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * Cboe generated day-unique execution identifier of this trade. Execution Id is also referenced in the Trade Break message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Total quantity traded on the current business day (may decrease if the Trade Condition field indicates a cancelled trade).
     *
     * @return the value
     */
    public long totalVolume() {
        return Codec.getIntLE(buffer, offset + TOTAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * See Options Trade Condition Codes for details.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * See Options Trade Condition Codes for details.
     *
     * @return the value as it was sent
     */
    public char tradeConditionRaw() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentIdShort=").append(complexInstrumentIdShort());
        builder.append(", quantityLong=").append(quantityLong());
        builder.append(", priceLong=").append(priceLong());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", totalVolume=").append(totalVolume());
        TradeCondition tradeCondition = tradeCondition();
        if (tradeCondition == null) {
            builder.append(", tradeCondition=").append(tradeConditionRaw());
        }
        else {
            builder.append(", tradeCondition=").append(tradeCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
