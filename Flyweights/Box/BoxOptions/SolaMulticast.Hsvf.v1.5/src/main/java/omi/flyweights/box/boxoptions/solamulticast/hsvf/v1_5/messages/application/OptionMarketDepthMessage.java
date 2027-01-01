package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.ExpiryMonthCode;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.InstrumentStatusMarker;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.StrikePriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.groups.MarketDepthLevelEntry;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.groups.MarketDepthLevelList;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.DecodeException;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Message;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.TextView;

/**
 * Represents the OptionMarketDepthMessage message from the SolaMulticast protocol.
 *
 * <p>
 * Option Market Depth
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionMarketDepthMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Option Market Depth Message";

    /**
     * The least length of the message in bytes, with no Market Depth Level entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 23;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #rootSymbol()} starts, from the message's start.
     */
    public static final int ROOT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #expiryMonthCode()} starts, from the message's start.
     */
    public static final int EXPIRY_MONTH_CODE_OFFSET = 7;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 9;

    /**
     * Where {@link #strikePriceFractionIndicator()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_FRACTION_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #expiryYear()} starts, from the message's start.
     */
    public static final int EXPIRY_YEAR_OFFSET = 17;

    /**
     * Where {@link #expiryDay()} starts, from the message's start.
     */
    public static final int EXPIRY_DAY_OFFSET = 19;

    /**
     * Where {@link #instrumentStatusMarker()} starts, from the message's start.
     */
    public static final int INSTRUMENT_STATUS_MARKER_OFFSET = 21;

    /**
     * Where {@link #numberOfLevels()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEVELS_OFFSET = 22;

    /**
     * Where {@link #marketDepthLevel()} starts, from the message's start.
     */
    public static final int MARKET_DEPTH_LEVEL_OFFSET = 23;

    private final TextView rootSymbolView = new TextView(6, (byte) ' ', false, true);

    private final MarketDepthLevelList marketDepthLevelList = new MarketDepthLevelList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionMarketDepthMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Market Depth Level entries as {@link #numberOfLevels()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = MARKET_DEPTH_LEVEL_OFFSET + marketDepthLevelCount() * MarketDepthLevelEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long marketDepthLevelCount() {
        long count = numberOfLevels();
        if (count < 0) {
            throw new DecodeException("Option Market Depth Message counts its Market Depth Level entries in characters that are not digits");
        }
        return count;
    }

    /**
     * Q by default
     *
     * @return the character
     */
    public char exchangeId() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Root of the instrument group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootSymbol() {
        return rootSymbolView.wrap(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Root of the instrument group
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
     * Delivery month for the contract
     *
     * @return the value, or null when the protocol declares none for {@link #expiryMonthCodeRaw()}
     */
    public ExpiryMonthCode expiryMonthCode() {
        return ExpiryMonthCode.get(expiryMonthCodeRaw());
    }

    /**
     * Delivery month for the contract
     *
     * @return the value as it was sent
     */
    public char expiryMonthCodeRaw() {
        return (char) (buffer.getByte(offset + EXPIRY_MONTH_CODE_OFFSET) & 0xFF);
    }

    /**
     * Strike Price of the option in full
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long strikePrice() {
        return Codec.getDigits(buffer, offset + STRIKE_PRICE_OFFSET, 7);
    }

    /**
     * Defines the number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #strikePriceFractionIndicatorRaw()}
     */
    public StrikePriceFractionIndicator strikePriceFractionIndicator() {
        return StrikePriceFractionIndicator.get(strikePriceFractionIndicatorRaw());
    }

    /**
     * Defines the number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char strikePriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + STRIKE_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Expiration year of the leg of the Complex Order Instrument expiring first. Format is YY.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long expiryYear() {
        return Codec.getDigits(buffer, offset + EXPIRY_YEAR_OFFSET, 2);
    }

    /**
     * Expiry day of the leg of the Complex Order Instrument expiring first
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long expiryDay() {
        return Codec.getDigits(buffer, offset + EXPIRY_DAY_OFFSET, 2);
    }

    /**
     * Indicates instrument status
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentStatusMarkerRaw()}
     */
    public InstrumentStatusMarker instrumentStatusMarker() {
        return InstrumentStatusMarker.get(instrumentStatusMarkerRaw());
    }

    /**
     * Indicates instrument status
     *
     * @return the value as it was sent
     */
    public char instrumentStatusMarkerRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_STATUS_MARKER_OFFSET) & 0xFF);
    }

    /**
     * Number of level for the trading instrument
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfLevels() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_LEVELS_OFFSET, 1);
    }

    /**
     * Market Depth Level
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLevels()} counts
     */
    public MarketDepthLevelList marketDepthLevel() {
        return marketDepthLevelList.wrap(buffer, offset + MARKET_DEPTH_LEVEL_OFFSET, (int) marketDepthLevelCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", rootSymbol=").append(rootSymbol());
        ExpiryMonthCode expiryMonthCode = expiryMonthCode();
        if (expiryMonthCode == null) {
            builder.append(", expiryMonthCode=").append(expiryMonthCodeRaw());
        }
        else {
            builder.append(", expiryMonthCode=").append(expiryMonthCode.name());
        }
        builder.append(", strikePrice=");
        Codec.appendText(builder, buffer, offset + STRIKE_PRICE_OFFSET, 7);
        StrikePriceFractionIndicator strikePriceFractionIndicator = strikePriceFractionIndicator();
        if (strikePriceFractionIndicator == null) {
            builder.append(", strikePriceFractionIndicator=").append(strikePriceFractionIndicatorRaw());
        }
        else {
            builder.append(", strikePriceFractionIndicator=").append(strikePriceFractionIndicator.name());
        }
        builder.append(", expiryYear=");
        Codec.appendText(builder, buffer, offset + EXPIRY_YEAR_OFFSET, 2);
        builder.append(", expiryDay=");
        Codec.appendText(builder, buffer, offset + EXPIRY_DAY_OFFSET, 2);
        InstrumentStatusMarker instrumentStatusMarker = instrumentStatusMarker();
        if (instrumentStatusMarker == null) {
            builder.append(", instrumentStatusMarker=").append(instrumentStatusMarkerRaw());
        }
        else {
            builder.append(", instrumentStatusMarker=").append(instrumentStatusMarker.name());
        }
        builder.append(", numberOfLevels=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LEVELS_OFFSET, 1);
        builder.append(", marketDepthLevel=[");
        MarketDepthLevelList entries = marketDepthLevel();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
