package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.messages.application;

import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.enums.IpoQuotationReleaseQualifier;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.types.Codec;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.types.Message;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.types.TextView;

/**
 * Represents the IpoQuotingPeriodUpdateMessage message from the LastSaleTradesFilterView protocol.
 *
 * <p>
 * Indicates the anticipated IPO quotation release time of a security.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IpoQuotingPeriodUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ipo Quoting Period Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 0;

    /**
     * Where {@link #ipoQuotationReleaseTime()} starts, from the message's start.
     */
    public static final int IPO_QUOTATION_RELEASE_TIME_OFFSET = 8;

    /**
     * Where {@link #ipoQuotationReleaseQualifier()} starts, from the message's start.
     */
    public static final int IPO_QUOTATION_RELEASE_QUALIFIER_OFFSET = 14;

    /**
     * Where {@link #ipoPrice()} starts, from the message's start.
     */
    public static final int IPO_PRICE_OFFSET = 15;

    /**
     * The decimal places of {@link #ipoPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int IPO_PRICE_DECIMALS = 4;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IpoQuotingPeriodUpdateMessage() {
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
     * Denotes the IPO release time for quotation to the nearest second. Format: HHMMSS.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long ipoQuotationReleaseTime() {
        return Codec.getClock(buffer, offset + IPO_QUOTATION_RELEASE_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * IPO Quotation Release Qualifier.
     *
     * @return the value, or null when the protocol declares none for {@link #ipoQuotationReleaseQualifierRaw()}
     */
    public IpoQuotationReleaseQualifier ipoQuotationReleaseQualifier() {
        return IpoQuotationReleaseQualifier.get(ipoQuotationReleaseQualifierRaw());
    }

    /**
     * IPO Quotation Release Qualifier.
     *
     * @return the value as it was sent
     */
    public char ipoQuotationReleaseQualifierRaw() {
        return (char) (buffer.getByte(offset + IPO_QUOTATION_RELEASE_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Denotes the IPO price to be used for intraday net change calculations.
     *
     * @return the raw integer, the value times ten to the power of IPO_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long ipoPrice() {
        return Codec.getTextDecimal(buffer, offset + IPO_PRICE_OFFSET, 10, 4, false);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stock=").append(stock());
        builder.append(", ipoQuotationReleaseTime=");
        Codec.appendText(builder, buffer, offset + IPO_QUOTATION_RELEASE_TIME_OFFSET, 6);
        IpoQuotationReleaseQualifier ipoQuotationReleaseQualifier = ipoQuotationReleaseQualifier();
        if (ipoQuotationReleaseQualifier == null) {
            builder.append(", ipoQuotationReleaseQualifier=").append(ipoQuotationReleaseQualifierRaw());
        }
        else {
            builder.append(", ipoQuotationReleaseQualifier=").append(ipoQuotationReleaseQualifier.name());
        }
        builder.append(", ipoPrice=");
        Codec.appendText(builder, buffer, offset + IPO_PRICE_OFFSET, 10);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
