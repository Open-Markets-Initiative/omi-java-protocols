package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2023.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2023.enums.OpenEligibilityStatus;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2023.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2023.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2023.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2023.types.TextView;

/**
 * Represents the DirectListingWithCapitalRaisePriceDiscoveryMessage message from the TotalView protocol.
 *
 * <p>
 * This message is disseminated only for Direct Listing with Capital Raise (DLCR) securities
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
    public static final int BYTE_LENGTH = 47;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 10;

    /**
     * Where {@link #openEligibilityStatus()} starts, from the message's start.
     */
    public static final int OPEN_ELIGIBILITY_STATUS_OFFSET = 18;

    /**
     * Where {@link #minimumAllowablePrice()} starts, from the message's start.
     */
    public static final int MINIMUM_ALLOWABLE_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #minimumAllowablePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MINIMUM_ALLOWABLE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #maximumAllowablePrice()} starts, from the message's start.
     */
    public static final int MAXIMUM_ALLOWABLE_PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #maximumAllowablePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MAXIMUM_ALLOWABLE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #nearExecutionPrice()} starts, from the message's start.
     */
    public static final int NEAR_EXECUTION_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #nearExecutionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEAR_EXECUTION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #nearExecutionTime()} starts, from the message's start.
     */
    public static final int NEAR_EXECUTION_TIME_OFFSET = 31;

    /**
     * Where {@link #lowerPriceRangeCollar()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_RANGE_COLLAR_OFFSET = 39;

    /**
     * The decimal places of {@link #lowerPriceRangeCollar()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_PRICE_RANGE_COLLAR_DECIMALS = 4;

    /**
     * Where {@link #upperPriceRangeCollar()} starts, from the message's start.
     */
    public static final int UPPER_PRICE_RANGE_COLLAR_OFFSET = 43;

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
     * Locate Code uniquely assigned to the security symbol for the day
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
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
     * Nanoseconds since midnight
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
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
     * Indicates if the security is eligible to be released for trading
     *
     * @return the value, or null when the protocol declares none for {@link #openEligibilityStatusRaw()}
     */
    public OpenEligibilityStatus openEligibilityStatus() {
        return OpenEligibilityStatus.get(openEligibilityStatusRaw());
    }

    /**
     * Indicates if the security is eligible to be released for trading
     *
     * @return the value as it was sent
     */
    public char openEligibilityStatusRaw() {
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
     * The current reference price when the DLCR volatility test has successfully passed
     *
     * @return the raw integer, the value times ten to the power of NEAR_EXECUTION_PRICE_DECIMALS
     */
    public long nearExecutionPrice() {
        return Codec.getIntBE(buffer, offset + NEAR_EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The time at which the Near Execution Price was determined
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nearExecutionTime() {
        return Codec.getLongBE(buffer, offset + NEAR_EXECUTION_TIME_OFFSET);
    }

    /**
     * Indicates the price of the Lower Auction Collar Threshold
     *
     * @return the raw integer, the value times ten to the power of LOWER_PRICE_RANGE_COLLAR_DECIMALS
     */
    public long lowerPriceRangeCollar() {
        return Codec.getIntBE(buffer, offset + LOWER_PRICE_RANGE_COLLAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the price of the Upper Auction Collar Threshold
     *
     * @return the raw integer, the value times ten to the power of UPPER_PRICE_RANGE_COLLAR_DECIMALS
     */
    public long upperPriceRangeCollar() {
        return Codec.getIntBE(buffer, offset + UPPER_PRICE_RANGE_COLLAR_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", stock=").append(stock());
        OpenEligibilityStatus openEligibilityStatus = openEligibilityStatus();
        if (openEligibilityStatus == null) {
            builder.append(", openEligibilityStatus=").append(openEligibilityStatusRaw());
        }
        else {
            builder.append(", openEligibilityStatus=").append(openEligibilityStatus.name());
        }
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
