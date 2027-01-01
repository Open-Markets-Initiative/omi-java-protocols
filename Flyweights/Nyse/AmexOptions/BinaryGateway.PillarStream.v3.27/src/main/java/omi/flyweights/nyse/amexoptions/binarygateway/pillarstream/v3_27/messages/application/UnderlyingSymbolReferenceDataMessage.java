package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.TestSymbolIndicator;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.UnderlyingType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.TextView;

/**
 * Represents the UnderlyingSymbolReferenceDataMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Publishes reference data for each underlying symbol configured for trading
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingSymbolReferenceDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Symbol Reference Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #transactTimeU()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_U_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #nyseSymbol()} starts, from the message's start.
     */
    public static final int NYSE_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #listedMic()} starts, from the message's start.
     */
    public static final int LISTED_MIC_OFFSET = 36;

    /**
     * Where {@link #underlyingType()} starts, from the message's start.
     */
    public static final int UNDERLYING_TYPE_OFFSET = 40;

    /**
     * Where {@link #maxOrderPrice()} starts, from the message's start.
     */
    public static final int MAX_ORDER_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #maxOrderPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_ORDER_PRICE_DECIMALS = 8;

    /**
     * Where {@link #mpvClassId()} starts, from the message's start.
     */
    public static final int MPV_CLASS_ID_OFFSET = 49;

    /**
     * Where {@link #testSymbolIndicator()} starts, from the message's start.
     */
    public static final int TEST_SYMBOL_INDICATOR_OFFSET = 51;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 52;

    /**
     * Where {@link #legalWidthMultiplier()} starts, from the message's start.
     */
    public static final int LEGAL_WIDTH_MULTIPLIER_OFFSET = 53;

    private final TextView nyseSymbolView = new TextView(24, (byte) ' ', false, true);

    private final TextView listedMicView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingSymbolReferenceDataMessage() {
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
     * Exchange application time
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long transactTimeU() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_U_OFFSET);
    }

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Pillar market data symbology
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nyseSymbol() {
        return nyseSymbolView.wrap(buffer, offset + NYSE_SYMBOL_OFFSET);
    }

    /**
     * Market Identifier Code of the primary market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView listedMic() {
        return listedMicView.wrap(buffer, offset + LISTED_MIC_OFFSET);
    }

    /**
     * Market Identifier Code of the primary market
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long listedMicRaw() {
        return (Codec.getIntBE(buffer, offset + LISTED_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Type of the underlying security
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingTypeRaw()}
     */
    public UnderlyingType underlyingType() {
        return UnderlyingType.get(underlyingTypeRaw());
    }

    /**
     * Type of the underlying security
     *
     * @return the value as it was sent
     */
    public char underlyingTypeRaw() {
        return (char) (buffer.getByte(offset + UNDERLYING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Maximum allowable order entry price
     *
     * @return the raw integer, the value times ten to the power of MAX_ORDER_PRICE_DECIMALS
     */
    public long maxOrderPrice() {
        return Codec.getLongLE(buffer, offset + MAX_ORDER_PRICE_OFFSET);
    }

    /**
     * Identification number of the MPV class
     *
     * @return the value
     */
    public int mpvClassId() {
        return Codec.getShortLE(buffer, offset + MPV_CLASS_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates whether the symbol is a production or test symbol
     *
     * @return the value, or null when the protocol declares none for {@link #testSymbolIndicatorRaw()}
     */
    public TestSymbolIndicator testSymbolIndicator() {
        return TestSymbolIndicator.get(testSymbolIndicatorRaw());
    }

    /**
     * Indicates whether the symbol is a production or test symbol
     *
     * @return the value as it was sent
     */
    public short testSymbolIndicatorRaw() {
        return (short) (buffer.getByte(offset + TEST_SYMBOL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Transaction channel identifier of the underlying
     *
     * @return the value
     */
    public short channelId() {
        return (short) (buffer.getByte(offset + CHANNEL_ID_OFFSET) & 0xFF);
    }

    /**
     * Multiplier applied to standard legal width auctions and quoting obligations
     *
     * @return the value
     */
    public short legalWidthMultiplier() {
        return (short) (buffer.getByte(offset + LEGAL_WIDTH_MULTIPLIER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTimeU=").append(Long.toUnsignedString(transactTimeU()));
        builder.append(", symbolId=").append(symbolId());
        builder.append(", nyseSymbol=").append(nyseSymbol());
        builder.append(", listedMic=").append(listedMic());
        UnderlyingType underlyingType = underlyingType();
        if (underlyingType == null) {
            builder.append(", underlyingType=").append(underlyingTypeRaw());
        }
        else {
            builder.append(", underlyingType=").append(underlyingType.name());
        }
        builder.append(", maxOrderPrice=").append(maxOrderPrice());
        builder.append(", mpvClassId=").append(mpvClassId());
        TestSymbolIndicator testSymbolIndicator = testSymbolIndicator();
        if (testSymbolIndicator == null) {
            builder.append(", testSymbolIndicator=").append(testSymbolIndicatorRaw());
        }
        else {
            builder.append(", testSymbolIndicator=").append(testSymbolIndicator.name());
        }
        builder.append(", channelId=").append(channelId());
        builder.append(", legalWidthMultiplier=").append(legalWidthMultiplier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
