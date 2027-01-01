package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.messages.application;

import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.ComplexOrderInstrumentAllowImplied;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.DeliveryMonth;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.MaxThresholdPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.MaxThresholdPriceSign;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.MinThresholdPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.MinThresholdPriceSign;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.TickIncrementFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.groups.InstrumentLegEntry;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.groups.InstrumentLegList;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Codec;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.DecodeException;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Message;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.TextView;

/**
 * Represents the ComplexOrderInstrumentKeysMessage message from the SolaUnicast protocol.
 *
 * <p>
 * Complex Order Instrument Keys
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderInstrumentKeysMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Instrument Keys Message";

    /**
     * The least length of the message in bytes, with no Instrument Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 112;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #complexOrderInstrumentSymbol()} starts, from the message's start.
     */
    public static final int COMPLEX_ORDER_INSTRUMENT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #expiryYear()} starts, from the message's start.
     */
    public static final int EXPIRY_YEAR_OFFSET = 31;

    /**
     * Where {@link #deliveryMonth()} starts, from the message's start.
     */
    public static final int DELIVERY_MONTH_OFFSET = 33;

    /**
     * Where {@link #expiryDay()} starts, from the message's start.
     */
    public static final int EXPIRY_DAY_OFFSET = 34;

    /**
     * Where {@link #maxNumberOfContractsPerOrder()} starts, from the message's start.
     */
    public static final int MAX_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET = 36;

    /**
     * The codes the last character of {@link #maxNumberOfContractsPerOrder()} may be, each raising the digits before it by a power of ten.
     */
    public static final String MAX_NUMBER_OF_CONTRACTS_PER_ORDER_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of MAX_NUMBER_OF_CONTRACTS_PER_ORDER_CODES raises the digits before it by.
     */
    private static final long[] MAX_NUMBER_OF_CONTRACTS_PER_ORDER_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #minNumberOfContractsPerOrder()} starts, from the message's start.
     */
    public static final int MIN_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET = 42;

    /**
     * The codes the last character of {@link #minNumberOfContractsPerOrder()} may be, each raising the digits before it by a power of ten.
     */
    public static final String MIN_NUMBER_OF_CONTRACTS_PER_ORDER_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of MIN_NUMBER_OF_CONTRACTS_PER_ORDER_CODES raises the digits before it by.
     */
    private static final long[] MIN_NUMBER_OF_CONTRACTS_PER_ORDER_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #maxThresholdPriceSign()} starts, from the message's start.
     */
    public static final int MAX_THRESHOLD_PRICE_SIGN_OFFSET = 48;

    /**
     * Where {@link #maxThresholdPrice()} starts, from the message's start.
     */
    public static final int MAX_THRESHOLD_PRICE_OFFSET = 49;

    /**
     * The codes the last character of {@link #maxThresholdPrice()} may be, each raising the digits before it by a power of ten.
     */
    public static final String MAX_THRESHOLD_PRICE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of MAX_THRESHOLD_PRICE_CODES raises the digits before it by.
     */
    private static final long[] MAX_THRESHOLD_PRICE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #maxThresholdPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int MAX_THRESHOLD_PRICE_FRACTION_INDICATOR_OFFSET = 55;

    /**
     * Where {@link #minThresholdPriceSign()} starts, from the message's start.
     */
    public static final int MIN_THRESHOLD_PRICE_SIGN_OFFSET = 56;

    /**
     * Where {@link #minThresholdPrice()} starts, from the message's start.
     */
    public static final int MIN_THRESHOLD_PRICE_OFFSET = 57;

    /**
     * The codes the last character of {@link #minThresholdPrice()} may be, each raising the digits before it by a power of ten.
     */
    public static final String MIN_THRESHOLD_PRICE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of MIN_THRESHOLD_PRICE_CODES raises the digits before it by.
     */
    private static final long[] MIN_THRESHOLD_PRICE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #minThresholdPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int MIN_THRESHOLD_PRICE_FRACTION_INDICATOR_OFFSET = 63;

    /**
     * Where {@link #tickIncrement()} starts, from the message's start.
     */
    public static final int TICK_INCREMENT_OFFSET = 64;

    /**
     * Where {@link #tickIncrementFractionIndicator()} starts, from the message's start.
     */
    public static final int TICK_INCREMENT_FRACTION_INDICATOR_OFFSET = 70;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 73;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 75;

    /**
     * Where {@link #instrumentExternalCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_EXTERNAL_CODE_OFFSET = 79;

    /**
     * Where {@link #complexOrderInstrumentAllowImplied()} starts, from the message's start.
     */
    public static final int COMPLEX_ORDER_INSTRUMENT_ALLOW_IMPLIED_OFFSET = 109;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 110;

    /**
     * Where {@link #instrumentLeg()} starts, from the message's start.
     */
    public static final int INSTRUMENT_LEG_OFFSET = 112;

    private final TextView complexOrderInstrumentSymbolView = new TextView(30, (byte) ' ', false, true);

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentView = new TextView(4, (byte) '0', true, false);

    private final TextView instrumentExternalCodeView = new TextView(30, (byte) ' ', false, true);

    private final InstrumentLegList instrumentLegList = new InstrumentLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderInstrumentKeysMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Instrument Leg entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = INSTRUMENT_LEG_OFFSET + instrumentLegCount() * InstrumentLegEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long instrumentLegCount() {
        long count = numberOfLegs();
        if (count < 0) {
            throw new DecodeException("Complex Order Instrument Keys Message counts its Instrument Leg entries in characters that are not digits");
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
     * Complex Order Instrument symbol. The individual legs are defined in message type JS.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexOrderInstrumentSymbol() {
        return complexOrderInstrumentSymbolView.wrap(buffer, offset + COMPLEX_ORDER_INSTRUMENT_SYMBOL_OFFSET);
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
     * Delivery month code of the leg of the Complex Order Instrument expiring first
     *
     * @return the value, or null when the protocol declares none for {@link #deliveryMonthRaw()}
     */
    public DeliveryMonth deliveryMonth() {
        return DeliveryMonth.get(deliveryMonthRaw());
    }

    /**
     * Delivery month code of the leg of the Complex Order Instrument expiring first
     *
     * @return the value as it was sent
     */
    public char deliveryMonthRaw() {
        return (char) (buffer.getByte(offset + DELIVERY_MONTH_OFFSET) & 0xFF);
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
     * Maximum authorized number of contract per order
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long maxNumberOfContractsPerOrder() {
        return Codec.getIndicated(buffer, offset + MAX_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET, 6, MAX_NUMBER_OF_CONTRACTS_PER_ORDER_CODES, MAX_NUMBER_OF_CONTRACTS_PER_ORDER_SCALES);
    }

    /**
     * Minimum authorized number of contract per order
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long minNumberOfContractsPerOrder() {
        return Codec.getIndicated(buffer, offset + MIN_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET, 6, MIN_NUMBER_OF_CONTRACTS_PER_ORDER_CODES, MIN_NUMBER_OF_CONTRACTS_PER_ORDER_SCALES);
    }

    /**
     * + or - sign
     *
     * @return the value, or null when the protocol declares none for {@link #maxThresholdPriceSignRaw()}
     */
    public MaxThresholdPriceSign maxThresholdPriceSign() {
        return MaxThresholdPriceSign.get(maxThresholdPriceSignRaw());
    }

    /**
     * + or - sign
     *
     * @return the value as it was sent
     */
    public char maxThresholdPriceSignRaw() {
        return (char) (buffer.getByte(offset + MAX_THRESHOLD_PRICE_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Maximum threshold price authorized for an option contract
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long maxThresholdPrice() {
        return Codec.getIndicated(buffer, offset + MAX_THRESHOLD_PRICE_OFFSET, 6, MAX_THRESHOLD_PRICE_CODES, MAX_THRESHOLD_PRICE_SCALES);
    }

    /**
     * Number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #maxThresholdPriceFractionIndicatorRaw()}
     */
    public MaxThresholdPriceFractionIndicator maxThresholdPriceFractionIndicator() {
        return MaxThresholdPriceFractionIndicator.get(maxThresholdPriceFractionIndicatorRaw());
    }

    /**
     * Number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char maxThresholdPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + MAX_THRESHOLD_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * + or - sign
     *
     * @return the value, or null when the protocol declares none for {@link #minThresholdPriceSignRaw()}
     */
    public MinThresholdPriceSign minThresholdPriceSign() {
        return MinThresholdPriceSign.get(minThresholdPriceSignRaw());
    }

    /**
     * + or - sign
     *
     * @return the value as it was sent
     */
    public char minThresholdPriceSignRaw() {
        return (char) (buffer.getByte(offset + MIN_THRESHOLD_PRICE_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Minimum threshold price authorized for an option contract
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long minThresholdPrice() {
        return Codec.getIndicated(buffer, offset + MIN_THRESHOLD_PRICE_OFFSET, 6, MIN_THRESHOLD_PRICE_CODES, MIN_THRESHOLD_PRICE_SCALES);
    }

    /**
     * Number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #minThresholdPriceFractionIndicatorRaw()}
     */
    public MinThresholdPriceFractionIndicator minThresholdPriceFractionIndicator() {
        return MinThresholdPriceFractionIndicator.get(minThresholdPriceFractionIndicatorRaw());
    }

    /**
     * Number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char minThresholdPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + MIN_THRESHOLD_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Precision with which the price of an order limit can be expressed
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tickIncrement() {
        return Codec.getDigits(buffer, offset + TICK_INCREMENT_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #tickIncrementFractionIndicatorRaw()}
     */
    public TickIncrementFractionIndicator tickIncrementFractionIndicator() {
        return TickIncrementFractionIndicator.get(tickIncrementFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char tickIncrementFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + TICK_INCREMENT_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Group of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group of the instrument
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
     * Instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * External identifier used by traders when entering an order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentExternalCode() {
        return instrumentExternalCodeView.wrap(buffer, offset + INSTRUMENT_EXTERNAL_CODE_OFFSET);
    }

    /**
     * Complex Order Instrument support of Implied Price
     *
     * @return the value, or null when the protocol declares none for {@link #complexOrderInstrumentAllowImpliedRaw()}
     */
    public ComplexOrderInstrumentAllowImplied complexOrderInstrumentAllowImplied() {
        return ComplexOrderInstrumentAllowImplied.get(complexOrderInstrumentAllowImpliedRaw());
    }

    /**
     * Complex Order Instrument support of Implied Price
     *
     * @return the value as it was sent
     */
    public char complexOrderInstrumentAllowImpliedRaw() {
        return (char) (buffer.getByte(offset + COMPLEX_ORDER_INSTRUMENT_ALLOW_IMPLIED_OFFSET) & 0xFF);
    }

    /**
     * Number of legs in the Complex Order Instrument
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfLegs() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_LEGS_OFFSET, 2);
    }

    /**
     * Instrument Leg Repeating Group
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public InstrumentLegList instrumentLeg() {
        return instrumentLegList.wrap(buffer, offset + INSTRUMENT_LEG_OFFSET, (int) instrumentLegCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", complexOrderInstrumentSymbol=").append(complexOrderInstrumentSymbol());
        builder.append(", expiryYear=");
        Codec.appendText(builder, buffer, offset + EXPIRY_YEAR_OFFSET, 2);
        DeliveryMonth deliveryMonth = deliveryMonth();
        if (deliveryMonth == null) {
            builder.append(", deliveryMonth=").append(deliveryMonthRaw());
        }
        else {
            builder.append(", deliveryMonth=").append(deliveryMonth.name());
        }
        builder.append(", expiryDay=");
        Codec.appendText(builder, buffer, offset + EXPIRY_DAY_OFFSET, 2);
        builder.append(", maxNumberOfContractsPerOrder=");
        Codec.appendText(builder, buffer, offset + MAX_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET, 6);
        builder.append(", minNumberOfContractsPerOrder=");
        Codec.appendText(builder, buffer, offset + MIN_NUMBER_OF_CONTRACTS_PER_ORDER_OFFSET, 6);
        MaxThresholdPriceSign maxThresholdPriceSign = maxThresholdPriceSign();
        if (maxThresholdPriceSign == null) {
            builder.append(", maxThresholdPriceSign=").append(maxThresholdPriceSignRaw());
        }
        else {
            builder.append(", maxThresholdPriceSign=").append(maxThresholdPriceSign.name());
        }
        builder.append(", maxThresholdPrice=");
        Codec.appendText(builder, buffer, offset + MAX_THRESHOLD_PRICE_OFFSET, 6);
        MaxThresholdPriceFractionIndicator maxThresholdPriceFractionIndicator = maxThresholdPriceFractionIndicator();
        if (maxThresholdPriceFractionIndicator == null) {
            builder.append(", maxThresholdPriceFractionIndicator=").append(maxThresholdPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", maxThresholdPriceFractionIndicator=").append(maxThresholdPriceFractionIndicator.name());
        }
        MinThresholdPriceSign minThresholdPriceSign = minThresholdPriceSign();
        if (minThresholdPriceSign == null) {
            builder.append(", minThresholdPriceSign=").append(minThresholdPriceSignRaw());
        }
        else {
            builder.append(", minThresholdPriceSign=").append(minThresholdPriceSign.name());
        }
        builder.append(", minThresholdPrice=");
        Codec.appendText(builder, buffer, offset + MIN_THRESHOLD_PRICE_OFFSET, 6);
        MinThresholdPriceFractionIndicator minThresholdPriceFractionIndicator = minThresholdPriceFractionIndicator();
        if (minThresholdPriceFractionIndicator == null) {
            builder.append(", minThresholdPriceFractionIndicator=").append(minThresholdPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", minThresholdPriceFractionIndicator=").append(minThresholdPriceFractionIndicator.name());
        }
        builder.append(", tickIncrement=");
        Codec.appendText(builder, buffer, offset + TICK_INCREMENT_OFFSET, 6);
        TickIncrementFractionIndicator tickIncrementFractionIndicator = tickIncrementFractionIndicator();
        if (tickIncrementFractionIndicator == null) {
            builder.append(", tickIncrementFractionIndicator=").append(tickIncrementFractionIndicatorRaw());
        }
        else {
            builder.append(", tickIncrementFractionIndicator=").append(tickIncrementFractionIndicator.name());
        }
        builder.append(", group=").append(group());
        builder.append(", instrument=").append(instrument());
        builder.append(", instrumentExternalCode=").append(instrumentExternalCode());
        ComplexOrderInstrumentAllowImplied complexOrderInstrumentAllowImplied = complexOrderInstrumentAllowImplied();
        if (complexOrderInstrumentAllowImplied == null) {
            builder.append(", complexOrderInstrumentAllowImplied=").append(complexOrderInstrumentAllowImpliedRaw());
        }
        else {
            builder.append(", complexOrderInstrumentAllowImplied=").append(complexOrderInstrumentAllowImplied.name());
        }
        builder.append(", numberOfLegs=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LEGS_OFFSET, 2);
        builder.append(", instrumentLeg=[");
        InstrumentLegList entries = instrumentLeg();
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
