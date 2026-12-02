package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.messages.application;

import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums.Action;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.groups.StrategyLegsEntry;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.groups.StrategyLegsList;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.Message;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.TextView;

/**
 * Represents the ComplexOrderStrategyMessage message from the Cti protocol.
 *
 * <p>
 * The strategy associated to a complex order (PHLX, ISE and MRX only). The Strategy ID assigned for a new complex strategy is unique for a particular complex instrument for a trading session, however Strategy IDs are independent of session Option IDs and uniqueness across complex and simple options is not guaranteed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderStrategyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Strategy Message";

    /**
     * The least length of the message in bytes, with no Strategy Legs entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 44;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #version()} starts, from the message's start.
     */
    public static final int VERSION_OFFSET = 8;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 9;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 13;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 26;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 43;

    /**
     * Where {@link #strategyLegs()} starts, from the message's start.
     */
    public static final int STRATEGY_LEGS_OFFSET = 44;

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    private final StrategyLegsList strategyLegsList = new StrategyLegsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderStrategyMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Strategy Legs entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = STRATEGY_LEGS_OFFSET + (long) numberOfLegs() * StrategyLegsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Seconds portion of timestamp: whole seconds after midnight US Eastern Time (0 to 86400)
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of timestamp (0 to 999999999)
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CTI version, decoded as Mn (major, minor): currently set to 30
     *
     * @return the value
     */
    public short version() {
        return (short) (buffer.getByte(offset + VERSION_OFFSET) & 0xFF);
    }

    /**
     * Strategy id assigned daily
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying stock symbol (left justified, space filled). The document types this field Integer.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * State of the strategy: A = Add, D = Delete
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * State of the strategy: A = Add, D = Delete
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    /**
     * Number of legs in the strategy
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Leg information of the Complex Order Strategy message, 32 bytes per leg at offset 32n + 45
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public StrategyLegsList strategyLegs() {
        return strategyLegsList.wrap(buffer, offset + STRATEGY_LEGS_OFFSET, (int) numberOfLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", version=").append(version());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", strategyLegs=[");
        StrategyLegsList entries = strategyLegs();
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
