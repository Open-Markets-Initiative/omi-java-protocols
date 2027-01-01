package omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.messages.application;

import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.enums.CallPutIndicator;
import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.enums.SymbolCondition;
import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.types.Codec;
import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.types.Flyweight;
import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.types.Message;
import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.types.TextView;

/**
 * Represents the OofSymbolMappingMessage message from the OofMulticastDepthOfBook protocol.
 *
 * <p>
 * An OOF Symbol Mapping message is used to map the 6 character multicast feed symbol field and options on futures name to the option contract and future underlying. The option contract is comprised of the strike price, put/call flag, options expiration date, and future underlying. The future underlying is comprised of the futures product and futures expiration date, which map to a futures symbol. This message can be sent either as a sequenced message or as an unsequenced message. It is sent as a sequenced message at system startup upon the beginning of a trading session or if an instrument is created or modified during a trading day. A new sequenced message may also be sent for a symbol that does not visibly change any attribute. A continuous loop of unsequenced symbol mapping messages (sequence = 0) is sent throughout the day at variable rates as bandwidth allows. The Time Offset field should be ignored on unsequenced messages. OOF Symbol Mapping messages are included in a spin response and will be disseminated before Complex Instrument Definition Expanded messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OofSymbolMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Oof Symbol Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #feedSymbol()} starts, from the message's start.
     */
    public static final int FEED_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #futuresProduct()} starts, from the message's start.
     */
    public static final int FUTURES_PRODUCT_OFFSET = 10;

    /**
     * Where {@link #futuresExpiration()} starts, from the message's start.
     */
    public static final int FUTURES_EXPIRATION_OFFSET = 18;

    /**
     * Where {@link #futuresSymbol()} starts, from the message's start.
     */
    public static final int FUTURES_SYMBOL_OFFSET = 22;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #callPutIndicator()} starts, from the message's start.
     */
    public static final int CALL_PUT_INDICATOR_OFFSET = 36;

    /**
     * Where {@link #optionsExpiration()} starts, from the message's start.
     */
    public static final int OPTIONS_EXPIRATION_OFFSET = 37;

    /**
     * Where {@link #optionsOnFuturesName()} starts, from the message's start.
     */
    public static final int OPTIONS_ON_FUTURES_NAME_OFFSET = 41;

    /**
     * Where {@link #symbolCondition()} starts, from the message's start.
     */
    public static final int SYMBOL_CONDITION_OFFSET = 57;

    private final TextView feedSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView futuresProductView = new TextView(8, (byte) ' ', false, true);

    private final TextView futuresSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView optionsOnFuturesNameView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OofSymbolMappingMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option symbol. Six character, base 62.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feedSymbol() {
        return feedSymbolView.wrap(buffer, offset + FEED_SYMBOL_OFFSET);
    }

    /**
     * Option symbol. Six character, base 62.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long feedSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + FEED_SYMBOL_OFFSET);
    }

    /**
     * Underlying futures contract product name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView futuresProduct() {
        return futuresProductView.wrap(buffer, offset + FUTURES_PRODUCT_OFFSET);
    }

    /**
     * Underlying futures contract product name.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long futuresProductRaw() {
        return Codec.getLongBE(buffer, offset + FUTURES_PRODUCT_OFFSET);
    }

    /**
     * Underlying futures contract expiration date.
     *
     * @return the value
     */
    public long futuresExpiration() {
        return Codec.getIntLE(buffer, offset + FUTURES_EXPIRATION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying Cboe-formatted futures contract symbol. Six character, base 62.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView futuresSymbol() {
        return futuresSymbolView.wrap(buffer, offset + FUTURES_SYMBOL_OFFSET);
    }

    /**
     * Underlying Cboe-formatted futures contract symbol. Six character, base 62.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long futuresSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + FUTURES_SYMBOL_OFFSET);
    }

    /**
     * Option contract strike price.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * C = Call P = Put
     *
     * @return the value, or null when the protocol declares none for {@link #callPutIndicatorRaw()}
     */
    public CallPutIndicator callPutIndicator() {
        return CallPutIndicator.get(callPutIndicatorRaw());
    }

    /**
     * C = Call P = Put
     *
     * @return the value as it was sent
     */
    public char callPutIndicatorRaw() {
        return (char) (buffer.getByte(offset + CALL_PUT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Options contract expiration date.
     *
     * @return the value
     */
    public long optionsExpiration() {
        return Codec.getIntLE(buffer, offset + OPTIONS_EXPIRATION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Textual symbol description comprising options product symbol, underlying futures expiration, put/call and the option strike price with two digits to the right of the decimal point. For example "UX1A/X4 C2000" represents the 20.00 strike Call option on the UX1A product with underlying futures expiration X4".
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionsOnFuturesName() {
        return optionsOnFuturesNameView.wrap(buffer, offset + OPTIONS_ON_FUTURES_NAME_OFFSET);
    }

    /**
     * N = Normal C = Closing Only
     *
     * @return the value, or null when the protocol declares none for {@link #symbolConditionRaw()}
     */
    public SymbolCondition symbolCondition() {
        return SymbolCondition.get(symbolConditionRaw());
    }

    /**
     * N = Normal C = Closing Only
     *
     * @return the value as it was sent
     */
    public char symbolConditionRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", feedSymbol=").append(feedSymbol());
        builder.append(", futuresProduct=").append(futuresProduct());
        builder.append(", futuresExpiration=").append(futuresExpiration());
        builder.append(", futuresSymbol=").append(futuresSymbol());
        builder.append(", strikePrice=").append(strikePrice());
        CallPutIndicator callPutIndicator = callPutIndicator();
        if (callPutIndicator == null) {
            builder.append(", callPutIndicator=").append(callPutIndicatorRaw());
        }
        else {
            builder.append(", callPutIndicator=").append(callPutIndicator.name());
        }
        builder.append(", optionsExpiration=").append(optionsExpiration());
        builder.append(", optionsOnFuturesName=").append(optionsOnFuturesName());
        SymbolCondition symbolCondition = symbolCondition();
        if (symbolCondition == null) {
            builder.append(", symbolCondition=").append(symbolConditionRaw());
        }
        else {
            builder.append(", symbolCondition=").append(symbolCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
