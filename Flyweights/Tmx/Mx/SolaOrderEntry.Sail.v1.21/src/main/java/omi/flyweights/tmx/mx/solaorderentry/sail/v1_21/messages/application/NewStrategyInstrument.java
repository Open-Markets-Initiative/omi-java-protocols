package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups.NewStrategyInstrumentLegDefinitionRepeatingBlockEntry;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups.NewStrategyInstrumentLegDefinitionRepeatingBlockList;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.DecodeException;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the NewStrategyInstrument message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewStrategyInstrument extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Strategy Instrument";

    /**
     * The least length of the message in bytes, with no New Strategy Instrument Leg Definition Repeating Block entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 24;

    /**
     * Where {@link #userTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 0;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 6;

    /**
     * Where {@link #userSequenceId()} starts, from the message's start.
     */
    public static final int USER_SEQUENCE_ID_OFFSET = 14;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 22;

    /**
     * Where {@link #newStrategyInstrumentLegDefinitionRepeatingBlock()} starts, from the message's start.
     */
    public static final int NEW_STRATEGY_INSTRUMENT_LEG_DEFINITION_REPEATING_BLOCK_OFFSET = 24;

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final NewStrategyInstrumentLegDefinitionRepeatingBlockList newStrategyInstrumentLegDefinitionRepeatingBlockList = new NewStrategyInstrumentLegDefinitionRepeatingBlockList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewStrategyInstrument() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many New Strategy Instrument Leg Definition Repeating Block entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = NEW_STRATEGY_INSTRUMENT_LEG_DEFINITION_REPEATING_BLOCK_OFFSET + newStrategyInstrumentLegDefinitionRepeatingBlockCount() * NewStrategyInstrumentLegDefinitionRepeatingBlockEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long newStrategyInstrumentLegDefinitionRepeatingBlockCount() {
        long count = numberOfLegs();
        if (count < 0) {
            throw new DecodeException("New Strategy Instrument counts its New Strategy Instrument Leg Definition Repeating Block entries in characters that are not digits");
        }
        return count;
    }

    /**
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long userTimestampLocalHhmmss() {
        return Codec.getClock(buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderIdRaw() {
        return Codec.getLongBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long userSequenceId() {
        return Codec.getDigits(buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Stated inline as Numeric (2)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfLegs() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_LEGS_OFFSET, 2);
    }

    /**
     * The guide states this block as (2 to 4 occurrences).
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public NewStrategyInstrumentLegDefinitionRepeatingBlockList newStrategyInstrumentLegDefinitionRepeatingBlock() {
        return newStrategyInstrumentLegDefinitionRepeatingBlockList.wrap(buffer, offset + NEW_STRATEGY_INSTRUMENT_LEG_DEFINITION_REPEATING_BLOCK_OFFSET, (int) newStrategyInstrumentLegDefinitionRepeatingBlockCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        builder.append(", traderId=").append(traderId());
        builder.append(", userSequenceId=");
        Codec.appendText(builder, buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", numberOfLegs=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LEGS_OFFSET, 2);
        builder.append(", newStrategyInstrumentLegDefinitionRepeatingBlock=[");
        NewStrategyInstrumentLegDefinitionRepeatingBlockList entries = newStrategyInstrumentLegDefinitionRepeatingBlock();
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
