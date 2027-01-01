package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.IpoQuotationReleaseQualifier;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Message;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.TextView;

/**
 * Represents the IpoQuotingPeriodUpdateMessage message from the NlsPlus protocol.
 *
 * <p>
 * Indicates the anticipated Ipo quotation release time of a security.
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
    public static final int BYTE_LENGTH = 17;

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
    public static final int IPO_QUOTATION_RELEASE_QUALIFIER_OFFSET = 12;

    /**
     * Where {@link #ipoPrice()} starts, from the message's start.
     */
    public static final int IPO_PRICE_OFFSET = 13;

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
     * Denotes the security symbol for the issue in the Nasdaq execution system
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the Nasdaq execution system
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
     * Denotes the Ipo release time, in seconds since midnight, for quotation to the nearest second
     *
     * @return the value
     */
    public long ipoQuotationReleaseTime() {
        return Codec.getIntBE(buffer, offset + IPO_QUOTATION_RELEASE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes whether the release time is anticipated or the release has been cancelled or postponed
     *
     * @return the value, or null when the protocol declares none for {@link #ipoQuotationReleaseQualifierRaw()}
     */
    public IpoQuotationReleaseQualifier ipoQuotationReleaseQualifier() {
        return IpoQuotationReleaseQualifier.get(ipoQuotationReleaseQualifierRaw());
    }

    /**
     * Denotes whether the release time is anticipated or the release has been cancelled or postponed
     *
     * @return the value as it was sent
     */
    public char ipoQuotationReleaseQualifierRaw() {
        return (char) (buffer.getByte(offset + IPO_QUOTATION_RELEASE_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Denotes the Ipo price to be used for intraday net change calculations
     *
     * @return the raw integer, the value times ten to the power of IPO_PRICE_DECIMALS
     */
    public long ipoPrice() {
        return Codec.getIntBE(buffer, offset + IPO_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stock=").append(stock());
        builder.append(", ipoQuotationReleaseTime=").append(ipoQuotationReleaseTime());
        IpoQuotationReleaseQualifier ipoQuotationReleaseQualifier = ipoQuotationReleaseQualifier();
        if (ipoQuotationReleaseQualifier == null) {
            builder.append(", ipoQuotationReleaseQualifier=").append(ipoQuotationReleaseQualifierRaw());
        }
        else {
            builder.append(", ipoQuotationReleaseQualifier=").append(ipoQuotationReleaseQualifier.name());
        }
        builder.append(", ipoPrice=").append(ipoPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
