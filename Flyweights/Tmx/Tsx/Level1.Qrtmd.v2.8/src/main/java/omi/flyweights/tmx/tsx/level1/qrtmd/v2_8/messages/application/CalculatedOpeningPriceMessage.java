package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.messages.application;

import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.PriceMarker;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Codec;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Flyweight;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Message;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.TextView;

/**
 * Represents the CalculatedOpeningPriceMessage message from the Level1 protocol.
 *
 * <p>
 * Calculated Opening Price, published continuously from seven in the morning until the Tsx market opens.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CalculatedOpeningPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Calculated Opening Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 59;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #cusip()} starts, from the message's start.
     */
    public static final int CUSIP_OFFSET = 12;

    /**
     * Where {@link #cop()} starts, from the message's start.
     */
    public static final int COP_OFFSET = 24;

    /**
     * The decimal places of {@link #cop()}: its raw integer is the value times ten to this power.
     */
    public static final int COP_DECIMALS = 5;

    /**
     * Where {@link #priceMarker()} starts, from the message's start.
     */
    public static final int PRICE_MARKER_OFFSET = 35;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 36;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView cusipView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CalculatedOpeningPriceMessage() {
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
     * Stock symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Clearing and settlement registration number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + CUSIP_OFFSET);
    }

    /**
     * Calculated and published by the trading engine continuously before the Tsx market opens.
     *
     * @return the raw integer, the value times ten to the power of COP_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long cop() {
        return Codec.getTextDecimal(buffer, offset + COP_OFFSET, 11, 5, false);
    }

    /**
     * Identifies the price type.
     *
     * @return the value, or null when the protocol declares none for {@link #priceMarkerRaw()}
     */
    public PriceMarker priceMarker() {
        return PriceMarker.get(priceMarkerRaw());
    }

    /**
     * Identifies the price type.
     *
     * @return the value as it was sent
     */
    public char priceMarkerRaw() {
        return (char) (buffer.getByte(offset + PRICE_MARKER_OFFSET) & 0xFF);
    }

    /**
     * The time at which the business action occurred.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingSystemTimeStamp() {
        return Codec.getClock(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23, "yyyyooddhhiissfffffffff");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", cusip=").append(cusip());
        builder.append(", cop=");
        Codec.appendText(builder, buffer, offset + COP_OFFSET, 11);
        PriceMarker priceMarker = priceMarker();
        if (priceMarker == null) {
            builder.append(", priceMarker=").append(priceMarkerRaw());
        }
        else {
            builder.append(", priceMarker=").append(priceMarker.name());
        }
        builder.append(", tradingSystemTimeStamp=");
        Codec.appendText(builder, buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
