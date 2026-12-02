package omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.Message;

/**
 * Represents the SecurityDefinitionUpdateReportMessage message from the OptInfoIncremental protocol.
 *
 * <p>
 * SecurityDefinitionUpdateReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionUpdateReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Update Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 4;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 5;

    /**
     * Where {@link #theorPrice()} starts, from the message's start.
     */
    public static final int THEOR_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #theorPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THEOR_PRICE_DECIMALS = 5;

    /**
     * Where {@link #theorPriceLimit()} starts, from the message's start.
     */
    public static final int THEOR_PRICE_LIMIT_OFFSET = 20;

    /**
     * The decimal places of {@link #theorPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int THEOR_PRICE_LIMIT_DECIMALS = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionUpdateReportMessage() {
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
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Volatility
     *
     * @return the raw integer, the value times ten to the power of VOLATILITY_DECIMALS
     */
    public long volatility() {
        return Codec.getLongLE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * TheorPrice
     *
     * @return the raw integer, the value times ten to the power of THEOR_PRICE_DECIMALS
     */
    public long theorPrice() {
        return Codec.getLongLE(buffer, offset + THEOR_PRICE_OFFSET);
    }

    /**
     * TheorPriceLimit
     *
     * @return the raw integer, the value times ten to the power of THEOR_PRICE_LIMIT_DECIMALS
     */
    public long theorPriceLimit() {
        return Codec.getLongLE(buffer, offset + THEOR_PRICE_LIMIT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", volatility=").append(volatility());
        builder.append(", theorPrice=").append(theorPrice());
        builder.append(", theorPriceLimit=").append(theorPriceLimit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
