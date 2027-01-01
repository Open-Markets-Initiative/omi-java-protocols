package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2014.messages.application;

import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2014.enums.CrossType;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2014.enums.ImbalanceDirection;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2014.enums.PriceVariationIndicator;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2014.types.Codec;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2014.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2014.types.Message;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2014.types.TextView;

/**
 * Represents the NoiiMessage message from the NoiView protocol.
 *
 * <p>
 * Nasdaq disseminates NOII data at 5-second intervals in the minutes leading up to the Nasdaq Opening and Closing Crosses as well as the IPO/Halt Crosses
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NoiiMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Noii Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 47;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #pairedShares()} starts, from the message's start.
     */
    public static final int PAIRED_SHARES_OFFSET = 8;

    /**
     * Where {@link #imbalanceShares()} starts, from the message's start.
     */
    public static final int IMBALANCE_SHARES_OFFSET = 16;

    /**
     * Where {@link #imbalanceDirection()} starts, from the message's start.
     */
    public static final int IMBALANCE_DIRECTION_OFFSET = 24;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 25;

    /**
     * Where {@link #farPrice()} starts, from the message's start.
     */
    public static final int FAR_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #farPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FAR_PRICE_DECIMALS = 4;

    /**
     * Where {@link #nearPrice()} starts, from the message's start.
     */
    public static final int NEAR_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #nearPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEAR_PRICE_DECIMALS = 4;

    /**
     * Where {@link #currentReferencePrice()} starts, from the message's start.
     */
    public static final int CURRENT_REFERENCE_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #currentReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CURRENT_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 45;

    /**
     * Where {@link #priceVariationIndicator()} starts, from the message's start.
     */
    public static final int PRICE_VARIATION_INDICATOR_OFFSET = 46;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NoiiMessage() {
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
     * NASDAQ internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Time at which the system event was generated.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Indicates the total number of shares that are eligible to be matched at the Current Reference Price.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long pairedShares() {
        return Codec.getLongBE(buffer, offset + PAIRED_SHARES_OFFSET);
    }

    /**
     * Number of shares not paired at the Current Reference Price.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long imbalanceShares() {
        return Codec.getLongBE(buffer, offset + IMBALANCE_SHARES_OFFSET);
    }

    /**
     * Indicates the market side of the imbalance
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceDirectionRaw()}
     */
    public ImbalanceDirection imbalanceDirection() {
        return ImbalanceDirection.get(imbalanceDirectionRaw());
    }

    /**
     * Indicates the market side of the imbalance
     *
     * @return the value as it was sent
     */
    public char imbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Denotes the security symbol for the issue in the NASDAQ execution system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the NASDAQ execution system.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * A hypothetical auction-clearing price for cross orders only.
     *
     * @return the raw integer, the value times ten to the power of FAR_PRICE_DECIMALS
     */
    public long farPrice() {
        return Codec.getIntBE(buffer, offset + FAR_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A hypothetical auction-clearing price for cross orders as well as continuous orders.
     *
     * @return the raw integer, the value times ten to the power of NEAR_PRICE_DECIMALS
     */
    public long nearPrice() {
        return Codec.getIntBE(buffer, offset + NEAR_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates price at which the NOII shares are being calculated.
     *
     * @return the raw integer, the value times ten to the power of CURRENT_REFERENCE_PRICE_DECIMALS
     */
    public long currentReferencePrice() {
        return Codec.getIntBE(buffer, offset + CURRENT_REFERENCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the type of Nasdaq cross for which the NOII message is being generated
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Denotes the type of Nasdaq cross for which the NOII message is being generated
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
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", pairedShares=").append(Long.toUnsignedString(pairedShares()));
        builder.append(", imbalanceShares=").append(Long.toUnsignedString(imbalanceShares()));
        ImbalanceDirection imbalanceDirection = imbalanceDirection();
        if (imbalanceDirection == null) {
            builder.append(", imbalanceDirection=").append(imbalanceDirectionRaw());
        }
        else {
            builder.append(", imbalanceDirection=").append(imbalanceDirection.name());
        }
        builder.append(", stock=").append(stock());
        builder.append(", farPrice=").append(farPrice());
        builder.append(", nearPrice=").append(nearPrice());
        builder.append(", currentReferencePrice=").append(currentReferencePrice());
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
