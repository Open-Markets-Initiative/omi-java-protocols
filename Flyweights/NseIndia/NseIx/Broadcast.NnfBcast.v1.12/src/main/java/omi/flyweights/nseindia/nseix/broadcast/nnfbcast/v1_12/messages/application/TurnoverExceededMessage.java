package omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.enums.WarningType;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.TextView;

/**
 * Represents the TurnoverExceededMessage message from the Broadcast protocol.
 *
 * <p>
 * Broadcast when a broker's turnover limit is about to exceed or has exceeded, or when the broker is reactivated
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TurnoverExceededMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Turnover Exceeded Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #brokerCode()} starts, from the message's start.
     */
    public static final int BROKER_CODE_OFFSET = 0;

    /**
     * Where {@link #counterBrokerCode()} starts, from the message's start.
     */
    public static final int COUNTER_BROKER_CODE_OFFSET = 5;

    /**
     * Where {@link #warningType()} starts, from the message's start.
     */
    public static final int WARNING_TYPE_OFFSET = 10;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 12;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 16;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 22;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 32;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 36;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 40;

    /**
     * Where {@link #caLevel()} starts, from the message's start.
     */
    public static final int CA_LEVEL_OFFSET = 42;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 44;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 48;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 52;

    /**
     * Where {@link #finalValue()} starts, from the message's start.
     */
    public static final int FINAL_OFFSET = 56;

    /**
     * Where {@link #cFiller()} starts, from the message's start.
     */
    public static final int C_FILLER_OFFSET = 57;

    private final TextView brokerCodeView = new TextView(5, (byte) ' ', false, true);

    private final TextView counterBrokerCodeView = new TextView(5, (byte) ' ', false, true);

    private final TextView instrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView optionTypeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TurnoverExceededMessage() {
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
     * Broker about to exceed or exceeding the turnover limit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerCode() {
        return brokerCodeView.wrap(buffer, offset + BROKER_CODE_OFFSET);
    }

    /**
     * Broker about to exceed or exceeding the turnover limit
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BROKER_CODE_OFFSET);
    }

    /**
     * Not in use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterBrokerCode() {
        return counterBrokerCodeView.wrap(buffer, offset + COUNTER_BROKER_CODE_OFFSET);
    }

    /**
     * Not in use
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterBrokerCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + COUNTER_BROKER_CODE_OFFSET);
    }

    /**
     * Whether the turnover limit is about to exceed or has exceeded
     *
     * @return the value, or null when the protocol declares none for {@link #warningTypeRaw()}
     */
    public WarningType warningType() {
        return WarningType.get(warningTypeRaw());
    }

    /**
     * Whether the turnover limit is about to exceed or has exceeded
     *
     * @return the value as it was sent
     */
    public short warningTypeRaw() {
        return Codec.getShortBE(buffer, offset + WARNING_TYPE_OFFSET);
    }

    /**
     * Token number of the security, unique for a symbol and series
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Type of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Type of the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentNameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Symbol of the security last traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Last date of trading before any corporate action
     *
     * @return the value
     */
    public int expiryDate() {
        return Codec.getIntBE(buffer, offset + EXPIRY_DATE_OFFSET);
    }

    /**
     * Strike price of the contract last traded
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Option type of the contract last traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionType() {
        return optionTypeView.wrap(buffer, offset + OPTION_TYPE_OFFSET);
    }

    /**
     * Option type of the contract last traded
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionTypeRaw() {
        return (Codec.getShortBE(buffer, offset + OPTION_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Corporate action level
     *
     * @return the value
     */
    public short caLevel() {
        return Codec.getShortBE(buffer, offset + CA_LEVEL_OFFSET);
    }

    /**
     * Trade number the broker last traded in
     *
     * @return the value
     */
    public int tradeNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_NUMBER_OFFSET);
    }

    /**
     * Price of the trade
     *
     * @return the value
     */
    public int tradePrice() {
        return Codec.getIntBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Quantity of the trade
     *
     * @return the value
     */
    public int tradeVolume() {
        return Codec.getIntBE(buffer, offset + TRADE_VOLUME_OFFSET);
    }

    /**
     * Whether it is the final auction trade
     *
     * @return the character
     */
    public char finalValue() {
        return (char) (buffer.getByte(offset + FINAL_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the character
     */
    public char cFiller() {
        return (char) (buffer.getByte(offset + C_FILLER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerCode=").append(brokerCode());
        builder.append(", counterBrokerCode=").append(counterBrokerCode());
        WarningType warningType = warningType();
        if (warningType == null) {
            builder.append(", warningType=").append(warningTypeRaw());
        }
        else {
            builder.append(", warningType=").append(warningType.name());
        }
        builder.append(", token=").append(token());
        builder.append(", instrumentName=").append(instrumentName());
        builder.append(", symbol=").append(symbol());
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", optionType=").append(optionType());
        builder.append(", caLevel=").append(caLevel());
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", tradeVolume=").append(tradeVolume());
        builder.append(", finalValue=").append(finalValue());
        builder.append(", cFiller=").append(cFiller());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
