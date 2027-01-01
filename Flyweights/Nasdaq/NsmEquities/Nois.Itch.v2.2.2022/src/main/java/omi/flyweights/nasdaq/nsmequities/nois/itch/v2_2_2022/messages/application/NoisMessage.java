package omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2022.messages.application;

import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2022.enums.CrossType;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2022.enums.ImbalanceDirection;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2022.types.Codec;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2022.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2022.types.Message;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2022.types.TextView;

/**
 * Represents the NoisMessage message from the Nois protocol.
 *
 * <p>
 * Nasdaq Net Order Imbalance Snapshot (NOIS) provides a snapshot of the Nasdaq net order imbalance data at selected time intervals.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NoisMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Nois Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #imbalanceShares()} starts, from the message's start.
     */
    public static final int IMBALANCE_SHARES_OFFSET = 0;

    /**
     * Where {@link #imbalanceDirection()} starts, from the message's start.
     */
    public static final int IMBALANCE_DIRECTION_OFFSET = 9;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 10;

    /**
     * Where {@link #nearPrice()} starts, from the message's start.
     */
    public static final int NEAR_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #nearPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEAR_PRICE_DECIMALS = 4;

    /**
     * Where {@link #currentReferencePrice()} starts, from the message's start.
     */
    public static final int CURRENT_REFERENCE_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #currentReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CURRENT_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 38;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NoisMessage() {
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
     * Number of shares not paired at the Current Reference Price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long imbalanceShares() {
        return Codec.getDigits(buffer, offset + IMBALANCE_SHARES_OFFSET, 9);
    }

    /**
     * Indicates the market side of the imbalance
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceDirectionRaw()}
     */
    public ImbalanceDirection imbalanceDirection() {
        return ImbalanceDirection.get(imbalanceDirectionRaw());
    }

    /**
     * Indicates the market side of the imbalance
     *
     * @return the value as it was sent
     */
    public char imbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Denotes the security symbol for the issue in the NASDAQ execution system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the NASDAQ execution system.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * A hypothetical auction-clearing price for cross orders as well as continuous orders
     *
     * @return the raw integer, the value times ten to the power of NEAR_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long nearPrice() {
        return Codec.getTextDecimal(buffer, offset + NEAR_PRICE_OFFSET, 10, 4, false);
    }

    /**
     * Indicates price at which the NOII shares are being calculated
     *
     * @return the raw integer, the value times ten to the power of CURRENT_REFERENCE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long currentReferencePrice() {
        return Codec.getTextDecimal(buffer, offset + CURRENT_REFERENCE_PRICE_OFFSET, 10, 4, false);
    }

    /**
     * Denotes the type of Nasdaq cross for which the NOII message is being generated
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Denotes the type of Nasdaq cross for which the NOII message is being generated
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("imbalanceShares=");
        Codec.appendText(builder, buffer, offset + IMBALANCE_SHARES_OFFSET, 9);
        ImbalanceDirection imbalanceDirection = imbalanceDirection();
        if (imbalanceDirection == null) {
            builder.append(", imbalanceDirection=").append(imbalanceDirectionRaw());
        }
        else {
            builder.append(", imbalanceDirection=").append(imbalanceDirection.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", nearPrice=");
        Codec.appendText(builder, buffer, offset + NEAR_PRICE_OFFSET, 10);
        builder.append(", currentReferencePrice=");
        Codec.appendText(builder, buffer, offset + CURRENT_REFERENCE_PRICE_OFFSET, 10);
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
