package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.messages.application;

import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.types.Codec;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.types.Message;

/**
 * Represents the MwcbDeclineLevelMessage message from the LastSaleTradesFilterView protocol.
 *
 * <p>
 * Informs data recipients what the daily MWCB breach points are set to for the current trading day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MwcbDeclineLevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mwcb Decline Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #level1()} starts, from the message's start.
     */
    public static final int LEVEL_1_OFFSET = 0;

    /**
     * Where {@link #level2()} starts, from the message's start.
     */
    public static final int LEVEL_2_OFFSET = 12;

    /**
     * Where {@link #level3()} starts, from the message's start.
     */
    public static final int LEVEL_3_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MwcbDeclineLevelMessage() {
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
     * Denotes the MWCB Level 1 Value.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long level1() {
        return Codec.getDigits(buffer, offset + LEVEL_1_OFFSET, 12);
    }

    /**
     * Denotes the MWCB Level 2 Value.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long level2() {
        return Codec.getDigits(buffer, offset + LEVEL_2_OFFSET, 12);
    }

    /**
     * Denotes the MWCB Level 3 Value.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long level3() {
        return Codec.getDigits(buffer, offset + LEVEL_3_OFFSET, 12);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("level1=");
        Codec.appendText(builder, buffer, offset + LEVEL_1_OFFSET, 12);
        builder.append(", level2=");
        Codec.appendText(builder, buffer, offset + LEVEL_2_OFFSET, 12);
        builder.append(", level3=");
        Codec.appendText(builder, buffer, offset + LEVEL_3_OFFSET, 12);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
