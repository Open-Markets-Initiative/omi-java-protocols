package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Message;

/**
 * Represents the MarketSettlementMessage message from the T24 protocol.
 *
 * <p>
 * ASX Trade24 disseminates settlement prices for all future and option contracts in two instalments, an interim and then a final. When the contract moves to the next trade date, the Future Symbol Directory or Option Symbol Directory message will reflect the final settlement price reported from the previous trade date in the prior day settlement field.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketSettlementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Settlement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #contractNumber()} starts, from the message's start.
     */
    public static final int CONTRACT_NUMBER_OFFSET = 6;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 10;

    /**
     * The decimal places of {@link #settlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_PRICE_DECIMALS = 2;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 14;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketSettlementMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date of event as applicable, if Event Code is “P” or “R”, applies to all active trade dates.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Contract Number Field Element Identifier
     *
     * @return the value
     */
    public long contractNumber() {
        return Codec.getIntBE(buffer, offset + CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Settlement Price as indicated by Settlement Type.
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_PRICE_DECIMALS
     */
    public int settlementPrice() {
        return Codec.getIntBE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * Implied 3 decimal volatility for an option, i.e. 12345 is 12.345%.
     *
     * @return the value
     */
    public long volatility() {
        return Codec.getIntBE(buffer, offset + VOLATILITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Settlement Type.
     *
     * @return the character
     */
    public char settlementType() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", contractNumber=").append(contractNumber());
        builder.append(", settlementPrice=").append(settlementPrice());
        builder.append(", volatility=").append(volatility());
        builder.append(", settlementType=").append(settlementType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
