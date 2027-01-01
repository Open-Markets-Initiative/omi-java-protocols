package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums.AuctionType;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums.ExpiryMonthCode;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums.InitialOrderPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums.InitialOrderSide;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums.StrikePriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.Message;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.TextView;

/**
 * Represents the OptionImprovementProcessBeginningMessage message from the SolaMulticast protocol.
 *
 * <p>
 * Start of Option Improvement Process
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionImprovementProcessBeginningMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Option Improvement Process Beginning Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 73;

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
     * Where {@link #improvementPhaseSequentialNumber()} starts, from the message's start.
     */
    public static final int IMPROVEMENT_PHASE_SEQUENTIAL_NUMBER_OFFSET = 21;

    /**
     * Where {@link #initialOrderPrice()} starts, from the message's start.
     */
    public static final int INITIAL_ORDER_PRICE_OFFSET = 27;

    /**
     * Where {@link #initialOrderPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int INITIAL_ORDER_PRICE_FRACTION_INDICATOR_OFFSET = 33;

    /**
     * Where {@link #initialOrderQuantity()} starts, from the message's start.
     */
    public static final int INITIAL_ORDER_QUANTITY_OFFSET = 34;

    /**
     * Where {@link #initialOrderSide()} starts, from the message's start.
     */
    public static final int INITIAL_ORDER_SIDE_OFFSET = 42;

    /**
     * Where {@link #improvementPhaseExpiryTime()} starts, from the message's start.
     */
    public static final int IMPROVEMENT_PHASE_EXPIRY_TIME_OFFSET = 43;

    /**
     * Where {@link #improvementProcessExpiryDuration()} starts, from the message's start.
     */
    public static final int IMPROVEMENT_PROCESS_EXPIRY_DURATION_OFFSET = 51;

    /**
     * The decimal places of {@link #improvementProcessExpiryDuration()}: its raw integer is the value times ten to this power.
     */
    public static final int IMPROVEMENT_PROCESS_EXPIRY_DURATION_DECIMALS = 2;

    /**
     * Where {@link #minimumQuantityForImprovementOrder()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_FOR_IMPROVEMENT_ORDER_OFFSET = 55;

    /**
     * Where {@link #percentageAssuredToInitialOrder()} starts, from the message's start.
     */
    public static final int PERCENTAGE_ASSURED_TO_INITIAL_ORDER_OFFSET = 63;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 71;

    private final TextView rootSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView initialOrderQuantityView = new TextView(8, (byte) '0', true, false);

    private final TextView percentageAssuredToInitialOrderView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionImprovementProcessBeginningMessage() {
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
     * Indicates the number of an Improvement Phase. Sequential number unique per Instrument and per trading day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long improvementPhaseSequentialNumber() {
        return Codec.getDigits(buffer, offset + IMPROVEMENT_PHASE_SEQUENTIAL_NUMBER_OFFSET, 6);
    }

    /**
     * Indicates the price of the Initial Order
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long initialOrderPrice() {
        return Codec.getDigits(buffer, offset + INITIAL_ORDER_PRICE_OFFSET, 6);
    }

    /**
     * Fraction Indicator Code
     *
     * @return the value, or null when the protocol declares none for {@link #initialOrderPriceFractionIndicatorRaw()}
     */
    public InitialOrderPriceFractionIndicator initialOrderPriceFractionIndicator() {
        return InitialOrderPriceFractionIndicator.get(initialOrderPriceFractionIndicatorRaw());
    }

    /**
     * Fraction Indicator Code
     *
     * @return the value as it was sent
     */
    public char initialOrderPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + INITIAL_ORDER_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates the quantity of the Initial Order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView initialOrderQuantity() {
        return initialOrderQuantityView.wrap(buffer, offset + INITIAL_ORDER_QUANTITY_OFFSET);
    }

    /**
     * Indicates the quantity of the Initial Order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long initialOrderQuantityRaw() {
        return Codec.getLongBE(buffer, offset + INITIAL_ORDER_QUANTITY_OFFSET);
    }

    /**
     * Indicates the dealer side of the Initial Order
     *
     * @return the value, or null when the protocol declares none for {@link #initialOrderSideRaw()}
     */
    public InitialOrderSide initialOrderSide() {
        return InitialOrderSide.get(initialOrderSideRaw());
    }

    /**
     * Indicates the dealer side of the Initial Order
     *
     * @return the value as it was sent
     */
    public char initialOrderSideRaw() {
        return (char) (buffer.getByte(offset + INITIAL_ORDER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the expiry time of the Improvement Phase (value is in HHMMSSCC)
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long improvementPhaseExpiryTime() {
        return Codec.getClock(buffer, offset + IMPROVEMENT_PHASE_EXPIRY_TIME_OFFSET, 8, "hhiissff");
    }

    /**
     * Indicates the expiry duration of the Improvement Phase (value is in SSCC)
     *
     * @return the raw integer, the value times ten to the power of IMPROVEMENT_PROCESS_EXPIRY_DURATION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long improvementProcessExpiryDuration() {
        return Codec.getTextDecimal(buffer, offset + IMPROVEMENT_PROCESS_EXPIRY_DURATION_OFFSET, 4, 2, false);
    }

    /**
     * Enables market makers to know the minimum quantity for an Improvement Order during the Improvement Phase
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long minimumQuantityForImprovementOrder() {
        return Codec.getDigits(buffer, offset + MINIMUM_QUANTITY_FOR_IMPROVEMENT_ORDER_OFFSET, 8);
    }

    /**
     * Indicates the quantity of the Initial Order assured to the dealer side of the IO in case of the Initial Order price is the best limit Ex: 00040.00 stands for 40.00 %
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView percentageAssuredToInitialOrder() {
        return percentageAssuredToInitialOrderView.wrap(buffer, offset + PERCENTAGE_ASSURED_TO_INITIAL_ORDER_OFFSET);
    }

    /**
     * Indicates the quantity of the Initial Order assured to the dealer side of the IO in case of the Initial Order price is the best limit Ex: 00040.00 stands for 40.00 %
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long percentageAssuredToInitialOrderRaw() {
        return Codec.getLongBE(buffer, offset + PERCENTAGE_ASSURED_TO_INITIAL_ORDER_OFFSET);
    }

    /**
     * Indicating the auction type
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Indicating the auction type
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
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
        builder.append(", improvementPhaseSequentialNumber=");
        Codec.appendText(builder, buffer, offset + IMPROVEMENT_PHASE_SEQUENTIAL_NUMBER_OFFSET, 6);
        builder.append(", initialOrderPrice=");
        Codec.appendText(builder, buffer, offset + INITIAL_ORDER_PRICE_OFFSET, 6);
        InitialOrderPriceFractionIndicator initialOrderPriceFractionIndicator = initialOrderPriceFractionIndicator();
        if (initialOrderPriceFractionIndicator == null) {
            builder.append(", initialOrderPriceFractionIndicator=").append(initialOrderPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", initialOrderPriceFractionIndicator=").append(initialOrderPriceFractionIndicator.name());
        }
        builder.append(", initialOrderQuantity=").append(initialOrderQuantity());
        InitialOrderSide initialOrderSide = initialOrderSide();
        if (initialOrderSide == null) {
            builder.append(", initialOrderSide=").append(initialOrderSideRaw());
        }
        else {
            builder.append(", initialOrderSide=").append(initialOrderSide.name());
        }
        builder.append(", improvementPhaseExpiryTime=");
        Codec.appendText(builder, buffer, offset + IMPROVEMENT_PHASE_EXPIRY_TIME_OFFSET, 8);
        builder.append(", improvementProcessExpiryDuration=");
        Codec.appendText(builder, buffer, offset + IMPROVEMENT_PROCESS_EXPIRY_DURATION_OFFSET, 4);
        builder.append(", minimumQuantityForImprovementOrder=");
        Codec.appendText(builder, buffer, offset + MINIMUM_QUANTITY_FOR_IMPROVEMENT_ORDER_OFFSET, 8);
        builder.append(", percentageAssuredToInitialOrder=").append(percentageAssuredToInitialOrder());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
