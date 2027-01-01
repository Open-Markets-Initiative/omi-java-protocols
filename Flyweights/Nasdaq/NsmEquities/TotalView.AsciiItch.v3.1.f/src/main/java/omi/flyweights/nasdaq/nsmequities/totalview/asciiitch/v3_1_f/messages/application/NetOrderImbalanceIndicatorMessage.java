package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.enums.CrossType;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.enums.ImbalanceDirection;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.enums.PriceVariationIndicator;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.TextView;

/**
 * Represents the NetOrderImbalanceIndicatorMessage message from the TotalView protocol.
 *
 * <p>
 * NASDAQ disseminates NOII data at 5-second intervals in the minutes leading up to the NASDAQ Opening Cross, NASDAQ Closing Cross and NASDAQ IPO/Halt Cross.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NetOrderImbalanceIndicatorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Net Order Imbalance Indicator Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #pairedShares()} starts, from the message's start.
     */
    public static final int PAIRED_SHARES_OFFSET = 0;

    /**
     * Where {@link #imbalanceShares()} starts, from the message's start.
     */
    public static final int IMBALANCE_SHARES_OFFSET = 9;

    /**
     * Where {@link #imbalanceDirection()} starts, from the message's start.
     */
    public static final int IMBALANCE_DIRECTION_OFFSET = 18;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 19;

    /**
     * Where {@link #farPrice()} starts, from the message's start.
     */
    public static final int FAR_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #farPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FAR_PRICE_DECIMALS = 4;

    /**
     * Where {@link #nearPrice()} starts, from the message's start.
     */
    public static final int NEAR_PRICE_OFFSET = 35;

    /**
     * The decimal places of {@link #nearPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEAR_PRICE_DECIMALS = 4;

    /**
     * Where {@link #currentReferencePrice()} starts, from the message's start.
     */
    public static final int CURRENT_REFERENCE_PRICE_OFFSET = 45;

    /**
     * The decimal places of {@link #currentReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CURRENT_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 55;

    /**
     * Where {@link #priceVariationIndicator()} starts, from the message's start.
     */
    public static final int PRICE_VARIATION_INDICATOR_OFFSET = 56;

    private final TextView stockView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NetOrderImbalanceIndicatorMessage() {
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
     * The total number of shares that are eligible to be matched at the Current Reference Price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long pairedShares() {
        return Codec.getDigits(buffer, offset + PAIRED_SHARES_OFFSET, 9);
    }

    /**
     * The number of shares not paired at the Current Reference Price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long imbalanceShares() {
        return Codec.getDigits(buffer, offset + IMBALANCE_SHARES_OFFSET, 9);
    }

    /**
     * The market side of the order imbalance.
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceDirectionRaw()}
     */
    public ImbalanceDirection imbalanceDirection() {
        return ImbalanceDirection.get(imbalanceDirectionRaw());
    }

    /**
     * The market side of the order imbalance.
     *
     * @return the value as it was sent
     */
    public char imbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Denotes the security symbol for the issue in NASDAQ Single Book. Refer to Appendix B for NASDAQ Single Book stock symbol convention information.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in NASDAQ Single Book. Refer to Appendix B for NASDAQ Single Book stock symbol convention information.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getUnsigned6BE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * A hypothetical auction-clearing price for cross orders only.
     *
     * @return the raw integer, the value times ten to the power of FAR_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long farPrice() {
        return Codec.getTextDecimal(buffer, offset + FAR_PRICE_OFFSET, 10, 4, false);
    }

    /**
     * A hypothetical auction-clearing price for cross orders as well as continuous orders.
     *
     * @return the raw integer, the value times ten to the power of NEAR_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long nearPrice() {
        return Codec.getTextDecimal(buffer, offset + NEAR_PRICE_OFFSET, 10, 4, false);
    }

    /**
     * The price at which the NOII shares are being calculated.
     *
     * @return the raw integer, the value times ten to the power of CURRENT_REFERENCE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long currentReferencePrice() {
        return Codec.getTextDecimal(buffer, offset + CURRENT_REFERENCE_PRICE_OFFSET, 10, 4, false);
    }

    /**
     * The NASDAQ cross session for which the message is being generated.
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * The NASDAQ cross session for which the message is being generated.
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * This field indicates the absolute value of the percentage of deviation of the Near Indicative Clearing Price to the nearest Current Reference Price.
     *
     * @return the value, or null when the protocol declares none for {@link #priceVariationIndicatorRaw()}
     */
    public PriceVariationIndicator priceVariationIndicator() {
        return PriceVariationIndicator.get(priceVariationIndicatorRaw());
    }

    /**
     * This field indicates the absolute value of the percentage of deviation of the Near Indicative Clearing Price to the nearest Current Reference Price.
     *
     * @return the value as it was sent
     */
    public char priceVariationIndicatorRaw() {
        return (char) (buffer.getByte(offset + PRICE_VARIATION_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("pairedShares=");
        Codec.appendText(builder, buffer, offset + PAIRED_SHARES_OFFSET, 9);
        builder.append(", imbalanceShares=");
        Codec.appendText(builder, buffer, offset + IMBALANCE_SHARES_OFFSET, 9);
        ImbalanceDirection imbalanceDirection = imbalanceDirection();
        if (imbalanceDirection == null) {
            builder.append(", imbalanceDirection=").append(imbalanceDirectionRaw());
        }
        else {
            builder.append(", imbalanceDirection=").append(imbalanceDirection.name());
        }
        builder.append(", stock=").append(stock());
        builder.append(", farPrice=");
        Codec.appendText(builder, buffer, offset + FAR_PRICE_OFFSET, 10);
        builder.append(", nearPrice=");
        Codec.appendText(builder, buffer, offset + NEAR_PRICE_OFFSET, 10);
        builder.append(", currentReferencePrice=");
        Codec.appendText(builder, buffer, offset + CURRENT_REFERENCE_PRICE_OFFSET, 10);
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        PriceVariationIndicator priceVariationIndicator = priceVariationIndicator();
        if (priceVariationIndicator == null) {
            builder.append(", priceVariationIndicator=").append(priceVariationIndicatorRaw());
        }
        else {
            builder.append(", priceVariationIndicator=").append(priceVariationIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
