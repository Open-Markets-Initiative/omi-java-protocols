package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.TextView;

/**
 * Represents the IndexCompositionMessage message from the MarketData protocol.
 *
 * <p>
 * An Index Composition message transmits one instrument making up an index, its weight and its adjustment coefficient.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexCompositionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Composition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #instrumentWeight()} starts, from the message's start.
     */
    public static final int INSTRUMENT_WEIGHT_OFFSET = 8;

    /**
     * Where {@link #instrumentFactor()} starts, from the message's start.
     */
    public static final int INSTRUMENT_FACTOR_OFFSET = 12;

    /**
     * Where {@link #previousClose()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSE_OFFSET = 16;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 20;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 24;

    /**
     * Where {@link #numberOfConponents()} starts, from the message's start.
     */
    public static final int NUMBER_OF_CONPONENTS_OFFSET = 26;

    /**
     * Where {@link #instrumentIdOfComponent()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OF_COMPONENT_OFFSET = 28;

    /**
     * Where {@link #mnemo()} starts, from the message's start.
     */
    public static final int MNEMO_OFFSET = 40;

    /**
     * Where {@link #indexFrequency()} starts, from the message's start.
     */
    public static final int INDEX_FREQUENCY_OFFSET = 45;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 46;

    /**
     * Where {@link #levelScaleCode()} starts, from the message's start.
     */
    public static final int LEVEL_SCALE_CODE_OFFSET = 47;

    private final TextView instrumentIdOfComponentView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView mnemoView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexCompositionMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's weight (in %) in previous day's reference capitalization of the index (To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long instrumentWeight() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_WEIGHT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Capitalization adjustment coefficient of an instrument in the index (To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long instrumentFactor() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_FACTOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Previous day's reference closing level for the index (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long previousClose() {
        return Codec.getIntBE(buffer, offset + PREVIOUS_CLOSE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Total number of instruments in the index
     *
     * @return the value
     */
    public int numberOfConponents() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_CONPONENTS_OFFSET) & 0xFFFF;
    }

    /**
     * Trading code (if any, else ISIN code) ID of index component
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdOfComponent() {
        return instrumentIdOfComponentView.wrap(buffer, offset + INSTRUMENT_ID_OF_COMPONENT_OFFSET);
    }

    /**
     * Mnemonic code of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mnemo() {
        return mnemoView.wrap(buffer, offset + MNEMO_OFFSET);
    }

    /**
     * Mnemonic code of the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mnemoRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MNEMO_OFFSET);
    }

    /**
     * Frequency of index calculation: ‘C’ - Continuous calculation ‘D’ - Discontinuous calculation
     *
     * @return the character
     */
    public char indexFrequency() {
        return (char) (buffer.getByte(offset + INDEX_FREQUENCY_OFFSET) & 0xFF);
    }

    /**
     * To be combined with IMPrice
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with IndexLevel, ForerunnerLevel, SessionHigh, SessionLow
     *
     * @return the value
     */
    public short levelScaleCode() {
        return (short) (buffer.getByte(offset + LEVEL_SCALE_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", instrumentWeight=").append(instrumentWeight());
        builder.append(", instrumentFactor=").append(instrumentFactor());
        builder.append(", previousClose=").append(previousClose());
        builder.append(", systemId=").append(systemId());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", numberOfConponents=").append(numberOfConponents());
        builder.append(", instrumentIdOfComponent=").append(instrumentIdOfComponent());
        builder.append(", mnemo=").append(mnemo());
        builder.append(", indexFrequency=").append(indexFrequency());
        builder.append(", priceScaleCode=").append(priceScaleCode());
        builder.append(", levelScaleCode=").append(levelScaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
