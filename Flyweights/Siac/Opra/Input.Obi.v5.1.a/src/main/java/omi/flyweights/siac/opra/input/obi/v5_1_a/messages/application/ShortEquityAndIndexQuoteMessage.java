package omi.flyweights.siac.opra.input.obi.v5_1_a.messages.application;

import omi.flyweights.siac.opra.input.obi.v5_1_a.enums.ExpirationMonth;
import omi.flyweights.siac.opra.input.obi.v5_1_a.enums.SessionIndicator;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Codec;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Flyweight;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Message;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.TextView;

/**
 * Represents the ShortEquityAndIndexQuoteMessage message from the Input protocol.
 *
 * <p>
 * Short Equity and Index Quote message containing a short quote using two byte unsigned integers for prices and sizes
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ShortEquityAndIndexQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Short Equity And Index Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #sessionIndicator()} starts, from the message's start.
     */
    public static final int SESSION_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #securitySymbolShort()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_SHORT_OFFSET = 5;

    /**
     * Where {@link #expirationMonth()} starts, from the message's start.
     */
    public static final int EXPIRATION_MONTH_OFFSET = 9;

    /**
     * Where {@link #expirationDay()} starts, from the message's start.
     */
    public static final int EXPIRATION_DAY_OFFSET = 10;

    /**
     * Where {@link #expirationYear()} starts, from the message's start.
     */
    public static final int EXPIRATION_YEAR_OFFSET = 11;

    /**
     * Where {@link #strikePriceShort()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_SHORT_OFFSET = 12;

    /**
     * The decimal places of {@link #strikePriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_SHORT_DECIMALS = 1;

    /**
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 14;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidSizeShort()} starts, from the message's start.
     */
    public static final int BID_SIZE_SHORT_OFFSET = 16;

    /**
     * Where {@link #offerPriceShort()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_SHORT_OFFSET = 18;

    /**
     * The decimal places of {@link #offerPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #offerSizeShort()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_SHORT_OFFSET = 20;

    private final TextView securitySymbolShortView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ShortEquityAndIndexQuoteMessage() {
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
     * Session Indicator value on messages from Participant to OPRA. 0x00 for regular trading session, 0x01 to 0x05 for Pre-Market trading session (Global Trading Hours).
     *
     * @return the value, or null when the protocol declares none for {@link #sessionIndicatorRaw()}
     */
    public SessionIndicator sessionIndicator() {
        return SessionIndicator.get(sessionIndicatorRaw());
    }

    /**
     * Session Indicator value on messages from Participant to OPRA. 0x00 for regular trading session, 0x01 to 0x05 for Pre-Market trading session (Global Trading Hours).
     *
     * @return the value as it was sent
     */
    public short sessionIndicatorRaw() {
        return (short) (buffer.getByte(offset + SESSION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Optional reference number for use by the Participant. Does not need to be unique on a per security basis.
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security Symbol restricted to four characters for short quote messages (category 'q'). Left justified, space filled.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbolShort() {
        return securitySymbolShortView.wrap(buffer, offset + SECURITY_SYMBOL_SHORT_OFFSET);
    }

    /**
     * Security Symbol restricted to four characters for short quote messages (category 'q'). Left justified, space filled.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolShortRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_SYMBOL_SHORT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Expiration Month identifying Call or Put.
     *
     * @return the value, or null when the protocol declares none for {@link #expirationMonthRaw()}
     */
    public ExpirationMonth expirationMonth() {
        return ExpirationMonth.get(expirationMonthRaw());
    }

    /**
     * Expiration Month identifying Call or Put.
     *
     * @return the value as it was sent
     */
    public char expirationMonthRaw() {
        return (char) (buffer.getByte(offset + EXPIRATION_MONTH_OFFSET) & 0xFF);
    }

    /**
     * Day of the month the series expires. Hex 0x01 to 0x1F.
     *
     * @return the value
     */
    public short expirationDay() {
        return (short) (buffer.getByte(offset + EXPIRATION_DAY_OFFSET) & 0xFF);
    }

    /**
     * Year starting with year 2000. Hex 0x00 to 0x63.
     *
     * @return the value
     */
    public short expirationYear() {
        return (short) (buffer.getByte(offset + EXPIRATION_YEAR_OFFSET) & 0xFF);
    }

    /**
     * The Strike Price of the option series with implied Denominator Code A. Short quote variant.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_SHORT_DECIMALS
     */
    public int strikePriceShort() {
        return Codec.getShortBE(buffer, offset + STRIKE_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Bid Price with implied Premium Denominator Code B. Short quote variant.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public int bidPriceShort() {
        return Codec.getShortBE(buffer, offset + BID_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of contracts at the Bid Price. Short quote variant.
     *
     * @return the value
     */
    public int bidSizeShort() {
        return Codec.getShortBE(buffer, offset + BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Offer Price with implied Premium Denominator Code B. Short quote variant.
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_SHORT_DECIMALS
     */
    public int offerPriceShort() {
        return Codec.getShortBE(buffer, offset + OFFER_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of contracts at the Offer Price. Short quote variant.
     *
     * @return the value
     */
    public int offerSizeShort() {
        return Codec.getShortBE(buffer, offset + OFFER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        SessionIndicator sessionIndicator = sessionIndicator();
        if (sessionIndicator == null) {
            builder.append("sessionIndicator=").append(sessionIndicatorRaw());
        }
        else {
            builder.append("sessionIndicator=").append(sessionIndicator.name());
        }
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        builder.append(", securitySymbolShort=").append(securitySymbolShort());
        ExpirationMonth expirationMonth = expirationMonth();
        if (expirationMonth == null) {
            builder.append(", expirationMonth=").append(expirationMonthRaw());
        }
        else {
            builder.append(", expirationMonth=").append(expirationMonth.name());
        }
        builder.append(", expirationDay=").append(expirationDay());
        builder.append(", expirationYear=").append(expirationYear());
        builder.append(", strikePriceShort=").append(strikePriceShort());
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidSizeShort=").append(bidSizeShort());
        builder.append(", offerPriceShort=").append(offerPriceShort());
        builder.append(", offerSizeShort=").append(offerSizeShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
