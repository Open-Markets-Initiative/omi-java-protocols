package omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.AlgorithmicTradeIndicator;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.HhiIndicator;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.OrdType;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.Side;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Message;

/**
 * Represents the PartialOrderExecution message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PartialOrderExecution extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Partial Order Execution";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 0;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 1;

    /**
     * Where {@link #algorithmicTradeIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_INDICATOR_OFFSET = 2;

    /**
     * Where {@link #hhiIndicator()} starts, from the message's start.
     */
    public static final int HHI_INDICATOR_OFFSET = 3;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #trdRegTsTimePriority()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_PRIORITY_OFFSET = 16;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 32;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 40;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PartialOrderExecution() {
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
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     */
    public short ordTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Algorithmic Trade Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicTradeIndicatorRaw()}
     */
    public AlgorithmicTradeIndicator algorithmicTradeIndicator() {
        return AlgorithmicTradeIndicator.get(algorithmicTradeIndicatorRaw());
    }

    /**
     * Algorithmic Trade Indicator
     *
     * @return the value as it was sent
     */
    public short algorithmicTradeIndicatorRaw() {
        return (short) (buffer.getByte(offset + ALGORITHMIC_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Hhi Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #hhiIndicatorRaw()}
     */
    public HhiIndicator hhiIndicator() {
        return HhiIndicator.get(hhiIndicatorRaw());
    }

    /**
     * Hhi Indicator
     *
     * @return the value as it was sent
     */
    public byte hhiIndicatorRaw() {
        return buffer.getByte(offset + HHI_INDICATOR_OFFSET);
    }

    /**
     * Trd Match Id
     *
     * @return the value
     */
    public long trdMatchId() {
        return Codec.getIntLE(buffer, offset + TRD_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Trd Reg Ts Time Priority
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimePriority() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_PRIORITY_OFFSET);
    }

    /**
     * Unique instrument identifier
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Total executed matched quantity of this match event
     *
     * @return the raw integer, the value times ten to the power of LAST_QTY_DECIMALS
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        Side side = side();
        if (side == null) {
            builder.append("side=").append(sideRaw());
        }
        else {
            builder.append("side=").append(side.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        AlgorithmicTradeIndicator algorithmicTradeIndicator = algorithmicTradeIndicator();
        if (algorithmicTradeIndicator == null) {
            builder.append(", algorithmicTradeIndicator=").append(algorithmicTradeIndicatorRaw());
        }
        else {
            builder.append(", algorithmicTradeIndicator=").append(algorithmicTradeIndicator.name());
        }
        HhiIndicator hhiIndicator = hhiIndicator();
        if (hhiIndicator == null) {
            builder.append(", hhiIndicator=").append(hhiIndicatorRaw());
        }
        else {
            builder.append(", hhiIndicator=").append(hhiIndicator.name());
        }
        builder.append(", trdMatchId=").append(trdMatchId());
        builder.append(", price=").append(price());
        builder.append(", trdRegTsTimePriority=").append(trdRegTsTimePriority());
        builder.append(", securityId=").append(securityId());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", lastPx=").append(lastPx());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
