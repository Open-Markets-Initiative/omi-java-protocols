package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.messages.application;

import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.enums.Liquidity;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.enums.ReferencePriceType;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.types.Codec;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.types.Message;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016.types.TextView;

/**
 * Represents the ExecutedWithReferencePriceMessage message from the Rash protocol.
 *
 * <p>
 * Informs you that all or part of an order has been executed, with the reference price associated with the execution.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutedWithReferencePriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Executed With Reference Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #orderTokenClientOrderId()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 14;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #liquidity()} starts, from the message's start.
     */
    public static final int LIQUIDITY_OFFSET = 30;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 31;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #referencePriceType()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_TYPE_OFFSET = 50;

    private final TextView orderTokenClientOrderIdView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutedWithReferencePriceMessage() {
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
     * Token must be day unique for each RASH port account.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderTokenClientOrderId() {
        return orderTokenClientOrderIdView.wrap(buffer, offset + ORDER_TOKEN_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Specify zero to cancel the order; otherwise the new intended order size.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long shares() {
        return Codec.getDigits(buffer, offset + SHARES_OFFSET, 6);
    }

    /**
     * Price, 6 whole and 4 implied decimal digits.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long price() {
        return Codec.getTextDecimal(buffer, offset + PRICE_OFFSET, 10, 4, false);
    }

    /**
     * See Liquidity Flags.
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityRaw()}
     */
    public Liquidity liquidity() {
        return Liquidity.get(liquidityRaw());
    }

    /**
     * See Liquidity Flags.
     *
     * @return the value as it was sent
     */
    public char liquidityRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_OFFSET) & 0xFF);
    }

    /**
     * Assigned to each match executed. Each match consists of one buy and one sell; the matching buy and sell executions share the same match number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long matchNumber() {
        return Codec.getDigits(buffer, offset + MATCH_NUMBER_OFFSET, 9);
    }

    /**
     * The reference price associated with the execution.
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long referencePrice() {
        return Codec.getTextDecimal(buffer, offset + REFERENCE_PRICE_OFFSET, 10, 4, false);
    }

    /**
     * Reference price type.
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceTypeRaw()}
     */
    public ReferencePriceType referencePriceType() {
        return ReferencePriceType.get(referencePriceTypeRaw());
    }

    /**
     * Reference price type.
     *
     * @return the value as it was sent
     */
    public char referencePriceTypeRaw() {
        return (char) (buffer.getByte(offset + REFERENCE_PRICE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderTokenClientOrderId=").append(orderTokenClientOrderId());
        builder.append(", shares=");
        Codec.appendText(builder, buffer, offset + SHARES_OFFSET, 6);
        builder.append(", price=");
        Codec.appendText(builder, buffer, offset + PRICE_OFFSET, 10);
        Liquidity liquidity = liquidity();
        if (liquidity == null) {
            builder.append(", liquidity=").append(liquidityRaw());
        }
        else {
            builder.append(", liquidity=").append(liquidity.name());
        }
        builder.append(", matchNumber=");
        Codec.appendText(builder, buffer, offset + MATCH_NUMBER_OFFSET, 9);
        builder.append(", referencePrice=");
        Codec.appendText(builder, buffer, offset + REFERENCE_PRICE_OFFSET, 10);
        ReferencePriceType referencePriceType = referencePriceType();
        if (referencePriceType == null) {
            builder.append(", referencePriceType=").append(referencePriceTypeRaw());
        }
        else {
            builder.append(", referencePriceType=").append(referencePriceType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
