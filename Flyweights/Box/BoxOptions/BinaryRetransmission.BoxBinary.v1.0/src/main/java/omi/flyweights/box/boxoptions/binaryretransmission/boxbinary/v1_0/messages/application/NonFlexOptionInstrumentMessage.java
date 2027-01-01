package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.CallPutCode;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.OptionType;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.PostingAction;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.TextView;

/**
 * Represents the NonFlexOptionInstrumentMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * Non-FLEX Option Instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NonFlexOptionInstrumentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Non Flex Option Instrument Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #uniqueGroupId()} starts, from the message's start.
     */
    public static final int UNIQUE_GROUP_ID_OFFSET = 4;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 6;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #rootSymbol()} starts, from the message's start.
     */
    public static final int ROOT_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #expirationYear()} starts, from the message's start.
     */
    public static final int EXPIRATION_YEAR_OFFSET = 18;

    /**
     * Where {@link #expirationMonth()} starts, from the message's start.
     */
    public static final int EXPIRATION_MONTH_OFFSET = 20;

    /**
     * Where {@link #expirationDay()} starts, from the message's start.
     */
    public static final int EXPIRATION_DAY_OFFSET = 21;

    /**
     * Where {@link #callPutCode()} starts, from the message's start.
     */
    public static final int CALL_PUT_CODE_OFFSET = 22;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 23;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 32;

    /**
     * Where {@link #tickIncrementIndicator()} starts, from the message's start.
     */
    public static final int TICK_INCREMENT_INDICATOR_OFFSET = 42;

    /**
     * Where {@link #postingAction()} starts, from the message's start.
     */
    public static final int POSTING_ACTION_OFFSET = 44;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentIdView = new TextView(4, (byte) '0', true, false);

    private final TextView rootSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView tickIncrementIndicatorView = new TextView(2, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NonFlexOptionInstrumentMessage() {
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
     * System-wide unique identifier for the instrument
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * System-wide unique identifier of an Option Group related to an Underlying
     *
     * @return the value
     */
    public int uniqueGroupId() {
        return Codec.getShortLE(buffer, offset + UNIQUE_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Group identification within the Trading Slice
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identification within the Trading Slice
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Exchange code Identifying the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentId() {
        return instrumentIdView.wrap(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Exchange code Identifying the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentIdRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Root symbol of the Standard or Adjusted series Option / FLEX Option
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootSymbol() {
        return rootSymbolView.wrap(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Root symbol of the Standard or Adjusted series Option / FLEX Option
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Year of instrument expiration
     *
     * @return the value
     */
    public int expirationYear() {
        return Codec.getShortLE(buffer, offset + EXPIRATION_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * Month of instrument expiration from 01 to 12.
     *
     * @return the value
     */
    public short expirationMonth() {
        return (short) (buffer.getByte(offset + EXPIRATION_MONTH_OFFSET) & 0xFF);
    }

    /**
     * Day of instrument expiration from 01 to 31.
     *
     * @return the value
     */
    public short expirationDay() {
        return (short) (buffer.getByte(offset + EXPIRATION_DAY_OFFSET) & 0xFF);
    }

    /**
     * Call Put Code
     *
     * @return the value, or null when the protocol declares none for {@link #callPutCodeRaw()}
     */
    public CallPutCode callPutCode() {
        return CallPutCode.get(callPutCodeRaw());
    }

    /**
     * Call Put Code
     *
     * @return the value as it was sent
     */
    public short callPutCodeRaw() {
        return (short) (buffer.getByte(offset + CALL_PUT_CODE_OFFSET) & 0xFF);
    }

    /**
     * Option Type
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Option Type
     *
     * @return the value as it was sent
     */
    public short optionTypeRaw() {
        return (short) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Strike Price of the Option
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Underlying symbol represented by the Root Symbol of the option
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Defined in Tick Table (refer to Section 5.1)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tickIncrementIndicator() {
        return tickIncrementIndicatorView.wrap(buffer, offset + TICK_INCREMENT_INDICATOR_OFFSET);
    }

    /**
     * Defined in Tick Table (refer to Section 5.1)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tickIncrementIndicatorRaw() {
        return (Codec.getShortBE(buffer, offset + TICK_INCREMENT_INDICATOR_OFFSET) & 0xFFFFL);
    }

    /**
     * Posting Action
     *
     * @return the value, or null when the protocol declares none for {@link #postingActionRaw()}
     */
    public PostingAction postingAction() {
        return PostingAction.get(postingActionRaw());
    }

    /**
     * Posting Action
     *
     * @return the value as it was sent
     */
    public short postingActionRaw() {
        return (short) (buffer.getByte(offset + POSTING_ACTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("productId=").append(productId());
        builder.append(", uniqueGroupId=").append(uniqueGroupId());
        builder.append(", group=").append(group());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", rootSymbol=").append(rootSymbol());
        builder.append(", expirationYear=").append(expirationYear());
        builder.append(", expirationMonth=").append(expirationMonth());
        builder.append(", expirationDay=").append(expirationDay());
        CallPutCode callPutCode = callPutCode();
        if (callPutCode == null) {
            builder.append(", callPutCode=").append(callPutCodeRaw());
        }
        else {
            builder.append(", callPutCode=").append(callPutCode.name());
        }
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", tickIncrementIndicator=").append(tickIncrementIndicator());
        PostingAction postingAction = postingAction();
        if (postingAction == null) {
            builder.append(", postingAction=").append(postingActionRaw());
        }
        else {
            builder.append(", postingAction=").append(postingAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
