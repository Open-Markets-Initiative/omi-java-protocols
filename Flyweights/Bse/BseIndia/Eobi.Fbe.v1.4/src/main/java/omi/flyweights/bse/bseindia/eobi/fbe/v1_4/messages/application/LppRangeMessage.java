package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application;

import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Codec;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Flyweight;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Message;

/**
 * Represents the LppRangeMessage message from the Eobi protocol.
 *
 * <p>
 * Published whenever there is a change in the limit price protection range of the instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LppRangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Lpp Range Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #upperExecLimit()} starts, from the message's start.
     */
    public static final int UPPER_EXEC_LIMIT_OFFSET = 8;

    /**
     * The decimal places of {@link #upperExecLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_EXEC_LIMIT_DECIMALS = 6;

    /**
     * Where {@link #lowerExecLimit()} starts, from the message's start.
     */
    public static final int LOWER_EXEC_LIMIT_OFFSET = 16;

    /**
     * The decimal places of {@link #lowerExecLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_EXEC_LIMIT_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LppRangeMessage() {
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
     * Unique instrument identifier.
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Upper Limit Execution Price
     *
     * @return the raw integer, the value times ten to the power of UPPER_EXEC_LIMIT_DECIMALS
     */
    public long upperExecLimit() {
        return Codec.getLongLE(buffer, offset + UPPER_EXEC_LIMIT_OFFSET);
    }

    /**
     * Lower Limit Execution Price
     *
     * @return the raw integer, the value times ten to the power of LOWER_EXEC_LIMIT_DECIMALS
     */
    public long lowerExecLimit() {
        return Codec.getLongLE(buffer, offset + LOWER_EXEC_LIMIT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", upperExecLimit=").append(upperExecLimit());
        builder.append(", lowerExecLimit=").append(lowerExecLimit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
