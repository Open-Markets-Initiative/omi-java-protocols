package omi.flyweights.siac.opra.input.obi.v5_1_a.messages.application;

import omi.flyweights.siac.opra.input.obi.v5_1_a.enums.ExpirationMonth;
import omi.flyweights.siac.opra.input.obi.v5_1_a.enums.PremiumPriceDenominatorCode;
import omi.flyweights.siac.opra.input.obi.v5_1_a.enums.SessionIndicator;
import omi.flyweights.siac.opra.input.obi.v5_1_a.enums.StrikePriceDenominatorCode;
import omi.flyweights.siac.opra.input.obi.v5_1_a.enums.TradingSessionIdentifier;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Codec;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Flyweight;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Message;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.TextView;

/**
 * Represents the EquityAndIndexLastSaleMessage message from the Input protocol.
 *
 * <p>
 * Equity and Index Last Sale message used to report equity and index options last sale information
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquityAndIndexLastSaleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equity And Index Last Sale Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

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
     * Where {@link #premiumPriceDenominatorCode()} starts, from the message's start.
     */
    public static final int PREMIUM_PRICE_DENOMINATOR_CODE_OFFSET = 23;

    /**
     * Where {@link #premiumPrice()} starts, from the message's start.
     */
    public static final int PREMIUM_PRICE_OFFSET = 24;

    /**
     * Where {@link #tradeIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_IDENTIFIER_OFFSET = 28;

    /**
     * Where {@link #tradingSessionIdentifier()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_IDENTIFIER_OFFSET = 32;

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquityAndIndexLastSaleMessage() {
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
     * Premium Price of the option.
     *
     * @return the value
     */
    public int premiumPrice() {
        return Codec.getIntBE(buffer, offset + PREMIUM_PRICE_OFFSET);
    }

    /**
     * Reserved for future use. Filled with Hex 0x00.
     *
     * @return the value
     */
    public long tradeIdentifier() {
        return Codec.getIntBE(buffer, offset + TRADE_IDENTIFIER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Field is used to indicate the applicable trading session for a trade.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdentifierRaw()}
     */
    public TradingSessionIdentifier tradingSessionIdentifier() {
        return TradingSessionIdentifier.get(tradingSessionIdentifierRaw());
    }

    /**
     * Field is used to indicate the applicable trading session for a trade.
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdentifierRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_IDENTIFIER_OFFSET) & 0xFF);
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
        PremiumPriceDenominatorCode premiumPriceDenominatorCode = premiumPriceDenominatorCode();
        if (premiumPriceDenominatorCode == null) {
            builder.append(", premiumPriceDenominatorCode=").append(premiumPriceDenominatorCodeRaw());
        }
        else {
            builder.append(", premiumPriceDenominatorCode=").append(premiumPriceDenominatorCode.name());
        }
        builder.append(", premiumPrice=").append(premiumPrice());
        builder.append(", tradeIdentifier=").append(tradeIdentifier());
        TradingSessionIdentifier tradingSessionIdentifier = tradingSessionIdentifier();
        if (tradingSessionIdentifier == null) {
            builder.append(", tradingSessionIdentifier=").append(tradingSessionIdentifierRaw());
        }
        else {
            builder.append(", tradingSessionIdentifier=").append(tradingSessionIdentifier.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
