package omi.flyweights.jpx.tseequities.standard.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.standard.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.enums.UnitFlag;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.TextView;

/**
 * Represents the ParityMessage message from the Standard protocol.
 *
 * <p>
 * In this tag, estimated Price Information for parity of CB is set. This tag appears as part of realtime data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ParityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Parity Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #unitFlag()} starts, from the message's start.
     */
    public static final int UNIT_FLAG_OFFSET = 2;

    /**
     * Where {@link #parityEstimatedPriceValue()} starts, from the message's start.
     */
    public static final int PARITY_ESTIMATED_PRICE_VALUE_OFFSET = 3;

    /**
     * The decimal places of {@link #parityEstimatedPriceValue()}: its raw integer is the value times ten to this power.
     */
    public static final int PARITY_ESTIMATED_PRICE_VALUE_DECIMALS = 4;

    /**
     * Where {@link #sign()} starts, from the message's start.
     */
    public static final int SIGN_OFFSET = 17;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 18;

    /**
     * Where {@link #parityEstimatedPriceReserved()} starts, from the message's start.
     */
    public static final int PARITY_ESTIMATED_PRICE_RESERVED_OFFSET = 24;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ParityMessage() {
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
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * A numerical value from 0 to 4 indicating the number of decimal places that are set to zero.
     *
     * @return the value, or null when the protocol declares none for {@link #unitFlagRaw()}
     */
    public UnitFlag unitFlag() {
        return UnitFlag.get(unitFlagRaw());
    }

    /**
     * A numerical value from 0 to 4 indicating the number of decimal places that are set to zero.
     *
     * @return the value as it was sent
     */
    public char unitFlagRaw() {
        return (char) (buffer.getByte(offset + UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates Parity.
     *
     * @return the raw integer, the value times ten to the power of PARITY_ESTIMATED_PRICE_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long parityEstimatedPriceValue() {
        return Codec.getTextDecimal(buffer, offset + PARITY_ESTIMATED_PRICE_VALUE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates sign.
     *
     * @return the value, or null when the protocol declares none for {@link #signRaw()}
     */
    public Sign sign() {
        return Sign.get(signRaw());
    }

    /**
     * Indicates sign.
     *
     * @return the value as it was sent
     */
    public char signRaw() {
        return (char) (buffer.getByte(offset + SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time at which the current price, Special Quote price or Sequential Trade Quote price of the relevant issue, which is subject to computation of Direct and Final yield, occurred or changed.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char parityEstimatedPriceReserved() {
        return (char) (buffer.getByte(offset + PARITY_ESTIMATED_PRICE_RESERVED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        UnitFlag unitFlag = unitFlag();
        if (unitFlag == null) {
            builder.append(", unitFlag=").append(unitFlagRaw());
        }
        else {
            builder.append(", unitFlag=").append(unitFlag.name());
        }
        builder.append(", parityEstimatedPriceValue=");
        Codec.appendText(builder, buffer, offset + PARITY_ESTIMATED_PRICE_VALUE_OFFSET, 14);
        Sign sign = sign();
        if (sign == null) {
            builder.append(", sign=").append(signRaw());
        }
        else {
            builder.append(", sign=").append(sign.name());
        }
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        builder.append(", parityEstimatedPriceReserved=").append(parityEstimatedPriceReserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
