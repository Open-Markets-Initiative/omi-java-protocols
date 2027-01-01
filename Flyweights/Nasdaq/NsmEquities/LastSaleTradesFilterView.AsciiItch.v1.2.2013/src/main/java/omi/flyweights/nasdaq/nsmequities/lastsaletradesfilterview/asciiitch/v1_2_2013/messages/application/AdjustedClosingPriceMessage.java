package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_2_2013.messages.application;

import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_2_2013.enums.SecurityClass;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_2_2013.types.Codec;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_2_2013.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_2_2013.types.Message;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_2_2013.types.TextView;

/**
 * Represents the AdjustedClosingPriceMessage message from the LastSaleTradesFilterView protocol.
 *
 * <p>
 * At the start of each trading day, NASDAQ disseminates the adjusted closing price for all active symbols in the NASDAQ system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AdjustedClosingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Adjusted Closing Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 0;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 8;

    /**
     * Where {@link #adjustedClosingPrice()} starts, from the message's start.
     */
    public static final int ADJUSTED_CLOSING_PRICE_OFFSET = 9;

    /**
     * The decimal places of {@link #adjustedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ADJUSTED_CLOSING_PRICE_DECIMALS = 4;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AdjustedClosingPriceMessage() {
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
     * Stock symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Stock symbol right padded with spaces.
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
     * Indicates the primary listing market for the issue.
     *
     * @return the value, or null when the protocol declares none for {@link #securityClassRaw()}
     */
    public SecurityClass securityClass() {
        return SecurityClass.get(securityClassRaw());
    }

    /**
     * Indicates the primary listing market for the issue.
     *
     * @return the value as it was sent
     */
    public char securityClassRaw() {
        return (char) (buffer.getByte(offset + SECURITY_CLASS_OFFSET) & 0xFF);
    }

    /**
     * The previous trading day's official closing price adjusted for any applicable corporate actions.
     *
     * @return the raw integer, the value times ten to the power of ADJUSTED_CLOSING_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long adjustedClosingPrice() {
        return Codec.getTextDecimal(buffer, offset + ADJUSTED_CLOSING_PRICE_OFFSET, 10, 4, false);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stock=").append(stock());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", adjustedClosingPrice=");
        Codec.appendText(builder, buffer, offset + ADJUSTED_CLOSING_PRICE_OFFSET, 10);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
