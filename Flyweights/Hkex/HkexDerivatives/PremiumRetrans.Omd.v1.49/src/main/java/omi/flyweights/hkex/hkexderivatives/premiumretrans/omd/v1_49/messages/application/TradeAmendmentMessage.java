package omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v1_49.messages.application;

import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v1_49.enums.TradeState;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v1_49.types.Codec;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v1_49.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v1_49.types.Message;

/**
 * Represents the TradeAmendmentMessage message from the PremiumRetrans protocol.
 *
 * <p>
 * Represents a trade amendment or cancellation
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
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 0;

    /**
     * Where {@link #comboGroupId()} starts, from the message's start.
     */
    public static final int COMBO_GROUP_ID_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 16;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 24;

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
     * Unique trade identification
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Used to group combo and
     *
     * @return the value
     */
    public long comboGroupId() {
        return Codec.getIntLE(buffer, offset + COMBO_GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Traded Price
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Shows the quantity available at Calculated Opening Price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Date and time of the last
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTime() {
        return Codec.getLongLE(buffer, offset + TRADE_TIME_OFFSET);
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
        builder.append("tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", comboGroupId=").append(comboGroupId());
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", tradeTime=").append(tradeTime());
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
