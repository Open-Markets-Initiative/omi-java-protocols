package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.messages.application;

import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.Message;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.TextView;

/**
 * Represents the SoqStrikeRangeUpdateMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * C1 Only. The SOQ Strike Range Update message is only available on the C1 Exchange. This message disseminates the minimum and maximum strike prices of the strike price range used to calculate the Special Opening Quote (SOQ) on a Volatility Settlement date. In the event that multiple distinct SOQ calculations occur on the same day, the applicable SOQ is differentiated by the SOQ Identifier field, which is set to the CSMi symbol on which the final settlement SOQ value is disseminated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SoqStrikeRangeUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Soq Strike Range Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #soqIdentifier()} starts, from the message's start.
     */
    public static final int SOQ_IDENTIFIER_OFFSET = 4;

    /**
     * Where {@link #lowerStrikePrice()} starts, from the message's start.
     */
    public static final int LOWER_STRIKE_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #lowerStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #upperStrikePrice()} starts, from the message's start.
     */
    public static final int UPPER_STRIKE_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #upperStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_STRIKE_PRICE_DECIMALS = 4;

    private final TextView soqIdentifierView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SoqStrikeRangeUpdateMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Dissemination symbol of the final SOQ right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView soqIdentifier() {
        return soqIdentifierView.wrap(buffer, offset + SOQ_IDENTIFIER_OFFSET);
    }

    /**
     * SOQ lower strike price.
     *
     * @return the raw integer, the value times ten to the power of LOWER_STRIKE_PRICE_DECIMALS
     */
    public long lowerStrikePrice() {
        return Codec.getLongLE(buffer, offset + LOWER_STRIKE_PRICE_OFFSET);
    }

    /**
     * SOQ upper strike price.
     *
     * @return the raw integer, the value times ten to the power of UPPER_STRIKE_PRICE_DECIMALS
     */
    public long upperStrikePrice() {
        return Codec.getLongLE(buffer, offset + UPPER_STRIKE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", soqIdentifier=").append(soqIdentifier());
        builder.append(", lowerStrikePrice=").append(Long.toUnsignedString(lowerStrikePrice()));
        builder.append(", upperStrikePrice=").append(Long.toUnsignedString(upperStrikePrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
