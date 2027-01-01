package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.messages.application;

import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.types.Codec;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.types.Message;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.types.TextView;

/**
 * Represents the DirectListingWithCapitalRaisePriceDiscoveryMessage message from the NoiView protocol.
 *
 * <p>
 * Disseminated for DLCR securities once volatility test has passed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DirectListingWithCapitalRaisePriceDiscoveryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Direct Listing With Capital Raise Price Discovery Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 8;

    /**
     * Where {@link #openEligibilityStatus()} starts, from the message's start.
     */
    public static final int OPEN_ELIGIBILITY_STATUS_OFFSET = 16;

    /**
     * Where {@link #minimumAllowablePrice()} starts, from the message's start.
     */
    public static final int MINIMUM_ALLOWABLE_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #minimumAllowablePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MINIMUM_ALLOWABLE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #maximumAllowablePrice()} starts, from the message's start.
     */
    public static final int MAXIMUM_ALLOWABLE_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #maximumAllowablePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MAXIMUM_ALLOWABLE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #nearExecutionPrice()} starts, from the message's start.
     */
    public static final int NEAR_EXECUTION_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #nearExecutionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEAR_EXECUTION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #nearExecutionTime()} starts, from the message's start.
     */
    public static final int NEAR_EXECUTION_TIME_OFFSET = 29;

    /**
     * Where {@link #lowerPriceRangeCollar()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_RANGE_COLLAR_OFFSET = 37;

    /**
     * The decimal places of {@link #lowerPriceRangeCollar()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_PRICE_RANGE_COLLAR_DECIMALS = 4;

    /**
     * Where {@link #upperPriceRangeCollar()} starts, from the message's start.
     */
    public static final int UPPER_PRICE_RANGE_COLLAR_OFFSET = 41;

    /**
     * The decimal places of {@link #upperPriceRangeCollar()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_PRICE_RANGE_COLLAR_DECIMALS = 4;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DirectListingWithCapitalRaisePriceDiscoveryMessage() {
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
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Time Stamp
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Stock symbol right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Stock symbol right padded with spaces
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
     * Indicates if security is eligible for trading release
     *
     * @return the character
     */
    public char openEligibilityStatus() {
        return (char) (buffer.getByte(offset + OPEN_ELIGIBILITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * 20% below Registration Statement Lower Price
     *
     * @return the raw integer, the value times ten to the power of MINIMUM_ALLOWABLE_PRICE_DECIMALS
     */
    public long minimumAllowablePrice() {
        return Codec.getIntBE(buffer, offset + MINIMUM_ALLOWABLE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 80% above Registration Statement Highest Price
     *
     * @return the raw integer, the value times ten to the power of MAXIMUM_ALLOWABLE_PRICE_DECIMALS
     */
    public long maximumAllowablePrice() {
        return Codec.getIntBE(buffer, offset + MAXIMUM_ALLOWABLE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference price when DLCR volatility test has passed
     *
     * @return the raw integer, the value times ten to the power of NEAR_EXECUTION_PRICE_DECIMALS
     */
    public long nearExecutionPrice() {
        return Codec.getIntBE(buffer, offset + NEAR_EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time at which near execution price was set
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nearExecutionTime() {
        return Codec.getLongBE(buffer, offset + NEAR_EXECUTION_TIME_OFFSET);
    }

    /**
     * Lower Auction Collar Threshold (10% below Near Execution Price)
     *
     * @return the raw integer, the value times ten to the power of LOWER_PRICE_RANGE_COLLAR_DECIMALS
     */
    public long lowerPriceRangeCollar() {
        return Codec.getIntBE(buffer, offset + LOWER_PRICE_RANGE_COLLAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Upper Auction Collar Threshold (10% above Near Execution Price)
     *
     * @return the raw integer, the value times ten to the power of UPPER_PRICE_RANGE_COLLAR_DECIMALS
     */
    public long upperPriceRangeCollar() {
        return Codec.getIntBE(buffer, offset + UPPER_PRICE_RANGE_COLLAR_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", stock=").append(stock());
        builder.append(", openEligibilityStatus=").append(openEligibilityStatus());
        builder.append(", minimumAllowablePrice=").append(minimumAllowablePrice());
        builder.append(", maximumAllowablePrice=").append(maximumAllowablePrice());
        builder.append(", nearExecutionPrice=").append(nearExecutionPrice());
        builder.append(", nearExecutionTime=").append(Long.toUnsignedString(nearExecutionTime()));
        builder.append(", lowerPriceRangeCollar=").append(lowerPriceRangeCollar());
        builder.append(", upperPriceRangeCollar=").append(upperPriceRangeCollar());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
