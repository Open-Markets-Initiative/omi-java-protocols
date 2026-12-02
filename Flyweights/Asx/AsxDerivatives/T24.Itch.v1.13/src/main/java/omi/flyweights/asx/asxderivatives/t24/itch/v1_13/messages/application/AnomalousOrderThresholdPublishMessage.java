package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Message;

/**
 * Represents the AnomalousOrderThresholdPublishMessage message from the T24 protocol.
 *
 * <p>
 * ASX Trade24 reports this message to inform the market of setting, zeroing or adjusting the Extreme Trade Range price (ETR), the Anomalous Order Threshold price (AOT) and the associated ranges for a contract that requires Market Integrity Rules enforcement.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AnomalousOrderThresholdPublishMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Anomalous Order Threshold Publish Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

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
     * Where {@link #aotPrice()} starts, from the message's start.
     */
    public static final int AOT_PRICE_OFFSET = 10;

    /**
     * The decimal places of {@link #aotPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AOT_PRICE_DECIMALS = 2;

    /**
     * Where {@link #aotUpperPrice()} starts, from the message's start.
     */
    public static final int AOT_UPPER_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #aotUpperPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AOT_UPPER_PRICE_DECIMALS = 2;

    /**
     * Where {@link #aotLowerPrice()} starts, from the message's start.
     */
    public static final int AOT_LOWER_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #aotLowerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AOT_LOWER_PRICE_DECIMALS = 2;

    /**
     * Where {@link #etrPrice()} starts, from the message's start.
     */
    public static final int ETR_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #etrPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ETR_PRICE_DECIMALS = 2;

    /**
     * Where {@link #etrUpperPrice()} starts, from the message's start.
     */
    public static final int ETR_UPPER_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #etrUpperPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ETR_UPPER_PRICE_DECIMALS = 2;

    /**
     * Where {@link #etrLowerPrice()} starts, from the message's start.
     */
    public static final int ETR_LOWER_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #etrLowerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ETR_LOWER_PRICE_DECIMALS = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AnomalousOrderThresholdPublishMessage() {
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
     * Anomalous Order Threshold price (AOT).
     *
     * @return the raw integer, the value times ten to the power of AOT_PRICE_DECIMALS
     */
    public int aotPrice() {
        return Codec.getIntBE(buffer, offset + AOT_PRICE_OFFSET);
    }

    /**
     * Upper range of the AOT.
     *
     * @return the raw integer, the value times ten to the power of AOT_UPPER_PRICE_DECIMALS
     */
    public int aotUpperPrice() {
        return Codec.getIntBE(buffer, offset + AOT_UPPER_PRICE_OFFSET);
    }

    /**
     * Lower range of the AOT.
     *
     * @return the raw integer, the value times ten to the power of AOT_LOWER_PRICE_DECIMALS
     */
    public int aotLowerPrice() {
        return Codec.getIntBE(buffer, offset + AOT_LOWER_PRICE_OFFSET);
    }

    /**
     * Extreme Trade Range price (ETR); if zero, MIR is not enforced.
     *
     * @return the raw integer, the value times ten to the power of ETR_PRICE_DECIMALS
     */
    public int etrPrice() {
        return Codec.getIntBE(buffer, offset + ETR_PRICE_OFFSET);
    }

    /**
     * Upper range of the ETR.
     *
     * @return the raw integer, the value times ten to the power of ETR_UPPER_PRICE_DECIMALS
     */
    public int etrUpperPrice() {
        return Codec.getIntBE(buffer, offset + ETR_UPPER_PRICE_OFFSET);
    }

    /**
     * Lower range of the ETR.
     *
     * @return the raw integer, the value times ten to the power of ETR_LOWER_PRICE_DECIMALS
     */
    public int etrLowerPrice() {
        return Codec.getIntBE(buffer, offset + ETR_LOWER_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", contractNumber=").append(contractNumber());
        builder.append(", aotPrice=").append(aotPrice());
        builder.append(", aotUpperPrice=").append(aotUpperPrice());
        builder.append(", aotLowerPrice=").append(aotLowerPrice());
        builder.append(", etrPrice=").append(etrPrice());
        builder.append(", etrUpperPrice=").append(etrUpperPrice());
        builder.append(", etrLowerPrice=").append(etrLowerPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
