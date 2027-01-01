package omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.enums.ContractType;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.enums.PriceDecimalPosition;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.Message;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.TextView;

/**
 * Represents the SpreadSymbolDirectoryMessage message from the T24 protocol.
 *
 * <p>
 * As each product moves to the new Trade Date, ASX Trade24 will disseminate the spread symbol messages defining the available calendar spread and inter-spread contracts. For contracts that are inter-spreads, the underlying legs are in the same Trade Date.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpreadSymbolDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spread Symbol Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #contractNumber()} starts, from the message's start.
     */
    public static final int CONTRACT_NUMBER_OFFSET = 6;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 10;

    /**
     * Where {@link #contractType()} starts, from the message's start.
     */
    public static final int CONTRACT_TYPE_OFFSET = 16;

    /**
     * Where {@link #firstLegContractNumber()} starts, from the message's start.
     */
    public static final int FIRST_LEG_CONTRACT_NUMBER_OFFSET = 17;

    /**
     * Where {@link #secondLegContractNumber()} starts, from the message's start.
     */
    public static final int SECOND_LEG_CONTRACT_NUMBER_OFFSET = 21;

    /**
     * Where {@link #primaryRatio()} starts, from the message's start.
     */
    public static final int PRIMARY_RATIO_OFFSET = 25;

    /**
     * Where {@link #secondaryRatio()} starts, from the message's start.
     */
    public static final int SECONDARY_RATIO_OFFSET = 26;

    /**
     * Where {@link #priceDecimalPosition()} starts, from the message's start.
     */
    public static final int PRICE_DECIMAL_POSITION_OFFSET = 27;

    /**
     * Where {@link #priceFractionalDenominator()} starts, from the message's start.
     */
    public static final int PRICE_FRACTIONAL_DENOMINATOR_OFFSET = 28;

    /**
     * Where {@link #priceMinimumTick()} starts, from the message's start.
     */
    public static final int PRICE_MINIMUM_TICK_OFFSET = 32;

    private final TextView exchangeView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpreadSymbolDirectoryMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date of event as applicable, if Event Code is “P” or “R”, applies to all active trade dates.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Contract Number Field Element Identifier
     *
     * @return the value
     */
    public long contractNumber() {
        return Codec.getIntBE(buffer, offset + CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the exchange identifier of the contract
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchange() {
        return exchangeView.wrap(buffer, offset + EXCHANGE_OFFSET);
    }

    /**
     * Denotes the exchange identifier of the contract
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + EXCHANGE_OFFSET);
    }

    /**
     * Indicates the type of contract.
     *
     * @return the value, or null when the protocol declares none for {@link #contractTypeRaw()}
     */
    public ContractType contractType() {
        return ContractType.get(contractTypeRaw());
    }

    /**
     * Indicates the type of contract.
     *
     * @return the value as it was sent
     */
    public char contractTypeRaw() {
        return (char) (buffer.getByte(offset + CONTRACT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Underlying Contract Number Field Element Identifier of the first contract leg.
     *
     * @return the value
     */
    public long firstLegContractNumber() {
        return Codec.getIntBE(buffer, offset + FIRST_LEG_CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying Contract Number Field Element Identifier of the second contract leg.
     *
     * @return the value
     */
    public long secondLegContractNumber() {
        return Codec.getIntBE(buffer, offset + SECOND_LEG_CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ratio of the first contract leg.
     *
     * @return the value
     */
    public short primaryRatio() {
        return (short) (buffer.getByte(offset + PRIMARY_RATIO_OFFSET) & 0xFF);
    }

    /**
     * Ratio of the second contract leg.
     *
     * @return the value
     */
    public short secondaryRatio() {
        return (short) (buffer.getByte(offset + SECONDARY_RATIO_OFFSET) & 0xFF);
    }

    /**
     * Position of the decimal point in the price
     *
     * @return the value, or null when the protocol declares none for {@link #priceDecimalPositionRaw()}
     */
    public PriceDecimalPosition priceDecimalPosition() {
        return PriceDecimalPosition.get(priceDecimalPositionRaw());
    }

    /**
     * Position of the decimal point in the price
     *
     * @return the value as it was sent
     */
    public short priceDecimalPositionRaw() {
        return (short) (buffer.getByte(offset + PRICE_DECIMAL_POSITION_OFFSET) & 0xFF);
    }

    /**
     * Denominator of the fractional part
     *
     * @return the value
     */
    public long priceFractionalDenominator() {
        return Codec.getIntBE(buffer, offset + PRICE_FRACTIONAL_DENOMINATOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum tick size
     *
     * @return the value
     */
    public int priceMinimumTick() {
        return Codec.getShortBE(buffer, offset + PRICE_MINIMUM_TICK_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", contractNumber=").append(contractNumber());
        builder.append(", exchange=").append(exchange());
        ContractType contractType = contractType();
        if (contractType == null) {
            builder.append(", contractType=").append(contractTypeRaw());
        }
        else {
            builder.append(", contractType=").append(contractType.name());
        }
        builder.append(", firstLegContractNumber=").append(firstLegContractNumber());
        builder.append(", secondLegContractNumber=").append(secondLegContractNumber());
        builder.append(", primaryRatio=").append(primaryRatio());
        builder.append(", secondaryRatio=").append(secondaryRatio());
        PriceDecimalPosition priceDecimalPosition = priceDecimalPosition();
        if (priceDecimalPosition == null) {
            builder.append(", priceDecimalPosition=").append(priceDecimalPositionRaw());
        }
        else {
            builder.append(", priceDecimalPosition=").append(priceDecimalPosition.name());
        }
        builder.append(", priceFractionalDenominator=").append(priceFractionalDenominator());
        builder.append(", priceMinimumTick=").append(priceMinimumTick());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
