package omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;

/**
 * Represents the AssetInterestRateChangeMessage message from the Broadcast protocol.
 *
 * <p>
 * Broadcast when the interest rates or volatility of an asset change
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AssetInterestRateChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Asset Interest Rate Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 0;

    /**
     * Where {@link #foreignInterestRate()} starts, from the message's start.
     */
    public static final int FOREIGN_INTEREST_RATE_OFFSET = 4;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 6;

    /**
     * Where {@link #domesticInterestRate()} starts, from the message's start.
     */
    public static final int DOMESTIC_INTEREST_RATE_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AssetInterestRateChangeMessage() {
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
     * Token number of the security, unique for a symbol and series
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Foreign interest rate of the asset
     *
     * @return the value
     */
    public short foreignInterestRate() {
        return Codec.getShortBE(buffer, offset + FOREIGN_INTEREST_RATE_OFFSET);
    }

    /**
     * Volatility
     *
     * @return the value
     */
    public int volatility() {
        return Codec.getIntBE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * Domestic interest rate
     *
     * @return the value
     */
    public short domesticInterestRate() {
        return Codec.getShortBE(buffer, offset + DOMESTIC_INTEREST_RATE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("token=").append(token());
        builder.append(", foreignInterestRate=").append(foreignInterestRate());
        builder.append(", volatility=").append(volatility());
        builder.append(", domesticInterestRate=").append(domesticInterestRate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
