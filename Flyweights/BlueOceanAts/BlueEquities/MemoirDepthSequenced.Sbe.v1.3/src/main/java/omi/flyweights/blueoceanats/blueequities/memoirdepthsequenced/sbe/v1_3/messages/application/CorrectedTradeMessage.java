package omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.messages.application;

import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.types.Message;

/**
 * Represents the CorrectedTradeMessage message from the MemoirDepthSequenced protocol.
 *
 * <p>
 * An operational or regulatory action has corrected an execution without busting it; replace the original volume and price with the corrected values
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
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 10;

    /**
     * Where {@link #originalQuantity()} starts, from the message's start.
     */
    public static final int ORIGINAL_QUANTITY_OFFSET = 18;

    /**
     * Where {@link #originalPrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #originalPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_PRICE_DECIMALS = 6;

    /**
     * Where {@link #correctedQuantity()} starts, from the message's start.
     */
    public static final int CORRECTED_QUANTITY_OFFSET = 30;

    /**
     * Where {@link #correctedPrice()} starts, from the message's start.
     */
    public static final int CORRECTED_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #correctedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_PRICE_DECIMALS = 6;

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
     * The timestamp when the event occurred, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * An instrument code uniquely identifying the security from the Instrument Directory
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * A trading session unique match number of the trade, assigned by the Trade or Order Executed message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * The original quantity of the trade being broken or corrected
     *
     * @return the value
     */
    public long originalQuantity() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The original price of the trade being broken or corrected, a signed mantissa scaled by a constant exponent of -6
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_PRICE_DECIMALS
     */
    public long originalPrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_PRICE_OFFSET);
    }

    /**
     * The corrected quantity of the trade
     *
     * @return the value
     */
    public long correctedQuantity() {
        return Codec.getIntBE(buffer, offset + CORRECTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The new price of the trade, a signed mantissa scaled by a constant exponent of -6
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
        builder.append(", securityId=").append(securityId());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", originalQuantity=").append(originalQuantity());
        builder.append(", originalPrice=").append(originalPrice());
        builder.append(", correctedQuantity=").append(correctedQuantity());
        builder.append(", correctedPrice=").append(correctedPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
