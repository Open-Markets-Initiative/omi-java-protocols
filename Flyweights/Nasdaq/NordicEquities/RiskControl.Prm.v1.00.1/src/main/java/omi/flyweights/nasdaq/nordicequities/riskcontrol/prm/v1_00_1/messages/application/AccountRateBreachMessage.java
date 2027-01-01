package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application;

import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums.State;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Codec;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Message;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.TextView;

/**
 * Represents the AccountRateBreachMessage message from the RiskControl protocol.
 *
 * <p>
 * Indicates that a PRM Account's rate limit has been breached
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AccountRateBreachMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Account Rate Breach Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #state()} starts, from the message's start.
     */
    public static final int STATE_OFFSET = 8;

    /**
     * Where {@link #prmAccount()} starts, from the message's start.
     */
    public static final int PRM_ACCOUNT_OFFSET = 9;

    private final TextView prmAccountView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AccountRateBreachMessage() {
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
     * Nanoseconds past midnight in UTC
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Describes whether the restriction is currently active, previous value kept if ?
     *
     * @return the value, or null when the protocol declares none for {@link #stateRaw()}
     */
    public State state() {
        return State.get(stateRaw());
    }

    /**
     * Describes whether the restriction is currently active, previous value kept if ?
     *
     * @return the value as it was sent
     */
    public char stateRaw() {
        return (char) (buffer.getByte(offset + STATE_OFFSET) & 0xFF);
    }

    /**
     * PRM Account in which the settings apply
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView prmAccount() {
        return prmAccountView.wrap(buffer, offset + PRM_ACCOUNT_OFFSET);
    }

    /**
     * PRM Account in which the settings apply
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long prmAccountRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PRM_ACCOUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        State state = state();
        if (state == null) {
            builder.append(", state=").append(stateRaw());
        }
        else {
            builder.append(", state=").append(state.name());
        }
        builder.append(", prmAccount=").append(prmAccount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
