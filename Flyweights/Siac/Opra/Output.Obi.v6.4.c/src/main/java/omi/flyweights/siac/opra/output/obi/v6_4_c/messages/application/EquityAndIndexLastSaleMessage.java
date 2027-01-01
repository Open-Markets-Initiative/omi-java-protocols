package omi.flyweights.siac.opra.output.obi.v6_4_c.messages.application;

import omi.flyweights.siac.opra.output.obi.v6_4_c.enums.ExpirationMonth;
import omi.flyweights.siac.opra.output.obi.v6_4_c.enums.PremiumPriceDenominatorCode;
import omi.flyweights.siac.opra.output.obi.v6_4_c.enums.StrikePriceDenominatorCode;
import omi.flyweights.siac.opra.output.obi.v6_4_c.enums.TradingSessionIdentifier;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.Codec;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.Flyweight;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.Message;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.TextView;

/**
 * Represents the EquityAndIndexLastSaleMessage message from the Output protocol.
 *
 * <p>
 * Equity and Index Last Sale Message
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
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #messageIndicator()} starts, from the message's start.
     */
    public static final int MESSAGE_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 1;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 5;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 9;

    /**
     * Where {@link #expirationMonth()} starts, from the message's start.
     */
    public static final int EXPIRATION_MONTH_OFFSET = 15;

    /**
     * Where {@link #expirationDay()} starts, from the message's start.
     */
    public static final int EXPIRATION_DAY_OFFSET = 16;

    /**
     * Where {@link #expirationYear()} starts, from the message's start.
     */
    public static final int EXPIRATION_YEAR_OFFSET = 17;

    /**
     * Where {@link #strikePriceDenominatorCode()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_DENOMINATOR_CODE_OFFSET = 18;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 19;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 23;

    /**
     * Where {@link #premiumPriceDenominatorCode()} starts, from the message's start.
     */
    public static final int PREMIUM_PRICE_DENOMINATOR_CODE_OFFSET = 27;

    /**
     * Where {@link #premiumPrice()} starts, from the message's start.
     */
    public static final int PREMIUM_PRICE_OFFSET = 28;

    /**
     * Where {@link #tradeIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_IDENTIFIER_OFFSET = 32;

    /**
     * Where {@link #tradingSessionIdentifier()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_IDENTIFIER_OFFSET = 36;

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
     * Message identifier
     *
     * @return the character
     */
    public char messageIndicator() {
        return (char) (buffer.getByte(offset + MESSAGE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reserved for Internal Use only
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The PRN is for optional use by the Participant
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the unique symbol assigned to the underlying security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the unique symbol assigned to the underlying security.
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
     * Indicates the expiration month and identifies the option as a Call or a Put.
     *
     * @return the value, or null when the protocol declares none for {@link #expirationMonthRaw()}
     */
    public ExpirationMonth expirationMonth() {
        return ExpirationMonth.get(expirationMonthRaw());
    }

    /**
     * Indicates the expiration month and identifies the option as a Call or a Put.
     *
     * @return the value as it was sent
     */
    public char expirationMonthRaw() {
        return (char) (buffer.getByte(offset + EXPIRATION_MONTH_OFFSET) & 0xFF);
    }

    /**
     * Contains Hex 0x01 to 0x1F (decimal 1 to 31), indicating the day of the month the series expires.
     *
     * @return the value
     */
    public short expirationDay() {
        return (short) (buffer.getByte(offset + EXPIRATION_DAY_OFFSET) & 0xFF);
    }

    /**
     * Contains Hex 0x00 to 0x63 (decimal 0 to 99). Represents the year, starting with year 2000.
     *
     * @return the value
     */
    public short expirationYear() {
        return (short) (buffer.getByte(offset + EXPIRATION_YEAR_OFFSET) & 0xFF);
    }

    /**
     * The Strike Price Denominator Code field indicates the position of the floating decimal point within the Strike Price field.
     *
     * @return the value, or null when the protocol declares none for {@link #strikePriceDenominatorCodeRaw()}
     */
    public StrikePriceDenominatorCode strikePriceDenominatorCode() {
        return StrikePriceDenominatorCode.get(strikePriceDenominatorCodeRaw());
    }

    /**
     * The Strike Price Denominator Code field indicates the position of the floating decimal point within the Strike Price field.
     *
     * @return the value as it was sent
     */
    public char strikePriceDenominatorCodeRaw() {
        return (char) (buffer.getByte(offset + STRIKE_PRICE_DENOMINATOR_CODE_OFFSET) & 0xFF);
    }

    /**
     * Represents the stated price per share for which the underlying security may be purchased (in the case of a call) or sold (in the case of a put) by the option holder upon exercise of the option contract.
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Represents the total number of contracts traded for an option in one trade, or the total number of contracts traded for an option for the entire trading day.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Represents the first price paid for an option during the trading day.
     *
     * @return the value, or null when the protocol declares none for {@link #premiumPriceDenominatorCodeRaw()}
     */
    public PremiumPriceDenominatorCode premiumPriceDenominatorCode() {
        return PremiumPriceDenominatorCode.get(premiumPriceDenominatorCodeRaw());
    }

    /**
     * Represents the first price paid for an option during the trading day.
     *
     * @return the value as it was sent
     */
    public char premiumPriceDenominatorCodeRaw() {
        return (char) (buffer.getByte(offset + PREMIUM_PRICE_DENOMINATOR_CODE_OFFSET) & 0xFF);
    }

    /**
     * Represents the price of an option contract, determined in the competitive marketplace, which the buyer of the option pays to the option writer for the rights conveyed by the option contract.
     *
     * @return the value
     */
    public int premiumPrice() {
        return Codec.getIntBE(buffer, offset + PREMIUM_PRICE_OFFSET);
    }

    /**
     * FOR FUTURE USE. Filled with Hex 0x00.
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
        builder.append("messageIndicator=").append(messageIndicator());
        builder.append(", transactionId=").append(transactionId());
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
