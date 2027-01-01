package omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.messages.application;

import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.Codec;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.Flyweight;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.Message;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.TextView;

/**
 * Represents the AssignCopNoOrdersMessage message from the QuantumFeedLevel2 protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AssignCopNoOrdersMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Assign Cop No Orders Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #calculatedOpeningPrice()} starts, from the message's start.
     */
    public static final int CALCULATED_OPENING_PRICE_OFFSET = 9;

    /**
     * The decimal places of {@link #calculatedOpeningPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CALCULATED_OPENING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 17;

    private final TextView symbolView = new TextView(9, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AssignCopNoOrdersMessage() {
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
     * A Unique Alphanumeric Identifier For A Security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The Price At Which Orders Will Trade At The Open
     *
     * @return the raw integer, the value times ten to the power of CALCULATED_OPENING_PRICE_DECIMALS
     */
    public long calculatedOpeningPrice() {
        return Codec.getLongLE(buffer, offset + CALCULATED_OPENING_PRICE_OFFSET);
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", calculatedOpeningPrice=").append(Long.toUnsignedString(calculatedOpeningPrice()));
        builder.append(", tradingSystemTimeStamp=").append(Long.toUnsignedString(tradingSystemTimeStamp()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
