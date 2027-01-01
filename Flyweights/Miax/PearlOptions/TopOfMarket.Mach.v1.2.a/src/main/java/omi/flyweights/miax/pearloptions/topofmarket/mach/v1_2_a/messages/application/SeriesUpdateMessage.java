package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application;

import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.enums.ActiveOnPearl;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.enums.CallOrPut;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.enums.LiquidityAcceptanceIncrementIndicator;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.enums.LongTermOption;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.enums.OpeningUnderlyingMarketCode;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.enums.PearlBboPostingIncrementIndicator;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.enums.RestrictedOption;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.types.Codec;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.types.Flyweight;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.types.Message;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.types.TextView;

/**
 * Represents the SeriesUpdateMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate all Option series traded on Pearl for the current session. The product ID sent in this message is what will be disseminated in Top of Market BBO and Last Sale messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 4;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 19;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 25;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #callOrPut()} starts, from the message's start.
     */
    public static final int CALL_OR_PUT_OFFSET = 37;

    /**
     * Where {@link #openingTime()} starts, from the message's start.
     */
    public static final int OPENING_TIME_OFFSET = 38;

    /**
     * Where {@link #closingTime()} starts, from the message's start.
     */
    public static final int CLOSING_TIME_OFFSET = 46;

    /**
     * Where {@link #restrictedOption()} starts, from the message's start.
     */
    public static final int RESTRICTED_OPTION_OFFSET = 54;

    /**
     * Where {@link #longTermOption()} starts, from the message's start.
     */
    public static final int LONG_TERM_OPTION_OFFSET = 55;

    /**
     * Where {@link #activeOnPearl()} starts, from the message's start.
     */
    public static final int ACTIVE_ON_PEARL_OFFSET = 56;

    /**
     * Where {@link #pearlBboPostingIncrementIndicator()} starts, from the message's start.
     */
    public static final int PEARL_BBO_POSTING_INCREMENT_INDICATOR_OFFSET = 57;

    /**
     * Where {@link #liquidityAcceptanceIncrementIndicator()} starts, from the message's start.
     */
    public static final int LIQUIDITY_ACCEPTANCE_INCREMENT_INDICATOR_OFFSET = 58;

    /**
     * Where {@link #openingUnderlyingMarketCode()} starts, from the message's start.
     */
    public static final int OPENING_UNDERLYING_MARKET_CODE_OFFSET = 59;

    private final TextView underlyingSymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView securitySymbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesUpdateMessage() {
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
     * Time at which this product is added/updated on Pearl system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Pearl Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Stock Symbol for the option.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Option Security Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Option Security Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Expiration date of the option in YYYYMMDD format
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expirationDate() {
        return Codec.getClock(buffer, offset + EXPIRATION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Explicit strike price of the option. Refer to data types for field processing notes
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getIntLE(buffer, offset + STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option Type
     *
     * @return the value, or null when the protocol declares none for {@link #callOrPutRaw()}
     */
    public CallOrPut callOrPut() {
        return CallOrPut.get(callOrPutRaw());
    }

    /**
     * Option Type
     *
     * @return the value as it was sent
     */
    public char callOrPutRaw() {
        return (char) (buffer.getByte(offset + CALL_OR_PUT_OFFSET) & 0xFF);
    }

    /**
     * Expressed in HH:MM:SS format. Eg: 09:30:00
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long openingTime() {
        return Codec.getClock(buffer, offset + OPENING_TIME_OFFSET, 8, "hh:ii:ss");
    }

    /**
     * Expressed in HH:MM:SS format. Eg: 16:15:00
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long closingTime() {
        return Codec.getClock(buffer, offset + CLOSING_TIME_OFFSET, 8, "hh:ii:ss");
    }

    /**
     * Restricted Option indicator
     *
     * @return the value, or null when the protocol declares none for {@link #restrictedOptionRaw()}
     */
    public RestrictedOption restrictedOption() {
        return RestrictedOption.get(restrictedOptionRaw());
    }

    /**
     * Restricted Option indicator
     *
     * @return the value as it was sent
     */
    public char restrictedOptionRaw() {
        return (char) (buffer.getByte(offset + RESTRICTED_OPTION_OFFSET) & 0xFF);
    }

    /**
     * "Y" = Far month expiration (as defined by Pearl rules); "N" = Near month expiration (as defined by Pearl rules)
     *
     * @return the value, or null when the protocol declares none for {@link #longTermOptionRaw()}
     */
    public LongTermOption longTermOption() {
        return LongTermOption.get(longTermOptionRaw());
    }

    /**
     * "Y" = Far month expiration (as defined by Pearl rules); "N" = Near month expiration (as defined by Pearl rules)
     *
     * @return the value as it was sent
     */
    public char longTermOptionRaw() {
        return (char) (buffer.getByte(offset + LONG_TERM_OPTION_OFFSET) & 0xFF);
    }

    /**
     * Indicates if this symbol is tradable on Pearl in the current session
     *
     * @return the value, or null when the protocol declares none for {@link #activeOnPearlRaw()}
     */
    public ActiveOnPearl activeOnPearl() {
        return ActiveOnPearl.get(activeOnPearlRaw());
    }

    /**
     * Indicates if this symbol is tradable on Pearl in the current session
     *
     * @return the value as it was sent
     */
    public char activeOnPearlRaw() {
        return (char) (buffer.getByte(offset + ACTIVE_ON_PEARL_OFFSET) & 0xFF);
    }

    /**
     * This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Pearl
     *
     * @return the value, or null when the protocol declares none for {@link #pearlBboPostingIncrementIndicatorRaw()}
     */
    public PearlBboPostingIncrementIndicator pearlBboPostingIncrementIndicator() {
        return PearlBboPostingIncrementIndicator.get(pearlBboPostingIncrementIndicatorRaw());
    }

    /**
     * This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Pearl
     *
     * @return the value as it was sent
     */
    public char pearlBboPostingIncrementIndicatorRaw() {
        return (char) (buffer.getByte(offset + PEARL_BBO_POSTING_INCREMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * This is the Minimum Price Variation for Quote/Order acceptance as per Pearl rules
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityAcceptanceIncrementIndicatorRaw()}
     */
    public LiquidityAcceptanceIncrementIndicator liquidityAcceptanceIncrementIndicator() {
        return LiquidityAcceptanceIncrementIndicator.get(liquidityAcceptanceIncrementIndicatorRaw());
    }

    /**
     * This is the Minimum Price Variation for Quote/Order acceptance as per Pearl rules
     *
     * @return the value as it was sent
     */
    public char liquidityAcceptanceIncrementIndicatorRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_ACCEPTANCE_INCREMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Options opening will be triggered on receipt of Opening quote/trade from this Underlying market
     *
     * @return the value, or null when the protocol declares none for {@link #openingUnderlyingMarketCodeRaw()}
     */
    public OpeningUnderlyingMarketCode openingUnderlyingMarketCode() {
        return OpeningUnderlyingMarketCode.get(openingUnderlyingMarketCodeRaw());
    }

    /**
     * Options opening will be triggered on receipt of Opening quote/trade from this Underlying market
     *
     * @return the value as it was sent
     */
    public char openingUnderlyingMarketCodeRaw() {
        return (char) (buffer.getByte(offset + OPENING_UNDERLYING_MARKET_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", productId=").append(productId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expirationDate=");
        Codec.appendText(builder, buffer, offset + EXPIRATION_DATE_OFFSET, 8);
        builder.append(", strikePrice=").append(strikePrice());
        CallOrPut callOrPut = callOrPut();
        if (callOrPut == null) {
            builder.append(", callOrPut=").append(callOrPutRaw());
        }
        else {
            builder.append(", callOrPut=").append(callOrPut.name());
        }
        builder.append(", openingTime=");
        Codec.appendText(builder, buffer, offset + OPENING_TIME_OFFSET, 8);
        builder.append(", closingTime=");
        Codec.appendText(builder, buffer, offset + CLOSING_TIME_OFFSET, 8);
        RestrictedOption restrictedOption = restrictedOption();
        if (restrictedOption == null) {
            builder.append(", restrictedOption=").append(restrictedOptionRaw());
        }
        else {
            builder.append(", restrictedOption=").append(restrictedOption.name());
        }
        LongTermOption longTermOption = longTermOption();
        if (longTermOption == null) {
            builder.append(", longTermOption=").append(longTermOptionRaw());
        }
        else {
            builder.append(", longTermOption=").append(longTermOption.name());
        }
        ActiveOnPearl activeOnPearl = activeOnPearl();
        if (activeOnPearl == null) {
            builder.append(", activeOnPearl=").append(activeOnPearlRaw());
        }
        else {
            builder.append(", activeOnPearl=").append(activeOnPearl.name());
        }
        PearlBboPostingIncrementIndicator pearlBboPostingIncrementIndicator = pearlBboPostingIncrementIndicator();
        if (pearlBboPostingIncrementIndicator == null) {
            builder.append(", pearlBboPostingIncrementIndicator=").append(pearlBboPostingIncrementIndicatorRaw());
        }
        else {
            builder.append(", pearlBboPostingIncrementIndicator=").append(pearlBboPostingIncrementIndicator.name());
        }
        LiquidityAcceptanceIncrementIndicator liquidityAcceptanceIncrementIndicator = liquidityAcceptanceIncrementIndicator();
        if (liquidityAcceptanceIncrementIndicator == null) {
            builder.append(", liquidityAcceptanceIncrementIndicator=").append(liquidityAcceptanceIncrementIndicatorRaw());
        }
        else {
            builder.append(", liquidityAcceptanceIncrementIndicator=").append(liquidityAcceptanceIncrementIndicator.name());
        }
        OpeningUnderlyingMarketCode openingUnderlyingMarketCode = openingUnderlyingMarketCode();
        if (openingUnderlyingMarketCode == null) {
            builder.append(", openingUnderlyingMarketCode=").append(openingUnderlyingMarketCodeRaw());
        }
        else {
            builder.append(", openingUnderlyingMarketCode=").append(openingUnderlyingMarketCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
