package omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.messages.application;

import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.enums.ImbalanceSide;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.Codec;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.Flyweight;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.Message;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.TextView;

/**
 * Represents the MocImbalanceMessage message from the QuantumFeedLevel2 protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MocImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Moc Imbalance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #imbalanceSide()} starts, from the message's start.
     */
    public static final int IMBALANCE_SIDE_OFFSET = 9;

    /**
     * Where {@link #imbalanceVolume()} starts, from the message's start.
     */
    public static final int IMBALANCE_VOLUME_OFFSET = 10;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 14;

    /**
     * Where {@link #imbalanceReferencePrice()} starts, from the message's start.
     */
    public static final int IMBALANCE_REFERENCE_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #imbalanceReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int IMBALANCE_REFERENCE_PRICE_DECIMALS = 6;

    private final TextView symbolView = new TextView(9, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MocImbalanceMessage() {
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
     * Marker To Indicate Which Side Has An Imbalance Volume For Market On Close
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceSideRaw()}
     */
    public ImbalanceSide imbalanceSide() {
        return ImbalanceSide.get(imbalanceSideRaw());
    }

    /**
     * Marker To Indicate Which Side Has An Imbalance Volume For Market On Close
     *
     * @return the value as it was sent
     */
    public char imbalanceSideRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Identifies The Volume Of Shares Of The Imbalance Side For Market On Close
     *
     * @return the value
     */
    public long imbalanceVolume() {
        return Codec.getIntLE(buffer, offset + IMBALANCE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
    }

    /**
     * The Price That Determines If A Given Limit Priced Market On Close Loc Order Can Contribute To The Moc Imbalance All Loc Orders That Are Priced Equal To Or More Aggressively Than This Price Will Contribute To The Moc Imbalance
     *
     * @return the raw integer, the value times ten to the power of IMBALANCE_REFERENCE_PRICE_DECIMALS
     */
    public long imbalanceReferencePrice() {
        return Codec.getLongLE(buffer, offset + IMBALANCE_REFERENCE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        ImbalanceSide imbalanceSide = imbalanceSide();
        if (imbalanceSide == null) {
            builder.append(", imbalanceSide=").append(imbalanceSideRaw());
        }
        else {
            builder.append(", imbalanceSide=").append(imbalanceSide.name());
        }
        builder.append(", imbalanceVolume=").append(imbalanceVolume());
        builder.append(", tradingSystemTimeStamp=").append(Long.toUnsignedString(tradingSystemTimeStamp()));
        builder.append(", imbalanceReferencePrice=").append(Long.toUnsignedString(imbalanceReferencePrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
