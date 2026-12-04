package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.InstrumentStateLevel;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.TextView;

/**
 * Represents the InstrumentStatusMessage message from the Mdf protocol.
 *
 * <p>
 * Received when the State of an Instrument is changed at any of the applicable levels.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradingStateName()} starts, from the message's start.
     */
    public static final int TRADING_STATE_NAME_OFFSET = 4;

    /**
     * Where {@link #instrumentStateLevel()} starts, from the message's start.
     */
    public static final int INSTRUMENT_STATE_LEVEL_OFFSET = 24;

    /**
     * Where {@link #nameOfTheInstrumentStateLevel()} starts, from the message's start.
     */
    public static final int NAME_OF_THE_INSTRUMENT_STATE_LEVEL_OFFSET = 25;

    /**
     * Where {@link #startDate()} starts, from the message's start.
     */
    public static final int START_DATE_OFFSET = 57;

    /**
     * Where {@link #startTime()} starts, from the message's start.
     */
    public static final int START_TIME_OFFSET = 61;

    private final TextView tradingStateNameView = new TextView(20, (byte) ' ', false, true);

    private final TextView nameOfTheInstrumentStateLevelView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentStatusMessage() {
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
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Name of the State. NoState means the previous state at Instrument Series level or Underlying Level has been removed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingStateName() {
        return tradingStateNameView.wrap(buffer, offset + TRADING_STATE_NAME_OFFSET);
    }

    /**
     * Instrument state level
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentStateLevelRaw()}
     */
    public InstrumentStateLevel instrumentStateLevel() {
        return InstrumentStateLevel.get(instrumentStateLevelRaw());
    }

    /**
     * Instrument state level
     *
     * @return the value as it was sent
     */
    public short instrumentStateLevelRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_STATE_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Name of the applicable Instrument State level.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameOfTheInstrumentStateLevel() {
        return nameOfTheInstrumentStateLevelView.wrap(buffer, offset + NAME_OF_THE_INSTRUMENT_STATE_LEVEL_OFFSET);
    }

    /**
     * The first date the CA is active. (Currently set to 0)
     *
     * @return the value
     */
    public long startDate() {
        return Codec.getIntBE(buffer, offset + START_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Start Time. Leading zeros are removed in this field
     *
     * @return the value
     */
    public long startTime() {
        return Codec.getIntBE(buffer, offset + START_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", tradingStateName=").append(tradingStateName());
        InstrumentStateLevel instrumentStateLevel = instrumentStateLevel();
        if (instrumentStateLevel == null) {
            builder.append(", instrumentStateLevel=").append(instrumentStateLevelRaw());
        }
        else {
            builder.append(", instrumentStateLevel=").append(instrumentStateLevel.name());
        }
        builder.append(", nameOfTheInstrumentStateLevel=").append(nameOfTheInstrumentStateLevel());
        builder.append(", startDate=").append(startDate());
        builder.append(", startTime=").append(startTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
