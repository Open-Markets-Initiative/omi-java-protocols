package omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_a.messages.application;

import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_a.enums.ActiveOnEmerald;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_a.enums.UpdateReason;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_a.groups.LegDefinitionEntry;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_a.groups.LegDefinitionList;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_a.types.Codec;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_a.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_a.types.Message;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_a.types.TextView;

/**
 * Represents the ComplexStrategyDefinitionUpdateMessage message from the OrderFeed protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate stock option strategies traded on Emerald for the current session. The Strategy ID sent in this message is utilized by the Administrative Information Subscriber (AIS) Feed for Complex Liquidity Seeking Events, the Emerald - MIAX Order Feed (MOR) for Complex Order dissemination, the Complex Top of Market Feed (cToM) for Complex Trade and Top of Market dissemination and the Emerald -MIAX Express Interface (MEI) for Complex eQuotes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexStrategyDefinitionUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Strategy Definition Update Message";

    /**
     * The least length of the message in bytes, with no Leg Definition entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 33;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 4;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #activeOnEmerald()} starts, from the message's start.
     */
    public static final int ACTIVE_ON_EMERALD_OFFSET = 19;

    /**
     * Where {@link #updateReason()} starts, from the message's start.
     */
    public static final int UPDATE_REASON_OFFSET = 21;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 32;

    /**
     * Where {@link #legDefinition()} starts, from the message's start.
     */
    public static final int LEG_DEFINITION_OFFSET = 33;

    private final TextView underlyingSymbolView = new TextView(11, (byte) ' ', false, true);

    private final LegDefinitionList legDefinitionList = new LegDefinitionList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexStrategyDefinitionUpdateMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Leg Definition entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = LEG_DEFINITION_OFFSET + (long) numberOfLegs() * LegDefinitionEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Time at which this product is added/updated on Emerald system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald Strategy ID is assigned per trading day and is valid only for that day.
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Stock Symbol for the option.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Indicates if this symbol is tradable on Emerald in the current session
     *
     * @return the value, or null when the protocol declares none for {@link #activeOnEmeraldRaw()}
     */
    public ActiveOnEmerald activeOnEmerald() {
        return ActiveOnEmerald.get(activeOnEmeraldRaw());
    }

    /**
     * Indicates if this symbol is tradable on Emerald in the current session
     *
     * @return the value as it was sent
     */
    public char activeOnEmeraldRaw() {
        return (char) (buffer.getByte(offset + ACTIVE_ON_EMERALD_OFFSET) & 0xFF);
    }

    /**
     * Update Reason value
     *
     * @return the value, or null when the protocol declares none for {@link #updateReasonRaw()}
     */
    public UpdateReason updateReason() {
        return UpdateReason.get(updateReasonRaw());
    }

    /**
     * Update Reason value
     *
     * @return the value as it was sent
     */
    public char updateReasonRaw() {
        return (char) (buffer.getByte(offset + UPDATE_REASON_OFFSET) & 0xFF);
    }

    /**
     * Number of Legs. Variable from 2 to 8
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Complex Strategy Number of Legs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public LegDefinitionList legDefinition() {
        return legDefinitionList.wrap(buffer, offset + LEG_DEFINITION_OFFSET, (int) numberOfLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        ActiveOnEmerald activeOnEmerald = activeOnEmerald();
        if (activeOnEmerald == null) {
            builder.append(", activeOnEmerald=").append(activeOnEmeraldRaw());
        }
        else {
            builder.append(", activeOnEmerald=").append(activeOnEmerald.name());
        }
        UpdateReason updateReason = updateReason();
        if (updateReason == null) {
            builder.append(", updateReason=").append(updateReasonRaw());
        }
        else {
            builder.append(", updateReason=").append(updateReason.name());
        }
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", legDefinition=[");
        LegDefinitionList entries = legDefinition();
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
