package omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v2_4.enums.TradeState;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v2_4.types.Message;

/**
 * Represents the TradeAmendmentMessage message from the PremiumRetrans protocol.
 *
 * <p>
 * Represents a trade amendment or cancellation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeAmendmentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Amendment Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 20;

    /**
     * Where {@link #amendmentExecutionTime()} starts, from the message's start.
     */
    public static final int AMENDMENT_EXECUTION_TIME_OFFSET = 24;

    /**
     * Where {@link #tradeState()} starts, from the message's start.
     */
    public static final int TRADE_STATE_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeAmendmentMessage() {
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
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique trade identification.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Traded Price. Decimal places determined from Class Definition field DecimalInPrice. Null means N/A.
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The quantity being matched in this execution.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Date and time of the trade amendment execution. UTC nanoseconds since 1970-01-01 00:00:00 GMT, precision to nearest microsecond.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long amendmentExecutionTime() {
        return Codec.getLongLE(buffer, offset + AMENDMENT_EXECUTION_TIME_OFFSET);
    }

    /**
     * Trade State
     *
     * @return the value, or null when the protocol declares none for {@link #tradeStateRaw()}
     */
    public TradeState tradeState() {
        return TradeState.get(tradeStateRaw());
    }

    /**
     * Trade State
     *
     * @return the value as it was sent
     */
    public short tradeStateRaw() {
        return (short) (buffer.getByte(offset + TRADE_STATE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        builder.append(", amendmentExecutionTime=").append(amendmentExecutionTime());
        TradeState tradeState = tradeState();
        if (tradeState == null) {
            builder.append(", tradeState=").append(tradeStateRaw());
        }
        else {
            builder.append(", tradeState=").append(tradeState.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
