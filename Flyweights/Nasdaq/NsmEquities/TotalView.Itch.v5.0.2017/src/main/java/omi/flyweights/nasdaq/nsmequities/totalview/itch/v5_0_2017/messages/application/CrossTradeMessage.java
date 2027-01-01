package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.CrossType;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.types.TextView;

/**
 * Represents the CrossTradeMessage message from the TotalView protocol.
 *
 * <p>
 * Cross Trade message indicates that NASDAQ has completed its cross process for a specific security. NASDAQ sends out a Cross Trade message for all active issues in the system following the Opening, Closing and EMC cross events. Firms may use the Cross Trade message to determine when the cross for each security has been completed. (Note: For the halted / paused securities, firms should use the Trading Action message to determine when an issue has been released for trading.)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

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
     * Where {@link #crossShares()} starts, from the message's start.
     */
    public static final int CROSS_SHARES_OFFSET = 10;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 18;

    /**
     * Where {@link #crossPrice()} starts, from the message's start.
     */
    public static final int CROSS_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #crossPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_PRICE_DECIMALS = 4;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 30;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 38;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossTradeMessage() {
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
     * Always 0
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * NASDAQ OMX internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * The number of shares matched in the
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long crossShares() {
        return Codec.getLongBE(buffer, offset + CROSS_SHARES_OFFSET);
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
     * The price at which the cross occurred. Refer to Data Types for field processing notes.
     *
     * @return the raw integer, the value times ten to the power of CROSS_PRICE_DECIMALS
     */
    public long crossPrice() {
        return Codec.getIntBE(buffer, offset + CROSS_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The NASDAQ generated day-unique Match Number of this execution. The match number is also referenced in the Trade Break Message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", crossShares=").append(Long.toUnsignedString(crossShares()));
        builder.append(", stock=").append(stock());
        builder.append(", crossPrice=").append(crossPrice());
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
