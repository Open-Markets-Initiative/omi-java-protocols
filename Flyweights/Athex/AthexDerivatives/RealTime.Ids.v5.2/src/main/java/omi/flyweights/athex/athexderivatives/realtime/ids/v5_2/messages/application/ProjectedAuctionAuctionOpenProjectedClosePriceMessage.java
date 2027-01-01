package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.PriceFlag;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.TextView;

/**
 * Represents the ProjectedAuctionAuctionOpenProjectedClosePriceMessage message from the RealTime protocol.
 *
 * <p>
 * Transmitted whenever the trading platform calculates a Projected Auction, Auction Open or Projected Close price for the instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ProjectedAuctionAuctionOpenProjectedClosePriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Projected Auction Auction Open Projected Close Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #priceFlag()} starts, from the message's start.
     */
    public static final int PRICE_FLAG_OFFSET = 15;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 25;

    /**
     * The decimal places of {@link #volume()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLUME_DECIMALS = 2;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 42;

    private final TextView symbolView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ProjectedAuctionAuctionOpenProjectedClosePriceMessage() {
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
     * The Instrument's fifteen character symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Which of the three prices the message carries
     *
     * @return the value, or null when the protocol declares none for {@link #priceFlagRaw()}
     */
    public PriceFlag priceFlag() {
        return PriceFlag.get(priceFlagRaw());
    }

    /**
     * Which of the three prices the message carries
     *
     * @return the value as it was sent
     */
    public char priceFlagRaw() {
        return (char) (buffer.getByte(offset + PRICE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * The trade's price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long price() {
        return Codec.getTextDecimal(buffer, offset + PRICE_OFFSET, 9, 4, false);
    }

    /**
     * The trade's volume
     *
     * @return the raw integer, the value times ten to the power of VOLUME_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long volume() {
        return Codec.getTextDecimal(buffer, offset + VOLUME_OFFSET, 17, 2, false);
    }

    /**
     * Time the message was created in the Trading System, as local time to the microsecond
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long timeStamp() {
        return Codec.getClock(buffer, offset + TIME_STAMP_OFFSET, 20, "yyyyooddhhiissffffff");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        PriceFlag priceFlag = priceFlag();
        if (priceFlag == null) {
            builder.append(", priceFlag=").append(priceFlagRaw());
        }
        else {
            builder.append(", priceFlag=").append(priceFlag.name());
        }
        builder.append(", price=");
        Codec.appendText(builder, buffer, offset + PRICE_OFFSET, 9);
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 17);
        builder.append(", timeStamp=");
        Codec.appendText(builder, buffer, offset + TIME_STAMP_OFFSET, 20);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
