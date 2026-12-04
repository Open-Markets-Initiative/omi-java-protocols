package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums.ModFlag;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Message;

/**
 * Represents the ModifyOrderMessage message from the MarketData protocol.
 *
 * <p>
 * ModifyOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #contracts()} starts, from the message's start.
     */
    public static final int CONTRACTS_OFFSET = 28;

    /**
     * Where {@link #modFlag()} starts, from the message's start.
     */
    public static final int MOD_FLAG_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderMessage() {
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
     * time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long time() {
        return Codec.getLongLE(buffer, offset + TIME_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * orderId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * contracts
     *
     * @return the value
     */
    public long contracts() {
        return Codec.getIntLE(buffer, offset + CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * modFlag
     *
     * @return the value, or null when the protocol declares none for {@link #modFlagRaw()}
     */
    public ModFlag modFlag() {
        return ModFlag.get(modFlagRaw());
    }

    /**
     * modFlag
     *
     * @return the value as it was sent
     */
    public byte modFlagRaw() {
        return buffer.getByte(offset + MOD_FLAG_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(price());
        builder.append(", contracts=").append(contracts());
        ModFlag modFlag = modFlag();
        if (modFlag == null) {
            builder.append(", modFlag=").append(modFlagRaw());
        }
        else {
            builder.append(", modFlag=").append(modFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
