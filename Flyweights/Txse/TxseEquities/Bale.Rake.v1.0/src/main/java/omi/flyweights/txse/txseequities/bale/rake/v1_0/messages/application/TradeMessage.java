package omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.bale.rake.v1_0.enums.TradeThroughExemptionReason;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Message;

/**
 * Represents the TradeMessage message from the Bale protocol.
 *
 * <p>
 * An execution report for a single fill event in the order book. Quantity is the number of shares in this execution. An aggressive order that sweeps multiple resting orders produces one Trade per resting order filled.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 10;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #qty()} starts, from the message's start.
     */
    public static final int QTY_OFFSET = 18;

    /**
     * Where {@link #tradeThroughExemptionReason()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPTION_REASON_OFFSET = 22;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Transaction time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Symbol identifier
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Execution price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Execution quantity
     *
     * @return the value
     */
    public int qty() {
        return Codec.getIntLE(buffer, offset + QTY_OFFSET);
    }

    /**
     * Whether this trade is exempt from Reg NMS Rule 611 trade-through protection (CTA/UTP sale condition category/level 2).
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughExemptionReasonRaw()}
     */
    public TradeThroughExemptionReason tradeThroughExemptionReason() {
        return TradeThroughExemptionReason.get(tradeThroughExemptionReasonRaw());
    }

    /**
     * Whether this trade is exempt from Reg NMS Rule 611 trade-through protection (CTA/UTP sale condition category/level 2).
     *
     * @return the value as it was sent
     */
    public byte tradeThroughExemptionReasonRaw() {
        return buffer.getByte(offset + TRADE_THROUGH_EXEMPTION_REASON_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", price=").append(price());
        builder.append(", qty=").append(qty());
        TradeThroughExemptionReason tradeThroughExemptionReason = tradeThroughExemptionReason();
        if (tradeThroughExemptionReason == null) {
            builder.append(", tradeThroughExemptionReason=").append(tradeThroughExemptionReasonRaw());
        }
        else {
            builder.append(", tradeThroughExemptionReason=").append(tradeThroughExemptionReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
