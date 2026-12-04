package omi.flyweights.omi.sbe.example.sbe.v2.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v2.enums.ExchangeId;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.OptionCallPut;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.TickerType;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Message;
import omi.flyweights.omi.sbe.example.sbe.v2.types.TextView;

/**
 * Represents the OpraOpenInterestMessage message from the Example protocol.
 *
 * <p>
 * OpraOpenInterestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpraOpenInterestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Opra Open Interest Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #tickerType()} starts, from the message's start.
     */
    public static final int TICKER_TYPE_OFFSET = 8;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 9;

    /**
     * Where {@link #tickerSymbol()} starts, from the message's start.
     */
    public static final int TICKER_SYMBOL_OFFSET = 13;

    /**
     * Where {@link #expiryYear()} starts, from the message's start.
     */
    public static final int EXPIRY_YEAR_OFFSET = 33;

    /**
     * Where {@link #expiryMonth()} starts, from the message's start.
     */
    public static final int EXPIRY_MONTH_OFFSET = 35;

    /**
     * Where {@link #expiryDay()} starts, from the message's start.
     */
    public static final int EXPIRY_DAY_OFFSET = 36;

    /**
     * Where {@link #optionStrike()} starts, from the message's start.
     */
    public static final int OPTION_STRIKE_OFFSET = 37;

    /**
     * The decimal places of {@link #optionStrike()}: its raw integer is the value times ten to this power.
     */
    public static final int OPTION_STRIKE_DECIMALS = 9;

    /**
     * Where {@link #optionCallPut()} starts, from the message's start.
     */
    public static final int OPTION_CALL_PUT_OFFSET = 45;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 46;

    /**
     * Where {@link #openInterestVolume()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_VOLUME_OFFSET = 54;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 58;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 62;

    private final TextView tickerSymbolView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpraOpenInterestMessage() {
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
     * instrumentId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * tickerType
     *
     * @return the value, or null when the protocol declares none for {@link #tickerTypeRaw()}
     */
    public TickerType tickerType() {
        return TickerType.get(tickerTypeRaw());
    }

    /**
     * tickerType
     *
     * @return the value as it was sent
     */
    public char tickerTypeRaw() {
        return (char) (buffer.getByte(offset + TICKER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * exchangeId
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * exchangeId
     *
     * @return the value as it was sent
     */
    public long exchangeIdRaw() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tickerSymbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tickerSymbol() {
        return tickerSymbolView.wrap(buffer, offset + TICKER_SYMBOL_OFFSET);
    }

    /**
     * expiryYear
     *
     * @return the value
     */
    public int expiryYear() {
        return Codec.getShortLE(buffer, offset + EXPIRY_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * expiryMonth
     *
     * @return the value
     */
    public short expiryMonth() {
        return (short) (buffer.getByte(offset + EXPIRY_MONTH_OFFSET) & 0xFF);
    }

    /**
     * expiryDay
     *
     * @return the value
     */
    public short expiryDay() {
        return (short) (buffer.getByte(offset + EXPIRY_DAY_OFFSET) & 0xFF);
    }

    /**
     * optionStrike
     *
     * @return the raw integer, the value times ten to the power of OPTION_STRIKE_DECIMALS
     */
    public long optionStrike() {
        return Codec.getLongLE(buffer, offset + OPTION_STRIKE_OFFSET);
    }

    /**
     * optionCallPut
     *
     * @return the value, or null when the protocol declares none for {@link #optionCallPutRaw()}
     */
    public OptionCallPut optionCallPut() {
        return OptionCallPut.get(optionCallPutRaw());
    }

    /**
     * optionCallPut
     *
     * @return the value as it was sent
     */
    public char optionCallPutRaw() {
        return (char) (buffer.getByte(offset + OPTION_CALL_PUT_OFFSET) & 0xFF);
    }

    /**
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * openInterestVolume
     *
     * @return the value
     */
    public long openInterestVolume() {
        return Codec.getIntLE(buffer, offset + OPEN_INTEREST_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * transactionId
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntLE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * participantReferenceNumber
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getIntLE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(Long.toUnsignedString(instrumentId()));
        TickerType tickerType = tickerType();
        if (tickerType == null) {
            builder.append(", tickerType=").append(tickerTypeRaw());
        }
        else {
            builder.append(", tickerType=").append(tickerType.name());
        }
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append(", exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append(", exchangeId=").append(exchangeId.name());
        }
        builder.append(", tickerSymbol=").append(tickerSymbol());
        builder.append(", expiryYear=").append(expiryYear());
        builder.append(", expiryMonth=").append(expiryMonth());
        builder.append(", expiryDay=").append(expiryDay());
        builder.append(", optionStrike=").append(optionStrike());
        OptionCallPut optionCallPut = optionCallPut();
        if (optionCallPut == null) {
            builder.append(", optionCallPut=").append(optionCallPutRaw());
        }
        else {
            builder.append(", optionCallPut=").append(optionCallPut.name());
        }
        builder.append(", timestamp=").append(timestamp());
        builder.append(", openInterestVolume=").append(openInterestVolume());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
