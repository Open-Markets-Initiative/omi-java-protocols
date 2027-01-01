package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Message;

/**
 * Represents the InstrumentRefMessage message from the MarketDataApi protocol.
 *
 * <p>
 * InstrumentRefMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentRefMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Ref Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #currentFunding()} starts, from the message's start.
     */
    public static final int CURRENT_FUNDING_OFFSET = 8;

    /**
     * Where {@link #funding8H()} starts, from the message's start.
     */
    public static final int FUNDING_8H_OFFSET = 16;

    /**
     * Where {@link #estimatedDeliveryPrice()} starts, from the message's start.
     */
    public static final int ESTIMATED_DELIVERY_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #estimatedDeliveryPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ESTIMATED_DELIVERY_PRICE_DECIMALS = 9;

    /**
     * Where {@link #deliveryPrice()} starts, from the message's start.
     */
    public static final int DELIVERY_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #deliveryPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DELIVERY_PRICE_DECIMALS = 9;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #settlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 48;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentRefMessage() {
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
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * currentFunding
     *
     * @return the value
     */
    public double currentFunding() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + CURRENT_FUNDING_OFFSET));
    }

    /**
     * funding8h
     *
     * @return the value
     */
    public double funding8H() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + FUNDING_8H_OFFSET));
    }

    /**
     * estimatedDeliveryPrice
     *
     * @return the raw integer, the value times ten to the power of ESTIMATED_DELIVERY_PRICE_DECIMALS
     */
    public long estimatedDeliveryPrice() {
        return Codec.getLongLE(buffer, offset + ESTIMATED_DELIVERY_PRICE_OFFSET);
    }

    /**
     * deliveryPrice
     *
     * @return the raw integer, the value times ten to the power of DELIVERY_PRICE_DECIMALS
     */
    public long deliveryPrice() {
        return Codec.getLongLE(buffer, offset + DELIVERY_PRICE_OFFSET);
    }

    /**
     * settlementPrice
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_PRICE_DECIMALS
     */
    public long settlementPrice() {
        return Codec.getLongLE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * openInterest
     *
     * @return the value
     */
    public double openInterest() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + OPEN_INTEREST_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", currentFunding=").append(currentFunding());
        builder.append(", funding8H=").append(funding8H());
        builder.append(", estimatedDeliveryPrice=").append(estimatedDeliveryPrice());
        builder.append(", deliveryPrice=").append(deliveryPrice());
        builder.append(", settlementPrice=").append(settlementPrice());
        builder.append(", openInterest=").append(openInterest());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
