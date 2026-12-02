package omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.messages.application;

import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.Codec;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.Flyweight;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.Message;

/**
 * Represents the StatisticsMessage message from the ChinaConnectRefresh protocol.
 *
 * <p>
 * The Statistics message provides statistics including turnover. Statistics messages for different markets (SSE and SZSE) are sent via different channels.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #sharesTraded()} starts, from the message's start.
     */
    public static final int SHARES_TRADED_OFFSET = 4;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 12;

    /**
     * The decimal places of {@link #turnover()}: its raw integer is the value times ten to this power.
     */
    public static final int TURNOVER_DECIMALS = 3;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 3;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 3;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 3;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #openingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_DECIMALS = 3;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatisticsMessage() {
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
     * Uniquely identifies a security available for trading. 6 digit security codes with possible values 1 to 999999.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares traded for a security.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sharesTraded() {
        return Codec.getLongLE(buffer, offset + SHARES_TRADED_OFFSET);
    }

    /**
     * Current turnover. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_DECIMALS
     */
    public long turnover() {
        return Codec.getLongLE(buffer, offset + TURNOVER_OFFSET);
    }

    /**
     * Highest trade price currently performed for a security. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS
     */
    public int highPrice() {
        return Codec.getIntLE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * Lowest trade price currently performed for a security. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS
     */
    public int lowPrice() {
        return Codec.getIntLE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * Last trade price for a security. For MarketCode=ASHR this is updated with Close price at Market Close. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public int lastPrice() {
        return Codec.getIntLE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Opening price for a security. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of OPENING_PRICE_DECIMALS
     */
    public int openingPrice() {
        return Codec.getIntLE(buffer, offset + OPENING_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", sharesTraded=").append(Long.toUnsignedString(sharesTraded()));
        builder.append(", turnover=").append(turnover());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", openingPrice=").append(openingPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
