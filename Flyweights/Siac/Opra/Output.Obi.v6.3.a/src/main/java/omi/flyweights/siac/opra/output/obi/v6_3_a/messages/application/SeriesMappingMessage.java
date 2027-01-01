package omi.flyweights.siac.opra.output.obi.v6_3_a.messages.application;

import omi.flyweights.siac.opra.output.obi.v6_3_a.enums.ExpirationMonth;
import omi.flyweights.siac.opra.output.obi.v6_3_a.enums.StrikePriceDenominatorCode;
import omi.flyweights.siac.opra.output.obi.v6_3_a.types.Codec;
import omi.flyweights.siac.opra.output.obi.v6_3_a.types.Flyweight;
import omi.flyweights.siac.opra.output.obi.v6_3_a.types.Message;
import omi.flyweights.siac.opra.output.obi.v6_3_a.types.TextView;

/**
 * Represents the SeriesMappingMessage message from the Output protocol.
 *
 * <p>
 * Series Mapping Message. Used to report mapping information for each option series to the output line it is assigned for the current OPRA session. Dispatches on Category Message Type 'RA' (R + A).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 152;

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
    public static final int EXPIRATION_MONTH_OFFSET = 14;

    /**
     * Where {@link #expirationDay()} starts, from the message's start.
     */
    public static final int EXPIRATION_DAY_OFFSET = 15;

    /**
     * Where {@link #expirationYear()} starts, from the message's start.
     */
    public static final int EXPIRATION_YEAR_OFFSET = 16;

    /**
     * Where {@link #strikePriceDenominatorCode()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_DENOMINATOR_CODE_OFFSET = 17;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 18;

    /**
     * Where {@link #multicastLineNumber()} starts, from the message's start.
     */
    public static final int MULTICAST_LINE_NUMBER_OFFSET = 22;

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesMappingMessage() {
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
     * Multicast Line Number assigned to the option series (values between 1 and 96)
     *
     * @return the value
     */
    public int multicastLineNumber() {
        return Codec.getShortBE(buffer, offset + MULTICAST_LINE_NUMBER_OFFSET) & 0xFFFF;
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
        builder.append(", multicastLineNumber=").append(multicastLineNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
