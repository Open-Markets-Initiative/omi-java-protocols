package omi.flyweights.nasdaq.phlxoptions.spreadtradefeed.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.phlxoptions.spreadtradefeed.itch.v2_1.enums.StrategyType;
import omi.flyweights.nasdaq.phlxoptions.spreadtradefeed.itch.v2_1.groups.LegInformationEntry;
import omi.flyweights.nasdaq.phlxoptions.spreadtradefeed.itch.v2_1.groups.LegInformationList;
import omi.flyweights.nasdaq.phlxoptions.spreadtradefeed.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.spreadtradefeed.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.spreadtradefeed.itch.v2_1.types.Message;
import omi.flyweights.nasdaq.phlxoptions.spreadtradefeed.itch.v2_1.types.TextView;

/**
 * Represents the ComplexStrategyDirectoryMessage message from the SpreadTradeFeed protocol.
 *
 * <p>
 * A Complex Order Strategy Message containing the strategy definition will be sent whenever a complex order is added in the system for an underlying.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexStrategyDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Strategy Directory Message";

    /**
     * The least length of the message in bytes, with no Leg Information entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 45;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 10;

    /**
     * Where {@link #strategyType()} starts, from the message's start.
     */
    public static final int STRATEGY_TYPE_OFFSET = 14;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 15;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 44;

    /**
     * Where {@link #legInformation()} starts, from the message's start.
     */
    public static final int LEG_INFORMATION_OFFSET = 45;

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    private final LegInformationList legInformationList = new LegInformationList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexStrategyDirectoryMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Leg Information entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = LEG_INFORMATION_OFFSET + (long) numberOfLegs() * LegInformationEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Internal system tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Option ID assigned daily. Valid for trading day
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Strategy Type
     *
     * @return the value, or null when the protocol declares none for {@link #strategyTypeRaw()}
     */
    public StrategyType strategyType() {
        return StrategyType.get(strategyTypeRaw());
    }

    /**
     * Strategy Type
     *
     * @return the value as it was sent
     */
    public char strategyTypeRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Underlying Symbol for the strategy. All legs in this strategy belong to this Underlying
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Number of legs in the strategy Legs NOTE: Leg field offsets below are an equation, where "n" is the zero based leg number (0, 1, ...)
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Leg information
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public LegInformationList legInformation() {
        return legInformationList.wrap(buffer, offset + LEG_INFORMATION_OFFSET, (int) numberOfLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", strategyId=").append(strategyId());
        StrategyType strategyType = strategyType();
        if (strategyType == null) {
            builder.append(", strategyType=").append(strategyTypeRaw());
        }
        else {
            builder.append(", strategyType=").append(strategyType.name());
        }
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", legInformation=[");
        LegInformationList entries = legInformation();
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
