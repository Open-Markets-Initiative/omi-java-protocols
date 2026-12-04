package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Codec;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Flyweight;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Message;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.TextView;

/**
 * Represents the CpClearBreachReqMessage message from the RiskControl protocol.
 *
 * <p>
 * CPClearBreachReqMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CpClearBreachReqMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cp Clear Breach Req Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 0;

    /**
     * Where {@link #breachIdOptional()} starts, from the message's start.
     */
    public static final int BREACH_ID_OPTIONAL_OFFSET = 20;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CpClearBreachReqMessage() {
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
     * ClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * BreachID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long breachIdOptional() {
        return Codec.getLongBE(buffer, offset + BREACH_ID_OPTIONAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clordid=").append(clordid());
        builder.append(", breachIdOptional=").append(Long.toUnsignedString(breachIdOptional()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
