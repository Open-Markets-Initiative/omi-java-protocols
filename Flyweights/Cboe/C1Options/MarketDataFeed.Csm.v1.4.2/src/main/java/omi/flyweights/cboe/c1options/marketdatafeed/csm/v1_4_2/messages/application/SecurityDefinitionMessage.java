package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums.ExerciseStyle;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums.PutOrCall;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums.SecurityExchange;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.SecurityDefinitionLegEntry;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.SecurityDefinitionLegList;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Codec;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.DecodeException;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Flyweight;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.TextView;

/**
 * Represents the SecurityDefinitionMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * Security definitions describe an exchange’s products by name and trading parameters and associates those products with a product security ID.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 61;

    /**
     * Where {@link #securityTypeSecurityTypeLength()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_SECURITY_TYPE_LENGTH_OFFSET = 0;

    /**
     * Where {@link #securityTypeText()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_TEXT_OFFSET = 1;

    private final TextView securityTypeTextView = new TextView(0, (byte) ' ', false, false);

    private final TextView symbolTextView = new TextView(0, (byte) ' ', false, false);

    private final TextView targetLocationIdTextView = new TextView(0, (byte) ' ', false, false);

    private final TextView currencyCodeTextView = new TextView(0, (byte) ' ', false, false);

    private final TextView underlyingSymbolTextView = new TextView(0, (byte) ' ', false, false);

    private final TextView underlyingTypeTextView = new TextView(0, (byte) ' ', false, false);

    private final SecurityDefinitionLegList securityDefinitionLegList = new SecurityDefinitionLegList();

    private int securityTypeTextStart;

    private int securityTypeTextEnd;

    private int symbolTextStart;

    private int symbolTextEnd;

    private int targetLocationIdTextStart;

    private int targetLocationIdTextEnd;

    private int currencyCodeTextStart;

    private int currencyCodeTextEnd;

    private int underlyingSymbolTextStart;

    private int underlyingSymbolTextEnd;

    private int underlyingTypeTextStart;

    private int underlyingTypeTextEnd;

    private int securityDefinitionLegStart;

    private int securityDefinitionLegCount;

    private int securityDefinitionLegStride;

    private int securityDefinitionLegEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = SECURITY_TYPE_TEXT_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityTypeSecurityTypeLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Security Type Text of " + count + " bytes");
        }
        securityTypeTextStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityTypeTextEnd = (int) at;

        at = securityTypeTextEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Symbol Text of " + count + " bytes");
        }
        symbolTextStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolTextEnd = (int) at;

        at = symbolTextEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = targetLocationIdTargetLocationIdLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Target Location Id Text of " + count + " bytes");
        }
        targetLocationIdTextStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        targetLocationIdTextEnd = (int) at;

        at = targetLocationIdTextEnd + 50;
        if (end - offset < at) {
            return (int) at;
        }
        count = currencyCodeCurrencyCodeLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Currency Code Text of " + count + " bytes");
        }
        currencyCodeTextStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        currencyCodeTextEnd = (int) at;

        at = currencyCodeTextEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = underlyingSymbolUnderlyingSymbolLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Underlying Symbol Text of " + count + " bytes");
        }
        underlyingSymbolTextStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        underlyingSymbolTextEnd = (int) at;

        at = underlyingSymbolTextEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = underlyingTypeUnderlyingTypeLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Underlying Type Text of " + count + " bytes");
        }
        underlyingTypeTextStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        underlyingTypeTextEnd = (int) at;

        at = underlyingTypeTextEnd + 5;
        if (end - offset < at) {
            return (int) at;
        }
        count = noLegs();
        stride = SecurityDefinitionLegEntry.BYTE_LENGTH;
        securityDefinitionLegStart = (int) at;
        securityDefinitionLegCount = (int) count;
        securityDefinitionLegStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityDefinitionLegEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Security Type Length
     *
     * @return the value
     */
    public short securityTypeSecurityTypeLength() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_SECURITY_TYPE_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Security Type Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView securityTypeText() {
        return securityTypeTextView.wrap(buffer, offset + SECURITY_TYPE_TEXT_OFFSET, securityTypeTextEnd - securityTypeTextStart);
    }

    /**
     * Security Exchange
     *
     * @return the value, or null when the protocol declares none for {@link #securityExchangeRaw()}
     */
    public SecurityExchange securityExchange() {
        return SecurityExchange.get(securityExchangeRaw());
    }

    /**
     * Security Exchange
     *
     * @return the value as it was sent
     */
    public char securityExchangeRaw() {
        return (char) (buffer.getByte(offset + offsetOfSecurityExchange()) & 0xFF);
    }

    private int offsetOfSecurityExchange() {
        return securityTypeTextEnd;
    }

    /**
     * Symbol of the class
     *
     * @return the value
     */
    public short symbolSymbolLength() {
        return (short) (buffer.getByte(offset + offsetOfSymbolSymbolLength()) & 0xFF);
    }

    private int offsetOfSymbolSymbolLength() {
        return securityTypeTextEnd + 1;
    }

    /**
     * Symbol of the class
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolText() {
        return symbolTextView.wrap(buffer, offset + offsetOfSymbolText(), symbolTextEnd - symbolTextStart);
    }

    private int offsetOfSymbolText() {
        return securityTypeTextEnd + 2;
    }

    /**
     * Target Location Id Length
     *
     * @return the value
     */
    public short targetLocationIdTargetLocationIdLength() {
        return (short) (buffer.getByte(offset + offsetOfTargetLocationIdTargetLocationIdLength()) & 0xFF);
    }

    private int offsetOfTargetLocationIdTargetLocationIdLength() {
        return symbolTextEnd;
    }

    /**
     * Target Location Id Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView targetLocationIdText() {
        return targetLocationIdTextView.wrap(buffer, offset + offsetOfTargetLocationIdText(), targetLocationIdTextEnd - targetLocationIdTextStart);
    }

    private int offsetOfTargetLocationIdText() {
        return symbolTextEnd + 1;
    }

    /**
     * Class key
     *
     * @return the value
     */
    public long classKey() {
        return Codec.getIntBE(buffer, offset + offsetOfClassKey()) & 0xFFFFFFFFL;
    }

    private int offsetOfClassKey() {
        return targetLocationIdTextEnd;
    }

    /**
     * Product key
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntBE(buffer, offset + offsetOfSecurityId()) & 0xFFFFFFFFL;
    }

    private int offsetOfSecurityId() {
        return targetLocationIdTextEnd + 4;
    }

    /**
     * Expiration date: Format is “YYYYMMDD”. This field is required for options and futures
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maturityDate() {
        return Codec.getLongBE(buffer, offset + offsetOfMaturityDate());
    }

    private int offsetOfMaturityDate() {
        return targetLocationIdTextEnd + 8;
    }

    /**
     * Specifies how to interpret the value in the StrikePrice field.
     *
     * @return the value
     */
    public short priceType() {
        return (short) (buffer.getByte(offset + offsetOfPriceType()) & 0xFF);
    }

    private int offsetOfPriceType() {
        return targetLocationIdTextEnd + 16;
    }

    /**
     * First byte is the exponent, last 4 bytes are the mantissa. This field is required for options
     *
     * @return the value
     */
    public byte strikePriceExponent() {
        return buffer.getByte(offset + offsetOfStrikePriceExponent());
    }

    private int offsetOfStrikePriceExponent() {
        return targetLocationIdTextEnd + 17;
    }

    /**
     * First byte is the exponent, last 4 bytes are the mantissa. This field is required for options
     *
     * @return the value
     */
    public int strikePriceMantissa() {
        return Codec.getIntBE(buffer, offset + offsetOfStrikePriceMantissa());
    }

    private int offsetOfStrikePriceMantissa() {
        return targetLocationIdTextEnd + 18;
    }

    /**
     * This field is required for options.
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * This field is required for options.
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + offsetOfPutOrCall()) & 0xFF);
    }

    private int offsetOfPutOrCall() {
        return targetLocationIdTextEnd + 22;
    }

    /**
     * The multiple by which the strike price can be
     *
     * @return the value
     */
    public byte minimumStrikePriceFractionExponent() {
        return buffer.getByte(offset + offsetOfMinimumStrikePriceFractionExponent());
    }

    private int offsetOfMinimumStrikePriceFractionExponent() {
        return targetLocationIdTextEnd + 23;
    }

    /**
     * The multiple by which the strike price can be
     *
     * @return the value
     */
    public int minimumStrikePriceFractionMantissa() {
        return Codec.getIntBE(buffer, offset + offsetOfMinimumStrikePriceFractionMantissa());
    }

    private int offsetOfMinimumStrikePriceFractionMantissa() {
        return targetLocationIdTextEnd + 24;
    }

    /**
     * The maximum allowable strike price.
     *
     * @return the value
     */
    public byte maxStrikePriceExponent() {
        return buffer.getByte(offset + offsetOfMaxStrikePriceExponent());
    }

    private int offsetOfMaxStrikePriceExponent() {
        return targetLocationIdTextEnd + 28;
    }

    /**
     * The maximum allowable strike price.
     *
     * @return the value
     */
    public int maxStrikePriceMantissa() {
        return Codec.getIntBE(buffer, offset + offsetOfMaxStrikePriceMantissa());
    }

    private int offsetOfMaxStrikePriceMantissa() {
        return targetLocationIdTextEnd + 29;
    }

    /**
     * The premium price where above and below fractions take effect.
     *
     * @return the value
     */
    public byte premiumBreakPointExponent() {
        return buffer.getByte(offset + offsetOfPremiumBreakPointExponent());
    }

    private int offsetOfPremiumBreakPointExponent() {
        return targetLocationIdTextEnd + 33;
    }

    /**
     * The premium price where above and below fractions take effect.
     *
     * @return the value
     */
    public int premiumBreakPointMantissa() {
        return Codec.getIntBE(buffer, offset + offsetOfPremiumBreakPointMantissa());
    }

    private int offsetOfPremiumBreakPointMantissa() {
        return targetLocationIdTextEnd + 34;
    }

    /**
     * The multiple that premium can be when above the break point.
     *
     * @return the value
     */
    public byte minimumAbovePremiumFractionExponent() {
        return buffer.getByte(offset + offsetOfMinimumAbovePremiumFractionExponent());
    }

    private int offsetOfMinimumAbovePremiumFractionExponent() {
        return targetLocationIdTextEnd + 38;
    }

    /**
     * The multiple that premium can be when above the break point.
     *
     * @return the value
     */
    public int minimumAbovePremiumFractionMantissa() {
        return Codec.getIntBE(buffer, offset + offsetOfMinimumAbovePremiumFractionMantissa());
    }

    private int offsetOfMinimumAbovePremiumFractionMantissa() {
        return targetLocationIdTextEnd + 39;
    }

    /**
     * The multiple that premium can be when below the break point.
     *
     * @return the value
     */
    public byte minimumBelowPremiumFractionExponent() {
        return buffer.getByte(offset + offsetOfMinimumBelowPremiumFractionExponent());
    }

    private int offsetOfMinimumBelowPremiumFractionExponent() {
        return targetLocationIdTextEnd + 43;
    }

    /**
     * The multiple that premium can be when below the break point.
     *
     * @return the value
     */
    public int minimumBelowPremiumFractionMantissa() {
        return Codec.getIntBE(buffer, offset + offsetOfMinimumBelowPremiumFractionMantissa());
    }

    private int offsetOfMinimumBelowPremiumFractionMantissa() {
        return targetLocationIdTextEnd + 44;
    }

    /**
     * Exercise Style
     *
     * @return the value, or null when the protocol declares none for {@link #exerciseStyleRaw()}
     */
    public ExerciseStyle exerciseStyle() {
        return ExerciseStyle.get(exerciseStyleRaw());
    }

    /**
     * Exercise Style
     *
     * @return the value as it was sent
     */
    public short exerciseStyleRaw() {
        return (short) (buffer.getByte(offset + offsetOfExerciseStyle()) & 0xFF);
    }

    private int offsetOfExerciseStyle() {
        return targetLocationIdTextEnd + 48;
    }

    /**
     * Not used
     *
     * @return the value
     */
    public short currencyCodeCurrencyCodeLength() {
        return (short) (buffer.getByte(offset + offsetOfCurrencyCodeCurrencyCodeLength()) & 0xFF);
    }

    private int offsetOfCurrencyCodeCurrencyCodeLength() {
        return targetLocationIdTextEnd + 49;
    }

    /**
     * Not used
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView currencyCodeText() {
        return currencyCodeTextView.wrap(buffer, offset + offsetOfCurrencyCodeText(), currencyCodeTextEnd - currencyCodeTextStart);
    }

    private int offsetOfCurrencyCodeText() {
        return targetLocationIdTextEnd + 50;
    }

    /**
     * The underlying symbol
     *
     * @return the value
     */
    public short underlyingSymbolUnderlyingSymbolLength() {
        return (short) (buffer.getByte(offset + offsetOfUnderlyingSymbolUnderlyingSymbolLength()) & 0xFF);
    }

    private int offsetOfUnderlyingSymbolUnderlyingSymbolLength() {
        return currencyCodeTextEnd;
    }

    /**
     * The underlying symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView underlyingSymbolText() {
        return underlyingSymbolTextView.wrap(buffer, offset + offsetOfUnderlyingSymbolText(), underlyingSymbolTextEnd - underlyingSymbolTextStart);
    }

    private int offsetOfUnderlyingSymbolText() {
        return currencyCodeTextEnd + 1;
    }

    /**
     * Underlying Type Length
     *
     * @return the value
     */
    public short underlyingTypeUnderlyingTypeLength() {
        return (short) (buffer.getByte(offset + offsetOfUnderlyingTypeUnderlyingTypeLength()) & 0xFF);
    }

    private int offsetOfUnderlyingTypeUnderlyingTypeLength() {
        return underlyingSymbolTextEnd;
    }

    /**
     * Underlying Type Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView underlyingTypeText() {
        return underlyingTypeTextView.wrap(buffer, offset + offsetOfUnderlyingTypeText(), underlyingTypeTextEnd - underlyingTypeTextStart);
    }

    private int offsetOfUnderlyingTypeText() {
        return underlyingSymbolTextEnd + 1;
    }

    /**
     * The number of contracts per unit of size
     *
     * @return the value
     */
    public long contractSize() {
        return Codec.getIntBE(buffer, offset + offsetOfContractSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfContractSize() {
        return underlyingTypeTextEnd;
    }

    /**
     * Num. of Legs in a strategy product. Only used for products that contain legs such as strategies. Will not exceed 255.
     *
     * @return the value
     */
    public short noLegs() {
        return (short) (buffer.getByte(offset + offsetOfNoLegs()) & 0xFF);
    }

    private int offsetOfNoLegs() {
        return underlyingTypeTextEnd + 4;
    }

    /**
     * Security Definition Leg
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLegs()} counts
     */
    public SecurityDefinitionLegList securityDefinitionLeg() {
        return securityDefinitionLegList.wrap(buffer, offset + securityDefinitionLegStart, securityDefinitionLegCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityTypeSecurityTypeLength=").append(securityTypeSecurityTypeLength());
        builder.append(", securityTypeText=").append(securityTypeText());
        SecurityExchange securityExchange = securityExchange();
        if (securityExchange == null) {
            builder.append(", securityExchange=").append(securityExchangeRaw());
        }
        else {
            builder.append(", securityExchange=").append(securityExchange.name());
        }
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolText=").append(symbolText());
        builder.append(", targetLocationIdTargetLocationIdLength=").append(targetLocationIdTargetLocationIdLength());
        builder.append(", targetLocationIdText=").append(targetLocationIdText());
        builder.append(", classKey=").append(classKey());
        builder.append(", securityId=").append(securityId());
        builder.append(", maturityDate=").append(Long.toUnsignedString(maturityDate()));
        builder.append(", priceType=").append(priceType());
        builder.append(", strikePriceExponent=").append(strikePriceExponent());
        builder.append(", strikePriceMantissa=").append(strikePriceMantissa());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", minimumStrikePriceFractionExponent=").append(minimumStrikePriceFractionExponent());
        builder.append(", minimumStrikePriceFractionMantissa=").append(minimumStrikePriceFractionMantissa());
        builder.append(", maxStrikePriceExponent=").append(maxStrikePriceExponent());
        builder.append(", maxStrikePriceMantissa=").append(maxStrikePriceMantissa());
        builder.append(", premiumBreakPointExponent=").append(premiumBreakPointExponent());
        builder.append(", premiumBreakPointMantissa=").append(premiumBreakPointMantissa());
        builder.append(", minimumAbovePremiumFractionExponent=").append(minimumAbovePremiumFractionExponent());
        builder.append(", minimumAbovePremiumFractionMantissa=").append(minimumAbovePremiumFractionMantissa());
        builder.append(", minimumBelowPremiumFractionExponent=").append(minimumBelowPremiumFractionExponent());
        builder.append(", minimumBelowPremiumFractionMantissa=").append(minimumBelowPremiumFractionMantissa());
        ExerciseStyle exerciseStyle = exerciseStyle();
        if (exerciseStyle == null) {
            builder.append(", exerciseStyle=").append(exerciseStyleRaw());
        }
        else {
            builder.append(", exerciseStyle=").append(exerciseStyle.name());
        }
        builder.append(", currencyCodeCurrencyCodeLength=").append(currencyCodeCurrencyCodeLength());
        builder.append(", currencyCodeText=").append(currencyCodeText());
        builder.append(", underlyingSymbolUnderlyingSymbolLength=").append(underlyingSymbolUnderlyingSymbolLength());
        builder.append(", underlyingSymbolText=").append(underlyingSymbolText());
        builder.append(", underlyingTypeUnderlyingTypeLength=").append(underlyingTypeUnderlyingTypeLength());
        builder.append(", underlyingTypeText=").append(underlyingTypeText());
        builder.append(", contractSize=").append(contractSize());
        builder.append(", noLegs=").append(noLegs());
        builder.append(", securityDefinitionLeg=[");
        SecurityDefinitionLegList entries = securityDefinitionLeg();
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
