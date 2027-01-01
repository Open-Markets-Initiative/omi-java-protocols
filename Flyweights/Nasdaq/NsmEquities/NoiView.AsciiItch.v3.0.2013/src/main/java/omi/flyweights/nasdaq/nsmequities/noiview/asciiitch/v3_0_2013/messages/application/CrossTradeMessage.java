package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.messages.application;

import omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.enums.CrossType;
import omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.types.Codec;
import omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.types.Message;
import omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.types.TextView;

/**
 * Represents the CrossTradeMessage message from the NoiView protocol.
 *
 * <p>
 * Cross Trade message indicates that NASDAQ has completed its cross process for a specific security.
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
    public static final int BYTE_LENGTH = 53;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 0;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 9;

    /**
     * Where {@link #crossPrice()} starts, from the message's start.
     */
    public static final int CROSS_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #crossPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_PRICE_DECIMALS = 4;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 27;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 39;

    /**
     * Where {@link #trackingId()} starts, from the message's start.
     */
    public static final int TRACKING_ID_OFFSET = 40;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    private final TextView trackingIdView = new TextView(13, (byte) ' ', false, true);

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
     * The number of shares matched in the NASDAQ Cross.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long shares() {
        return Codec.getDigits(buffer, offset + SHARES_OFFSET, 9);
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
     * The price at which the cross occurred.
     *
     * @return the raw integer, the value times ten to the power of CROSS_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long crossPrice() {
        return Codec.getTextDecimal(buffer, offset + CROSS_PRICE_OFFSET, 10, 4, false);
    }

    /**
     * The NASDAQ generated day-unique Match Number of this execution.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long matchNumber() {
        return Codec.getDigits(buffer, offset + MATCH_NUMBER_OFFSET, 12);
    }

    /**
     * Denotes the type of NASDAQ cross for which the NOII message is being generated.
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Denotes the type of NASDAQ cross for which the NOII message is being generated.
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Tracking identifier for the trading action.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView trackingId() {
        return trackingIdView.wrap(buffer, offset + TRACKING_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("shares=");
        Codec.appendText(builder, buffer, offset + SHARES_OFFSET, 9);
        builder.append(", stock=").append(stock());
        builder.append(", crossPrice=");
        Codec.appendText(builder, buffer, offset + CROSS_PRICE_OFFSET, 10);
        builder.append(", matchNumber=");
        Codec.appendText(builder, buffer, offset + MATCH_NUMBER_OFFSET, 12);
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", trackingId=").append(trackingId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
