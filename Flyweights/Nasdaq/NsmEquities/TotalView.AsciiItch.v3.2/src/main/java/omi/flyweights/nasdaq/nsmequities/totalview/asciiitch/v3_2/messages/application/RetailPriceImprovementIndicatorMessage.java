package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.enums.InterestFlag;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.types.TextView;

/**
 * Represents the RetailPriceImprovementIndicatorMessage message from the TotalView protocol.
 *
 * <p>
 * Retail Price Interest Indicator (RPII), the Retail Interest message. Identifies a retail interest indication of the Bid, Ask or both the Bid and Ask for NASDAQ-listed securities.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetailPriceImprovementIndicatorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retail Price Improvement Indicator Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 0;

    /**
     * Where {@link #interestFlag()} starts, from the message's start.
     */
    public static final int INTEREST_FLAG_OFFSET = 8;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetailPriceImprovementIndicatorMessage() {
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
     * Denotes the security symbol for the issue in the NASDAQ execution system. Refer to Appendix B for stock symbol convention information.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the NASDAQ execution system. Refer to Appendix B for stock symbol convention information.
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
     * Retail interest indication.
     *
     * @return the value, or null when the protocol declares none for {@link #interestFlagRaw()}
     */
    public InterestFlag interestFlag() {
        return InterestFlag.get(interestFlagRaw());
    }

    /**
     * Retail interest indication.
     *
     * @return the value as it was sent
     */
    public char interestFlagRaw() {
        return (char) (buffer.getByte(offset + INTEREST_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stock=").append(stock());
        InterestFlag interestFlag = interestFlag();
        if (interestFlag == null) {
            builder.append(", interestFlag=").append(interestFlagRaw());
        }
        else {
            builder.append(", interestFlag=").append(interestFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
