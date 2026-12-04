package omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application;

import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums.TradeCondition;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Message;

/**
 * Represents the LastSaleMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate Trades that are resulting from executions on Sapphire during the current trading session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LastSaleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Last Sale Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 4;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 8;

    /**
     * Where {@link #correctionNumber()} starts, from the message's start.
     */
    public static final int CORRECTION_NUMBER_OFFSET = 12;

    /**
     * Where {@link #referenceTradeId()} starts, from the message's start.
     */
    public static final int REFERENCE_TRADE_ID_OFFSET = 13;

    /**
     * Where {@link #referenceCorrectionNumber()} starts, from the message's start.
     */
    public static final int REFERENCE_CORRECTION_NUMBER_OFFSET = 17;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #tradeSize()} starts, from the message's start.
     */
    public static final int TRADE_SIZE_OFFSET = 22;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LastSaleMessage() {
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
     * Time at which this product is added/updated on Sapphire system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sapphire Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique Trade ID assigned to every Trade.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade correction number. 0 for New trades. Greater than or equal to 0 for trades resulting from corrections/adjustments.
     *
     * @return the value
     */
    public short correctionNumber() {
        return (short) (buffer.getByte(offset + CORRECTION_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * 0 (zero) if new trade. Trade ID of the original trade if this trade originated as a correction of the original trade.
     *
     * @return the value
     */
    public long referenceTradeId() {
        return Codec.getIntLE(buffer, offset + REFERENCE_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Correction Number of the trade that was just corrected/adjusted. 0 for new trades.
     *
     * @return the value
     */
    public short referenceCorrectionNumber() {
        return (short) (buffer.getByte(offset + REFERENCE_CORRECTION_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Price at which this product traded
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getIntLE(buffer, offset + TRADE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of contracts executed in this trade
     *
     * @return the value
     */
    public long tradeSize() {
        return Codec.getIntLE(buffer, offset + TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Condition Values. Please refer to Appendix A.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * Trade Condition Values. Please refer to Appendix A.
     *
     * @return the value as it was sent
     */
    public char tradeConditionRaw() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", productId=").append(productId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", correctionNumber=").append(correctionNumber());
        builder.append(", referenceTradeId=").append(referenceTradeId());
        builder.append(", referenceCorrectionNumber=").append(referenceCorrectionNumber());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", tradeSize=").append(tradeSize());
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
