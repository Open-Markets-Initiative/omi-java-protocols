package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.messages.application;

import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.AuctionType;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.LimitEnteredForAnOrderSign;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.LimitFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.OrderSide;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.TypeOfClearingAccount;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.TypeOfOrder;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Codec;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Message;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.TextView;

/**
 * Represents the ComplexOrderMarketSheetInitialAndImprovementOrderMessage message from the SolaUnicast protocol.
 *
 * <p>
 * Market Sheet Initial and Improvement Order (Complex Order) / Exposed Order (Complex Order)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderMarketSheetInitialAndImprovementOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Market Sheet Initial And Improvement Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #complexOrderInstrumentSymbol()} starts, from the message's start.
     */
    public static final int COMPLEX_ORDER_INSTRUMENT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #orderSide()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OFFSET = 31;

    /**
     * Where {@link #typeOfOrder()} starts, from the message's start.
     */
    public static final int TYPE_OF_ORDER_OFFSET = 32;

    /**
     * Where {@link #limitEnteredForAnOrderSign()} starts, from the message's start.
     */
    public static final int LIMIT_ENTERED_FOR_AN_ORDER_SIGN_OFFSET = 33;

    /**
     * Where {@link #limitEnteredForAnOrder()} starts, from the message's start.
     */
    public static final int LIMIT_ENTERED_FOR_AN_ORDER_OFFSET = 34;

    /**
     * Where {@link #limitFractionIndicator()} starts, from the message's start.
     */
    public static final int LIMIT_FRACTION_INDICATOR_OFFSET = 40;

    /**
     * Where {@link #orderQuantity()} starts, from the message's start.
     */
    public static final int ORDER_QUANTITY_OFFSET = 41;

    /**
     * The codes the last character of {@link #orderQuantity()} may be, each raising the digits before it by a power of ten.
     */
    public static final String ORDER_QUANTITY_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of ORDER_QUANTITY_CODES raises the digits before it by.
     */
    private static final long[] ORDER_QUANTITY_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #orderSequenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_SEQUENCE_NUMBER_OFFSET = 49;

    /**
     * Where {@link #improvementPhaseSequentialNumber()} starts, from the message's start.
     */
    public static final int IMPROVEMENT_PHASE_SEQUENTIAL_NUMBER_OFFSET = 55;

    /**
     * Where {@link #typeOfClearingAccount()} starts, from the message's start.
     */
    public static final int TYPE_OF_CLEARING_ACCOUNT_OFFSET = 61;

    /**
     * Where {@link #endOfTheExposition()} starts, from the message's start.
     */
    public static final int END_OF_THE_EXPOSITION_OFFSET = 63;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 71;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 72;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 76;

    private final TextView complexOrderInstrumentSymbolView = new TextView(30, (byte) ' ', false, true);

    private final TextView firmIdView = new TextView(4, (byte) '0', true, false);

    private final TextView cmtaView = new TextView(4, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderMarketSheetInitialAndImprovementOrderMessage() {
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
     * The must be filled side
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * The must be filled side
     *
     * @return the value as it was sent
     */
    public char orderSideRaw() {
        return (char) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Type of limit entered
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfOrderRaw()}
     */
    public TypeOfOrder typeOfOrder() {
        return TypeOfOrder.get(typeOfOrderRaw());
    }

    /**
     * Type of limit entered
     *
     * @return the value as it was sent
     */
    public char typeOfOrderRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_ORDER_OFFSET) & 0xFF);
    }

    /**
     * + or - sign
     *
     * @return the value, or null when the protocol declares none for {@link #limitEnteredForAnOrderSignRaw()}
     */
    public LimitEnteredForAnOrderSign limitEnteredForAnOrderSign() {
        return LimitEnteredForAnOrderSign.get(limitEnteredForAnOrderSignRaw());
    }

    /**
     * + or - sign
     *
     * @return the value as it was sent
     */
    public char limitEnteredForAnOrderSignRaw() {
        return (char) (buffer.getByte(offset + LIMIT_ENTERED_FOR_AN_ORDER_SIGN_OFFSET) & 0xFF);
    }

    /**
     * For a buy order, represents the highest price that the order issuer is willing to pay For a sell order, represents the lowest price at which the order issuer is willing to sell
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long limitEnteredForAnOrder() {
        return Codec.getDigits(buffer, offset + LIMIT_ENTERED_FOR_AN_ORDER_OFFSET, 6);
    }

    /**
     * Fraction Indicator Code
     *
     * @return the value, or null when the protocol declares none for {@link #limitFractionIndicatorRaw()}
     */
    public LimitFractionIndicator limitFractionIndicator() {
        return LimitFractionIndicator.get(limitFractionIndicatorRaw());
    }

    /**
     * Fraction Indicator Code
     *
     * @return the value as it was sent
     */
    public char limitFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + LIMIT_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicator Code
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long orderQuantity() {
        return Codec.getIndicated(buffer, offset + ORDER_QUANTITY_OFFSET, 8, ORDER_QUANTITY_CODES, ORDER_QUANTITY_SCALES);
    }

    /**
     * Allocated by the Central trading engine at each valid order entry
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderSequenceNumber() {
        return Codec.getDigits(buffer, offset + ORDER_SEQUENCE_NUMBER_OFFSET, 6);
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
     * Indicates the account type for which an order was entered using the clearing house member's account typology.
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfClearingAccountRaw()}
     */
    public TypeOfClearingAccount typeOfClearingAccount() {
        return TypeOfClearingAccount.get(typeOfClearingAccountRaw());
    }

    /**
     * Indicates the account type for which an order was entered using the clearing house member's account typology.
     *
     * @return the value as it was sent
     */
    public char typeOfClearingAccountRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_CLEARING_ACCOUNT_OFFSET) & 0xFF);
    }

    /**
     * HHMMSSCC - '0' filled for PIP messages
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long endOfTheExposition() {
        return Codec.getClock(buffer, offset + END_OF_THE_EXPOSITION_OFFSET, 8, "hhiissff");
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

    /**
     * Indicates the FirmId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Indicates the FirmId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates the CMTA
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cmta() {
        return cmtaView.wrap(buffer, offset + CMTA_OFFSET);
    }

    /**
     * Indicates the CMTA
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cmtaRaw() {
        return (Codec.getIntBE(buffer, offset + CMTA_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", complexOrderInstrumentSymbol=").append(complexOrderInstrumentSymbol());
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        TypeOfOrder typeOfOrder = typeOfOrder();
        if (typeOfOrder == null) {
            builder.append(", typeOfOrder=").append(typeOfOrderRaw());
        }
        else {
            builder.append(", typeOfOrder=").append(typeOfOrder.name());
        }
        LimitEnteredForAnOrderSign limitEnteredForAnOrderSign = limitEnteredForAnOrderSign();
        if (limitEnteredForAnOrderSign == null) {
            builder.append(", limitEnteredForAnOrderSign=").append(limitEnteredForAnOrderSignRaw());
        }
        else {
            builder.append(", limitEnteredForAnOrderSign=").append(limitEnteredForAnOrderSign.name());
        }
        builder.append(", limitEnteredForAnOrder=");
        Codec.appendText(builder, buffer, offset + LIMIT_ENTERED_FOR_AN_ORDER_OFFSET, 6);
        LimitFractionIndicator limitFractionIndicator = limitFractionIndicator();
        if (limitFractionIndicator == null) {
            builder.append(", limitFractionIndicator=").append(limitFractionIndicatorRaw());
        }
        else {
            builder.append(", limitFractionIndicator=").append(limitFractionIndicator.name());
        }
        builder.append(", orderQuantity=");
        Codec.appendText(builder, buffer, offset + ORDER_QUANTITY_OFFSET, 8);
        builder.append(", orderSequenceNumber=");
        Codec.appendText(builder, buffer, offset + ORDER_SEQUENCE_NUMBER_OFFSET, 6);
        builder.append(", improvementPhaseSequentialNumber=");
        Codec.appendText(builder, buffer, offset + IMPROVEMENT_PHASE_SEQUENTIAL_NUMBER_OFFSET, 6);
        TypeOfClearingAccount typeOfClearingAccount = typeOfClearingAccount();
        if (typeOfClearingAccount == null) {
            builder.append(", typeOfClearingAccount=").append(typeOfClearingAccountRaw());
        }
        else {
            builder.append(", typeOfClearingAccount=").append(typeOfClearingAccount.name());
        }
        builder.append(", endOfTheExposition=");
        Codec.appendText(builder, buffer, offset + END_OF_THE_EXPOSITION_OFFSET, 8);
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", firmId=").append(firmId());
        builder.append(", cmta=").append(cmta());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
