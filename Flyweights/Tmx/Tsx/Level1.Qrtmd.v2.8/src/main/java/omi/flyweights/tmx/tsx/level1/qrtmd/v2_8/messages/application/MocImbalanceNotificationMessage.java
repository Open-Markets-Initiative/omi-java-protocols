package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.messages.application;

import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.ImbalanceSide;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.MarketOrderImbalanceSide;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Codec;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Flyweight;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Message;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.TextView;

/**
 * Represents the MocImbalanceNotificationMessage message from the Level1 protocol.
 *
 * <p>
 * Volume imbalance for a Market On Close eligible symbol, sent every ten seconds from the beginning of the MOC Imbalance session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MocImbalanceNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Moc Imbalance Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 102;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #imbalanceSide()} starts, from the message's start.
     */
    public static final int IMBALANCE_SIDE_OFFSET = 12;

    /**
     * Where {@link #imbalanceVolume()} starts, from the message's start.
     */
    public static final int IMBALANCE_VOLUME_OFFSET = 13;

    /**
     * Where {@link #imbalanceReferencePrice()} starts, from the message's start.
     */
    public static final int IMBALANCE_REFERENCE_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #imbalanceReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int IMBALANCE_REFERENCE_PRICE_DECIMALS = 5;

    /**
     * Where {@link #pairedVolume()} starts, from the message's start.
     */
    public static final int PAIRED_VOLUME_OFFSET = 33;

    /**
     * Where {@link #marketOrderImbalanceVolume()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_IMBALANCE_VOLUME_OFFSET = 42;

    /**
     * Where {@link #marketOrderImbalanceSide()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_IMBALANCE_SIDE_OFFSET = 51;

    /**
     * Where {@link #nearIndicativeClosingPrice()} starts, from the message's start.
     */
    public static final int NEAR_INDICATIVE_CLOSING_PRICE_OFFSET = 52;

    /**
     * The decimal places of {@link #nearIndicativeClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEAR_INDICATIVE_CLOSING_PRICE_DECIMALS = 5;

    /**
     * Where {@link #farIndicativeClosingPrice()} starts, from the message's start.
     */
    public static final int FAR_INDICATIVE_CLOSING_PRICE_OFFSET = 63;

    /**
     * The decimal places of {@link #farIndicativeClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FAR_INDICATIVE_CLOSING_PRICE_DECIMALS = 5;

    /**
     * Where {@link #priceVariation()} starts, from the message's start.
     */
    public static final int PRICE_VARIATION_OFFSET = 74;

    /**
     * The decimal places of {@link #priceVariation()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_VARIATION_DECIMALS = 2;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 79;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MocImbalanceNotificationMessage() {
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
     * Marker to indicate which side has a Volume Imbalance for Market On Close.
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceSideRaw()}
     */
    public ImbalanceSide imbalanceSide() {
        return ImbalanceSide.get(imbalanceSideRaw());
    }

    /**
     * Marker to indicate which side has a Volume Imbalance for Market On Close.
     *
     * @return the value as it was sent
     */
    public char imbalanceSideRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the volume of shares of the Imbalance side of Market on Close.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long imbalanceVolume() {
        return Codec.getDigits(buffer, offset + IMBALANCE_VOLUME_OFFSET, 9);
    }

    /**
     * The price that decides if a given limit-priced Market on Close order can contribute to the MOC Imbalance.
     *
     * @return the raw integer, the value times ten to the power of IMBALANCE_REFERENCE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long imbalanceReferencePrice() {
        return Codec.getTextDecimal(buffer, offset + IMBALANCE_REFERENCE_PRICE_OFFSET, 11, 5, false);
    }

    /**
     * The number of MOC and LOC shares that can be matched at the reference price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long pairedVolume() {
        return Codec.getDigits(buffer, offset + PAIRED_VOLUME_OFFSET, 9);
    }

    /**
     * Indicates the share imbalance when only MOC orders are considered.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long marketOrderImbalanceVolume() {
        return Codec.getDigits(buffer, offset + MARKET_ORDER_IMBALANCE_VOLUME_OFFSET, 9);
    }

    /**
     * Side of the Market Order Imbalance Volume.
     *
     * @return the value, or null when the protocol declares none for {@link #marketOrderImbalanceSideRaw()}
     */
    public MarketOrderImbalanceSide marketOrderImbalanceSide() {
        return MarketOrderImbalanceSide.get(marketOrderImbalanceSideRaw());
    }

    /**
     * Side of the Market Order Imbalance Volume.
     *
     * @return the value as it was sent
     */
    public char marketOrderImbalanceSideRaw() {
        return (char) (buffer.getByte(offset + MARKET_ORDER_IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * The calculated closing price that will maximize the number of shares matched based on the on-close orders and visible continuous market orders.
     *
     * @return the raw integer, the value times ten to the power of NEAR_INDICATIVE_CLOSING_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long nearIndicativeClosingPrice() {
        return Codec.getTextDecimal(buffer, offset + NEAR_INDICATIVE_CLOSING_PRICE_OFFSET, 11, 5, false);
    }

    /**
     * The calculated closing price that will maximize the number of shares matched based on closing interest only.
     *
     * @return the raw integer, the value times ten to the power of FAR_INDICATIVE_CLOSING_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long farIndicativeClosingPrice() {
        return Codec.getTextDecimal(buffer, offset + FAR_INDICATIVE_CLOSING_PRICE_OFFSET, 11, 5, false);
    }

    /**
     * The absolute value of the percentage of deviation of the Near Indicative Closing Price from the Reference Price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_VARIATION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long priceVariation() {
        return Codec.getTextDecimal(buffer, offset + PRICE_VARIATION_OFFSET, 5, 2, false);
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
        ImbalanceSide imbalanceSide = imbalanceSide();
        if (imbalanceSide == null) {
            builder.append(", imbalanceSide=").append(imbalanceSideRaw());
        }
        else {
            builder.append(", imbalanceSide=").append(imbalanceSide.name());
        }
        builder.append(", imbalanceVolume=");
        Codec.appendText(builder, buffer, offset + IMBALANCE_VOLUME_OFFSET, 9);
        builder.append(", imbalanceReferencePrice=");
        Codec.appendText(builder, buffer, offset + IMBALANCE_REFERENCE_PRICE_OFFSET, 11);
        builder.append(", pairedVolume=");
        Codec.appendText(builder, buffer, offset + PAIRED_VOLUME_OFFSET, 9);
        builder.append(", marketOrderImbalanceVolume=");
        Codec.appendText(builder, buffer, offset + MARKET_ORDER_IMBALANCE_VOLUME_OFFSET, 9);
        MarketOrderImbalanceSide marketOrderImbalanceSide = marketOrderImbalanceSide();
        if (marketOrderImbalanceSide == null) {
            builder.append(", marketOrderImbalanceSide=").append(marketOrderImbalanceSideRaw());
        }
        else {
            builder.append(", marketOrderImbalanceSide=").append(marketOrderImbalanceSide.name());
        }
        builder.append(", nearIndicativeClosingPrice=");
        Codec.appendText(builder, buffer, offset + NEAR_INDICATIVE_CLOSING_PRICE_OFFSET, 11);
        builder.append(", farIndicativeClosingPrice=");
        Codec.appendText(builder, buffer, offset + FAR_INDICATIVE_CLOSING_PRICE_OFFSET, 11);
        builder.append(", priceVariation=");
        Codec.appendText(builder, buffer, offset + PRICE_VARIATION_OFFSET, 5);
        builder.append(", tradingSystemTimeStamp=");
        Codec.appendText(builder, buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
