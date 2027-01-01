package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.enums.BuySellIndicator;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.enums.EloFlag;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.types.TextView;

/**
 * Represents the AddOrderWithMpidAttributionMessage message from the TotalView protocol.
 *
 * <p>
 * This message will be generated for attributed orders and quotations accepted by the Nasdaq system
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderWithMpidAttributionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order With Mpid Attribution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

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
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 10;

    /**
     * Where {@link #buySellIndicator()} starts, from the message's start.
     */
    public static final int BUY_SELL_INDICATOR_OFFSET = 18;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 19;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 23;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 31;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #attribution()} starts, from the message's start.
     */
    public static final int ATTRIBUTION_OFFSET = 35;

    /**
     * Where {@link #eloFlag()} starts, from the message's start.
     */
    public static final int ELO_FLAG_OFFSET = 39;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    private final TextView attributionView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderWithMpidAttributionMessage() {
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
     * The unique reference number assigned to the new order at the time of receipt
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The type of order being added
     *
     * @return the value, or null when the protocol declares none for {@link #buySellIndicatorRaw()}
     */
    public BuySellIndicator buySellIndicator() {
        return BuySellIndicator.get(buySellIndicatorRaw());
    }

    /**
     * The type of order being added
     *
     * @return the value as it was sent
     */
    public char buySellIndicatorRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The total number of shares associated with the order being added to the book
     *
     * @return the value
     */
    public long shares() {
        return Codec.getIntBE(buffer, offset + SHARES_OFFSET) & 0xFFFFFFFFL;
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
     * The display price of the new order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nasdaq market participant identifier associated with the entered order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView attribution() {
        return attributionView.wrap(buffer, offset + ATTRIBUTION_OFFSET);
    }

    /**
     * Nasdaq market participant identifier associated with the entered order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long attributionRaw() {
        return (Codec.getIntBE(buffer, offset + ATTRIBUTION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates whether the security is eligible for ELO
     *
     * @return the value, or null when the protocol declares none for {@link #eloFlagRaw()}
     */
    public EloFlag eloFlag() {
        return EloFlag.get(eloFlagRaw());
    }

    /**
     * Indicates whether the security is eligible for ELO
     *
     * @return the value as it was sent
     */
    public char eloFlagRaw() {
        return (char) (buffer.getByte(offset + ELO_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        BuySellIndicator buySellIndicator = buySellIndicator();
        if (buySellIndicator == null) {
            builder.append(", buySellIndicator=").append(buySellIndicatorRaw());
        }
        else {
            builder.append(", buySellIndicator=").append(buySellIndicator.name());
        }
        builder.append(", shares=").append(shares());
        builder.append(", stock=").append(stock());
        builder.append(", price=").append(price());
        builder.append(", attribution=").append(attribution());
        EloFlag eloFlag = eloFlag();
        if (eloFlag == null) {
            builder.append(", eloFlag=").append(eloFlagRaw());
        }
        else {
            builder.append(", eloFlag=").append(eloFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
