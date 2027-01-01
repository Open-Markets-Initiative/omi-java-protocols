package omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_l.messages.application;

import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_l.enums.ClosingOnlyIndicator;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_l.enums.MarketId;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_l.enums.PriceScaleCode;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_l.enums.PutOrCall;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_l.enums.SeriesType;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_l.types.Codec;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_l.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_l.types.Message;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_l.types.TextView;

/**
 * Represents the OutrightSeriesIndexMappingMessage message from the DeepFeed protocol.
 *
 * <p>
 * Published over the real-time data channels at system startup or in the context of a refresh sequence. Provides referential data for a single specified options outright series.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OutrightSeriesIndexMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Outright Series Index Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 0;

    /**
     * Where {@link #seriesType()} starts, from the message's start.
     */
    public static final int SERIES_TYPE_OFFSET = 4;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 5;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 7;

    /**
     * Where {@link #optionSymbolRoot()} starts, from the message's start.
     */
    public static final int OPTION_SYMBOL_ROOT_OFFSET = 8;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 14;

    /**
     * Where {@link #underlyingIndex()} starts, from the message's start.
     */
    public static final int UNDERLYING_INDEX_OFFSET = 25;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 29;

    /**
     * Where {@link #contractMultiplier()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_OFFSET = 30;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 32;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 38;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 39;

    /**
     * Where {@link #closingOnlyIndicator()} starts, from the message's start.
     */
    public static final int CLOSING_ONLY_INDICATOR_OFFSET = 49;

    private final TextView optionSymbolRootView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView underlyingSymbolView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView strikePriceView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OutrightSeriesIndexMappingMessage() {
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
     * The unique ID of this series within this market.
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies series type.
     *
     * @return the value, or null when the protocol declares none for {@link #seriesTypeRaw()}
     */
    public SeriesType seriesType() {
        return SeriesType.get(seriesTypeRaw());
    }

    /**
     * Identifies series type.
     *
     * @return the value as it was sent
     */
    public short seriesTypeRaw() {
        return (short) (buffer.getByte(offset + SERIES_TYPE_OFFSET) & 0xFF);
    }

    /**
     * ID of the Originating Market.
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * ID of the Originating Market.
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * ID of the Originating matching engine server.
     *
     * @return the value
     */
    public short systemId() {
        return (short) (buffer.getByte(offset + SYSTEM_ID_OFFSET) & 0xFF);
    }

    /**
     * Root symbol for options in OCC symbology (EX. BRKB)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionSymbolRoot() {
        return optionSymbolRootView.wrap(buffer, offset + OPTION_SYMBOL_ROOT_OFFSET);
    }

    /**
     * Root symbol for options in OCC symbology (EX. BRKB)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionSymbolRootRaw() {
        return Codec.getUnsigned6BE(buffer, offset + OPTION_SYMBOL_ROOT_OFFSET);
    }

    /**
     * Underlying symbol for options in NYSE symbology (EX. BRK B)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Underlying stock mapping index
     *
     * @return the value
     */
    public long underlyingIndex() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Specifies placement of the decimal point in price fields for this security.
     *
     * @return the value, or null when the protocol declares none for {@link #priceScaleCodeRaw()}
     */
    public PriceScaleCode priceScaleCode() {
        return PriceScaleCode.get(priceScaleCodeRaw());
    }

    /**
     * Specifies placement of the decimal point in price fields for this security.
     *
     * @return the value as it was sent
     */
    public short priceScaleCodeRaw() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Number of Underlying shares per option contract
     *
     * @return the value
     */
    public int contractMultiplier() {
        return Codec.getShortLE(buffer, offset + CONTRACT_MULTIPLIER_OFFSET) & 0xFFFF;
    }

    /**
     * Option maturity date - YYMMDD
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long maturityDate() {
        return Codec.getClock(buffer, offset + MATURITY_DATE_OFFSET, 6, "eeoodd");
    }

    /**
     * Put or Call indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Put or Call indicator.
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Strike price. ASCII 0-9 with optional decimal point. EG:51.75, 123 (Option only)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strikePrice() {
        return strikePriceView.wrap(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Closing Only Indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #closingOnlyIndicatorRaw()}
     */
    public ClosingOnlyIndicator closingOnlyIndicator() {
        return ClosingOnlyIndicator.get(closingOnlyIndicatorRaw());
    }

    /**
     * Closing Only Indicator.
     *
     * @return the value as it was sent
     */
    public char closingOnlyIndicatorRaw() {
        return (char) (buffer.getByte(offset + CLOSING_ONLY_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seriesIndex=").append(seriesIndex());
        SeriesType seriesType = seriesType();
        if (seriesType == null) {
            builder.append(", seriesType=").append(seriesTypeRaw());
        }
        else {
            builder.append(", seriesType=").append(seriesType.name());
        }
        MarketId marketId = marketId();
        if (marketId == null) {
            builder.append(", marketId=").append(marketIdRaw());
        }
        else {
            builder.append(", marketId=").append(marketId.name());
        }
        builder.append(", systemId=").append(systemId());
        builder.append(", optionSymbolRoot=").append(optionSymbolRoot());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", underlyingIndex=").append(underlyingIndex());
        PriceScaleCode priceScaleCode = priceScaleCode();
        if (priceScaleCode == null) {
            builder.append(", priceScaleCode=").append(priceScaleCodeRaw());
        }
        else {
            builder.append(", priceScaleCode=").append(priceScaleCode.name());
        }
        builder.append(", contractMultiplier=").append(contractMultiplier());
        builder.append(", maturityDate=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OFFSET, 6);
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        ClosingOnlyIndicator closingOnlyIndicator = closingOnlyIndicator();
        if (closingOnlyIndicator == null) {
            builder.append(", closingOnlyIndicator=").append(closingOnlyIndicatorRaw());
        }
        else {
            builder.append(", closingOnlyIndicator=").append(closingOnlyIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
