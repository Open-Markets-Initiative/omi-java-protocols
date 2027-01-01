package omi.flyweights.siac.opra.input.obi.v5_1_b.messages.application;

import omi.flyweights.siac.opra.input.obi.v5_1_b.enums.ExpirationMonth;
import omi.flyweights.siac.opra.input.obi.v5_1_b.enums.PremiumPriceDenominatorCode;
import omi.flyweights.siac.opra.input.obi.v5_1_b.enums.SessionIndicator;
import omi.flyweights.siac.opra.input.obi.v5_1_b.enums.StrikePriceDenominatorCode;
import omi.flyweights.siac.opra.input.obi.v5_1_b.enums.UnderlyingPriceDenominatorCode;
import omi.flyweights.siac.opra.input.obi.v5_1_b.types.Codec;
import omi.flyweights.siac.opra.input.obi.v5_1_b.types.Flyweight;
import omi.flyweights.siac.opra.input.obi.v5_1_b.types.Message;
import omi.flyweights.siac.opra.input.obi.v5_1_b.types.TextView;

/**
 * Represents the EquityAndIndexEndOfDaySummaryMessage message from the Input protocol.
 *
 * <p>
 * Equity and Index End of Day Summary message providing per symbol open high low last net change and underlying information
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquityAndIndexEndOfDaySummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equity And Index End Of Day Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #sessionIndicator()} starts, from the message's start.
     */
    public static final int SESSION_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 5;

    /**
     * Where {@link #expirationMonth()} starts, from the message's start.
     */
    public static final int EXPIRATION_MONTH_OFFSET = 11;

    /**
     * Where {@link #expirationDay()} starts, from the message's start.
     */
    public static final int EXPIRATION_DAY_OFFSET = 12;

    /**
     * Where {@link #expirationYear()} starts, from the message's start.
     */
    public static final int EXPIRATION_YEAR_OFFSET = 13;

    /**
     * Where {@link #strikePriceDenominatorCode()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_DENOMINATOR_CODE_OFFSET = 14;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 15;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 19;

    /**
     * Where {@link #openInterestVolume()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_VOLUME_OFFSET = 23;

    /**
     * Where {@link #premiumPriceDenominatorCode()} starts, from the message's start.
     */
    public static final int PREMIUM_PRICE_DENOMINATOR_CODE_OFFSET = 27;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 28;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 32;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 36;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 40;

    /**
     * Where {@link #netChange()} starts, from the message's start.
     */
    public static final int NET_CHANGE_OFFSET = 44;

    /**
     * Where {@link #underlyingPriceDenominatorCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_PRICE_DENOMINATOR_CODE_OFFSET = 48;

    /**
     * Where {@link #underlyingPrice()} starts, from the message's start.
     */
    public static final int UNDERLYING_PRICE_OFFSET = 49;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 57;

    /**
     * Where {@link #offerPrice()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_OFFSET = 61;

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquityAndIndexEndOfDaySummaryMessage() {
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
     * The security symbol is used for Equity and Index options. It identifies the unique symbol assigned to the underlying security. Left justified, space filled.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * The security symbol is used for Equity and Index options. It identifies the unique symbol assigned to the underlying security. Left justified, space filled.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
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
     * Indicates the position of the floating decimal point within the Strike Price field.
     *
     * @return the value, or null when the protocol declares none for {@link #strikePriceDenominatorCodeRaw()}
     */
    public StrikePriceDenominatorCode strikePriceDenominatorCode() {
        return StrikePriceDenominatorCode.get(strikePriceDenominatorCodeRaw());
    }

    /**
     * Indicates the position of the floating decimal point within the Strike Price field.
     *
     * @return the value as it was sent
     */
    public char strikePriceDenominatorCodeRaw() {
        return (char) (buffer.getByte(offset + STRIKE_PRICE_DENOMINATOR_CODE_OFFSET) & 0xFF);
    }

    /**
     * The Strike Price of the option series.
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Number of contracts traded.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total open option contracts.
     *
     * @return the value
     */
    public long openInterestVolume() {
        return Codec.getIntBE(buffer, offset + OPEN_INTEREST_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the position of the floating decimal point within the Premium Price field.
     *
     * @return the value, or null when the protocol declares none for {@link #premiumPriceDenominatorCodeRaw()}
     */
    public PremiumPriceDenominatorCode premiumPriceDenominatorCode() {
        return PremiumPriceDenominatorCode.get(premiumPriceDenominatorCodeRaw());
    }

    /**
     * Indicates the position of the floating decimal point within the Premium Price field.
     *
     * @return the value as it was sent
     */
    public char premiumPriceDenominatorCodeRaw() {
        return (char) (buffer.getByte(offset + PREMIUM_PRICE_DENOMINATOR_CODE_OFFSET) & 0xFF);
    }

    /**
     * Opening price for the day.
     *
     * @return the value
     */
    public int openPrice() {
        return Codec.getIntBE(buffer, offset + OPEN_PRICE_OFFSET);
    }

    /**
     * Highest price paid during the day.
     *
     * @return the value
     */
    public int highPrice() {
        return Codec.getIntBE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * Lowest price paid during the day.
     *
     * @return the value
     */
    public int lowPrice() {
        return Codec.getIntBE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * Last price paid during the day.
     *
     * @return the value
     */
    public int lastPrice() {
        return Codec.getIntBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Change from previous day close.
     *
     * @return the value
     */
    public int netChange() {
        return Codec.getIntBE(buffer, offset + NET_CHANGE_OFFSET);
    }

    /**
     * Indicates the position of the floating decimal point within the Underlying Price field.
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingPriceDenominatorCodeRaw()}
     */
    public UnderlyingPriceDenominatorCode underlyingPriceDenominatorCode() {
        return UnderlyingPriceDenominatorCode.get(underlyingPriceDenominatorCodeRaw());
    }

    /**
     * Indicates the position of the floating decimal point within the Underlying Price field.
     *
     * @return the value as it was sent
     */
    public char underlyingPriceDenominatorCodeRaw() {
        return (char) (buffer.getByte(offset + UNDERLYING_PRICE_DENOMINATOR_CODE_OFFSET) & 0xFF);
    }

    /**
     * Price of the underlying security.
     *
     * @return the value
     */
    public long underlyingPrice() {
        return Codec.getLongBE(buffer, offset + UNDERLYING_PRICE_OFFSET);
    }

    /**
     * Represents the price at which a buyer is willing to buy an option.
     *
     * @return the value
     */
    public int bidPrice() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Represents the price at which a seller is offering to sell an option.
     *
     * @return the value
     */
    public int offerPrice() {
        return Codec.getIntBE(buffer, offset + OFFER_PRICE_OFFSET);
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
        builder.append(", securitySymbol=").append(securitySymbol());
        ExpirationMonth expirationMonth = expirationMonth();
        if (expirationMonth == null) {
            builder.append(", expirationMonth=").append(expirationMonthRaw());
        }
        else {
            builder.append(", expirationMonth=").append(expirationMonth.name());
        }
        builder.append(", expirationDay=").append(expirationDay());
        builder.append(", expirationYear=").append(expirationYear());
        StrikePriceDenominatorCode strikePriceDenominatorCode = strikePriceDenominatorCode();
        if (strikePriceDenominatorCode == null) {
            builder.append(", strikePriceDenominatorCode=").append(strikePriceDenominatorCodeRaw());
        }
        else {
            builder.append(", strikePriceDenominatorCode=").append(strikePriceDenominatorCode.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", volume=").append(volume());
        builder.append(", openInterestVolume=").append(openInterestVolume());
        PremiumPriceDenominatorCode premiumPriceDenominatorCode = premiumPriceDenominatorCode();
        if (premiumPriceDenominatorCode == null) {
            builder.append(", premiumPriceDenominatorCode=").append(premiumPriceDenominatorCodeRaw());
        }
        else {
            builder.append(", premiumPriceDenominatorCode=").append(premiumPriceDenominatorCode.name());
        }
        builder.append(", openPrice=").append(openPrice());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", netChange=").append(netChange());
        UnderlyingPriceDenominatorCode underlyingPriceDenominatorCode = underlyingPriceDenominatorCode();
        if (underlyingPriceDenominatorCode == null) {
            builder.append(", underlyingPriceDenominatorCode=").append(underlyingPriceDenominatorCodeRaw());
        }
        else {
            builder.append(", underlyingPriceDenominatorCode=").append(underlyingPriceDenominatorCode.name());
        }
        builder.append(", underlyingPrice=").append(underlyingPrice());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", offerPrice=").append(offerPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
