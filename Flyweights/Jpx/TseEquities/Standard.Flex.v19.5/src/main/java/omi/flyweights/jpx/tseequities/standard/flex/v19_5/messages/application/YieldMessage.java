package omi.flyweights.jpx.tseequities.standard.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.standard.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.TextView;

/**
 * Represents the YieldMessage message from the Standard protocol.
 *
 * <p>
 * In this tag, Direct and Final Yield Information for CB is set. This tag appears as part of realtime data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class YieldMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Yield Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #reserved2()} starts, from the message's start.
     */
    public static final int RESERVED_2_OFFSET = 0;

    /**
     * Where {@link #directYieldValue()} starts, from the message's start.
     */
    public static final int DIRECT_YIELD_VALUE_OFFSET = 2;

    /**
     * The decimal places of {@link #directYieldValue()}: its raw integer is the value times ten to this power.
     */
    public static final int DIRECT_YIELD_VALUE_DECIMALS = 2;

    /**
     * Where {@link #directYieldSign()} starts, from the message's start.
     */
    public static final int DIRECT_YIELD_SIGN_OFFSET = 10;

    /**
     * Where {@link #finalYieldValue()} starts, from the message's start.
     */
    public static final int FINAL_YIELD_VALUE_OFFSET = 11;

    /**
     * The decimal places of {@link #finalYieldValue()}: its raw integer is the value times ten to this power.
     */
    public static final int FINAL_YIELD_VALUE_DECIMALS = 3;

    /**
     * Where {@link #finalYieldSign()} starts, from the message's start.
     */
    public static final int FINAL_YIELD_SIGN_OFFSET = 19;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 20;

    /**
     * Where {@link #reserved1()} starts, from the message's start.
     */
    public static final int RESERVED_1_OFFSET = 26;

    private final TextView reserved2View = new TextView(2, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public YieldMessage() {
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
    public TextView reserved2() {
        return reserved2View.wrap(buffer, offset + RESERVED_2_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reserved2Raw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_2_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the Direct Yield. The unit is 1/100%.
     *
     * @return the raw integer, the value times ten to the power of DIRECT_YIELD_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long directYieldValue() {
        return Codec.getTextDecimal(buffer, offset + DIRECT_YIELD_VALUE_OFFSET, 8, 2, false);
    }

    /**
     * Indicates sign.
     *
     * @return the value, or null when the protocol declares none for {@link #directYieldSignRaw()}
     */
    public Sign directYieldSign() {
        return Sign.get(directYieldSignRaw());
    }

    /**
     * Indicates sign.
     *
     * @return the value as it was sent
     */
    public char directYieldSignRaw() {
        return (char) (buffer.getByte(offset + DIRECT_YIELD_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the final yield. The unit is 1/1000%.
     *
     * @return the raw integer, the value times ten to the power of FINAL_YIELD_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long finalYieldValue() {
        return Codec.getTextDecimal(buffer, offset + FINAL_YIELD_VALUE_OFFSET, 8, 3, false);
    }

    /**
     * Indicates sign.
     *
     * @return the value, or null when the protocol declares none for {@link #finalYieldSignRaw()}
     */
    public Sign finalYieldSign() {
        return Sign.get(finalYieldSignRaw());
    }

    /**
     * Indicates sign.
     *
     * @return the value as it was sent
     */
    public char finalYieldSignRaw() {
        return (char) (buffer.getByte(offset + FINAL_YIELD_SIGN_OFFSET) & 0xFF);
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
    public char reserved1() {
        return (char) (buffer.getByte(offset + RESERVED_1_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved2=").append(reserved2());
        builder.append(", directYieldValue=");
        Codec.appendText(builder, buffer, offset + DIRECT_YIELD_VALUE_OFFSET, 8);
        Sign directYieldSign = directYieldSign();
        if (directYieldSign == null) {
            builder.append(", directYieldSign=").append(directYieldSignRaw());
        }
        else {
            builder.append(", directYieldSign=").append(directYieldSign.name());
        }
        builder.append(", finalYieldValue=");
        Codec.appendText(builder, buffer, offset + FINAL_YIELD_VALUE_OFFSET, 8);
        Sign finalYieldSign = finalYieldSign();
        if (finalYieldSign == null) {
            builder.append(", finalYieldSign=").append(finalYieldSignRaw());
        }
        else {
            builder.append(", finalYieldSign=").append(finalYieldSign.name());
        }
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        builder.append(", reserved1=").append(reserved1());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
